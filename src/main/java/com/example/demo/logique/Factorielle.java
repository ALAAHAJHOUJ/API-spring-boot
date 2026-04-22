package com.example.demo.logique;

public class Factorielle {

    public int factorielle(int nb){
         if(nb==1||nb==0) return 1;
         else return nb*factorielle(nb-1);
    }
}
