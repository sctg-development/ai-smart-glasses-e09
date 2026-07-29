package defpackage;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public class hh {
    public static final long g = -1;
    public final long a;
    public final int b;
    public final List<gld> c;
    public final List<k04> d;
    public final List<k04> e;
    public final List<k04> f;

    public hh(long j, int i, List<gld> list, List<k04> list2, List<k04> list3, List<k04> list4) {
        this.a = j;
        this.b = i;
        this.c = Collections.unmodifiableList(list);
        this.d = Collections.unmodifiableList(list2);
        this.e = Collections.unmodifiableList(list3);
        this.f = Collections.unmodifiableList(list4);
    }
}
