import java.util.*;
public class StockBuySell{
    public static int stockBuySell(int[] a, int n){
        int profit=0;
        int i=0,j=n-1;
        while(i<j){
            if(a[i]<a[j]){
                profit = Math.max(profit, a[j] - a[i]) ;
                j--;
            }
            else{
                i++;
            }
        }
        return profit;
    }
    public static void main(String[] args){
        int n;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size: ");
        n = sc.nextInt();
        int[] a = new int[n];
        System.out.println("Enter array: ");
        for(int i=0;i<n;i++){
            a[i]=sc.nextInt();
        }

        int profit = stockBuySell(a,n);
        System.out.println("Profit : "+ profit);
    }
}
