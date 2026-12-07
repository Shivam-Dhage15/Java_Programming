/////////////////////////////////////////////////////////////
//  Class Name :     Display
//  Function Name :  Pattern
//  Input :          Taking Integer input from user
//  Output :         Print number of star(*) on Screeen
//  Description :    Perform Iteration by using while loop and also add updator
//  Date :           07/12/2026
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

        if(iNo < 0)
        {
            iNo = -iNo;
        }

        for(iCnt = 1; iCnt <= iNo; iCnt++)
        {
            System.out.print("*\t");
        }
    }
}


class Program2_1
{
    public static void main(String A[])
    {
        int iValue = 0;

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the Number :");
        iValue = scanner.nextInt();

        Display display = new Display(iValue);

        display.Pattern();



    }
}