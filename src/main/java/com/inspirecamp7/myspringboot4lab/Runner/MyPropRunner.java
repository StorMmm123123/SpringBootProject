package com.inspirecamp7.myspringboot4lab.runner;

import com.inspirecamp7.myspringboot4lab.properties.MyPropProperties;
import com.inspirecamp7.myspringboot4lab.vo.MyEnvironment;

import lombok.extern.slf4j.Slf4j;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class MyPropRunner implements ApplicationRunner {

    // 1-4. @Value를 이용한 환경변수 주입
    @Value("${myprop.username}")
    private String username;

    @Value("${myprop.port}")
    private int port;

    // 1-5. MyPropProperties Bean 주입
    @Autowired
    private MyPropProperties properties;

    // MyEnvironment Bean 주입
    @Autowired
    private MyEnvironment environment;

    @Override
    public void run(ApplicationArguments args) throws Exception {

        log.debug("@Value username = {}", username);
        log.debug("@Value port = {}", port);

        log.info("Properties username = {}", properties.getUsername());
        log.info("Properties port = {}", properties.getPort());

        log.info("현재 실행환경 = {}", environment.getMode());
        log.info("MyEnvironment = {}", environment);
    }
}