package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class eza<T> implements y8d<Object, T> {

    @k1b
    public T a;

    @Override // defpackage.y8d, defpackage.s8d
    @dza
    public T getValue(@k1b Object obj, @dza pc8<?> pc8Var) {
        t08.checkNotNullParameter(pc8Var, "property");
        T t = this.a;
        if (t != null) {
            return t;
        }
        throw new IllegalStateException("Property " + pc8Var.getName() + " should be initialized before get.");
    }

    @Override // defpackage.y8d
    public void setValue(@k1b Object obj, @dza pc8<?> pc8Var, @dza T t) {
        t08.checkNotNullParameter(pc8Var, "property");
        t08.checkNotNullParameter(t, "value");
        this.a = t;
    }

    @dza
    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("NotNullProperty(");
        if (this.a != null) {
            str = "value=" + this.a;
        } else {
            str = "value not initialized yet";
        }
        sb.append(str);
        sb.append(')');
        return sb.toString();
    }
}
