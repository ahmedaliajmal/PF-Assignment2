// Incomplete code to find solution of simultaneous linear equations. 
//Complete this code and test it for 
//Test Case 1: 2 variable and 2 equations
//Test Case 2: 3 variables 3 equations


class SolvingLinearEqAssignment 
{
    //Here i have written a function/Method to store and display matrix.
    static void MatrixDisp(double[][] matrix)
    {
        System.out.println();
        System.out.println("Contents of matrix is as follows:");
        for (int r=0; r < matrix.length; r++)
        {
            for (int c=0; c < matrix[0].length; c++)
            {
                System.out.printf("%6.2f", matrix[r][c]);
            }
            System.out.println();
        }
    }

    public static void main(String[] args) 
    {
        // Test Case 1: 2 equations, 2 variables
        // 3x + 2y = 5
        // -2x + 7y = 2                                 //Comment out for 2 Var 2 Equations
        double[][] A = {{3, 2, 5}, {-2, 7, 2}};    

        // Test Case 2: 3 equations, 3 variables
        // 2x + y + z = 8
        // x + 3y + 2z = 13
        // x + y + 4z = 12
        // double[][] A = {{2, 1, 1, 8}, {1, 3, 2, 13}, {1, 1, 4, 12}};

        int n = A.length; // for the number of equations


        MatrixDisp(A);

        
        // Here i have used nested for loops to create pivot elements 1 and all below elements into zero. 
        for (int pivotRow = 0; pivotRow < n; pivotRow++)
        {
            // Scaling all pivot elements to = 1
            double pivotElem = A[pivotRow][pivotRow];
            for (int c = 0; c < A[pivotRow].length; c++)
            {
                A[pivotRow][c] = (1.0 / pivotElem) * A[pivotRow][c];
            }

            MatrixDisp(A);

            // Eliminating all elements below pivot to zero
            for (int r = pivotRow + 1; r < n; r++)
            {
                double multiplier = A[r][pivotRow]; // imp saving multiplier before loop
                for (int c = 0; c < A[r].length; c++)
                {
                    A[r][c] = A[r][c] - (multiplier * A[pivotRow][c]);
                }
            }

            MatrixDisp(A);
        }

        // Here nested for loop is ued to Eliminate above each pivot and convert it into 0;
        for (int pivotRow = n - 1; pivotRow >= 0; pivotRow--)
        {
            for (int r = pivotRow - 1; r >= 0; r--)
            {
                double multiple = A[r][pivotRow]; // imp saving the multiplier before loop so it does not change.
                for (int c = 0; c < A[r].length; c++)
                {
                    A[r][c] = A[r][c] - (multiple * A[pivotRow][c]);
                }
            }
        }

        MatrixDisp(A);

        // Printing Values of X,Y & Z Respectively 
        System.out.println();
        System.out.println("Solution:");
        System.out.println("x = " + A[0][n]);
        System.out.println("y = " + A[1][n]);
        // System.out.println("z = " + A[2][n]);
        // uncomment this line for Test Case 2
        
    }
}


//This is the incomplete code provided by my teacher to be completed 
//Code is completed and working for 2 Variables and 2 Equations. 
// class SolvingLinearEqAssignment 
// {
//     static void MatrixDisp(double[][] matrix)
//     {
//         System.out.println();
       
//         System.out.println("Contents of matrix is as follows:");
//         for (int r=0; r < matrix.length; r++)
//         {
//             for (int c=0; c< matrix[0].length; c++)
//             {
//                 System.out.printf("%6.2f",matrix[r][c]);
//             }
//             System.out.println();
//         }
//     }
//     public static void main(String[] args) {
//         double[][] A = {{3, 2, 5}, {-2, 7, 2}}; // 3x + 2y = 5        -2x + y = 2

//         int pivotRow, pivotCol;
//         pivotRow = 0;
//         pivotCol = 0;

//         double pivotElem = A[pivotRow][pivotCol];
        
       
//         MatrixDisp(A);

//         for (int c=0; c< A[0].length; c++)
//         {
//             A[pivotRow][c] = (1/pivotElem) * A[pivotRow][c];          
//         }

//         MatrixDisp(A);

//         double multiplier = A[1][0];
//         for (int c=0; c<A[1].length; c++)
//         {
//             A[1][c] = A[1][c] - (multiplier * A[pivotRow][c] );
//         }

//         MatrixDisp(A);

//         double pivotElem2 = A[1][1]; 

//         for (int c=0; c<A[1].length; c++)
//         {
//             A[1][c] = (1/pivotElem2)*A[1][c] ;
//         }
        

//         MatrixDisp(A);

//         double factor = A[0][1];
//         for (int c=0; c<A[1].length; c++)
//         {
//             A[0][c] = A[0][c]-(factor*A[1][c]) ;
//         }
//         MatrixDisp(A);


//     }
// }


