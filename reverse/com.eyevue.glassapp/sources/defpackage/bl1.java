package defpackage;

import java.io.File;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public class bl1 implements Comparable<bl1> {
    public final String a;
    public final long b;
    public final long c;
    public final boolean d;

    @l1b
    public final File e;
    public final long f;

    public bl1(String str, long j, long j2) {
        this(str, j, j2, ij1.b, null);
    }

    public boolean isHoleSpan() {
        return !this.d;
    }

    public boolean isOpenEnded() {
        return this.c == -1;
    }

    public String toString() {
        return "[" + this.b + ", " + this.c + "]";
    }

    public bl1(String str, long j, long j2, long j3, @l1b File file) {
        this.a = str;
        this.b = j;
        this.c = j2;
        this.d = file != null;
        this.e = file;
        this.f = j3;
    }

    @Override // java.lang.Comparable
    public int compareTo(bl1 bl1Var) {
        if (!this.a.equals(bl1Var.a)) {
            return this.a.compareTo(bl1Var.a);
        }
        long j = this.b - bl1Var.b;
        if (j == 0) {
            return 0;
        }
        return j < 0 ? -1 : 1;
    }
}
