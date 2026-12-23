import java.util.HashMap;

class Day11 {
    public static void main(String args[]) {
String s="III";
        HashMap<Character,Integer> map=new HashMap<>();
        map.put('I',1);
        map.put('V',5);
        map.put('X',10);
        map.put('L',50);
        map.put('C',100);
        map.put('D',500);
        map.put('M',1000);
        int res=0;
        for(int i=0;i<s.length();i++)
        {
            int curr=map.get(s.charAt(i));
            if(i+1<s.length() && curr<map.get(s.charAt(i+1)))
            {
                res=res-curr;
            }
            else
            {
                res=res+curr;
            }
        }
        System.out.println( res);
    }
}
