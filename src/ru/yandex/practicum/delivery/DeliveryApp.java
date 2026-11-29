package ru.yandex.practicum.delivery;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class DeliveryApp {

    private static final Scanner scanner = new Scanner(System.in);
    private static final List<Parcel> allParcels = new ArrayList<>();
    private static final List<Trackable> trackableItems = new ArrayList<>();

    private static final ParcelBox<StandardParcel> standardBox = new ParcelBox<>(50);
    private static final ParcelBox<FragileParcel> fragileBox = new ParcelBox<>(30);
    private static final ParcelBox<PerishableParcel> perishableBox = new ParcelBox<>(40);

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            showMenu();
            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1:
                    addParcel();
                    break;
                case 2:
                    sendParcels();
                    break;
                case 3:
                    calculateCosts();
                    break;
                case 4:
                    reportTrackableStatus();
                    break;
                case 5:
                    showBoxContents();
                    break;
                case 0:
                    running = false;
                    break;
                default:
                    System.out.println("Неверный выбор.");
            }
        }
    }

    private static void showMenu() {
        System.out.println("Выберите действие:");
        System.out.println("1 — Добавить посылку");
        System.out.println("2 — Отправить все посылки");
        System.out.println("3 — Посчитать стоимость доставки");
        System.out.println("4 — Обновить местоположение трекинговых отправлений");
        System.out.println("5 — Показать содержимое коробки");
        System.out.println("0 — Завершить");
    }

    private static void addParcel() {
        System.out.println("Выберите тип посылки:");
        System.out.println("1 — Стандартная посылка");
        System.out.println("2 — Хрупкая посылка");
        System.out.println("3 — Скоропортящаяся посылка");
        int type = Integer.parseInt(scanner.nextLine());

        System.out.println("Введите описание посылки:");
        String description = scanner.nextLine();

        System.out.println("Введите вес посылки:");
        int weight = Integer.parseInt(scanner.nextLine());

        System.out.println("Введите адрес доставки:");
        String deliveryAddress = scanner.nextLine();

        System.out.println("Введите день отправки:");
        int sendDay = Integer.parseInt(scanner.nextLine());

        boolean added = false;

        switch (type) {
            case 1: {
                StandardParcel parcel = new StandardParcel(description, weight, deliveryAddress, sendDay);
                added = standardBox.addParcel(parcel);
                if (added) {
                    allParcels.add(parcel);
                }
                break;
            }
            case 2: {
                FragileParcel parcel = new FragileParcel(description, weight, deliveryAddress, sendDay);
                added = fragileBox.addParcel(parcel);
                if (added) {
                    allParcels.add(parcel);
                    trackableItems.add(parcel);
                }
                break;
            }
            case 3: {
                System.out.println("Введите срок хранения (дней):");
                int timeToLive = Integer.parseInt(scanner.nextLine());
                PerishableParcel parcel = new PerishableParcel(description, weight, deliveryAddress,
                        sendDay, timeToLive);
                added = perishableBox.addParcel(parcel);
                if (added) {
                    allParcels.add(parcel);
                }
                break;
            }
            default:
                System.out.println("Неверный тип посылки.");
                return;
        }

        if (added) {
            System.out.println("Посылка добавлена!");
        }
    }

    private static void sendParcels() {
        for (Parcel parcel : allParcels) {
            parcel.packageItem();
            parcel.deliver();
        }
    }

    private static void calculateCosts() {
        int totalCost = 0;
        for (Parcel parcel : allParcels) {
            totalCost += parcel.calculateDeliveryCost();
        }
        System.out.println("Общая стоимость доставки всех посылок: " + totalCost);
    }

    private static void reportTrackableStatus() {
        if (trackableItems.isEmpty()) {
            System.out.println("Нет отправлений с трекингом.");
            return;
        }
        System.out.println("Введите новое местоположение:");
        String newLocation = scanner.nextLine();
        for (Trackable item : trackableItems) {
            item.reportStatus(newLocation);
        }
    }

    private static void showBoxContents() {
        System.out.println("Какую коробку показать?");
        System.out.println("1 — Коробка со стандартными посылками");
        System.out.println("2 — Коробка с хрупкими посылками");
        System.out.println("3 — Коробка со скоропортящимися посылками");
        int boxChoice = Integer.parseInt(scanner.nextLine());

        switch (boxChoice) {
            case 1:
                printBox(standardBox);
                break;
            case 2:
                printBox(fragileBox);
                break;
            case 3:
                printBox(perishableBox);
                break;
            default:
                System.out.println("Неверный выбор.");
        }
    }

    private static void printBox(ParcelBox<? extends Parcel> box) {
        List<? extends Parcel> parcels = box.getAllParcels();
        if (parcels.isEmpty()) {
            System.out.println("Коробка пуста.");
            return;
        }
        for (Parcel parcel : parcels) {
            System.out.println("Посылка \"" + parcel.getDescription() + "\"");
        }
    }
}