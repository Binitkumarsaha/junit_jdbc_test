package com.example;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class ArrayTestTest {
    //@Test
    @ParameterizedTest
    @DisplayName("Testing even number for array")
    @ValueSource(ints = {1,2,3,4,5,6,7,8,9,10})
    public void check(int num){
        ArrayTest a = new ArrayTest();
        boolean b = a.iseven(num);
        assertTrue(b);
    }

}