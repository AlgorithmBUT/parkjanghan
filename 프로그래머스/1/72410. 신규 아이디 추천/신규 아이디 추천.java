import java.util.*;
import java.io.*;

class Solution {
    public String solution(String new_id) {
        
        String answer = "";
        
        if (check(new_id)) {
            answer = new_id;
        } else {
            answer = makeAnother(new_id);
        }

        return answer;
    }
    
    public String makeAnother(String new_id){
        //1. 
        new_id = new_id.toLowerCase();
        System.out.println(new_id);
        
        
        //2.
        char[] charArr = new_id.toCharArray();
        StringBuilder sb = new StringBuilder();
        
        for (char c : charArr){
            if (!(c == '-' || c == '_' || c == '.' || Character.isLowerCase(c) || Character.isDigit(c))) continue;
            sb.append(c);
        }
        
        new_id = sb.toString();
        System.out.println(new_id);
        
        //3. 
        charArr = new_id.toCharArray();
        sb = new StringBuilder();
        for (int i = 0; i < charArr.length; i++){
            if (charArr[i] == '.' && i < charArr.length - 1 && charArr[i+1] == '.') continue;
            sb.append(charArr[i]);
        }
        
        new_id = sb.toString();
        System.out.println(new_id);
        
        //4. 
        charArr = new_id.toCharArray();
        sb = new StringBuilder();
        
        for (int i = 0; i < charArr.length; i++){
            if (i == 0 && charArr[i] == '.') continue;
            if (i == charArr.length - 1 && charArr[i] == '.') continue;
            sb.append(charArr[i]);
        }

        new_id = sb.toString();
        System.out.println(new_id);
        
        //5. 
        if ("".compareTo(new_id) == 0) new_id = "a";
        System.out.println(new_id);
        
        //6. 
        charArr = new_id.toCharArray();
        sb = new StringBuilder();
        
        if (new_id.length() >= 16){
            for (int i = 0; i < 15; i++){
                if (i == 14 && charArr[i] == '.') break;
                sb.append(charArr[i]);
            }
            new_id = sb.toString();
        }
        
        System.out.println(new_id);
        
        //7.
        charArr = new_id.toCharArray();
        sb = new StringBuilder();
        
        if (new_id.length() == 1) {
            sb.append(new_id).append(new_id).append(new_id);
            new_id = sb.toString();
        } else if (new_id.length() == 2){
            sb = new StringBuilder(new_id);
            sb.append(charArr[1]);
            new_id = sb.toString();
        }
        
        System.out.println(new_id);
        return new_id;
    }
    
    
    public boolean check(String nickname){
        
        if (nickname.length() < 3 || nickname.length() > 15) return false;
        char[] charArr = nickname.toCharArray();
    
        for (int i = 0; i < charArr.length; i++){
            char c = charArr[i];
            
            if (i == 0 && c == '.') return false;
            if (i == charArr.length - 1 && c == '.') return false;
            if (c == '.' && i < charArr.length - 1 && charArr[i+1] == '.') return false;
            
            if (!(c == '-' || c == '_' || c == '.' || Character.isLowerCase(c) 
                  || Character.isDigit(c))) return false;
            
        }
        
        return true;
    }
}