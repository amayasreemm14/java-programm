import java.util.Scanner;
class MatrixAdd{
	public static void main(String[] args){
Scanner sc=new
Scanner(System.in);
int r,c;
System.out.println("enter rows and columns:");
r=sc.nextInt();
c=sc.nextInt();
int[][] a=new int[r][c];
int[][] b=new int[r][c];
System.out.println("enter the first matrix:");
for(int i=0;i<r;i++)
for(int j=0;j<c;j++)
a[i][j]=sc.nextInt();
System.out.println("enter the second matrix:");
for(int i=0;i<r;i++)
for(int j=0;j<c;j++)
b[i][j]=sc.nextInt();
System.out.println("Sum of matrices:");
for (int i = 0; i < r; i++) {
    for (int j = 0; j < c; j++) {
        System.out.print(a[i][j] + b[i][j] + " ");
    }
    System.out.println(); 
}

}
}







