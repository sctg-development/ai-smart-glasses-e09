package defpackage;

import java.util.Collections;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
@d17
@vp4
public final class tsc<T> extends cqb<T> {
    private static final long serialVersionUID = 0;
    public final T a;

    public tsc(T reference) {
        this.a = reference;
    }

    @Override // defpackage.cqb
    public Set<T> asSet() {
        return Collections.singleton(this.a);
    }

    @Override // defpackage.cqb
    public boolean equals(@tv1 Object object) {
        if (object instanceof tsc) {
            return this.a.equals(((tsc) object).a);
        }
        return false;
    }

    @Override // defpackage.cqb
    public T get() {
        return this.a;
    }

    @Override // defpackage.cqb
    public int hashCode() {
        return this.a.hashCode() + 1502476572;
    }

    @Override // defpackage.cqb
    public boolean isPresent() {
        return true;
    }

    @Override // defpackage.cqb
    public T or(T defaultValue) {
        bqc.checkNotNull(defaultValue, "use Optional.orNull() instead of Optional.or(null)");
        return this.a;
    }

    @Override // defpackage.cqb
    public T orNull() {
        return this.a;
    }

    @Override // defpackage.cqb
    public String toString() {
        return "Optional.of(" + this.a + wja.d;
    }

    @Override // defpackage.cqb
    public <V> cqb<V> transform(bn6<? super T, V> bn6Var) {
        return new tsc(bqc.checkNotNull(bn6Var.apply(this.a), "the Function passed to Optional.transform() must not return null."));
    }

    @Override // defpackage.cqb
    public cqb<T> or(cqb<? extends T> secondChoice) {
        bqc.checkNotNull(secondChoice);
        return this;
    }

    @Override // defpackage.cqb
    public T or(qqf<? extends T> supplier) {
        bqc.checkNotNull(supplier);
        return this.a;
    }
}
