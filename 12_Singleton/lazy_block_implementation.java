class Manager
{
    static Manager mobj;  //have to make mobj static because otherwise your static getManager() method wont be able to call it
    static int count = 0;
    private Manager()
    {

        count++;
    }

    static Manager getManager()
    {
        if(count<1)
        {
            System.out.println("Created object one");
            mobj= new Manager();
            return mobj;
        }

        else
        {
            System.out.println("Cant create more than one object at once");
            return null;
        }

    }
}

class lazy_block_implementation
{

public static void main(String args[])
{
    Manager addr = Manager.getManager();
    Manager somethingelseidk = Manager.getManager();

    System.out.println("manager addr for obj 1 " + addr);
    System.out.println("manager addr for obj 2 " + somethingelseidk);

}

}