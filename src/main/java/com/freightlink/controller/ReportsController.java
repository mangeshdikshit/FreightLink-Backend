package com.freightlink.controller;

import com.freightlink.dto.reports.ReportResponseDto;
import org.springframework.http.ResponseEntity;

public interface ReportsController {

    public ResponseEntity<ReportResponseDto> generateReports();
}
