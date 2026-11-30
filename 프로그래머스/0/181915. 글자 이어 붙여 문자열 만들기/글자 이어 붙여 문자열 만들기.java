import java.util.*;
import java.io.*;

class Solution {
    public String solution(String my_string, int[] index_list) {
        char[] myStrArr = my_string.toCharArray();
        StringBuilder sb = new StringBuilder();
        
        for (int i = 0; i < index_list.length; i++){
            sb.append(myStrArr[index_list[i]]);
        }
        
        System.out.println(sb);
        return sb.toString();
    }
}