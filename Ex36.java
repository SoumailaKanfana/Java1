import java.util.*;
public class Ex36{
 public static void main(String[]args){
  Scanner sc=new Scanner(System.in);
  String s=sc.nextLine();
  int c=0;
  for(char x:s.toLowerCase().toCharArray()) if("aeiouy".indexOf(x)>=0) c++;
  System.out.println(c);
    sc.close();
 }
}