package s09_oop.encapsulation.correct_copy_field;

import java.util.ArrayList;   // 1
import java.util.List;        // 2

public class Playlist {                                  // 3
    private final List<String> tracks = new ArrayList<>(); // 4

    public void addTrack(String track) {                 // 5
        if (track == null || track.isBlank()) {          // 6
            throw new IllegalArgumentException("Название трека пустое"); // 7
        }
        tracks.add(track);                               // 8
    }

    public List<String> getTracks() {                    // 9
        return tracks;                                   // 10  ← УТЕЧКА
    }

    public List<String> getTracksSafe() {                // 11
        return List.copyOf(tracks);                      // 12  ← защитная копия
    }
}

/*
- 1–2:    импорты типов коллекций.
- 3:      объявление класса.
- 4:     `private` скрывает ссылку `tracks`. `final` запрещает присвоить ей другой список, но не делает содержимое неизменяемым: `add` работает.
- 5–8:    единственный «официальный» путь добавить трек, с валидацией (null и пустую строку отсекаем в 6–7).
- 9–10:   возвращается та же ссылка. Снаружи можно написать `playlist.getTracks().add("")` или `.clear()` и обойти `addTrack`. Инвариант «нет пустых названий» сломан, хотя поле `private`.
- 11–12: `List.copyOf` создаёт неизменяемую копию. Попытка `add` бросит `UnsupportedOperationException`, оригинал не затронут.
 */
