package com.srinuvasulu.SpringBootInterfaceswithDifferentBeanObject;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Garrage {

    @Autowired
    @Qualifier("car2")
    private Vehicle car;

    @Autowired
    @Qualifier("bike2")
    private Vehicle bike;

    @Autowired
    @Qualifier("bus2")
    private Vehicle bus;

    public Garrage() {
        System.out.println("Garrage is Created and ready to inject vehicles");
    }

    public Vehicle getCar() {
        return car;
    }

    public Vehicle getBike() {
        return bike;
    }

    public Vehicle getBus() {
        return bus;
    }

    @Override
    public String toString() {
        return "Garrage [car=" + car + ", bike=" + bike + ", bus=" + bus + "]";
    }
}