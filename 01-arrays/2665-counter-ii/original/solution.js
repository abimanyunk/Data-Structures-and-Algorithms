/**
 * @param {integer} init
 * @return { increment: Function, decrement: Function, reset: Function }
 */
var createCounter = function(init) {
    var val = init;
    var increment = () => {
        return val += 1;
    }
    var reset = () => {
        return (val=init);
    }
    var decrement = () => {
        return val -= 1;
    }
    return {increment, decrement, reset};
};


const counter = createCounter(5)
counter.increment(); // 6
counter.reset(); // 5
counter.decrement(); // 4
