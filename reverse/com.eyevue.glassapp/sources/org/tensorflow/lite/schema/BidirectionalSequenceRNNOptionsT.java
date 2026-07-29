package org.tensorflow.lite.schema;

/* JADX INFO: loaded from: classes7.dex */
public class BidirectionalSequenceRNNOptionsT {
    private boolean timeMajor = false;
    private byte fusedActivationFunction = 0;
    private boolean mergeOutputs = false;
    private boolean asymmetricQuantizeInputs = false;

    public boolean getAsymmetricQuantizeInputs() {
        return this.asymmetricQuantizeInputs;
    }

    public byte getFusedActivationFunction() {
        return this.fusedActivationFunction;
    }

    public boolean getMergeOutputs() {
        return this.mergeOutputs;
    }

    public boolean getTimeMajor() {
        return this.timeMajor;
    }

    public void setAsymmetricQuantizeInputs(boolean z) {
        this.asymmetricQuantizeInputs = z;
    }

    public void setFusedActivationFunction(byte b) {
        this.fusedActivationFunction = b;
    }

    public void setMergeOutputs(boolean z) {
        this.mergeOutputs = z;
    }

    public void setTimeMajor(boolean z) {
        this.timeMajor = z;
    }
}
