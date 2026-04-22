package com.example.demo;
import com.example.demo.logique.Factorielle;
import com.example.demo.logique.Puissance;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.LinkedList;
import java.util.List;


@RestController
public class Controller {


    @GetMapping("/tester/{element}")
    public String tester(@PathVariable int element){
        Factorielle f1=new Factorielle();
        int a=f1.factorielle(element);
        return "le factorielle de ce nombre est:"+a;
    }

    @GetMapping("/tester1/{element}/{element1}")
    public String tester1(@PathVariable int element,
                          @PathVariable int element1){
        Puissance p1=new Puissance();
        int a=p1.puissance(element,element1);
        return "la puissance  de ce nombre est:"+a;
    }

    @GetMapping("/tester3/")
    public List<String> tester33(){
        List<String> list1=new LinkedList<>();
        for(int i=0;i<10;i++){
            if(i%2==0){
                list1.add("hajhouj");
            }else {
                list1.add("khlidi");
            }
            list1.add("manal");
        }
        return list1;
    }
}
