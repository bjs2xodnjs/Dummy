package com.rainbowuniv.dummy;

import net.datafaker.Faker;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.Locale;

@DataJpaTest // 슬라이스 테스트
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
public class Dummy {
    public static final Faker kofaker = new Faker(new Locale("ko")); // 한글
    public static final Faker faker = new Faker(new Locale("en")); // 영어

}
