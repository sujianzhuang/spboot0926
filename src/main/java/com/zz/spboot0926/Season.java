package com.zz.spboot0926;

//enum: 枚举类
//      枚举类不能实例化(构造方法是私有的)
//      把该类具有的对象直接枚举出来(列出来), 会自动调用类中的构造方法
public enum Season {
    SPRING("春天","不冷不热"),
    SUMMER("夏天","炎热"),
    AUTUMN("秋天","凉爽"),
    WINTER("冬天","寒冷");
    //Season有以上四个对象(列出几个,就有几个对象)
    private String name;
    private String weather;
    private Season(String name, String weather) {
        this.name = name;
        this.weather = weather;
    }
    public String getName() {
        return name;
    }
    public String getWeather() {
        return weather;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Season{" +
                "name='" + name + '\'' +
                ", weather='" + weather + '\'' +
                '}';
    }
}
