package com.example.hosque.service;

import com.example.hosque.dto.TriageResult;
import com.example.hosque.dto.PatientTriageRequest;
import com.example.hosque.model.Token;
import com.example.hosque.repository.TokenRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;
import java.util.*;

@Service
public class TokenService {

    @Autowired
    private TokenRepository tokenRepository;

    @Autowired
    private RestTemplate restTemplate;

    @Value("${notify.service.url}")
    private String notifyServiceUrl;

    public synchronized int generateToken(
            PatientTriageRequest request,
            TriageResult triage
    ) {

        Integer maxToken =
                tokenRepository
                        .findTopByOrderByTokenNumberDesc()
                        .map(Token::getTokenNumber)
                        .orElse(0);

        int tokenNumber = maxToken + 1;

        Token token =
                new Token(
                        tokenNumber,
                        request.getPatientId(),
                        request.getPatientName(),
                        triage.getPriority(),
                        request.getComplaint(),
                        request.getSymptoms() == null ? "" : String.join(", ", request.getSymptoms()),
                        request.getBp(),
                        request.getSpo2(),
                        request.getHeartRate()
                );

        tokenRepository.save(token);

        updateQueueStatus();

        return tokenNumber;
    }


    public synchronized List<Token> getPendingTokens() {

        return tokenRepository.getPendingTokensPriorityWise();

    }

    public synchronized List<Token> getPatientHistory(Long patientId) {

        return tokenRepository.getCompletedTokensByPatientId(patientId);

    }



    public synchronized void completeToken(int tokenNumber)
    {

        Token token =
                tokenRepository.findByTokenNumber(tokenNumber);

        if(token!=null)
        {

        	 token.setStatus("DONE");
        	 token.setCompletedAt(LocalDateTime.now());

            tokenRepository.save(token);

            updateQueueStatus();

            System.out.println(
                    "Token "+tokenNumber+
                    " marked completed"
            );

        }

    }


    private void updateQueueStatus()
    {

        List<Token> pendingTokens =
                tokenRepository.getPendingTokensPriorityWise();

        List<Map<String,Object>> notifyList =
                new ArrayList<>();


        for(int i=0;i<pendingTokens.size();i++)
        {

            Token token = pendingTokens.get(i);

            int position = i+1;

            String status;

            if(position==1)
                status="CONSULTING";

            else if(position==2)
                status="NEXT";

            else if(position==3)
                status="APPROACHING";

            else
                status="WAITING";


            token.setStatus(status);

            tokenRepository.save(token);


            Map<String,Object> map =
                    new HashMap<>();

            map.put("patientId",
                    token.getPatientId());

            map.put("tokenNumber",
                    token.getTokenNumber());

            notifyList.add(map);

        }


        try
        {

            restTemplate.postForObject(
                    notifyServiceUrl,
                    notifyList,
                    String.class
            );

        }

        catch(Exception e)
        {

            System.out.println(
                    "Notify service not reachable"
            );

        }

    }

}
