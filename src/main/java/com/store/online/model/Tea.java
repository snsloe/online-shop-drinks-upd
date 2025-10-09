package com.store.online.model;

import com.store.online.model.enumeration.Aroma;
import com.store.online.model.enumeration.TeaType;

public class Tea extends Drink {
    private TeaType teaType;
    private Aroma aroma;

    public Tea() {

    }

    public TeaType getTeaType() {
        return teaType;
    }

    public void setTeaType(TeaType teaType) {
        this.teaType = teaType;
    }

    public Aroma getAroma() {
        return aroma;
    }

    public void setAroma(Aroma aroma) {
        this.aroma = aroma;
    }

    @Override
    public String toString() {
        return "Tea: Tea Name: " + this.getName() + ", Price: " + this.getPrice() + ", Package: " + this.getaPackage() +
                "\n     Tea type: " + teaType + ", Aroma: " + aroma + ",";
    }
}
