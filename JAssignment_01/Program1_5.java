/////////////////////////////////////////////////////////////
//  Class Name    :  Display
//  Function Name :  Pattern
//  Input :          Taking input Integer from user
//  Output :         Print number of star(*) on Screeen
//  Description :    Perform Iteration by using for loop
//  Date :           23/11/2026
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

    public void Pattern()
    {
        int iCnt = 0;

        for(iCnt = 1; iCnt <= iNo; iCnt++ )
        {
            System.out.print("*\t");
        }
    }

}


class Program1_5 
{
    public static void main(String A[])
    {
        int iValue = 0;

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the Number : ");
        iValue = scanner.nextInt();

        Display display = new Display(iValue);

        display.Pattern();
    }
}
