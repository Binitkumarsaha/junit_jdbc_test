package com.example;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalcTest {
    @Test
    @DisplayName("Testing sum of two number")
    public void testSum(){
        Calc c=new Calc();
        int res=c.add(10,10);
        assertEquals(res,20);

    }
    //@Test
    @RepeatedTest(value = 5,name = RepeatedTest.LONG_DISPLAY_NAME)
    @DisplayName("Testing multiply of two number")
    public void testMul(){
        Calc c=new Calc();
        int res=c.mul(10,10);
        assertEquals(res,100);

    }

}