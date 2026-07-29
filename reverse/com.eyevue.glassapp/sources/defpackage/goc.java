package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class goc extends IOException {
    public final long a;
    public final long b;

    public goc(long j, long j2) {
        super("There is Free space less than Require space: " + j2 + " < " + j);
        this.a = j;
        this.b = j2;
    }

    public long getFreeSpace() {
        return this.b;
    }

    public long getRequireSpace() {
        return this.a;
    }
}
