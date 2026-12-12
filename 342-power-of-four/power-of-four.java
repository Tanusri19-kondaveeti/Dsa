class Solution {
    public boolean isPowerOfFour(int n) {
        int i=0;
        while(i<n)
        {
            if(Math.pow(4,i) == n)
            {
                return true;
            }
            else if(Math.pow(4,i) > n)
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