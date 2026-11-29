package ru.yandex.practicum.delivery;

import java.util.ArrayList;
import java.util.List;

public class ParcelBox<T extends Parcel> {

    private final int maxWeight;
    private final List<T> parcels = new ArrayList<>();

    public ParcelBox(int maxWeight) {
        this.maxWeight = maxWeight;
    }

    public boolean addParcel(T parcel) {
        if (getCurrentWeight() + parcel.getWeight() > maxWeight) {
            System.out.println("Посылка \"" + parcel.getDescription()
                    + "\" не добавлена: превышен максимальный вес коробки!");
            return false;
        }
        parcels.add(parcel);
        return true;
    }

    public List<T> getAllParcels() {
        return new ArrayList<>(parcels);
    }

    private int getCurrentWeight() {
        int total = 0;
        for (T p : parcels) {
            total += p.getWeight();
        }
        return total;
    }
}