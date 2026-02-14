package com.example.url.project.util;

import org.springframework.stereotype.Component;

@Component
public class Base62Encoder {
    private static final String st = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
    private static final String ans = "";
    Long val = 62L;
    public String ShortCodeById(Long id){
        if(id == 0){
            return st.valueOf(st.charAt(0));
        }
        StringBuilder sb = new StringBuilder();
        while(id > 0){
            int pos = (int)(id % val);
            sb.append(st.charAt(pos));
            id = id/val;
        }
        return sb.reverse().toString();
    }
}
