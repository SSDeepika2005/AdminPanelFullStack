package com.example.AdminPanel.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.AdminPanel.model.SystemLogs;

public interface SystemLogsRepo extends JpaRepository<SystemLogs,Long>{

}
