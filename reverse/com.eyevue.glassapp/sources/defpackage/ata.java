package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
@d17(serializable = true)
@np4
public final class ata extends wqb<Comparable<?>> implements Serializable {
    public static final ata e = new ata();
    private static final long serialVersionUID = 0;

    @tv1
    @jm8
    public transient wqb<Comparable<?>> c;

    @tv1
    @jm8
    public transient wqb<Comparable<?>> d;

    private ata() {
    }

    private Object readResolve() {
        return e;
    }

    @Override // defpackage.wqb
    public <S extends Comparable<?>> wqb<S> nullsFirst() {
        wqb<S> wqbVar = (wqb<S>) this.c;
        if (wqbVar != null) {
            return wqbVar;
        }
        wqb<S> wqbVarNullsFirst = super.nullsFirst();
        this.c = wqbVarNullsFirst;
        return wqbVarNullsFirst;
    }

    @Override // defpackage.wqb
    public <S extends Comparable<?>> wqb<S> nullsLast() {
        wqb<S> wqbVar = (wqb<S>) this.d;
        if (wqbVar != null) {
            return wqbVar;
        }
        wqb<S> wqbVarNullsLast = super.nullsLast();
        this.d = wqbVarNullsLast;
        return wqbVarNullsLast;
    }

    @Override // defpackage.wqb
    public <S extends Comparable<?>> wqb<S> reverse() {
        return brd.c;
    }

    public String toString() {
        return "Ordering.natural()";
    }

    @Override // defpackage.wqb, java.util.Comparator
    public int compare(Comparable<?> left, Comparable<?> right) {
        bqc.checkNotNull(left);
        bqc.checkNotNull(right);
        return left.compareTo(right);
    }
}
