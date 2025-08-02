package com.Dairy.Dairydemo.Controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/milk")
@CrossOrigin(origins = "*")
public class MilkController {

    @PostMapping("/calculate")
    public CalculationResponse calculateMilkRate(@RequestBody CalculationRequest request) {
        // Inputs from frontend
        double clr = request.getClr();
        double fat = request.getFat();
        double basePrice = request.getBasePrice();
        double baseFatPercent = request.getBaseFatPercent();
        double baseSNFPercent = request.getBaseSNFPercent();
        double baseFatIncrementByOne = request.getBaseFatIncrementByOne();
        double baseSNFIncrementByOne = request.getBaseSNFIncrementByOne();

        // SNF formula
        double snf = (clr / 4.0) + (fat * 0.21) + 0.36;

        // Price formula
        double price = basePrice
                + ((fat - baseFatPercent) * (baseFatIncrementByOne * 10))
                + ((snf - baseSNFPercent) * (baseSNFIncrementByOne * 10));

        return new CalculationResponse(snf, price);
    }

    // Request DTO
    public static class CalculationRequest {
        private double clr;
        private double fat;
        private double basePrice;
        private double baseFatPercent;
        private double baseSNFPercent;
        private double baseFatIncrementByOne;
        private double baseSNFIncrementByOne;

        // Getters & Setters
        public double getClr() { return clr; }
        public void setClr(double clr) { this.clr = clr; }

        public double getFat() { return fat; }
        public void setFat(double fat) { this.fat = fat; }

        public double getBasePrice() { return basePrice; }
        public void setBasePrice(double basePrice) { this.basePrice = basePrice; }

        public double getBaseFatPercent() { return baseFatPercent; }
        public void setBaseFatPercent(double baseFatPercent) { this.baseFatPercent = baseFatPercent; }

        public double getBaseSNFPercent() { return baseSNFPercent; }
        public void setBaseSNFPercent(double baseSNFPercent) { this.baseSNFPercent = baseSNFPercent; }

        public double getBaseFatIncrementByOne() { return baseFatIncrementByOne; }
        public void setBaseFatIncrementByOne(double baseFatIncrementByOne) { this.baseFatIncrementByOne = baseFatIncrementByOne; }

        public double getBaseSNFIncrementByOne() { return baseSNFIncrementByOne; }
        public void setBaseSNFIncrementByOne(double baseSNFIncrementByOne) { this.baseSNFIncrementByOne = baseSNFIncrementByOne; }
    }

    // Response DTO
    public static class CalculationResponse {
        private double snf;
        private double price;

        public CalculationResponse(double snf, double price) {
            this.snf = snf;
            this.price = price;
        }

        public double getSnf() { return snf; }
        public double getPrice() { return price; }
    }
}
