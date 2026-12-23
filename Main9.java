class NumMatrix {
     int res[][];
    public NumMatrix(int[][] matrix) {
        int rows=matrix.length;
        int cols=matrix[0].length;
        res=new int[rows+1][cols+1];
        for(int i=1;i<=rows;i++)
        {
            for(int j=1;j<=cols;j++)
            {
                res[i][j]=matrix[i-1][j-1]+res[i-1][j] + res[i][j-1] - res[i-1][j-1];
            }
        }
    }    
    public int sumRegion(int row1, int col1, int row2, int col2) {
        return res[row2+1][col2+1]-res[row1][col2+1]-res[row2+1][col1]+res[row1][col1];
    }
}
class Main9
{
public static void main(String args[])
{
int[][] matrix={{3, 0, 1, 4, 2},{5, 6, 3, 2, 1},{1, 2, 0, 1, 5},{4, 1, 0, 1, 7}, {1, 0, 3, 0, 5}};
NumMatrix nm=new NumMatrix(matrix);
int ans=nm.sumRegion(2, 1, 4, 3);
System.out.println(ans);
}
}
