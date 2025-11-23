package com.tecSchool.tecSchool.service;

import com.tecSchool.tecSchool.dto.CalificationRequest;
import com.tecSchool.tecSchool.entity.Calification;
import com.tecSchool.tecSchool.repository.CalificationRepository;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class CalificationService {
    private final CalificationRepository calificationRepository;

    public CalificationService(CalificationRepository calificationRepository) {
        this.calificationRepository = calificationRepository;
    }

    public void setCalification (CalificationRequest request) {
        try (XSSFWorkbook workbook = new XSSFWorkbook(request.getFile().getInputStream())){
            Calification calification =
                    calificationRepository.getByStudentIdAndSubjectId(UUID.randomUUID(), UUID.randomUUID())
                            .orElseThrow();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
