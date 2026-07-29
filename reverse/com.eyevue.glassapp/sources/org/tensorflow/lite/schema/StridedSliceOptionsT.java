package org.tensorflow.lite.schema;

/* JADX INFO: loaded from: classes7.dex */
public class StridedSliceOptionsT {
    private int beginMask = 0;
    private int endMask = 0;
    private int ellipsisMask = 0;
    private int newAxisMask = 0;
    private int shrinkAxisMask = 0;
    private boolean offset = false;

    public int getBeginMask() {
        return this.beginMask;
    }

    public int getEllipsisMask() {
        return this.ellipsisMask;
    }

    public int getEndMask() {
        return this.endMask;
    }

    public int getNewAxisMask() {
        return this.newAxisMask;
    }

    public boolean getOffset() {
        return this.offset;
    }

    public int getShrinkAxisMask() {
        return this.shrinkAxisMask;
    }

    public void setBeginMask(int i) {
        this.beginMask = i;
    }

    public void setEllipsisMask(int i) {
        this.ellipsisMask = i;
    }

    public void setEndMask(int i) {
        this.endMask = i;
    }

    public void setNewAxisMask(int i) {
        this.newAxisMask = i;
    }

    public void setOffset(boolean z) {
        this.offset = z;
    }

    public void setShrinkAxisMask(int i) {
        this.shrinkAxisMask = i;
    }
}
