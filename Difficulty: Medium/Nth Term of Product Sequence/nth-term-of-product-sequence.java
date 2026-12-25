class Solution 
{
    static final long MOD = 1000000007;

    public int findNthTerm(int n, int[] arr) 
    {
        int k = arr.length;

        if(n < k)
            return (int)(arr[n] % MOD);

        long[] nums = new long[n+1];
        long prod = 1;

        for(int i=0; i<k; i++)
        {
            nums[i] = arr[i] % MOD;
            prod = (prod * nums[i]) % MOD;
        }

        if(prod == 0)
            return 0;

        for(int i=k; i<=n; i++)
        {
            nums[i] = prod;

            prod = (prod * prod) % MOD;
            prod = (prod * power(nums[i-k], MOD-2)) % MOD;
        }

        return (int)nums[n];
    }

    public long power(long a, long b)
    {
        long res = 1;

        while(b > 0)
        {
            if(b % 2 == 1)
                res = (res * a) % MOD;

            a = (a * a) % MOD;
            b = b / 2;
        }

        return res;
    }
}