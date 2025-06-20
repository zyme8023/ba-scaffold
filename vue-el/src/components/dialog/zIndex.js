let zIndex = 100;
let step = 10;

const add = () => {
    return zIndex += step;
}

const subtract = () => {
    return zIndex -= step;
}

export default {
    add,subtract
}