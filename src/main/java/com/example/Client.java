package com.example;
import java.util.List;
import hu.szit.resclient.ResClient;
import hu.szit.resclient.ResConvert;

public class Client {
    public static List<Vitamin> getVitams() {
        
        ResClient client = new ResClient();
        String url = "http://localhost:8000/api/products";
        String json = client.get(url);

        Result result = ResConvert.toObject(json, Result.class);
        return result.getData();
        

        
    }
}
