package com.example.shortcut;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

public class ShortcutManager {
    private final List<ShortcutEntry> shortcuts = new ArrayList<>();

    public void addShortcut(ShortcutEntry entry) {
        shortcuts.add(entry);
    }

    public boolean updateShortcut(ShortcutEntry updatedEntry) {
        UUID id = updatedEntry.getId();
        for (int i = 0; i < shortcuts.size(); i++) {
            if (shortcuts.get(i).getId().equals(id)) {
                shortcuts.set(i, updatedEntry);
                return true;
            }
        }
        return false;
    }

    public boolean deleteShortcut(UUID id) {
        Iterator<ShortcutEntry> iterator = shortcuts.iterator();
        while (iterator.hasNext()) {
            ShortcutEntry entry = iterator.next();
            if (entry.getId().equals(id)) {
                iterator.remove();
                return true;
            }
        }
        return false;
    }

    public String findExpansion(String textToMatch) {
        for (ShortcutEntry entry : shortcuts) {
            String expectedTrigger = entry.getKeyword() + entry.getCommand();
            if (expectedTrigger.equals(textToMatch)) {
                return entry.getExpansionText();
            }
        }
        return null;
    }

    public List<ShortcutEntry> getShortcuts() {
        return List.copyOf(shortcuts);
    }
}
