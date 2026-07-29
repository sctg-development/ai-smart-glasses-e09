package org.apache.commons.compress.compressors;

import java.io.InputStream;

/* JADX INFO: loaded from: classes7.dex */
public abstract class CompressorInputStream extends InputStream {
    private long bytesRead;

    public void count(int i) {
        count(i);
    }

    public long getBytesRead() {
        return this.bytesRead;
    }

    @Deprecated
    public int getCount() {
        return (int) this.bytesRead;
    }

    public long getUncompressedCount() {
        return getBytesRead();
    }

    public void pushedBackBytes(long j) {
        this.bytesRead -= j;
    }

    public void count(long j) {
        if (j != -1) {
            this.bytesRead += j;
        }
    }
}
