class Operators{
public static void main(String[]args){
int a = 10, b = 3;
int age=20, salary=50000;

System.out.println("Arithmetic Operators:");
System.out.println("Addtion = "+(a+b));
System.out.println("Subtraction = "+(a-b));
System.out.println("Multiplication = "+(a*b));
System.out.println("Division = "+(a/b));
System.out.println("Modulus = "+(a%b));

System.out.println();

System.out.println("Relational Operators:");
System.out.println(a>b);
System.out.println(a<b);
System.out.println(a>=b);
System.out.println(a<=b);
System.out.println(a==b);
System.out.println(a!=b);

System.out.println();

System.out.println("Logical Operators:");
System.out.println(age>=18 && salary>=20000);
System.out.println(age>=18 || salary>=20000);
System.out.println(!(age>=18));
}
}