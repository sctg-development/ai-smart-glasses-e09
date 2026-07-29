package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class oeh extends Exception {
    public final long a;

    public oeh(String str) {
        this(str, ij1.b);
    }

    public static oeh from(Exception exc) {
        return from(exc, ij1.b);
    }

    public oeh(String str, long j) {
        super(str);
        this.a = j;
    }

    public static oeh from(Exception exc, long j) {
        return exc instanceof oeh ? (oeh) exc : new oeh(exc, j);
    }

    public oeh(String str, Throwable th) {
        this(str, th, ij1.b);
    }

    public oeh(String str, Throwable th, long j) {
        super(str, th);
        this.a = j;
    }

    public oeh(Throwable th) {
        this(th, ij1.b);
    }

    public oeh(Throwable th, long j) {
        super(th);
        this.a = j;
    }
}
