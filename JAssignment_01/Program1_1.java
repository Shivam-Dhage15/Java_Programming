////////////////////////////////////////////////////////////////////////////////////////////////////
//
// Class Name :    Arithmetic
// Input :         Integer, Integer
// Output :        Integer
// Description :   Performs Division
// Author :        Shivam Damodar Dhage
//
////////////////////////////////////////////////////////////////////////////////////////////////////

class Arithematic
{
    private int iNo1;
    private int iNo2;

    public Arithematic(int A, int B)
    {
        iNo1 = A;
        iNo2 = B;
    }

    public int Divide()
    {
        int iAns = 0;

        if(iNo2 == 0)
        {
            return -1;
        }

        iAns = iNo1 / iNo2;
        return iAns;
    }
}

class Program1_1 
{
    public static void main(String A[])
    {
        int iValue1 = 15;
        int iValue2 = 5;
        int iRet = 0;

        Arithematic arithematic = new Arithematic(iValue1,iValue2);

        iRet = arithematic.Divide();

        System.out.println("The Division is : "+iRet);


    }    
}
