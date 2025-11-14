package com.example.SecurityEx.service;

import io.jsonwebtoken.Jwts;
import org.springframework.stereotype.Service;

import javax.xml.crypto.Data;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Service
public class JwtService {

    public String generateToken(String username) {
        Map<String,Object> claims = new HashMap<>();
        return  Jwts
                .builder()
                .claims()
                .add(claims)
                .subject(username)
                .issuedAt(new Date(System.currentTimeMillis()))
                .espiration(new Date(System.currentTimeMillis() +60*60*30))
                .and()
                .signWith()
                .compact();


        return "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJzdWIiOiIxMjM0NTY3ODkwIiwibmFtZSI6ImZhcmRpbiIsImlhdCI6MTUxNjIzOTAyMn0.lDtps7WlAyaT-USAZgoJGysdVx6UQmczrfV71BVrzP0";
    }
}
