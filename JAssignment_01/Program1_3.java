/////////////////////////////////////////////////////////////
//  Class Name :     Display
//  Input :          Integer
//  Output :         Prints 5 to 1
//  Description :    Perform Iteration by using while loop
//  Date :           23/11/2026
//  Author :         Shivam Damodar Dhage
/////////////////////////////////////////////////////////////

class Display
{
    public Display()
    {
        System.out.println("Inside Constructor");
    }

    public void Show()
    {
        int iCnt = 5;

        while(iCnt != 0)
        {
            System.out.println(iCnt);
            iCnt --;
        }
    }
}


class Program1_3
{
    public static void main(String A[])
    {
        Display display = new Display();

        display.Show();

    }
}