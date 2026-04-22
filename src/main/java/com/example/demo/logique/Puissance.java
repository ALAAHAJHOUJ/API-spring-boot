package com.example.demo.logique;

public class Puissance {

    public int puissance(int nb,int k){
        if(k==0) return 1;
        else if(k==1) return nb;
        else return nb*puissance(nb,k-1);
    }
}
