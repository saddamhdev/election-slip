package com.example.election.election.crop;

public class CropBox {

    public final int x;
    public final int y;
    public final int width;
    public final int height;

    public CropBox(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }
    public CropBox withYOffset(int offset) {
        return new CropBox(x, y + offset, width, height);
    }
}
