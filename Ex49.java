import java.util.*;
public class Ex49{
 public static void main(String[]args){
  Scanner sc=new Scanner(System.in);
  int n=sc.nextInt(),s=0;
  for(int i=1;i<=n;i++){
   if(i%3==0) System.out.println(s);
   s+=i;
  }
  sc.close();
 }
}
