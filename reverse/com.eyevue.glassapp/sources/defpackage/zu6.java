package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
@ex7
public final class zu6 {
    public static List<s12> a;
    public static List<lke> b;
    public static List<xke.a> c;
    public static boolean d;
    public static boolean e;

    private zu6() {
    }

    public static synchronized List<s12> a() {
        e = true;
        return a;
    }

    public static synchronized List<lke> b() {
        e = true;
        return b;
    }

    public static synchronized List<xke.a> c() {
        e = true;
        return c;
    }

    public static synchronized void d(List<s12> list, List<lke> list2, List<xke.a> list3) {
        if (e) {
            throw new IllegalStateException("Set cannot be called after any get call");
        }
        if (d) {
            throw new IllegalStateException("Global interceptors and tracers are already set");
        }
        bqc.checkNotNull(list);
        bqc.checkNotNull(list2);
        bqc.checkNotNull(list3);
        a = Collections.unmodifiableList(new ArrayList(list));
        b = Collections.unmodifiableList(new ArrayList(list2));
        c = Collections.unmodifiableList(new ArrayList(list3));
        d = true;
    }
}
