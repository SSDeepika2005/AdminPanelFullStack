package com.example.AdminPanel.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.AdminPanel.model.SystemLogs;
import com.example.AdminPanel.repository.SystemLogsRepo;

@Service 
public class SystemLogsService {

	
	@Autowired
	SystemLogsRepo sysLogRepo;
	
	public void savelogs(String action, String detail, Long entityId,String entityType)
	{ 
		SystemLogs syslog=SystemLogs.builder().action(action).details(detail).entityId(entityId).entityType(entityType).timestamp(LocalDateTime.now()).build();
		
		sysLogRepo.save(syslog);
	}
	
	public List<SystemLogs>fetchLog()
	{
		return sysLogRepo.findAll();  
	}
	
}
