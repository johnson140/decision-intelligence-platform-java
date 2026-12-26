package com.baraka.decision_intelligence_platform.business;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BusinessService {

    private final BusinessRepository businessRepository;

public BusinessService(BusinessRepository businessRepository) {
    this.businessRepository = businessRepository;
}
}
