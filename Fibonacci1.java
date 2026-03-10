class Fibonacci1{
    public static int fibo(int n)
    {
        if(n<=2) 
        {
            return n;
        }
    int dp[]=new int [n+1];
    dp[0]=0;
    dp[1]=1;
    for(int i=2;i<=n;i++)
    {
        dp[i]=dp[i-1]+dp[i-2];
       }   
    return dp[n-1];
    }

    public static void main(String[] args)
    {

    int n=5;
    System.out.println("fibonacci element:"+fibo(n));
    }
}