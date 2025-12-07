package com.musicstore.services;

import com.musicstore.models.Album;
import com.musicstore.exceptions.AlbumNotFoundException;
import java.util.List;

/**
 * Interface to show polymorphism via type.
 */
public interface StoreOperations {
    void addAlbum(Album album);
    Album searchAlbumById(int id) throws AlbumNotFoundException;
    boolean deleteAlbum(int id) throws AlbumNotFoundException;
    List<Album> listAlbums();
}
