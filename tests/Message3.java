//An object of each class contains a reference to an object of the other class.
//The object of each class uses the parameterised constructor of the other class
//inside its default constructor to create its contained object, assign it to its
//reference and pass itself to the reference inside that contained object.
class A3
{
    public int x;
    public B3 refB;

    public A3()
    {
        refB=new B3(this);
    }
    
    public A3(B3 b)
    {
        refB=b;
    }
    
    public void showX()
    {
        System.out.println(x);
    }
    
}

class B3
{
    public int y;
    public A3 refA;
    
    public B3()
    {
        refA=new A3(this);
    }
    
    public B3(A3 a)
    {
        refA=a;
    }
    
    public void showY()
    {
        System.out.println(y);
    }
        
}

public class Message3
{
    public static void main(String[] args)
    {
        B3 b=new B3();
        
        b.refA.x=8;
        b.refA.showX();
        b.refA.refB.y=9;
        b.showY();
        
        A3 a=new A3();
        a.refB.y=10;
        a.refB.showY();
        a.refB.refA.x=11;
        a.showX();
    }
}
