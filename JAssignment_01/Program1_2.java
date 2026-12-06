////////////////////////////////////////////////////////////////////////////////////////////////////
//
// Class Name :     Display
// Input :          Integer,Integer
// Output:          Prints Marvellous 5 times on screen
// Description :    Performs Iteration using for loop
// Date :           23/11/2026
// Author :         Shivam Damodar Dhage
//
////////////////////////////////////////////////////////////////////////////////////////////////////

class Display
{
    public Display()
    {
        System.out.println("Inside Constructor");
    }

    public void Display()
    {
    
        int iCnt = 0;
    
        for(iCnt = 1; iCnt <= 5; iCnt++)
        {
            System.out.println("Marvellous");
        }
    }
}



class Program1_2
{
    public static void main(String A[]) 
    {
        Display display = new Display();

        display.Display();
    }
}