package defpackage;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ho0<V, O> implements jx<V, O> {
    public final List<pf8<V>> a;

    public ho0(V v) {
        this(Collections.singletonList(new pf8(v)));
    }

    @Override // defpackage.jx
    public List<pf8<V>> getKeyframes() {
        return this.a;
    }

    @Override // defpackage.jx
    public boolean isStatic() {
        if (this.a.isEmpty()) {
            return true;
        }
        return this.a.size() == 1 && this.a.get(0).isStatic();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.a.isEmpty()) {
            sb.append("values=");
            sb.append(Arrays.toString(this.a.toArray()));
        }
        return sb.toString();
    }

    public ho0(List<pf8<V>> list) {
        this.a = list;
    }
}
