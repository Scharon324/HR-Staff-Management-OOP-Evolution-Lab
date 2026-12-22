//An object of class B contains an object of class A which contains
//a reference to that object of class B. The object of class A uses
//its reference to access data inside the object of class B for
//reading and writing. Since the data is private the object of call B
//must provide accessor methods for the data. 
class A5
{
    private B5 refB;
    
    public A5(){}
    
    public A5(B5 b)
    {
        refB=b;
    }
    
    public void init(B5 b)
    {
        refB=b;
    }
    
    public void showData()
    {
        System.out.println(refB.getY()+" "+refB.getNames()[0]);
    }
    
    public void modifyData()
    {
        refB.setY(17);
        refB.getNames()[0]="Henry";
    }
}

class B5
{
    private int y=16;
    private String[] names={"John","Mary"};
    public A5 a;
    
    public B5()
    {
        //a=new A5();
        //a.init(this);
        
        a=new A5(this);
    }
    
    public void setY(int i)
    {
        y=i;
    }
    
    public int getY()
    {
        return y;
    }
    
    public void setNames(String[] n)
    {
        names=n;
    }
    
    public String[] getNames()
    {
        return names;
    }
    
    public void showData()
    {
        System.out.println(y+" "+names[0]);
    }
}

public class Message5
{
    public static void main(String[] args)
    {
        B5 b=new B5();
        
        b.a.showData();
        b.showData();
        b.a.modifyData();
        b.a.showData();
        b.showData();        
    }
}
