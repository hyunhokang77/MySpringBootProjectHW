package com.rookies4.myspringbootlab.runner;

import com.rookies4.myspringboot.config.vo.CustomVO;
import com.rookies4.myspringboot.property.MyBootProperties;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;

import java.util.function.Consumer;

@Component
public class MyPropRunner implements ApplicationRunner {

    // @Value 로 개별 키 주입
    @Value("${myboot.name}")
    private String name;

    @Value("${myboot.age}")
    private int age;

    @Autowired
    private Environment environment;

    // @ConfigurationProperties 바인딩된 빈
    @Autowired
    private MyBootProperties properties;

    // 프로파일에 따라 만들어질 커스텀 빈
    @Autowired
    private CustomVO custom;

    // Logger
    private final Logger logger = LoggerFactory.getLogger(MyPropRunner.class);

    @Override
    public void run(ApplicationArguments args) {
        logger.debug("Logger 구현객체명 = {}", logger.getClass().getName());
        logger.info("현재 활성화된 CustomVO Bean = {}", custom);

        // @ConfigurationProperties 값
        logger.info("MyBootProperties.getName() = {}", properties.getName());
        logger.info("MyBootProperties.getAge() = {}", properties.getAge());
        logger.info("MyBootProperties.getFullName() = {}", properties.getFullName());

        // @Value / Environment 값
        logger.info("Properties myboot.name = {}", name);
        logger.info("Properties myboot.age = {}", age);
        logger.info("Properties myboot.fullName = {}", environment.getProperty("myboot.fullName"));

        // VM/프로그램 아규먼트 체크
        logger.debug("VM Arguments(foo) 존재? = {}", args.containsOption("foo"));   // -Dfoo 는 VM Arg -> false
        logger.debug("Program Arguments(bar) 존재? = {}", args.containsOption("bar")); // --bar 는 Program Arg -> true

        // 1) 향상 for
        for (String argName : args.getOptionNames()) {
            System.out.println("아규먼트 이름 = " + argName);
        }
        // 2) 익명 클래스(Consumer)
        args.getOptionNames().forEach(new Consumer<String>() {
            @Override
            public void accept(String s) {
                logger.debug("Inner Class 아규먼트 이름 = {}", s);
            }
        });
        System.out.println("===> 람다함수");
        // 3) 람다식
        args.getOptionNames().forEach(n -> logger.debug(n));
        System.out.println("===> Method Reference");
        // 4) 메서드 레퍼런스
        args.getOptionNames().forEach(System.out::println);
    }
}
