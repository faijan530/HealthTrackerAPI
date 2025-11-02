package com.healthtracker.controller;

import com.healthtracker.model.DailyLog;
import com.healthtracker.service.DailyLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/logs")
public class DailyLogController {

    @Autowired
    private DailyLogService dailyLogService;

    @PostMapping("/{userId}")
    public ResponseEntity<DailyLog> log(@PathVariable Long userId, @RequestBody DailyLog log) {
        return ResponseEntity.ok(dailyLogService.logActivity(userId, log));
    }
    @GetMapping("/summary/{userId}")
    public ResponseEntity<DailyLog> getTodaySummary(@PathVariable Long userId) {
        DailyLog summary = dailyLogService.getTodaySummary(userId);

        if (summary == null) {
            return ResponseEntity.noContent().build(); // no logs for today
        }
        return ResponseEntity.ok(summary);
    }

}
