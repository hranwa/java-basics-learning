// JDK toolkit - jvm + libraries
// Java Compiler - java -> bytecode 

Oops concepts
Encapsulation and abstraction 

Class {
    private // abstraction
    public 
    variables // encapsulation
    methods
}

Inheritance
class Super {
}

class Sub extends Super {
}

class vs interface
interface == declaration (puublic abstract final)
class - implementation

interface player
play
eat
practice

class cricker implements player {
}

1 class can implement multiple interfaces
1 interface can extend multiple interfaces
1 class can extend only one class 

variables - default access - package
          - private - only in the same class ( public getters and setters methods)
          - public - can be accessed from anywhere
variable types - instance and static
class - default - package
      - private - within same file (.java) and should be added inside the public class
      - public - can be accessed from anywhere but import statement is needed
constructor - new constructor
default constructor classname()
if you add parameterized constructor, default constructor will not be added by compiler

