class something
{
    int computesum(int... a)
    {
        int sum=0;
        for(int i : a)
        {
            sum+=i;
        }

        return sum;

    }

}


class varargs
{
    public static void main(String[] args)
    {
        something test = new something();
        int val1 = 10;
        int val2 = 20;

        int result1 = test.computesum();

        int result2 = test.computesum(val1);
        int result3 = test.computesum(val1,val2);
        int result4 = test.computesum(10,20,30,40);


        System.out.println("Result 1: " + result1);
        System.out.println("Result 2: " + result2);
        System.out.println("Result 3: " + result3);
        System.out.println("Result 4: " + result4);
        

    }
}


