package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
@d17
@np4
public class t3f<R, C, V> extends em7<R, C, V> {
    public final R c;
    public final C d;
    public final V e;

    public t3f(R r, C c, V v) {
        this.c = (R) bqc.checkNotNull(r);
        this.d = (C) bqc.checkNotNull(c);
        this.e = (V) bqc.checkNotNull(v);
    }

    @Override // defpackage.em7, defpackage.k5
    /* JADX INFO: renamed from: h */
    public ml7<lvf.a<R, C, V>> b() {
        return ml7.of(em7.f(this.c, this.d, this.e));
    }

    @Override // defpackage.em7, defpackage.k5
    /* JADX INFO: renamed from: i */
    public gk7<V> c() {
        return ml7.of(this.e);
    }

    @Override // defpackage.lvf
    public int size() {
        return 1;
    }

    @Override // defpackage.em7
    @g17
    @i48
    public Object writeReplace() {
        return em7.b.a(this, new int[]{0}, new int[]{0});
    }

    @Override // defpackage.em7, defpackage.lvf
    public uk7<R, V> column(C columnKey) {
        bqc.checkNotNull(columnKey);
        return containsColumn(columnKey) ? uk7.of(this.c, (Object) this.e) : uk7.of();
    }

    @Override // defpackage.em7, defpackage.lvf
    public uk7<C, Map<R, V>> columnMap() {
        return uk7.of(this.d, uk7.of(this.c, (Object) this.e));
    }

    @Override // defpackage.em7, defpackage.lvf
    public uk7<R, Map<C, V>> rowMap() {
        return uk7.of(this.c, uk7.of(this.d, (Object) this.e));
    }

    public t3f(lvf.a<R, C, V> cell) {
        this(cell.getRowKey(), cell.getColumnKey(), cell.getValue());
    }
}
