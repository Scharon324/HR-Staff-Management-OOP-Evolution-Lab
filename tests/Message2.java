//An object of class B contains an object of class A which
//contains a reference to that object of classB.

class A2
{
    public int x;
    public B2 refB;
    
    public A2(){}
    
    public A2(B2 b)
    {
        refB=b;
    }
    
    public void init(B2 b)
    {
        refB=b;
    }
    
    public void showX()
    {
        System.out.println(x);
    }
}

class B2
{
    public int y;
    public A2 a;
    
    public B2()
    {
        //a=new A2();
        //a.init(this);
        
        a=new A2(this);
    }
    
    public void showY()
    {
        System.out.println(y);
    }    
}

public class Message2
{
    public static void main(String[] args)
    {
        B2 b=new B2();
        
        b.a.x=6;
        b.a.showX();
        b.a.refB.y=7;
        b.showY();
    }
}
