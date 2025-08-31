public class MultidimensionalArray
{
    public static void main(String[] args)
    {
        /*2D Array
        int [][] marks = new int[2][3];
        marks[0][0] = 100;
        marks[0][1] = 300;
        marks[0][2] = 500;
        marks[1][0] = 600;
        marks[1][1] = 700;
        marks[1][2] = 800;
    
        for(int i=0; i<marks.length; i++)
        {
            for(int j=0; j<marks[i].length; j++)
            {
                System.out.println(marks[i][j]);
            }
        }*/

        //3D Array
        int [][][] marks = {
            {
                {1,2,3,4} , {5,6,7,8} , {9,10,11,12}
            },
            {
                {13,24,36,46} , {54,61,75,86} , {98,107,115,127}
            }
        };

        for(int i=0; i<2; i++)
        {
            for(int j=0; j<3; j++)
            {
                for(int k=0; k<4; k++)
                {
                    System.out.println(marks[i][j][k]);
                }
            }
        }
    }  
}