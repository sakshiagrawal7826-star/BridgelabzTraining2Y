import java.util.Scanner;
public class CharFrequency {
    static String[][] frequency(String text) {
        int[] freq = new int[256];
        for(int i=0;i<text.length();i++) freq[text.charAt(i)]++;
        String[][] result = new String[text.length()][2];
        int k=0;
        for(int i=0;i<text.length();i++){
            char c=text.charAt(i);
            if(freq[c]>0){
                result[k][0]=String.valueOf(c);
                result[k][1]=String.valueOf(freq[c]);
                freq[c]=0;
                k++;
            }
        }
        return result;
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        String[][] res=frequency(s);
        for(String[] r:res) if(r[0]!=null) System.out.println(r[0]+" : "+r[1]);
    }
}
