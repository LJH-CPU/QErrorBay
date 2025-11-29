package org.qerrorbay.backend.util;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

import java.util.Date;
import java.util.Map;

public class JwtUtils {

    private static String signKey = "SVRIRUlNQQ==";//密钥
    private static Long expire = 43200000L;

    /**
     * 生成JWT令牌
     * @return
     */

        public static String generateJwt(Map<String,Object> claims){
        String jwt = Jwts.builder()//创建JWT构建器实例
                .addClaims(claims)//添加载荷数据，claims参数包含要存储在token中的键值对信息
                .signWith(SignatureAlgorithm.HS256, signKey)//使用HS256算法和密钥signKey对token进行签名
                .setExpiration(new Date(System.currentTimeMillis() + expire))//设置过期时间，从当前时间开始加上expire毫秒数
                .compact();//完成JWT的生成过程
        return jwt;//生成最终的JWT字符串并返回
    }


    /**
     * 解析JWT令牌并验证其有效性
     * @param jwt 需要解析的JWT令牌字符串
     * @return 包含令牌中存储的声明信息的Claims对象
     */
    public static Claims parseJWT(String jwt){
        Claims claims = Jwts.parser()                    // 创建JWT解析器实例
                .setSigningKey(signKey)                  // 设置用于验证签名的密钥
                .parseClaimsJws(jwt)                     // 解析并验证JWT令牌
                .getBody();                              // 获取并返回令牌中的声明信息
        return claims;
    }
}
