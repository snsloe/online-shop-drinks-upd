package com.store.online.model;

import com.store.online.model.enumeration.Aroma;
import com.store.online.model.enumeration.TeaType;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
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
        return "Tea: \nTea Name: " + this.getName() + ", Price: " + this.getPrice() + ", package: " + this.getaPackage() +
                "\nTea Type: " + teaType + ", Aroma: " + aroma + ",";
    }
}
