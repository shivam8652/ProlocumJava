package in.prolocum.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.util.UriComponentsBuilder;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

import java.security.SecureRandom;

@Service
public class UserAuthService {


    @Value("${msg.club.url}")
    private String msgClubUri;

    @Value("${msg.club.auth-key}")
    private String authKey;

    @Value("${msg.club.sender-id}")
    private String senderId;

    @Value("${msg.club.otp.route-id}")
    private String routeId;

    @Value("${msg.sms-content.type}")
    private String smsContentType;

    private final RestClient restClient;



    UserAuthService(RestClient restClient){
        this.restClient = restClient;
    }

    public Integer sendOtpForSignup(String mobileNo,String otp){
        StringBuilder message = new StringBuilder();

        message.append("Welcome to ProLocum! Your Signup OTP is: "+otp+" This OTP is valid for 10 minutes. Please do not share this code with anyone. - Team ProLocum");

        java.net.URI uris = UriComponentsBuilder
                .fromUriString(msgClubUri)
                .queryParam("AUTH_KEY",authKey)
                .queryParam("message",message)
                .queryParam("senderId",senderId)
                .queryParam("routeId",routeId)
                .queryParam("mobileNos", mobileNo)
                .queryParam("smsContentType",smsContentType)
                .build()
                .encode()
                .toUri();

        ResponseEntity<String> response = restClient.get()
                .uri(uris)
                .retrieve()
                .toEntity(String.class);

        System.out.println("Status: " + response.getStatusCode());
        System.out.println("Body: " + response.getBody());
        System.out.println("Headers: " + response.getHeaders());

        ObjectMapper objectMapper = new ObjectMapper();

        JsonNode jsonNode = objectMapper.readTree(response.getBody());

        String responseCode = jsonNode.path("responseCode").asText();
        String responseValue = jsonNode.path("response").asText();

        System.out.println("Response Code: " + responseCode);
        System.out.println("Response: " + responseValue);

        return new Integer(responseCode);

    }




}
