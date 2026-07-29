package defpackage;

import java.util.Collections;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
@d17
@vp4
public final class q<T> extends cqb<T> {
    public static final q<Object> a = new q<>();
    private static final long serialVersionUID = 0;

    private q() {
    }

    public static <T> cqb<T> a() {
        return a;
    }

    private Object readResolve() {
        return a;
    }

    @Override // defpackage.cqb
    public Set<T> asSet() {
        return Collections.emptySet();
    }

    @Override // defpackage.cqb
    public boolean equals(@tv1 Object object) {
        return object == this;
    }

    @Override // defpackage.cqb
    public T get() {
        throw new IllegalStateException("Optional.get() cannot be called on an absent value");
    }

    @Override // defpackage.cqb
    public int hashCode() {
        return 2040732332;
    }

    @Override // defpackage.cqb
    public boolean isPresent() {
        return false;
    }

    @Override // defpackage.cqb
    public T or(T t) {
        return (T) bqc.checkNotNull(t, "use Optional.orNull() instead of Optional.or(null)");
    }

    @Override // defpackage.cqb
    @tv1
    public T orNull() {
        return null;
    }

    @Override // defpackage.cqb
    public String toString() {
        return "Optional.absent()";
    }

    @Override // defpackage.cqb
    public <V> cqb<V> transform(bn6<? super T, V> function) {
        bqc.checkNotNull(function);
        return cqb.absent();
    }

    @Override // defpackage.cqb
    public cqb<T> or(cqb<? extends T> secondChoice) {
        return (cqb) bqc.checkNotNull(secondChoice);
    }

    @Override // defpackage.cqb
    public T or(qqf<? extends T> qqfVar) {
        return (T) bqc.checkNotNull(qqfVar.get(), "use Optional.orNull() instead of a Supplier that returns null");
    }
}
