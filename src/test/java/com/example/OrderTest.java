package com.example;

import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class OrderTest {
    @Test
    @Order(4)
    public void a(){
        IO.println("I am A");
    }
    @Test
    @Order(2)
    public void b(){
        IO.println("I am B");
    }
    @Test
    @Order(1)
    public void c(){
        IO.println("I am C");
    }
    @Test
    @Order(3)
    public void d(){
        IO.println("I am D");
    }
}
