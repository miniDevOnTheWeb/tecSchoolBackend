package com.tecSchool.tecSchool.service;

import com.tecSchool.tecSchool.dto.SubjectDTO;
import com.tecSchool.tecSchool.dto.SubjectRequest;
import com.tecSchool.tecSchool.entity.Subject;
import com.tecSchool.tecSchool.exception.ResourceNotFoundException;
import com.tecSchool.tecSchool.mapper.SubjectMapper;
import com.tecSchool.tecSchool.repository.SubjectRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class SubjectService {
    private final SubjectRepository subjectRepository;

    public SubjectService(SubjectRepository subjectRepository) {
        this.subjectRepository = subjectRepository;
    }

    public SubjectDTO deleteSubjectById (UUID id) {
        Subject subject = subjectRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Materia no encontrada"));

        subjectRepository.delete(subject);

        return SubjectMapper.toDTO(subject);
    }

    public SubjectDTO createSubject (SubjectRequest subjectRequest) {
        Subject subject = new Subject();

        subject.setName(subjectRequest.getName());
        Subject saved = subjectRepository.save(subject);

        return SubjectMapper.toDTO(subject);
    }

    public List<SubjectDTO> getSubjects () {
        return subjectRepository.findAll().stream().map(SubjectMapper::toDTO).toList();
    }
}
