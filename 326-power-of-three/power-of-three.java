class Solution {
    public boolean isPowerOfThree(int n) {
        int i =0;
        while(i<n)
        {
            if(n == Math.pow(3,i))
            {
                return true;
            }
            else if(Math.pow(3,i) > n)
            {
                return false;
            }
            else{
                i++;
            }
        }
        return false;
    }
}