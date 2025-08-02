package com.Dairy.Dairydemo.DairyModel;

public class MilkRateResponse {
    private double clr;
    private double fat;
    private double snf;
    private double price;

    public MilkRateResponse(double clr, double fat, double snf, double price) {
        this.clr = clr;
        this.fat = fat;
        this.snf = snf;
        this.price = price;
    }

    public double getClr() {
        return clr;
    }

    public double getFat() {
        return fat;
    }

    public double getSnf() {
        return snf;
    }

    public double getPrice() {
        return price;
    }
}
