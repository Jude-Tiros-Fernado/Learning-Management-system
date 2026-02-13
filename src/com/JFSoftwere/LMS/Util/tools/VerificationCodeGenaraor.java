package com.JFSoftwere.LMS.Util.tools;

import java.util.Random;

public class VerificationCodeGenaraor {

    public String getCode() {
        Random rand = new Random();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 6; i++) {
            int digits;
            if(i==0){
                digits = rand.nextInt(9)+1;
            }else {
                digits = rand.nextInt(10);
            }
            sb.append(digits);
        }
        return sb.toString();
    }

}
