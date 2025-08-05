import java.util.Scanner;
class menu{
public static void main(String args[]){
char more;
int Total=0;
Scanner sc=new Scanner(System.in);
System.out.println("Welcome to Smart cafe");
System.out.println("1.Coffee"+"\n"+"2.Tea"+"\n"+"3.Sandwich"+"\n"+"4.Burger"+"\n"+"5.Exit");
do{
System.out.println("Enter your choice:");
int choice=sc.nextInt();
System.out.println("Enter quantity");
int quantity=sc.nextInt();
switch(choice){
case 1:
        System.out.println("You selected:Coffee");
       Total=Total+(quantity*35);
        break;
case 2:System.out.println("You selected:Tea");
       Total=Total+(quantity*30);
       break;
case 3:System.out.println("You selected:Sandwich");
       Total=Total+(quantity*40);
        break;
case 4:System.out.println("You selected:Burger");
      Total=Total+(quantity*50);
      break;
default:System.out.println("Invalid choice"); }
System.out.println("Any more (y/n):");
more=sc.next().charAt(0);   
  }while(more=='y');
System.out.println("Total bill:"+Total);
System.out.println("Thankyou for visiting!");
}
}