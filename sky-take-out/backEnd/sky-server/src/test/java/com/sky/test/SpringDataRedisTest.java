//package com.sky.test;
//
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.data.redis.core.HashOperations;
//import org.springframework.data.redis.core.RedisTemplate;
//import org.springframework.data.redis.hash.HashObjectReader;
//
//import java.util.concurrent.TimeUnit;
//
//@SpringBootTest
//public class SpringDataRedisTest {
//
//    @Autowired
//    private RedisTemplate redisTemplate;
//
//    @Test
//    public void testRedis() {
//        System.out.println(redisTemplate);
//    }
//
//    @Test
//    public void testRedisString() {
//        redisTemplate.opsForValue().set("name", "zhangsan");
//        System.out.println(redisTemplate.opsForValue().get("name"));
//        redisTemplate.opsForValue().set("age", 18,30, TimeUnit.HOURS);
//        redisTemplate.opsForValue().setIfAbsent("gender", "male");
//        redisTemplate.opsForValue().setIfAbsent("gender", "female");
//
//    }
//    @Test
//    public void testRedisHash() {
//        HashOperations hashOperations = redisTemplate.opsForHash();
////        hset
//        hashOperations.put("user", "name", "zhangsan");
//        hashOperations.put("user", "age", "13");
//
//        System.out.println(hashOperations.get("user", "name"));
//
//        System.out.println( hashOperations.keys("user"));
//        System.out.println(hashOperations.values("user"));
//
//        hashOperations.delete("user", "age");
//
//
//    }
//}
