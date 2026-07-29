package org.tensorflow.lite.schema;

/* JADX INFO: loaded from: classes7.dex */
public class LSTMOptionsT {
    private byte fusedActivationFunction = 0;
    private float cellClip = 0.0f;
    private float projClip = 0.0f;
    private byte kernelType = 0;
    private boolean asymmetricQuantizeInputs = false;

    public boolean getAsymmetricQuantizeInputs() {
        return this.asymmetricQuantizeInputs;
    }

    public float getCellClip() {
        return this.cellClip;
    }

    public byte getFusedActivationFunction() {
        return this.fusedActivationFunction;
    }

    public byte getKernelType() {
        return this.kernelType;
    }

    public float getProjClip() {
        return this.projClip;
    }

    public void setAsymmetricQuantizeInputs(boolean z) {
        this.asymmetricQuantizeInputs = z;
    }

    public void setCellClip(float f) {
        this.cellClip = f;
    }

    public void setFusedActivationFunction(byte b) {
        this.fusedActivationFunction = b;
    }

    public void setKernelType(byte b) {
        this.kernelType = b;
    }

    public void setProjClip(float f) {
        this.projClip = f;
    }
}
