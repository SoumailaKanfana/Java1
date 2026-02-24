import java.util.*;
public class Ex37{
 public static void main(String[]args){
  Scanner sc=new Scanner(System.in);
  String s=sc.nextLine();
  int c=0;
  for(char x:s.toLowerCase().toCharArray()) if(x>='a'&&x<='z'&&"aeiouy".indexOf(x)<0) c++;
  System.out.println(c);
    sc.close();
 }
}
