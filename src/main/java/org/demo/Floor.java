package org.demo;

import jdk.nashorn.internal.objects.annotations.Getter;

import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class Floor {
    int number;
    List<Slot> slots;

    public Floor(int number, List slots) {
        this.number = number;
        this.slots = slots;
    }
}
