package org.troll.jelly.event.impl;

import org.troll.jelly.event.Cancellable;

public class KeyEvent extends Cancellable {
    private final int key;
    private final int action;

    public KeyEvent(int key, int action) {
        this.key = key;
        this.action = action;
    }

    public int getKey() {
        return key;
    }
    public int getAction() {
        return action;
    }
}
