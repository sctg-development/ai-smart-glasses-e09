package defpackage;

import android.os.Bundle;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class xgg {
    public static final String c = x8h.intToStringMaxRadix(0);
    public static final String d = x8h.intToStringMaxRadix(1);
    public final lgg a;
    public final qk7<Integer> b;

    public xgg(lgg lggVar, int i) {
        this(lggVar, qk7.of(Integer.valueOf(i)));
    }

    @f4h
    public static xgg fromBundle(Bundle bundle) {
        return new xgg(lgg.fromBundle((Bundle) r80.checkNotNull(bundle.getBundle(c))), y08.asList((int[]) r80.checkNotNull(bundle.getIntArray(d))));
    }

    public boolean equals(@l1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || xgg.class != obj.getClass()) {
            return false;
        }
        xgg xggVar = (xgg) obj;
        return this.a.equals(xggVar.a) && this.b.equals(xggVar.b);
    }

    public int getType() {
        return this.a.c;
    }

    public int hashCode() {
        return this.a.hashCode() + (this.b.hashCode() * 31);
    }

    @f4h
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putBundle(c, this.a.toBundle());
        bundle.putIntArray(d, y08.toArray(this.b));
        return bundle;
    }

    public xgg(lgg lggVar, List<Integer> list) {
        if (!list.isEmpty() && (((Integer) Collections.min(list)).intValue() < 0 || ((Integer) Collections.max(list)).intValue() >= lggVar.a)) {
            throw new IndexOutOfBoundsException();
        }
        this.a = lggVar;
        this.b = qk7.copyOf((Collection) list);
    }
}
