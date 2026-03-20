package com.freightlink.controller;

import com.freightlink.dto.reports.ReportResponseDto;
import com.freightlink.service.ReportsService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ReportsControllerImpl implements ReportsController{

    private final ReportsService reportsService;


    public ReportsControllerImpl(ReportsService reportsService) {
        this.reportsService = reportsService;
    }


    @Override
    @GetMapping("/admin/reports")
    public ResponseEntity<ReportResponseDto> generateReports() {
        return ResponseEntity.ok(reportsService.generateReports());
    }
}
