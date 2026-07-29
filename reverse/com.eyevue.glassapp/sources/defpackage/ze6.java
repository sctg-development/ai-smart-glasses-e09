package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public class ze6 {
    public static ze6 d = new ze6(null);
    public String a;
    public Throwable b;
    public Object[] c;

    public ze6(String str) {
        this(str, null, null);
    }

    public Object[] getArgArray() {
        return this.c;
    }

    public String getMessage() {
        return this.a;
    }

    public Throwable getThrowable() {
        return this.b;
    }

    public ze6(String str, Object[] objArr, Throwable th) {
        this.a = str;
        this.b = th;
        this.c = objArr;
    }
}
