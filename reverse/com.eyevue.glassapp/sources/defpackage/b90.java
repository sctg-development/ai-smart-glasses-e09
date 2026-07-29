package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public class b90 extends RuntimeException implements hee {
    private static final long serialVersionUID = 2;
    public final String a;
    public final boolean b;
    public final Object c;
    public final oi9<?> d;

    @Deprecated
    public b90(String str, boolean z, Object obj, oi9<?> oi9Var) {
        this.a = str;
        this.c = obj;
        this.d = oi9Var;
        this.b = z;
        if (obj instanceof Throwable) {
            initCause((Throwable) obj);
        }
    }

    @Override // defpackage.hee
    public void describeTo(i04 i04Var) {
        String str = this.a;
        if (str != null) {
            i04Var.appendText(str);
        }
        if (this.b) {
            if (this.a != null) {
                i04Var.appendText(": ");
            }
            i04Var.appendText("got: ");
            i04Var.appendValue(this.c);
            if (this.d != null) {
                i04Var.appendText(", expected: ");
                i04Var.appendDescriptionOf(this.d);
            }
        }
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return ckf.asString(this);
    }

    @Deprecated
    public b90(Object obj, oi9<?> oi9Var) {
        this(null, true, obj, oi9Var);
    }

    @Deprecated
    public b90(String str, Object obj, oi9<?> oi9Var) {
        this(str, true, obj, oi9Var);
    }

    @Deprecated
    public b90(String str) {
        this(str, false, null, null);
    }

    @Deprecated
    public b90(String str, Throwable th) {
        this(str, false, null, null);
        initCause(th);
    }
}
