package com.mtcoding.product;

public class productApp {
    public static void main(String[] args) {
        productRepository pepo = new productRepository();

        //pepo.insert(1, "모자", 30000, 7);
        //pepo.insert(2, "목도리", 23000, 3);
        //pepo.insert(3, "벨트", 10000, 4);

        //pepo.updateOne(1, "반지", 1000000, 2);

        pepo.deleteOne(2);
    }
}
