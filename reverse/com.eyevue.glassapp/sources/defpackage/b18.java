package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public class b18 extends Exception {
    private static final long serialVersionUID = 3731842424390998726L;
    public final int a;

    public b18(int i) {
        this.a = i;
    }

    public int getCloseCode() {
        return this.a;
    }

    public b18(int i, String str) {
        super(str);
        this.a = i;
    }

    public b18(int i, Throwable th) {
        super(th);
        this.a = i;
    }

    public b18(int i, String str, Throwable th) {
        super(str, th);
        this.a = i;
    }
}
