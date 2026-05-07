package com.example.demo.repository.notification;

import com.example.demo.model.SmsTemplate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SmsTemplateRepository extends JpaRepository<SmsTemplate, Long> {
    // Custom query methods can be added here if needed
}