import java.util.*;
public class Ex39{
 public static void main(String[]args){
  Scanner sc=new Scanner(System.in);
  String s=sc.nextLine();
  int c=0;
  for(char x:s.toCharArray()) if(x==' ') c++;
  System.out.println(c);
    sc.close();
 }
}
