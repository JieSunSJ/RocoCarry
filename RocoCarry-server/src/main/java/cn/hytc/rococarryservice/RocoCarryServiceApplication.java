package cn.hytc.rococarryservice;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@SpringBootApplication
@EnableTransactionManagement
@ComponentScan(basePackages = {"cn.hytc.rococarryservice", "cn.hytc.rococarrycommon", "cn.hytc.rococarrypojo"})
@Slf4j
public class RocoCarryServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(RocoCarryServiceApplication.class, args);
    }

}