package com.example.demo.controller;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.AdminDashboardDTO;
import com.example.demo.security.AdminSecurity;
import com.example.demo.service.AdminReportService;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/admin/report")
@CrossOrigin(origins = "http://localhost:5173",allowCredentials = "true")
public class AdminReportController {

	
	AdminReportService adminReportService;

	@Autowired
	public AdminReportController(AdminReportService adminReportService) {
		super();
		this.adminReportService = adminReportService;
	}
	
	

    @GetMapping
    public ResponseEntity<?> getDashboard(@RequestParam(required = false) Integer year, HttpServletRequest request) {
        if (!AdminSecurity.isAdmin(request)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Access denied: Admin only");
        }
        int useYear = (year == null) ? LocalDate.now().getYear() : year;
        AdminDashboardDTO dto = adminReportService.getDashboard(useYear);
        return ResponseEntity.ok(dto);
    }
	
}
