import java.util.*;
import java.io.*;

class Solution {
    public String solution(String new_id) {

        // 1. 
        new_id = new_id.toLowerCase();
        System.out.println("1. " + new_id);
        
        // 2. 
        new_id = new_id.replaceAll("[^a-z0-9-_\\.]", "");
        System.out.println("2. " + new_id);
        
        // 3. 
        new_id = new_id.replaceAll("\\.+", ".");
        System.out.println("3. " + new_id);
        
        // 4.
        new_id = new_id.replaceAll("^\\.|\\.$", "");
        System.out.println("4. " + new_id);
        
        // 5.
        if(new_id.isEmpty()) new_id = "a";
        System.out.println("4. " + new_id);
        
        //6. 
        if (new_id.length() >= 16) {
            new_id = new_id.substring(0, 15);
            if (new_id.substring(14).equals(".")) new_id = new_id.substring(0, 14);
        }
        
        //7. 
        if (new_id.length() <= 2){
            String last = new_id.substring(new_id.length() - 1);
            new_id += last.repeat(3 - new_id.length());
        }

        return new_id;
    }
}