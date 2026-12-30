/**
 * @param {string} s
 * @return {number}
 */
var firstUniqChar = function(s) {
    let f=new Array(26).fill(0)
    for(let c of s){
        f[c.charCodeAt(0)-97]++;
    }
    for(let i=0;i<s.length;i++){
        if(f[s.charCodeAt(i)-97]==1){
            return i
        }
    }
    return -1
};