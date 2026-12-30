package com.example.incident.repository;

import com.example.incident.entity.Alert;
import org.springframework.data.jpa.repository.JpaRepository;


public interface AlertRepository extends JpaRepository<Alert, Long> {

}