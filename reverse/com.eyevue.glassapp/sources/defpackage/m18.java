package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@qp4
public final class m18<E> extends lh6<E> {
    public final qqf<Boolean> a;
    public final Set<E> b;
    public final qqf<String> c;

    private m18(Set<E> delegate, qqf<Boolean> validator, qqf<String> errorMessage) {
        this.b = delegate;
        this.a = validator;
        this.c = errorMessage;
    }

    public static final <E> m18<E> of(Set<E> delegate, qqf<Boolean> validator, qqf<String> errorMessage) {
        return new m18<>((Set) bqc.checkNotNull(delegate), (qqf) bqc.checkNotNull(validator), (qqf) bqc.checkNotNull(errorMessage));
    }

    private void validate() {
        if (!this.a.get().booleanValue()) {
            throw new IllegalStateException(this.c.get());
        }
    }

    @Override // defpackage.lh6, java.util.Collection, java.util.Set
    public int hashCode() {
        return this.b.hashCode();
    }

    @Override // defpackage.lh6, defpackage.pf6, defpackage.ch6
    public Set<E> m() {
        validate();
        return this.b;
    }
}
