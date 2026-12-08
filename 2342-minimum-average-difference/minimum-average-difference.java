// class Solution {
//     public int minimumAverageDifference(int[] nums) {
//         if(nums.length==1)
//         {
//             return 0;
//         }
//         long[] arr = new long[nums.length];
//         int n=0;
//         int left  = 0;
//         int right = 1;
//         while(left<nums.length)
//         {
//             int cnt1 =0;
//             long sum1 =0;
//             for(int i=0;i<=left;i++)
//             {
//                 sum1 += nums[i];
//                 cnt1++;
//             }
//             sum1 = sum1/cnt1;
//             long sum2 =0;
//             int cnt2 =0;
//             for(int j=right;j<nums.length;j++)
//             {
//                 sum2 +=nums[j];
//                 cnt2++;
//             }
//             if(cnt2 == 0)
//                 sum2 = 0;
//             else
//                 sum2 = sum2 / cnt2;
//             arr[n++] = Math.abs(sum1-sum2);
//             left++;
//             right++;
//         }
//         long x = Integer.MAX_VALUE;
//         int z = 0;
//         for(int k=0;k<arr.length;k++)
//         {
//             if(arr[k]<x)
//             {
//                 x=arr[k];
//                 z = k;
//             }
//         }
//         return z;
//     }
// }

// class Solution {
//      public int minimumAverageDifference(int[] nums) {
//         if(nums.length==1)
//         {
//             return 0;
//         }
//         long left =0;
//         long right = 0;
//         for(int i=0;i<nums.length;i++)
//         {
//             right += nums[i];
//         }
//         long[] arr = new long[nums.length];
//         int j =0;
//         long rightavg = 0;
//         long leftavg = 0;
//         for(int i=0;i<nums.length;i++)
//         {
//             left += nums[i];
//             right -= nums[i];
//             leftavg = left/(i+1);
//             if(right == 0)
//                 rightavg = 0;
//             else
//                 rightavg = right/(nums.length-i-1);
//             arr[j++] = Math.abs(leftavg-rightavg);
//         }
//         long x = Integer.MAX_VALUE;
//         int n =0;
//         for(int k=0;k<arr.length;k++)
//         {
//             if(arr[k] < x)
//             {
//                 x = arr[k];
//                 n = k;
//             }
//         }
//         return n;
//      }
// }
class Solution {
    public int minimumAverageDifference(int[] nums) {
        if(nums.length == 0)
        {
            return 0;
        }
        long left = 0;
        long right = 0;
        for(int i=0;i<nums.length;i++)
        {
            right += nums[i];
        }
        long minDiff = Integer.MAX_VALUE;
        int index = 0;

        long leftavg =0;
        long rightavg = 0;
        for(int i=0;i<nums.length;i++)
        {
            left += nums[i];
            right -= nums[i];
            leftavg = left/(i+1);
            if(right == 0)
            {
                rightavg =0;
            }
            else
                rightavg = right/(nums.length-i-1);
            long diff = Math.abs(leftavg-rightavg);

            if(diff < minDiff)
            {
                minDiff = diff;
                index = i;
            }
        }
        return index;
    }
}