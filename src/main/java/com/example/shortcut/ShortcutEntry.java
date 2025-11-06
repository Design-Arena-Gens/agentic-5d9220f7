package com.example.shortcut;

import java.util.Objects;
import java.util.UUID;

/**
 * Data model representing a single text expansion rule.
 */
public class ShortcutEntry {
    private UUID id;
    private String command;
    private String keyword;
    private String expansionText;

    public ShortcutEntry(UUID id, String command, String keyword, String expansionText) {
        this.id = id;
        this.command = command;
        this.keyword = keyword;
        this.expansionText = expansionText;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getCommand() {
        return command;
    }

    public void setCommand(String command) {
        this.command = command;
    }

    public String getKeyword() {
        return keyword;
    }

    public void setKeyword(String keyword) {
        this.keyword = keyword;
    }

    public String getExpansionText() {
        return expansionText;
    }

    public void setExpansionText(String expansionText) {
        this.expansionText = expansionText;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        ShortcutEntry that = (ShortcutEntry) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
