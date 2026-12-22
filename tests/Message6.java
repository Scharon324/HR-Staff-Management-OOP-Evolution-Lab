class A6
{
    private int x;
    private String[] arr;
    
    public A6(int i,String[] a)
    {
        x=i;
        arr=a;
    }
    
    public void showData()
    {
        System.out.println(x+" "+arr[0]);
    }
    
    public void modifyData()
    {
        x=19;
        arr[0]="Henry";
    }
}

class B6
{
    private int y=18;
    private String[] names={"John","Mary"};
    public A6 a;
    
    public B6()
    {
        a=new A6(y,names);
    }
    
    public void showData()
    {
        System.out.println(y+" "+names[0]);
    }
}

public class Message6
{
    public static void main(String[] args)
    {
        B6 b=new B6();
        
        b.a.showData();
        b.showData();
        b.a.modifyData();
        b.a.showData();
        b.showData();        
    }
}
