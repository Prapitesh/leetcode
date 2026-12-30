/**
 * @param {number[]} nums
 * @param {number} target
 * @return {number[]}
 */
var twoSum = function(nums, target) {
    let f=new Map()
    for(let i=0;i<nums.length;i++){
        let t=target-nums[i];
        if(f.has(t)){
            return [f.get(t),i]
        }
        f.set(nums[i],i);
    }
    return []
};