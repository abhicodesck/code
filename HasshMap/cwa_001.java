package HasshMap;

import java.util.HashMap;

class cwa_001{
    public static void main(String[] args) {
        HashMap<Character,Integer> hm = new HashMap<>();
        String s = "abhijeet";
        for(int i = 0; i<s.length();i++){
            if(hm.containsKey(s.charAt(i))){
            hm.put(s.charAt(i),hm.get(s.charAt(i))+1);
            }
            else{
                hm.put(s.charAt(i),1);
            }
        }
        System.out.println(hm.get('a'));
        System.out.println(hm.keySet('a'));

    }
}