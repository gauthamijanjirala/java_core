class Demo
{
    public static void main(String args[]) 
    {
        // <---relational operators------>
        // int x   = 5;
        // int y   = 5;
        // double x   = 8.6;
        // double y   = 5.6; 
        // boolean result = x > y;
        // boolean result = x < y;
        // boolean result = x >= y;
        // boolean result = x <= y;
        // boolean result = x != y;
        // boolean result = x == y;
        // System.out.println(result);

        // <---logical operators------>
        // int x = 7;
        // int y = 4;
        // int a = 6;
        // int b = 9;
        // boolean result = a != b ||  x > y;
        // System.out.println(result);

        // <-----If else statement------>
        // int x = 28;
        // if(x>10 &&  x<=20)
        
        //     System.out.println("Hello");

        // System.out.println("Bye");
        // int x = 15;
        // int y = 25;

        // if(x>y)
        // {
        // System.out.println(x);
        // System.out.println("Thank you");

        // }
        // else{
        //     System.out.println(y);     
        // }

        // <------if else if------>
        // int x = 8;
        // int y = 7;
        // int z = 6;
        // if(x>y && x>z)
        //     System.out.println(x);
        // else if(y>x && y>z)
        //     System.out.println(y);
        // else
        //     System.out.println(z);

        // <-----tenary operator------>
        // int n = 5;
        // int result = 0;

        // if(n%2==0)
        // result  = 10
        // else
        // result = 20;
        // ?:

        // result =  n%2==0 ? 10 : 20;
        // System.out.println(result);
        // <----Switch case------>
        int n = 8;

        switch(n){
            case 1:
                System.out.println("Sunday");
                break;
            case 2:
                System.out.println("Monday");
                break;
            case 3:
                System.out.println("Tuesday");
            case 4:
                System.out.println("Wednesday");
                break;
            case 5:
                System.out.println("Thursday");
                break;
            case 6:
                System.out.println("Friday");
                break;
            case 7:
                System.out.println("Saturday");
                break;
                default:
                    System.out.println(" Enter the valid input");


        }
        
    }


}
