package org.example;
import java.util.*;
public class Main {
    private static final int SECONDS_IN_MINUTE = 60;
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Добро пожаловать в каталог треков SoundVault!");
        System.out.println("Версия 1.0: Базовая инициализация системы.");
        System.out.println("Доступные модули: Треки, Альбомы, Плейлисты.");

        List<Track> catalog = new ArrayList<>();
        catalog.add(new Track("Starlight", "Muse", 240));
        catalog.add(new Track("Numb", "Linkin Park", 187));
        catalog.add(new Track("Believer", "Imagine Dragons", 204));

        System.out.println("\nТекущий каталог треков:");
        System.out.println("\nТекущий каталог треков:");
        printCatalog(catalog);

        Scanner scanner = new Scanner(System.in);
        System.out.println("\nДобавление нового трека:");
        System.out.print("Введите название трека: ");
        String title = scanner.nextLine();

        System.out.print("Введите исполнителя: ");
        String artist = scanner.nextLine();

        System.out.print("Введите длительность (в секундах): ");
        int duration = scanner.nextInt();

        catalog.add(new Track(title, artist, duration));

        System.out.println("\nОбновлённый каталог треков:");
        printCatalog(catalog);
    }

    private static void printCatalog(List<Track> catalog) {
        for (Track track : catalog) {
            System.out.println(" - " + track);
        }
    }

    private static void printStatistics(List<Track> catalog) {
        if (catalog.isEmpty()) {
            System.out.println("\nКаталог пуст, статистика недоступна.");
            return;
        }
        int totalSeconds = 0;
        for (Track track : catalog) {
            totalSeconds += track.getDurationInSeconds();
        }
        int minutes = totalSeconds / SECONDS_IN_MINUTE;
        System.out.println("\nСтатистика каталога:");
        System.out.println("Всего треков: " + catalog.size());
        System.out.println("Общая длительность (мин): " + minutes);
    }
}