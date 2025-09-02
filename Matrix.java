public class Matrix {
    public static void main(String[] args) {
        int[][] A ={{1,2,3},
        {2,3,4},
    {1,2,3}};
        int[][]B={{2,3,4},
                 {2,4,1},
                {3,9,8}};
        int[][] sum = new int[3][3];
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
            sum[i][j]=A[i][j]*B[i][j];

            }
            
        }
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
        System.out.println(sum[i][j]);

            }
        }
        
    }  
}
