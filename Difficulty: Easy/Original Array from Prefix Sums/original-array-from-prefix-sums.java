class Solution 
{
    public ArrayList<Integer> decodeArray(int[] presum) 
    {
        ArrayList<Integer>L=new ArrayList<>();
        L.add(presum[0]);
        for(int i=1;i<presum.length;i++)
        {
            L.add(presum[i]-presum[i-1]);
        }
        return L;
    }
}