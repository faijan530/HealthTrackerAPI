package com.healthtracker.service;

import com.healthtracker.model.DailyLog;
import com.healthtracker.model.User;
import com.healthtracker.repository.DailyLogRepository;
import com.healthtracker.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class DailyLogServiceImpl implements DailyLogService {

    private final DailyLogRepository dailyLogRepository;
    private final UserRepository userRepository;

    public DailyLogServiceImpl(DailyLogRepository dailyLogRepository, UserRepository userRepository) {
        this.dailyLogRepository = dailyLogRepository;
        this.userRepository = userRepository;
    }

    @Override
    public DailyLog logActivity(Long userId, DailyLog log) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        log.setUser(user);
        if (log.getDate() == null) log.setDate(LocalDate.now());
        return dailyLogRepository.save(log);
    }

    @Override
    public DailyLog getTodaySummary(Long userId) {
        List<DailyLog> logs = dailyLogRepository.findByUserIdAndDate(userId, LocalDate.now());
        if (logs.isEmpty()) return null;

        // Aggregate multiple logs for the day
        DailyLog summary = new DailyLog();
        summary.setUser(logs.get(0).getUser());
        summary.setDate(LocalDate.now());
        summary.setSteps(logs.stream().mapToInt(DailyLog::getSteps).sum());
        summary.setCalories(logs.stream().mapToInt(DailyLog::getCalories).sum());
        summary.setWaterLitres(logs.stream().mapToDouble(DailyLog::getWaterLitres).sum());
        summary.setSleepHours(logs.stream().mapToDouble(DailyLog::getSleepHours).sum());

        return summary;
    }
}
