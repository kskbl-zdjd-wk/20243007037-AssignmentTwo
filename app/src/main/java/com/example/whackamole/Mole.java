package com.example.whackamole;

import android.widget.ImageView;

/**
 * Represents one of the nine mole holes.
 *
 * <p>The view supplies the image shown on screen; this class keeps the hole's
 * index and visibility so that game logic can decide whether a tap scores.</p>
 */
public class Mole {

    private final int index;
    private final ImageView imageView;
    private boolean isVisible;

    public Mole(int index, ImageView imageView) {
        this.index = index;
        this.imageView = imageView;
        this.isVisible = false;
    }

    public int getIndex() {
        return index;
    }

    public ImageView getImageView() {
        return imageView;
    }

    public boolean isVisible() {
        return isVisible;
    }

    public void setVisible(boolean visible) {
        isVisible = visible;
    }
}

