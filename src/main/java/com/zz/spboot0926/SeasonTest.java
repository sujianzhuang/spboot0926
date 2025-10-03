package com.zz.spboot0926;

public class SeasonTest {
    public static void main(String[] args) {
        System.out.println(Season.SUMMER);
        System.out.println(Season.SUMMER.getName());
        Season.AUTUMN.setName(("qiutian"));
        System.out.println(Season.AUTUMN.getName());

        Animal animal = new Animal();
    }
}
