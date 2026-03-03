MyInterface.java
Package mypackage;
Public interface MyInterface{
Void showMessage();
}
MyClass.java
Package mypackage;
Public class MyClass implements MyInterface{
Public void showMessage(){
System.out.println(“Hello! This is a user-define package and interface Example.”);
}
}
MainApp.java
Import mypackage.MyClass;
Public class MainApp{
Public static void main(String[]args)
{
MyClass obj=new MyClass();Obj.showMessage();
}
}} 