package org.tensorflow.lite.schema;

/* JADX INFO: loaded from: classes7.dex */
public class ConcatenationOptionsT {
    private int axis = 0;
    private byte fusedActivationFunction = 0;

    public int getAxis() {
        return this.axis;
    }

    public byte getFusedActivationFunction() {
        return this.fusedActivationFunction;
    }

    public void setAxis(int i) {
        this.axis = i;
    }

    public void setFusedActivationFunction(byte b) {
        this.fusedActivationFunction = b;
    }
}
