package com.healthtracker.repository;

import com.healthtracker.model.DailyLog;
import com.healthtracker.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface UserRepository extends JpaRepository<User, Long> {}
