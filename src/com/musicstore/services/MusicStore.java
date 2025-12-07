package com.musicstore.services;

import com.musicstore.models.Album;
import com.musicstore.exceptions.AlbumNotFoundException;

import java.util.ArrayList;
import java.util.List;

/**
 * Implementation of StoreOperations.
 * Uses ArrayList to store albums (in-memory).
 */
public class MusicStore implements StoreOperations {
    private List<Album> albums;

    public MusicStore() {
        albums = new ArrayList<>();
    }

    @Override
    public void addAlbum(Album album) {
        albums.add(album);
    }

    @Override
    public Album searchAlbumById(int id) throws AlbumNotFoundException {
        for (Album a : albums) {
            if (a.getId() == id) return a;
        }
        throw new AlbumNotFoundException("Album with id " + id + " not found.");
    }

    @Override
    public boolean deleteAlbum(int id) throws AlbumNotFoundException {
        Album toDelete = searchAlbumById(id);
        return albums.remove(toDelete);
    }

    @Override
    public List<Album> listAlbums() {
        return new ArrayList<>(albums); // return copy
    }
}
