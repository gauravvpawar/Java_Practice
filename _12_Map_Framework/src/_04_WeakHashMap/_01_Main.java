package _04_WeakHashMap;

import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

class Phone
{
    String brand;
    String model;

    Phone(String brand , String model)
    {
        this.brand = brand;
        this.model = model;
    }

    @Override
    public String toString() {
        return "Phone{" +
                "brand='" + brand + '\'' +
                ", model='" + model + '\'' +
                '}';
    }
}

public class _01_Main {
    public static void main(String[] args) {
        /*
        Avoid memory leaks.
        Store temporary data.
        Implement caching.
        Store metadata associated with objects.
        Allow unused keys to be garbage collected automatically.
         */

        WeakReference<Phone> wm = new WeakReference<>( new Phone("nokia" , "101"));

        System.out.println(wm.get());
        // wait for some time gc will clear that object
        try {
            Thread.sleep(5000);
        }catch (Exception e){}

        System.gc(); //  to clear the used data
        System.out.println("after some time memory is clear : " + wm.get());
    }
}
