package com.example.automart.service;

import com.example.automart.model.BuyRequest;
import com.example.automart.repository.BuyRequestRepository;
import org.springframework.stereotype.Service;

@Service
public class BuyRequestService {

    private final BuyRequestRepository buyRequestRepository;

    public BuyRequestService(BuyRequestRepository buyRequestRepository) {
        this.buyRequestRepository = buyRequestRepository;
    }

    public BuyRequest saveRequest(BuyRequest request) {
        return buyRequestRepository.save(request);
    }
}
