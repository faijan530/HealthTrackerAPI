package com.healthtracker.service;

import com.healthtracker.model.DailyLog;

public interface DailyLogService {
    DailyLog logActivity(Long userId, DailyLog log);
    DailyLog getTodaySummary(Long userId);
}
