package com.srinuvasulu.SpringBootInterfaceswithDifferentBeanObject;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class SpringBootDiInterfacesApplication{

    public static void main(String[] args) {

        ConfigurableApplicationContext container =
                SpringApplication.run(
                        SpringBootDiInterfacesApplication.class, args);

        Garrage garrage = container.getBean(Garrage.class);

        Vehicle car = garrage.getCar();
        Vehicle bike = garrage.getBike();
        Vehicle bus = garrage.getBus();

        System.out.println("\n--- Car Details ---");
        System.out.println(car.getClass());
        System.out.println(car.vehicleType());

        System.out.println("\n--- Bike Details ---");
        System.out.println(bike.getClass());
        System.out.println(bike.vehicleType());

        System.out.println("\n--- Bus Details ---");
        System.out.println(bus.getClass());
        System.out.println(bus.vehicleType());

        container.close();
    }

    @Bean
    public Car car2() {
        return new Car();
    }

    @Bean
    public Bike bike2() {
        return new Bike();
    }

    @Bean
    public Bus bus2() {
        return new Bus();
    }
}