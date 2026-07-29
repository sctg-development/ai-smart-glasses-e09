package org.tensorflow.lite.schema;

/* JADX INFO: loaded from: classes7.dex */
public class BidirectionalSequenceLSTMOptionsT {
    private byte fusedActivationFunction = 0;
    private float cellClip = 0.0f;
    private float projClip = 0.0f;
    private boolean mergeOutputs = false;
    private boolean timeMajor = true;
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

    public boolean getMergeOutputs() {
        return this.mergeOutputs;
    }

    public float getProjClip() {
        return this.projClip;
    }

    public boolean getTimeMajor() {
        return this.timeMajor;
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

    public void setMergeOutputs(boolean z) {
        this.mergeOutputs = z;
    }

    public void setProjClip(float f) {
        this.projClip = f;
    }

    public void setTimeMajor(boolean z) {
        this.timeMajor = z;
    }
}
