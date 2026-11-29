package ru.yandex.practicum;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import ru.yandex.practicum.delivery.FragileParcel;
import ru.yandex.practicum.delivery.ParcelBox;
import ru.yandex.practicum.delivery.PerishableParcel;
import ru.yandex.practicum.delivery.StandardParcel;

public class DeliveryCostTest {

    // ---- Вычисление стоимости для каждого типа ----

    @Test
    public void standardParcelCostIsCorrect() {
        StandardParcel parcel = new StandardParcel("Книга", 5, "г. Иркутск", 3);
        Assertions.assertEquals(10, parcel.calculateDeliveryCost(), "Стоимость некорректна!");
    }

    @Test
    public void fragileParcelCostIsCorrect() {
        FragileParcel parcel = new FragileParcel("Ваза", 4, "г. Иркутск", 5);
        Assertions.assertEquals(16, parcel.calculateDeliveryCost(), "Стоимость некорректна!");
    }

    @Test
    public void perishableParcelCostIsCorrect() {
        PerishableParcel parcel = new PerishableParcel("Торт", 2, "г. Иркутск", 10, 3);
        Assertions.assertEquals(6, parcel.calculateDeliveryCost(), "Стоимость некорректна!");
    }

    // ---- isExpired ----

    @Test
    public void perishableParcelIsNotExpiredWithinTimeToLive() {
        // отправлена 10-го, срок 3 дня → годна до 13-го включительно
        PerishableParcel parcel = new PerishableParcel("Торт", 2, "г. Иркутск", 10, 3);
        Assertions.assertFalse(parcel.isExpired(12), "Посылка не должна быть испорчена!");
    }

    @Test
    public void perishableParcelIsExpiredAfterTimeToLive() {
        PerishableParcel parcel = new PerishableParcel("Торт", 2, "г. Иркутск", 10, 3);
        Assertions.assertTrue(parcel.isExpired(14), "Посылка должна быть испорчена!");
    }

    @Test
    public void perishableParcelBoundaryDayIsNotExpired() {
        // граничный случай: ровно 13-й день — sendDay + timeToLive >= currentDay, ещё цела
        PerishableParcel parcel = new PerishableParcel("Торт", 2, "г. Иркутск", 10, 3);
        Assertions.assertFalse(parcel.isExpired(13), "В последний день срока посылка ещё цела!");
    }

    // ---- Добавление в коробку ----

    @Test
    public void parcelIsAddedWhenWeightFits() {
        ParcelBox<StandardParcel> box = new ParcelBox<>(10);
        box.addParcel(new StandardParcel("Книга", 5, "г. Иркутск", 3));
        Assertions.assertEquals(1, box.getAllParcels().size(), "Посылка должна быть добавлена!");
    }

    @Test
    public void parcelIsNotAddedWhenWeightExceeded() {
        ParcelBox<StandardParcel> box = new ParcelBox<>(10);
        box.addParcel(new StandardParcel("Книга", 5, "г. Иркутск", 3));
        box.addParcel(new StandardParcel("Гиря", 20, "г. Ангарск", 4));
        Assertions.assertEquals(1, box.getAllParcels().size(),
                "Посылка с превышением веса не должна добавляться!");
    }

    @Test
    public void parcelIsAddedWhenWeightFitsExactly() {
        // граничный случай: суммарный вес ровно равен максимуму — добавление разрешено
        ParcelBox<StandardParcel> box = new ParcelBox<>(10);
        box.addParcel(new StandardParcel("Книга", 5, "г. Иркутск", 3));
        box.addParcel(new StandardParcel("Ноутбук", 5, "г. Ангарск", 4));
        Assertions.assertEquals(2, box.getAllParcels().size(),
                "Посылка с весом ровно до лимита должна добавляться!");
    }
}