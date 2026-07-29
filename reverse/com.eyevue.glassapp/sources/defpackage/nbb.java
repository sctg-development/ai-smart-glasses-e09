package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public abstract class nbb<V> implements y8d<Object, V> {
    public V a;

    public nbb(V v) {
        this.a = v;
    }

    public void a(@dza pc8<?> pc8Var, V v, V v2) {
        t08.checkNotNullParameter(pc8Var, "property");
    }

    public boolean b(@dza pc8<?> pc8Var, V v, V v2) {
        t08.checkNotNullParameter(pc8Var, "property");
        return true;
    }

    @Override // defpackage.y8d, defpackage.s8d
    public V getValue(@k1b Object obj, @dza pc8<?> pc8Var) {
        t08.checkNotNullParameter(pc8Var, "property");
        return this.a;
    }

    @Override // defpackage.y8d
    public void setValue(@k1b Object obj, @dza pc8<?> pc8Var, V v) {
        t08.checkNotNullParameter(pc8Var, "property");
        V v2 = this.a;
        if (b(pc8Var, v2, v)) {
            this.a = v;
            a(pc8Var, v2, v);
        }
    }

    @dza
    public String toString() {
        return "ObservableProperty(value=" + this.a + ')';
    }
}
