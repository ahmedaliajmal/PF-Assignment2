// =============== write java code to make an
        // element = 0 using elemntary row operations

public class ElemntaryRowOp{
    public static void MatrixDisp(double [][]matrix){
        System.out.println();

        System.out.println("Contents of matrix is as follows");
        for(int r=0; r<matrix.length; r++){
            for(int c=0; c<matrix[0].length; c++){
                System.out.printf("%6.2f", matrix[r][c]);
            }
            System.out.println();
        }
    }

    public static void main(String []args){
        double [][] A = {{3,2,5},{-2,7,2}};

        MatrixDisp(A);

        //      // =============== write java code to make an
        // element = 0 using elemntary row operations
 
        // 3 , 2, 5
        //-2 , 7, 2
        //TO MAKE -2 ZERO
        //R2= R2 - FACTOR * R1  // A FACTOR SHOULD BE SUCH THAT IT CANCELS THE R1 ELEMENT AND THE REMAINING PART IS OPPOSITE OR THE TERM TO BE TERMINATED 
        //FACTOR =  A[1][0]/A[0][0]
        
        double factor = A[1][0]/A[0][0];
        int rj = 1;

        for( int c=0 ; c<A[0].length; c++){
            A[rj][c] = A[rj][c] - (factor* A[0][c]);
        }
        System.out.println();
        System.out.println("The Elemnents of Matrix after operations is:");
        MatrixDisp(A);

    }    
}

