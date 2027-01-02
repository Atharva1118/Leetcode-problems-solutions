
// //Brute Force
// class Solution {
//     public void sortColors(int[] nums) {
//         int count0=0;
//         int count1=0;
//         int count2=0;
//         int n=nums.length;
//         for(int i=0;i<n;i++){
//             if(nums[i]==0){
//                 count0++;
//             }else if(nums[i]==1){
//                 count1++;
//             }else{
//                 count2++;
//             }
//         }
//         for(int i=0;i<count0;i++){
//             nums[i]=0;
//         }
//         for(int i=count0;i<count0+count1;i++){
//             nums[i]=1;
//         }
//         for(int i=count0+count1;i<n;i++){
//             nums[i]=2;
//         }       
//     }
// }



//Dutch National Flag Algorithm
class Solution {
    public void sortColors(int[] nums) {
        int low=0;
        int mid=0;
        int high=nums.length-1;
        while(mid<=high){
            if(nums[mid]==0){
                int temp1=nums[low];
                nums[low]=nums[mid];
                nums[mid]=temp1;

                low++;
                mid++;
            }else if(nums[mid]==1){
                mid++;
            }else{
                int temp2=nums[high];
                nums[high]=nums[mid];
                nums[mid]=temp2;
                high--;
            }
        }     
    }
}




