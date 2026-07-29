package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class ugf<T> implements pah<T> {
    public static final int b = 0;
    public final T a;

    public ugf(T t) {
        this.a = t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ugf copy$default(ugf ugfVar, Object obj, int i, Object obj2) {
        if ((i & 1) != 0) {
            obj = ugfVar.a;
        }
        return ugfVar.copy(obj);
    }

    public final T component1() {
        return this.a;
    }

    @dza
    public final ugf<T> copy(T t) {
        return new ugf<>(t);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ugf) && t08.areEqual(this.a, ((ugf) obj).a);
    }

    public final T getValue() {
        return this.a;
    }

    public int hashCode() {
        T t = this.a;
        if (t == null) {
            return 0;
        }
        return t.hashCode();
    }

    @Override // defpackage.pah
    public T readValue(@dza r9c r9cVar) {
        return this.a;
    }

    @Override // defpackage.pah
    @dza
    public yzc<T> toProvided(@dza qn2<T> qn2Var) {
        T t = this.a;
        return new yzc<>(qn2Var, t, t == null, null, null, null, false);
    }

    @dza
    public String toString() {
        return "StaticValueHolder(value=" + this.a + ')';
    }
}
