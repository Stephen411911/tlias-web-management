package com.stephen;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.junit.jupiter.api.Test;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class JwtTest {
    /*
    * 生成jwt令牌*/
    @Test
    public void testGenJwt() {
        Map<String, Object> claims = new HashMap<>();
        //定义自定义信息
        claims.put("id", 10);
        claims.put("username", "admin");

        String jwt = Jwts.builder()
                .signWith(SignatureAlgorithm.HS256, "c3RlcGhlbgo=")//指定签名算法,s是自己指定的密钥(用stephen进行base64编码得到的)
                .addClaims(claims)//添加自定义信息
                .setExpiration(new Date(System.currentTimeMillis() + 12 * 3600 * 1000))//设置保质期为十二小时
                .compact();//生成令牌

        System.out.println(jwt);
    }


    @Test
    public void parseJwt(){
        String token="eyJhbGciOiJIUzI1NiJ9.eyJpZCI6MTAsInVzZXJuYW1lIjoiYWRtaW4iLCJleHAiOjE3NzgyNzI3MDN9.4Xlqw68ljbH8bzIzCmV-gV2YqME2HEs-hqdh_XklWCg";
        Claims claims = Jwts.parser()
                .setSigningKey("c3RlcGhlbgo=")//指定签名密钥,要与生成的密钥完全一致
                .parseClaimsJws(token)//解析令牌
                .getBody();//得到claims,本质就是个map集合

        System.out.println(claims);
    }
}


