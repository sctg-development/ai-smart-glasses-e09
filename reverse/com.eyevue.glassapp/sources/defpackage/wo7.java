package defpackage;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class wo7 extends Exception {
    private static final long serialVersionUID = 1;
    public final List<Throwable> a;

    public wo7(List<Throwable> list) {
        this.a = list;
    }

    public List<Throwable> getCauses() {
        return this.a;
    }

    public wo7(Throwable th) {
        this((List<Throwable>) Arrays.asList(th));
    }

    public wo7(String str) {
        this(new Exception(str));
    }
}
