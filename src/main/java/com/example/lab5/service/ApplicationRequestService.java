package com.example.lab5.service;

import com.example.lab5.entity.ApplicationRequest;
import com.example.lab5.repository.ApplicationRequestRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ApplicationRequestService {

    private final ApplicationRequestRepository requestRepository;

    public ApplicationRequestService(ApplicationRequestRepository requestRepository) {
        this.requestRepository = requestRepository;
    }

    public List<ApplicationRequest> getAllRequests() {
        return requestRepository.findAll();
    }

    public Optional<ApplicationRequest> getRequestById(Long id) {
        return requestRepository.findById(id);
    }

    public ApplicationRequest saveRequest(ApplicationRequest request) {
        return requestRepository.save(request);
    }

    public void deleteRequest(Long id) {
        requestRepository.deleteById(id);
    }
}
