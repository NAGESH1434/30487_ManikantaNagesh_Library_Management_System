package com.wipro.librarymanagementsystem.repository;


import com.wipro.librarymanagementsystem.entity.Rental;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RentalRepository extends JpaRepository<Rental, Long> {
}
