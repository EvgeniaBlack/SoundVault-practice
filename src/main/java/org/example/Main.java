package org.example;
import java.util.*;
public class Main {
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
        for (Track track : catalog) {
            System.out.println(" - " + track);
        }
    }
}