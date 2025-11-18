package com.rookie.helloweb;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Random;

@SpringBootApplication
public class HellowebApplication {

    public static void main(String[] args) throws Exception {
        SpringApplication.run(HellowebApplication.class, args);

        printRandomNum();
    }


    private static void printRandomNum() throws Exception {

        while (true) {

            System.out.println(new Random().nextInt(10000));

            try {
                Thread.sleep(5 * 1000);
            } catch (InterruptedException e) {
                System.out.println("收到了中断异常");

                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}
