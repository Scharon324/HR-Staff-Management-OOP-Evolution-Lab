//An object of class B contains an object of class A and
//accesses the data and methods inside that contained object.
class A1
{
    public int x;
    
    public void showX()
    {
        System.out.println(x);
    }
    
}

class B1
{
    public A1 a;
    
    public B1()
    {
        a=new A1();
    }
}

public class Message1
{
    public static void main(String[] args)
    {
        B1 b=new B1();
        
        b.a.x=5;
        b.a.showX();
    }
}
