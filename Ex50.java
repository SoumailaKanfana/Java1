import java.util.*;
public class Ex50{
 public static void main(String[]args){
  Scanner sc=new Scanner(System.in);
  int s=0,n;
  do{n=sc.nextInt();s+=n;}while(n!=0);
  System.out.println(s);
  sc.close();
 }
}
