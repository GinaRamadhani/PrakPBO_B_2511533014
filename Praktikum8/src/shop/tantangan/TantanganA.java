package shop.tantangan;

import shop.shipping.SameDayRate;

public class TantanganA {
    public static void main(String[] args) {
        SameDayRate sameDay = new SameDayRate();

        System.out.println("2 kg: Rp" + sameDay.costFor(2000));
        System.out.println("4 kg: Rp" + sameDay.costFor(4000));
        System.out.println("5 kg: Rp" + sameDay.costFor(5000));
    }
}