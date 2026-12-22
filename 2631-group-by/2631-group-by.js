/**
 * @param {Function} fn
 * @return {Object}
 */
Array.prototype.groupBy = function(fn) {
    let o={}
    for(let i=0;i<this.length;i++){
        let k=fn(this[i]);
        if(!Object.hasOwn(o,k)){
            o[k]=[]
        }
        o[k].push(this[i]);
    }
    return o;
};

/**
 * [1,2,3].groupBy(String) // {"1":[1],"2":[2],"3":[3]}
 */