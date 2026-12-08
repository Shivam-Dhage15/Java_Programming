/////////////////////////////////////////////////////////////
//  Class Name    :  Display
//  Function Name :  PrintEven
//  Input  :         integer
//  Output :         integer
//  Description :    print even numbers on screen 
//  Date :           18/10/2026
//  Author :         Shivam Damodar Dhage
/////////////////////////////////////////////////////////////


import java.util.Scanner;

class Display
{
    private int iNo;

    public Display(int A)
    {
        iNo = A;
    }

    public void PrintEven()
    {
        int iCnt = 0;

        for(iCnt = 1; iCnt <= iNo; iCnt++)
        {
            System.out.print(iCnt*2 + "\t");
        }
    }
    
}

class Program3_1
{
    public static void main(String A[])
    {
        int iValue = 0;

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the Number ");
        iValue = scanner.nextInt();

        Display display = new Display(iValue);

        display.PrintEven();

        display = null;
        System.gc();


    }
}