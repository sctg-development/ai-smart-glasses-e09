package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class jgg {
    public ws3 a;
    public long b;
    public long c;
    public long d;
    public int e;
    public int f;
    public boolean l;

    @l1b
    public igg n;
    public boolean p;
    public long q;
    public boolean r;
    public long[] g = new long[0];
    public int[] h = new int[0];
    public int[] i = new int[0];
    public long[] j = new long[0];
    public boolean[] k = new boolean[0];
    public boolean[] m = new boolean[0];
    public final o0c o = new o0c();

    public void fillEncryptionData(q85 q85Var) throws IOException {
        q85Var.readFully(this.o.getData(), 0, this.o.limit());
        this.o.setPosition(0);
        this.p = false;
    }

    public long getSamplePresentationTimeUs(int i) {
        return this.j[i];
    }

    public void initEncryptionData(int i) {
        this.o.reset(i);
        this.l = true;
        this.p = true;
    }

    public void initTables(int i, int i2) {
        this.e = i;
        this.f = i2;
        if (this.h.length < i) {
            this.g = new long[i];
            this.h = new int[i];
        }
        if (this.i.length < i2) {
            int i3 = (i2 * 125) / 100;
            this.i = new int[i3];
            this.j = new long[i3];
            this.k = new boolean[i3];
            this.m = new boolean[i3];
        }
    }

    public void reset() {
        this.e = 0;
        this.q = 0L;
        this.r = false;
        this.l = false;
        this.p = false;
        this.n = null;
    }

    public boolean sampleHasSubsampleEncryptionTable(int i) {
        return this.l && this.m[i];
    }

    public void fillEncryptionData(o0c o0cVar) {
        o0cVar.readBytes(this.o.getData(), 0, this.o.limit());
        this.o.setPosition(0);
        this.p = false;
    }
}
