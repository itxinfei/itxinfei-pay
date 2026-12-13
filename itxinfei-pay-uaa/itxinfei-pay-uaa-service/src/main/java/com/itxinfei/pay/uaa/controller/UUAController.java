package com.itxinfei.pay.uaa.controller;

import com.itxinfei.pay.uaa.config.JwtTokenService;
import io.jsonwebtoken.Claims;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.LinkedHashMap;
import java.util.Map;

@RestController
public class UUAController {

    @Autowired
    private JwtTokenService jwtTokenService;

    /**
     * 令牌校验端点，返回令牌声明；无效或过期返回 invalid_token。
     */
    @PostMapping("/oauth/check_token")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> checkToken(@RequestParam("token") String value) {
        Map<String, Object> body = new LinkedHashMap<>();
        try {
            Claims claims = jwtTokenService.parse(value);
            body.putAll(claims);
            return ResponseEntity.ok(body);
        } catch (Exception e) {
            body.put("error", "invalid_token");
            body.put("error_description", "Token 无效或已过期");
            return ResponseEntity.badRequest().body(body);
        }
    }
}