package org.fulfillrouter.algomasterio.lld.todo.classrelationship;

import java.util.*;

class Song {
    private final String title;

    Song(String title) {
        this.title = title;
    }

    String getTitle() {
        return title;
    }
}

class Playlist {
    private final String name;
    private final List<Song> songs = new ArrayList<>(); // create a music lists and don't wanna change it

    Playlist(String name) {
        this.name = name;
    }

    String getName() {
        return name;
    }

    boolean add(Song song) {
        if (songs.contains(song)) {
            return false;
        }
        songs.add(song);
        return true;
    }

    void clear() {
        songs.clear();
    }

    List<Song> getSongs() {
        return Collections.unmodifiableList(songs); //todo: view
    }
}
public class PlaylistLibrary {
    private final Map<String, Song> songsByTitle = new HashMap<>();
    private final Map<String, Playlist> playlistsByName = new HashMap<>();
}
