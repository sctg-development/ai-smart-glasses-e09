package org.tensorflow.lite.schema;

/* JADX INFO: loaded from: classes7.dex */
public class FakeQuantOptionsT {
    private float min = 0.0f;
    private float max = 0.0f;
    private int numBits = 0;
    private boolean narrowRange = false;

    public float getMax() {
        return this.max;
    }

    public float getMin() {
        return this.min;
    }

    public boolean getNarrowRange() {
        return this.narrowRange;
    }

    public int getNumBits() {
        return this.numBits;
    }

    public void setMax(float f) {
        this.max = f;
    }

    public void setMin(float f) {
        this.min = f;
    }

    public void setNarrowRange(boolean z) {
        this.narrowRange = z;
    }

    public void setNumBits(int i) {
        this.numBits = i;
    }
}
