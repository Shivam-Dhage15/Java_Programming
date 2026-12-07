/////////////////////////////////////////////////////////////
//  Clss Name :      Display
//  Function Name :  Pattern
//  Input :          integer,integer
//  Output :         integer
//  Description :    Print first Number in Second number of times
//  Date :           24/11/2026
//  Author :         Shivam Damodar Dhage
/////////////////////////////////////////////////////////////

import java.util.Scanner;

class Display
{
    private int iNo1;
    private int iNo2;

    public Display(int A, int B)
    {
        iNo1 = A;
        iNo2 = B;
    }

    public void  Pattern()
    {
        int iCnt = 0;

        for(iCnt = 1; iCnt <= iNo2; iCnt++)
        {
            System.out.print(iNo1+"\t");
        }
    }
}

class Program2_4
{
    public static void main(String A[])
    {
        int iValue1 = 0;
        int iValue2 = 0;

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the First Value : ");
        iValue1 = scanner.nextInt();

        System.out.println("Enter the Second Value : ");
        iValue2 = scanner.nextInt();

        Display display = new Display(iValue1,iValue2);

        display.Pattern();



    }
}