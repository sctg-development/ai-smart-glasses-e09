package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 2)
public final class ym4<T> implements pah<T> {
    public static final int b = 0;

    @dza
    public final jqa<T> a;

    public ym4(@dza jqa<T> jqaVar) {
        this.a = jqaVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ym4 copy$default(ym4 ym4Var, jqa jqaVar, int i, Object obj) {
        if ((i & 1) != 0) {
            jqaVar = ym4Var.a;
        }
        return ym4Var.copy(jqaVar);
    }

    @dza
    public final jqa<T> component1() {
        return this.a;
    }

    @dza
    public final ym4<T> copy(@dza jqa<T> jqaVar) {
        return new ym4<>(jqaVar);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ym4) && t08.areEqual(this.a, ((ym4) obj).a);
    }

    @dza
    public final jqa<T> getState() {
        return this.a;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @Override // defpackage.pah
    public T readValue(@dza r9c r9cVar) {
        return this.a.getValue();
    }

    @Override // defpackage.pah
    @dza
    public yzc<T> toProvided(@dza qn2<T> qn2Var) {
        return new yzc<>(qn2Var, null, false, null, this.a, null, true);
    }

    @dza
    public String toString() {
        return "DynamicValueHolder(state=" + this.a + ')';
    }
}
