package com.example.hosnotify.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.hosnotify.model.Notification;

public interface NotificationRepository
extends JpaRepository<Notification,Long>
{
}