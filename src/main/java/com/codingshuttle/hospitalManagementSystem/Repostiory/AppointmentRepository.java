package com.codingshuttle.hospitalManagementSystem.Repostiory;

import com.codingshuttle.hospitalManagementSystem.entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
}