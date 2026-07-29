package org.tensorflow.lite.schema;

/* JADX INFO: loaded from: classes7.dex */
public class Conv3DOptionsT {
    private byte padding = 0;
    private int strideD = 0;
    private int strideW = 0;
    private int strideH = 0;
    private byte fusedActivationFunction = 0;
    private int dilationDFactor = 1;
    private int dilationWFactor = 1;
    private int dilationHFactor = 1;

    public int getDilationDFactor() {
        return this.dilationDFactor;
    }

    public int getDilationHFactor() {
        return this.dilationHFactor;
    }

    public int getDilationWFactor() {
        return this.dilationWFactor;
    }

    public byte getFusedActivationFunction() {
        return this.fusedActivationFunction;
    }

    public byte getPadding() {
        return this.padding;
    }

    public int getStrideD() {
        return this.strideD;
    }

    public int getStrideH() {
        return this.strideH;
    }

    public int getStrideW() {
        return this.strideW;
    }

    public void setDilationDFactor(int i) {
        this.dilationDFactor = i;
    }

    public void setDilationHFactor(int i) {
        this.dilationHFactor = i;
    }

    public void setDilationWFactor(int i) {
        this.dilationWFactor = i;
    }

    public void setFusedActivationFunction(byte b) {
        this.fusedActivationFunction = b;
    }

    public void setPadding(byte b) {
        this.padding = b;
    }

    public void setStrideD(int i) {
        this.strideD = i;
    }

    public void setStrideH(int i) {
        this.strideH = i;
    }

    public void setStrideW(int i) {
        this.strideW = i;
    }
}
