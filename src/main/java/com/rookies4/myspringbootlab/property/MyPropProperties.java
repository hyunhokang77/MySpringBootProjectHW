package com.rookies4.myspringbootlab.property;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties("myboot")
@Getter @Setter
public class MyPropProperties {
    private String name;
    private int age;
    private String fullName;
}
