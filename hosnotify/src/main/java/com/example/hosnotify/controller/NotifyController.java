package com.example.hosnotify.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.hosnotify.service.NotifyService;

@RestController
@RequestMapping("/notify")
@CrossOrigin(originPatterns = "*")
public class NotifyController
{

@Autowired
NotifyService service;


@PostMapping("/update")
public String update(
@RequestBody List<Map<String,Object>> tokens)
{

service.checkNotifications(tokens);

return "Notifications processed";

}

}
