import java.util.Scanner;
class calculator{
double a,b;
char ope;
public static double add(double a,double b){
return (a+b);
}
public static double sub(double a,double b){
return (a-b);
}
public static double mul(double a,double b){
return (a*b);
}
public static double div(double a,double b){
return (a/b);
}
public static void main(String []args){
	double result;
Scanner sc=new Scanner(System.in);
System.out.println("enter a num");
double a=sc.nextDouble();
System.out.println("enter operator");
char ope=sc.next().charAt(0);
System.out.println("enter a num");
double b=sc.nextDouble();
switch(ope){
	case '+' :
	 result=add(a,b);
	System.out.println("addition is:"+result);
	break;
	case '-' :
     result=sub(a,b);
	System.out.println("substraction is:"+result);
	break;
	case '*' :
	 result=mul(a,b);
	System.out.println("mul is:"+result);
	break;
	case '/' :
	
	if(b!=0){
		result=div(a,b);
	System.out.println("division is:"+result);
}
	else {
		System.out.println("enter valid num without zero");
	}
	break;
	default:
	System.out.println("enter a valid operator");
	
}
}
}