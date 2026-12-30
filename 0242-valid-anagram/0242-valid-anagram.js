/**
 * @param {string} s
 * @param {string} t
 * @return {boolean}
 */
var isAnagram = function(s, t) {
    let f=new Array(26).fill(0)
    for(let c of s){
        f[c.charCodeAt(0)-97]++;
    }
    for(let d of t){
        f[d.charCodeAt(0)-97]--;
    }
    for(let i=0;i<f.length;i++){
        if(f[i]!==0){
            return false;
        }
    }
    return true;
};