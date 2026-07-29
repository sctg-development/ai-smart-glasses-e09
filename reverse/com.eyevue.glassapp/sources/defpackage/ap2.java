package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 2)
public final class ap2<T> implements pah<T> {
    public static final int b = 0;

    @dza
    public final gm6<rn2, T> a;

    /* JADX WARN: Multi-variable type inference failed */
    public ap2(@dza gm6<? super rn2, ? extends T> gm6Var) {
        this.a = gm6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ap2 copy$default(ap2 ap2Var, gm6 gm6Var, int i, Object obj) {
        if ((i & 1) != 0) {
            gm6Var = ap2Var.a;
        }
        return ap2Var.copy(gm6Var);
    }

    @dza
    public final gm6<rn2, T> component1() {
        return this.a;
    }

    @dza
    public final ap2<T> copy(@dza gm6<? super rn2, ? extends T> gm6Var) {
        return new ap2<>(gm6Var);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ap2) && t08.areEqual(this.a, ((ap2) obj).a);
    }

    @dza
    public final gm6<rn2, T> getCompute() {
        return this.a;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @Override // defpackage.pah
    public T readValue(@dza r9c r9cVar) {
        return this.a.invoke(r9cVar);
    }

    @Override // defpackage.pah
    @dza
    public yzc<T> toProvided(@dza qn2<T> qn2Var) {
        return new yzc<>(qn2Var, null, false, null, null, this.a, false);
    }

    @dza
    public String toString() {
        return "ComputedValueHolder(compute=" + this.a + ')';
    }
}
