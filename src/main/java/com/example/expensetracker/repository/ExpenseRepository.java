package com.example.expensetracker.repository;

import com.example.expensetracker.entity.Expense;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExpenseRepository extends JpaRepository<Expense, Long> {

    List<Expense> findByUserIdOrderByDateDescIdDesc(Long userId);
}
