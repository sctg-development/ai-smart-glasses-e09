package defpackage;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public class w6c {

    @l1b
    public final String a;
    public final long b;
    public final List<hh> c;
    public final List<ry4> d;

    @l1b
    public final k04 e;

    public w6c(@l1b String str, long j, List<hh> list) {
        this(str, j, list, Collections.emptyList(), null);
    }

    public int getAdaptationSetIndex(int i) {
        int size = this.c.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (this.c.get(i2).b == i) {
                return i2;
            }
        }
        return -1;
    }

    public w6c(@l1b String str, long j, List<hh> list, List<ry4> list2) {
        this(str, j, list, list2, null);
    }

    public w6c(@l1b String str, long j, List<hh> list, List<ry4> list2, @l1b k04 k04Var) {
        this.a = str;
        this.b = j;
        this.c = Collections.unmodifiableList(list);
        this.d = Collections.unmodifiableList(list2);
        this.e = k04Var;
    }
}
