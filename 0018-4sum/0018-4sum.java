class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        Arrays.sort(nums);
        int n=nums.length;
        List<List<Integer>> a = new ArrayList<>();
        for(int i=0;i<n;i++){
            if(i>0&&nums[i]==nums[i-1]) continue;
            for(int j=i+1;j<n;){
                int p=j+1;
                int q=n-1;
                while(p<q){
                    long s=(long)nums[i]+nums[j]+nums[p]+nums[q];
                    if(s<target){
                        p++;
                    }
                    else if(s>target){
                        q--;
                    }
                    else{
                        a.add(Arrays.asList(nums[i],nums[j],nums[p],nums[q]));
                        p++;
                        q--;
                        while(p<q&&nums[p]==nums[p-1]) p++;
                    }
                }
                j++;
                while(j<n&&nums[j]==nums[j-1]) j++;
            }
        }
             return a;
        }
    }