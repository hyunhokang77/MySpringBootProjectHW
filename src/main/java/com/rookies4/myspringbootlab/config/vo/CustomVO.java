package com.rookies4.myspringbootlab.config.vo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Getter
@Builder
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class CustomVO {
    private String mode;   // 운영모드/테스트모드 등
    private double rate;   // 가중치/요율 등 예시 값
}
