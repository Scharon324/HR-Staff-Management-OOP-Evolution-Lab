//Each object conatins a reference to an object of the other class. 
//First an object of each class is independently created using the
//default constructor of each class and then each object is assigned
//to the reference inside the other object.
class A4
{
    public int x;
    public B4 refB;
    
    public A4(){}
    
    public void init(B4 b)
    {
        refB=b;
    }
    
    public void showX()
    {
        System.out.println(x);
    }
}

class B4
{
    public int y;
    public A4 refA;
    
    public B4(){}
    
    public void init(A4 a)
    {
        refA=a;
    }
    
    public void showY()
    {
        System.out.println(y);
    }    
}

public class Message4
{
    public static void main(String[] args)
    {
        B4 b=new B4();
        A4 a=new A4();
        
        b.init(a);
        a.init(b);
        
        b.refA.x=12;
        b.refA.showX();
        b.refA.refB.y=13;
        b.showY();
        
        a.refB.y=14;
        a.refB.showY();
        a.refB.refA.x=15;
        a.showX();
    }
}
