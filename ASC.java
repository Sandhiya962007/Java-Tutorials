import java.io.*;
import java.util.*;
class Asc_int
{
  public static void main(String []args)
  {
    Scanner sc= new Scanner(System.in);
    System.out.println("Enter the Characters:");
    char ch=sc.next().charAt(0);
    int integer=(int)ch;
    System.out.println("The interger value is :"+integer);
    System.out.println("Enter the integer value:");
    int num=sc.nextInt();
    char c=(char)num;
    System.out.println("The ASC Characte is:"+c);
  }
}
