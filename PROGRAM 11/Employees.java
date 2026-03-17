import java.util.Scanner;
class Employees{
int id;
String name;
int sal;
String addresss;
Employees(int id,String name,int sal,String addresss){
this id=id;
this name=name;
this sal=sal;
this address=address;
}
public void display(){
System.out.println("Employee id:"+this.id);
System.out.println("Employee name:"+this.name);
System.out.println("Employee sal:"+this.sal);
System.out.println("Employee address:"+this.address);
}
}
class teacher extends Empoyees{
String dept;
String sub;

