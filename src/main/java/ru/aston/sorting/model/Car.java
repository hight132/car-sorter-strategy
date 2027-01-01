package ru.aston.sorting.model;
import java.util.Objects;

public final class Car {
    private final int power;
    private final String model;
    private final int year;

    private Car(int power, String model, int year){
        this.power = power;
        this.model = model;
        this.year = year;
    }

    public static class Builder {
        private int power;
        private String model;
        private int year;

        public Builder power(int power) {
            this.power = power;
            return this;
        }

        public Builder model(String model){
            this.model = model;
            return this;
        }

        public Builder year(int year){
            this.year = year;
            return this;
        }

        public Car build(){
            CarValidator.validate(power, model, year);
            Car car = new Car(this.power, this.model, this.year);
            return car;
        }
    }

    public static Builder builder(){
        Builder builder = new Builder();
        return builder;
    }

    public int getPower(){
        return power;
    }

    public String getModel(){
        return model;
    }

    public int getYear(){
        return year;
    }

    @Override
    public boolean equals(Object object){
        if (!(object instanceof Car other)){
            return false;
        }

        if (this.power == other.power && this.model.equals(other.model) && this.year == other.year){
            return true;
        } else {
            return false;
        }
    }

    @Override
    public String toString(){
        return "Power: " + power + ", model: " + model + ", year:" +  year;
    }

    @Override
    public int hashCode(){
        return Objects.hash(power, model, year);
    }
}
