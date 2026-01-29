package org.example.springlab;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;

@SpringBootApplication

@RestController
public class HelloWorldC {
    public static void main(String[] args) {
        SpringApplication.run(HelloWorldC.class, args);
    }
    @RequestMapping("/")
    public String index(){
        return "Hello World!";
    }
    @GetMapping("/fact")
    public int factorial(@RequestParam("number") int number){
        int fact = 1;
        for(int i=1; i<=number; i++){
            fact = fact*i;
        }
        return fact;
    }

    @GetMapping("/str")
    public StringBuilder reversStr(@RequestParam("str") StringBuilder str){
//        char[]  ch = str.toCharArray();
//        char[] ch1 = new char[ch.length];
//        for (int i = 0; i<ch.length; i++) {
//            ch1[i] = ch[(ch.length-1) - i];
//        }
//        return String.valueOf(ch1);
        return str.reverse();
    }


}
