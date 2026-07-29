package org.tensorflow.lite.schema;

/* JADX INFO: loaded from: classes7.dex */
public class SVDFOptionsT {
    private int rank = 0;
    private byte fusedActivationFunction = 0;
    private boolean asymmetricQuantizeInputs = false;

    public boolean getAsymmetricQuantizeInputs() {
        return this.asymmetricQuantizeInputs;
    }

    public byte getFusedActivationFunction() {
        return this.fusedActivationFunction;
    }

    public int getRank() {
        return this.rank;
    }

    public void setAsymmetricQuantizeInputs(boolean z) {
        this.asymmetricQuantizeInputs = z;
    }

    public void setFusedActivationFunction(byte b) {
        this.fusedActivationFunction = b;
    }

    public void setRank(int i) {
        this.rank = i;
    }
}
