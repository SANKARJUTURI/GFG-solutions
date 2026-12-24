class Solution 
{
    public int longestEqualK(int[] arr, int k) 
    {
        Deque<Integer>dq=new ArrayDeque<>();
        int left=0,ans=0;
        long sum=0;
        for(int right=0;right<arr.length;right++) 
        {
            sum+=arr[right];
            while(!dq.isEmpty() && arr[dq.peekLast()]<=arr[right]) 
            {
                dq.pollLast();
            }
            dq.offerLast(right);
            while((long)arr[dq.peekFirst()]*(right-left+1)-sum>k) 
            {

                if(dq.peekFirst()==left) 
                {
                    dq.pollFirst();
                }
                sum-=arr[left];
                left++;
            }
            ans=Math.max(ans,right-left+1);
        }
        return ans;
    }
}