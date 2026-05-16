package com.stephen.utils;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

import java.util.Date;
import java.util.Map;

public class JwtUtils {

    private static String signKey = "c3RlcGhlbgo=";
    private static Long expire = 43200000L;

    /**
     * 生成JWT令牌
     * @param claims 存储在载荷(Payload)中的自定义数据（如用户ID、用户名等）
     * @return 生成的字符串格式JWT
     */
    public static String generateJwt(Map<String, Object> claims) {
        // 使用 Jwts 提供的构建器（Builder）来设置令牌的各个组成部分
        String jwt = Jwts.builder()
                // 1. 设置自定义负载内容：将传入的 Map 放入 JWT 的第二部分 (Payload)
                .addClaims(claims)

                // 2. 设置签名算法和密钥：使用 HS256 算法对前两部分进行加密，保证数据不被篡改
                // signKey 是你在类中定义的私有密钥，只有服务器知道
                .signWith(SignatureAlgorithm.HS256, signKey)

                // 3. 设置过期时间：当前系统时间 + 预设的有效期长度（单位通常是毫秒）
                .setExpiration(new Date(System.currentTimeMillis() + expire))

                // 4. 数字化压缩：将设置好的信息按照 JWT 标准格式（Header.Payload.Signature）拼接成字符串
                .compact();

        return jwt; // 返回生成的令牌字符串
    }

    /**
     * 解析JWT令牌
     * @param jwt 客户端传过来的 JWT 字符串
     * @return 解析后的 Claims 对象（即 Payload 中的数据集合）
     */
    public static Claims parseJWT(String jwt) {
        // 使用 Jwts 提供的解析器（Parser）进行处理
        Claims claims = Jwts.parser()
                // 1. 设置签名密钥：解析时必须提供与生成时完全一致的密钥，否则会解析失败
                .setSigningKey(signKey)

                // 2. 解析 JWT：传入字符串。此步骤会自动校验令牌是否被篡改、是否已过期
                // 如果校验失败（比如被人改了数据，或者时间过期了），会直接抛出异常
                .parseClaimsJws(jwt)

                // 3. 获取内容：从解析后的对象中提取出第二部分 (Payload) 的数据体
                .getBody();

        return claims; // 返回包含用户数据的 Claims 对象
    }
}