package com.tecSchool.tecSchool.service;

import com.tecSchool.tecSchool.dto.SubjectRequest;
import com.tecSchool.tecSchool.entity.Subject;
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

    public Subject deleteSubjectById (UUID id) {
        Subject subject = subjectRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("subject not found"));

        subjectRepository.delete(subject);

        return subject;
    }

    public Subject createSubject (SubjectRequest subjectRequest) {
        Subject subject = new Subject();

        subject.setName(subjectRequest.getName());
        Subject saved = subjectRepository.save(subject);

        return saved;
    }

    public List<Subject> getSubjects () {
        return subjectRepository.findAll();
    }
}
