package com.example.hosnotify.model;

import jakarta.persistence.*;

@Entity
public class Notification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long patientId;

    private int tokenNumber;

    private String message;

    public Notification() {}

    public Notification(Long patientId,int tokenNumber,String message)
    {
        this.patientId=patientId;
        this.tokenNumber=tokenNumber;
        this.message=message;
    }

    public Long getPatientId(){return patientId;}
    public int getTokenNumber(){return tokenNumber;}
    public String getMessage(){return message;}
}