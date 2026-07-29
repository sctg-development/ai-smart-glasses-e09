package org.tensorflow.lite.schema;

/* JADX INFO: loaded from: classes7.dex */
public class MetadataT {
    private String name = null;
    private long buffer = 0;

    public long getBuffer() {
        return this.buffer;
    }

    public String getName() {
        return this.name;
    }

    public void setBuffer(long j) {
        this.buffer = j;
    }

    public void setName(String str) {
        this.name = str;
    }
}
