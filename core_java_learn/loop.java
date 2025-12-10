
class Loop
{
    public static void main(String args[]) 
    {
        // ---while loop with nested while loop
        // int i = 1;
        // while(i<=5)
        // {
        //     System.out.println("Hi" + i);
        //     int  j = 1;
        //     while(j<=3)
        //     {
        //         System.out.println("Hello");
        //         j++;
        //     }
        //     i++;    
        // } 
        // System.out.println("Bye" + i );

        // ---do while loop------
        // int i = 6;
        // do 
        // {
        //     System.out.println("Hi" + i);
            
        //     i++;

        // } while (i <= 5);

        // ---for loop------>
        for (int i = 0; i <= 5; i++)
        {
            System.out.println("Day : " + i);
            for (int j = 1; j <= 9; j++)
            {
                System.out.println(" "  + (j+1) + " AM" + " - " + ((j+6) + " PM"));
            }
        }

    }
        
} 