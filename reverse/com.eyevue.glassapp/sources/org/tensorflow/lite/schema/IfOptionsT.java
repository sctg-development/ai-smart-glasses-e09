package org.tensorflow.lite.schema;

/* JADX INFO: loaded from: classes7.dex */
public class IfOptionsT {
    private int thenSubgraphIndex = 0;
    private int elseSubgraphIndex = 0;

    public int getElseSubgraphIndex() {
        return this.elseSubgraphIndex;
    }

    public int getThenSubgraphIndex() {
        return this.thenSubgraphIndex;
    }

    public void setElseSubgraphIndex(int i) {
        this.elseSubgraphIndex = i;
    }

    public void setThenSubgraphIndex(int i) {
        this.thenSubgraphIndex = i;
    }
}
