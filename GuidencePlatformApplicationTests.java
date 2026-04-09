package com.klu.repository;

import com.klu.model.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Integer> {

    List<Booking> findByStudentEmail(String studentEmail);

    List<Booking> findByCounsellorName(String counsellorName);
}