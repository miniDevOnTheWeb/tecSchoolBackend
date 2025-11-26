package com.tecSchool.tecSchool.service;

import com.tecSchool.tecSchool.dto.CalificationDTO;
import com.tecSchool.tecSchool.dto.CalificationRequest;
import com.tecSchool.tecSchool.dto.GenerateTemplateRequest;
import com.tecSchool.tecSchool.dto.ModifyCalificationRequest;
import com.tecSchool.tecSchool.entity.Calification;
import com.tecSchool.tecSchool.entity.Room;
import com.tecSchool.tecSchool.entity.Student;
import com.tecSchool.tecSchool.exception.ExcelFormatException;
import com.tecSchool.tecSchool.exception.ResourceNotFoundException;
import com.tecSchool.tecSchool.mapper.CalificationMapper;
import com.tecSchool.tecSchool.repository.CalificationRepository;
import com.tecSchool.tecSchool.repository.RoomRepository;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;

import java.rmi.server.UID;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
public class CalificationService {
	private final CalificationRepository calificationRepository;
	private final RoomRepository roomRepository;

    public CalificationService(CalificationRepository calificationRepository, RoomRepository roomRepository) {
        this.calificationRepository = calificationRepository;
		this.roomRepository = roomRepository;
	}

    public Map<String, Integer> setCalification (CalificationRequest request) {
		int processed = 0;
		int skipped = 0;

        try (Workbook workbook = WorkbookFactory.create(request.getFile().getInputStream())){
			Sheet sheet = workbook.getSheetAt(0);

			Row header = sheet.getRow(0);
			if(header == null ||
					!header.getCell(0).getStringCellValue().equalsIgnoreCase("ID") ||
					!header.getCell(1).getStringCellValue().equalsIgnoreCase("Nombre del alumno") ||
					!header.getCell(2).getStringCellValue().equalsIgnoreCase("ID de la materia") ||
					!header.getCell(3).getStringCellValue().equalsIgnoreCase("trimestre")||
					!header.getCell(4).getStringCellValue().equalsIgnoreCase("nota del trimestre")
			) {throw new ExcelFormatException("Los encabezados del archivo no son validos");}

			for (Row row : sheet) {
				if(row.getRowNum() == 0) { skipped++; continue; };

				if(row.getCell(0) == null || row.getCell(1) == null || row.getCell(2) == null) { skipped++; continue; }

				try {
					UUID studentId = UUID.fromString(row.getCell(0).getStringCellValue());
					double nota;
					UUID subjectId = UUID.fromString(row.getCell(2).getStringCellValue());
					int trimester = (int) row.getCell(3).getNumericCellValue();
					try {
						nota = row.getCell(4).getNumericCellValue();
					} catch (Exception e) { skipped++; continue; }

					Calification calification =
							calificationRepository.getByStudentIdAndSubjectId(studentId, subjectId)
									.orElse(null);

					if (calification == null) { skipped++; continue; };

					switch (trimester) {
						case 1 -> {
							calification.setFirst(nota);
							calification.setModifiedFirst(true);
						}
						case 2 -> {
							calification.setSecond(nota);
							calification.setModifiedSecond(true);
						}
						case 3 -> {
							calification.setThird(nota);
							calification.setModifiedThird(true);
						}
						default
								-> throw new RuntimeException("trimestre no valido");
					}
//					roomId

					calificationRepository.save(calification);
					processed++;
				} catch (Exception e) { skipped++; }
			}
        } catch (Exception e) {
            throw new RuntimeException("Error en la subida del archivo");
        }

		return Map.of(
			"processed", processed,
			"skipped", skipped
		);
    }

	public CalificationDTO modifyCalification (ModifyCalificationRequest request) {
		Calification calification = calificationRepository.getByStudentIdAndSubjectId(request.getStudentId(), request.getSubjectId())
				.orElseThrow(() -> new ResourceNotFoundException("No se puede modificar la nota"));

		switch (request.getTrimester()) {
			case 1 -> {
				calification.setFirst(request.getNota());
				calification.setModifiedFirst(true);
			}
			case 2 -> {
				calification.setSecond(request.getNota());
				calification.setModifiedSecond(true);
			}
			case 3 -> {
				calification.setThird(request.getNota());
				calification.setModifiedThird(true);
			}
			default
				-> throw new RuntimeException("Trimestre no valido");
		}

		Calification saved = calificationRepository.save(calification);

		return CalificationMapper.toDTO(saved);
	}

	public List<CalificationDTO> getCalificationsByStudent (UUID id) {
		return calificationRepository.getByStudentId(id)
				.stream()
				.map(CalificationMapper::toDTO).toList();
	}

	public Workbook generateTemplate (GenerateTemplateRequest request) {
		Room room = roomRepository.findById(request.getRoomId())
				.orElseThrow(() -> new ResourceNotFoundException("El aula no existe"));

		if(!roomRepository.existsByIdAndSubjectId(request.getRoomId(), request.getSubjectId())) {
			throw new ResourceNotFoundException("El aula no recibe esa materia");
		}

		if(room.getStudents().isEmpty())
			throw new ResourceNotFoundException("El aula no tiene estudiantes");

		Workbook workbook = new XSSFWorkbook();
		Sheet sheet = workbook.createSheet("Plantilla de estudiantes");

		Row header = sheet.createRow(0);
		header.createCell(0).setCellValue("ID");
		header.createCell(1).setCellValue("Nombre de Alumno");
		header.createCell(2).setCellValue("ID de la materia");
		header.createCell(3).setCellValue("Trimestre");
		header.createCell(4).setCellValue("Nota del trimestre");

		int rowIndex = 1;
		for (Student s : room.getStudents()) {
			Row row = sheet.createRow(rowIndex++);
			row.createCell(0).setCellValue(s.getId().toString());
			row.createCell(1).setCellValue(s.getName());
			row.createCell(2).setCellValue(request.getSubjectId().toString());
			row.createCell(3).setCellValue(request.getTrimester());
			row.createCell(4).setCellValue("");
		}

		sheet.autoSizeColumn(0);
		sheet.autoSizeColumn(1);
		sheet.autoSizeColumn(2);
		sheet.autoSizeColumn(3);
		sheet.autoSizeColumn(4);

		return workbook;
	}
}
