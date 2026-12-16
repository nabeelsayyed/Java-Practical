class Student{
int rollno;
String name;

void display(){
System.out.println("Roll No. "+rollno);
System.out.println("Name: "+name);
}

public static void main(String[] args){
Student s1 = new Student();

s1.rollno = 101;
s1.name = "Aman";
s1.display();
}
}