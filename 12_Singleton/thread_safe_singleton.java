class thread_safe_singleton_demo
{

    private static thread_safe_singleton_demo instance;
    
    private thread_safe_singleton_demo()
    {
        
    }
    
    public static synchronized thread_safe_singleton_demo getInstance()
    {
        if(instance == null)
            {
                instance = new thread_safe_singleton_demo();
            }
        return instance;
    }
    
}

public class thread_safe_singleton
{
    public static void main(String[] args)
    {
        thread_safe_singleton_demo s1 = thread_safe_singleton_demo.getInstance();
        thread_safe_singleton_demo s2 = thread_safe_singleton_demo.getInstance();
        
        System.out.println("s1 hashcode: " + s1.hashCode());
        System.out.println("s2 hashcode: " + s2.hashCode());
    }
    
}