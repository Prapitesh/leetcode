/**
 * @param {number[]} nums
 * @return {boolean}
 */
var containsDuplicate = function(nums) {
    let q=new Set()
    for(let n of nums){
        if(q.has(n)){
            return true;
        }
        q.add(n);
    }
    return false; 
};