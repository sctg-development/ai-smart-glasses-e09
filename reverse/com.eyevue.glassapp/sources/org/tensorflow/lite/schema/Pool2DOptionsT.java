package org.tensorflow.lite.schema;

/* JADX INFO: loaded from: classes7.dex */
public class Pool2DOptionsT {
    private byte padding = 0;
    private int strideW = 0;
    private int strideH = 0;
    private int filterWidth = 0;
    private int filterHeight = 0;
    private byte fusedActivationFunction = 0;

    public int getFilterHeight() {
        return this.filterHeight;
    }

    public int getFilterWidth() {
        return this.filterWidth;
    }

    public byte getFusedActivationFunction() {
        return this.fusedActivationFunction;
    }

    public byte getPadding() {
        return this.padding;
    }

    public int getStrideH() {
        return this.strideH;
    }

    public int getStrideW() {
        return this.strideW;
    }

    public void setFilterHeight(int i) {
        this.filterHeight = i;
    }

    public void setFilterWidth(int i) {
        this.filterWidth = i;
    }

    public void setFusedActivationFunction(byte b) {
        this.fusedActivationFunction = b;
    }

    public void setPadding(byte b) {
        this.padding = b;
    }

    public void setStrideH(int i) {
        this.strideH = i;
    }

    public void setStrideW(int i) {
        this.strideW = i;
    }
}
