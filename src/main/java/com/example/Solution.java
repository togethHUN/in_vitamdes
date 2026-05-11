package com.example;

import java.util.List;

public class Solution {
    public static void task01() {
        Client client = new Client();
        List<Vitamin> vitaminList = client.getVitams();
        Vitamin maxvit = vitaminList.get(0);
        int n = vitaminList.size();
        for(int i=1; i<n; i++) {
            if(vitaminList.get(i).getPrice() > maxvit.getPrice()) {
                maxvit = vitaminList.get(i);
            }
        }
        System.out.printf("%s %f\n", maxvit.getName(), maxvit.getPrice());
        
    }
}
