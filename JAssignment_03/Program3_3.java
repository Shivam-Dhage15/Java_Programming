/////////////////////////////////////////////////////////////
// 
//  Write a Program which accept number from user and print 
//  even factors of that number.
//
//////////////////////////////////////////////////////////////



/////////////////////////////////////////////////////////////
//  Class Name  :    Display
//  Function Name :  DisplayFactor
//  Input :          integer
//  Output :         integer
//  Description :    print even factor 
//  Date :           24/11/2026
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

    public void DisplayFactor()
    {
        int iCnt = 0;

        if(iNo < 0)
        {
            iNo = - iNo;
        }

        for(iCnt = 1; iCnt <= iNo/2; iCnt++)
        {
            if(iNo % iCnt == 0 && iCnt % 2 == 0)
            {
                System.out.print(iCnt +"\t");
            }
        }
    }
}
class Program3_3
{
    public static void main(String A[])
    {
        int iValue = 0;

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the Number : ");
        iValue = scanner.nextInt();

        Display display = new Display(iValue);

        display.DisplayFactor();

        display = null;

        System.gc();


    }
}