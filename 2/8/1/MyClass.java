public static boolean check(ThreeIntegers three) {
    int hypotenuse = Math.max(Math.max((Integer) three.t1, (Integer) three.t2), (Integer) three.t3);
    return (Integer) three.t1 * (Integer) three.t1 + (Integer) three.t2 * (Integer) three.t2
            + (Integer) three.t3 * (Integer) three.t3 - 2 * hypotenuse * hypotenuse == 0;
}