package com.example.springlibrary.repositories;

import com.example.springlibrary.entities.Loan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LoanRepository extends JpaRepository<Loan, Loan> {
}
