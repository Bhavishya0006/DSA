class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int [] arr = new int [n+m];
        int count =0;
       for(int i=0;i<m;i++){
            arr[count] = nums1[i];
            count++; 
        }
        for(int i=0;i<n;i++){
            arr[count] = nums2[i];
            count++;
        }
        Arrays.sort(arr);
        for(int i=0;i<nums1.length;i++){
         nums1[i] = arr[i];
        }
    }
}