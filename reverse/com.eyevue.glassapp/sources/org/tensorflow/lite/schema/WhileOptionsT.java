package org.tensorflow.lite.schema;

/* JADX INFO: loaded from: classes7.dex */
public class WhileOptionsT {
    private int condSubgraphIndex = 0;
    private int bodySubgraphIndex = 0;

    public int getBodySubgraphIndex() {
        return this.bodySubgraphIndex;
    }

    public int getCondSubgraphIndex() {
        return this.condSubgraphIndex;
    }

    public void setBodySubgraphIndex(int i) {
        this.bodySubgraphIndex = i;
    }

    public void setCondSubgraphIndex(int i) {
        this.condSubgraphIndex = i;
    }
}
