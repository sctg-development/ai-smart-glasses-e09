package defpackage;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public class xo7 extends Exception {
    private static final long serialVersionUID = 1;
    public final List<Throwable> a;

    public xo7(List<Throwable> list) {
        this.a = list;
    }

    public List<Throwable> getCauses() {
        return this.a;
    }

    public xo7(Throwable... thArr) {
        this((List<Throwable>) Arrays.asList(thArr));
    }

    public xo7(String str) {
        this(new Exception(str));
    }
}
