package com.musicstore.app;

import com.musicstore.models.Album;
import com.musicstore.services.MusicStore;
import com.musicstore.services.StoreOperations;
import com.musicstore.exceptions.AlbumNotFoundException;

import java.util.List;
import java.util.Scanner;

/**
 * Console menu for the small music store.
 */
public class Main {
    public static void main(String[] args) {
        StoreOperations store = new MusicStore(); // polymorphism: interface reference
        Scanner sc = new Scanner(System.in);
        int choice;

        while (true) {
            System.out.println("\n--- Music Store ---");
            System.out.println("1. Add album");
            System.out.println("2. List albums");
            System.out.println("3. Search album by id");
            System.out.println("4. Delete album by id");
            System.out.println("5. Exit");
            System.out.print("Choose: ");
            choice = -1;
            try {
                choice = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Enter a number (1-5).");
                continue;
            }

            try {
                switch (choice) {
                    case 1:
                        System.out.print("Enter id: ");
                        int id = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("Enter title: ");
                        String title = sc.nextLine().trim();
                        System.out.print("Enter artist: ");
                        String artist = sc.nextLine().trim();
                        System.out.print("Enter genre: ");
                        String genre = sc.nextLine().trim();
                        System.out.print("Enter price: ");
                        double price = Double.parseDouble(sc.nextLine().trim());

                        Album album = new Album(id, title, artist, genre, price);
                        store.addAlbum(album);
                        System.out.println("Album added.");
                        break;

                    case 2:
                        List<Album> list = store.listAlbums();
                        if (list.isEmpty()) {
                            System.out.println("No albums found.");
                        } else {
                            System.out.println("ID | Title | Artist | Genre | Price");
                            System.out.println("------------------------------------");
                            for (Album a : list) {
                                System.out.println(a.toString());
                            }
                        }
                        break;

                    case 3:
                        System.out.print("Enter id to search: ");
                        int sid = Integer.parseInt(sc.nextLine().trim());
                        Album found = store.searchAlbumById(sid);
                        System.out.println("Found: ");
                        System.out.println("ID | Title | Artist | Genre | Price");
                        System.out.println(found.toString());
                        break;

                    case 4:
                        System.out.print("Enter id to delete: ");
                        int did = Integer.parseInt(sc.nextLine().trim());
                        boolean removed = store.deleteAlbum(did);
                        System.out.println("Deleted: " + removed);
                        break;

                    case 5:
                        System.out.println("Exiting. Goodbye.");
                        sc.close();
                        return;

                    default:
                        System.out.println("Invalid choice.");
                }
            } catch (AlbumNotFoundException ex) {
                System.out.println("Error: " + ex.getMessage());
            } catch (NumberFormatException ex) {
                System.out.println("Invalid number input.");
            } catch (Exception ex) {
                System.out.println("Unexpected error: " + ex.getMessage());
            }
        }
    }
}
