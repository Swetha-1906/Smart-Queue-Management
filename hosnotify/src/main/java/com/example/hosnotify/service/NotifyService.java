package com.example.hosnotify.service;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.hosnotify.model.Notification;
import com.example.hosnotify.repository.NotificationRepository;

@Service
public class NotifyService
{

@Autowired
NotificationRepository repo;


public void checkNotifications(List<Map<String,Object>> tokens)
{

for(int i=0;i<tokens.size();i++)
{

Map<String,Object> token=tokens.get(i);

Long patientId=
Long.valueOf(token.get("patientId").toString());

int tokenNumber=
Integer.parseInt(token.get("tokenNumber").toString());

int position=i+1;


if(position==1)
send(patientId,tokenNumber,
"Doctor is consulting you now");


else if(position==2)
send(patientId,tokenNumber,
"Your token is next");


else if(position==3)
send(patientId,tokenNumber,
"Your turn is approaching");


else
send(patientId,tokenNumber,
"Please wait for your turn");

}

}


private void send(Long patientId,
int tokenNumber,
String message)
{

Notification n=
new Notification(patientId,
tokenNumber,
message);

repo.save(n);

System.out.println(
"Notification sent to patient "
+patientId+
": "+message
);

}

}