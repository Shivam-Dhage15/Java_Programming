/////////////////////////////////////////////////////////////
//  Class Name :     Display
//  Function Name :  Pattern
//  Input :          Taking Integer input from user
//  Output :         Print number of star(#) on Screeen
//  Description :    Perform Iteration by using while loop and also add updator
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

        if(iNo < 0)
        {
            iNo = -iNo;
        }

        iCnt = 1;

        while(iCnt <= iNo)
        {
            System.out.print("#\t");
            iCnt++;
        }
    }
}

class Program2_2
{
    public static void main(String A[])
    {
        int iValue = 0;

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter Number : ");
        iValue = scanner.nextInt();

        Display display = new Display(iValue);

        display.Pattern();

    }
}
