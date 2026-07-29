package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class on2 {

    @dza
    public static final Object a = new Object();

    @dza
    public static final eo2<nn2> b = new a();

    public static final class a implements eo2<nn2> {
    }

    @dza
    public static final in2 Composition(@dza l40<?> l40Var, @dza jn2 jn2Var) {
        return new nn2(jn2Var, l40Var, null, 4, null);
    }

    @c0g
    @dza
    public static final nz2 ControlledComposition(@dza l40<?> l40Var, @dza jn2 jn2Var) {
        return new nn2(jn2Var, l40Var, null, 4, null);
    }

    @dza
    public static final yqd ReusableComposition(@dza l40<?> l40Var, @dza jn2 jn2Var) {
        return new nn2(jn2Var, l40Var, null, 4, null);
    }

    @dza
    public static final eo2<nn2> getCompositionImplServiceKey() {
        return b;
    }

    @k1b
    public static final <T> T getCompositionService(@dza in2 in2Var, @dza eo2<T> eo2Var) {
        fo2 fo2Var = in2Var instanceof fo2 ? (fo2) in2Var : null;
        if (fo2Var != null) {
            return (T) fo2Var.getCompositionService(eo2Var);
        }
        return null;
    }

    @dza
    @m55
    public static final y03 getRecomposeCoroutineContext(@dza nz2 nz2Var) {
        y03 recomposeContext;
        nn2 nn2Var = nz2Var instanceof nn2 ? (nn2) nz2Var : null;
        return (nn2Var == null || (recomposeContext = nn2Var.getRecomposeContext()) == null) ? tr4.a : recomposeContext;
    }

    @m55
    public static /* synthetic */ void getRecomposeCoroutineContext$annotations(nz2 nz2Var) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T> void swap(List<T> list, int i, int i2) {
        T t = list.get(i);
        list.set(i, list.get(i2));
        list.set(i2, t);
    }

    @dza
    @m55
    public static final in2 Composition(@dza l40<?> l40Var, @dza jn2 jn2Var, @dza y03 y03Var) {
        return new nn2(jn2Var, l40Var, y03Var);
    }

    @c0g
    @dza
    @m55
    public static final nz2 ControlledComposition(@dza l40<?> l40Var, @dza jn2 jn2Var, @dza y03 y03Var) {
        return new nn2(jn2Var, l40Var, y03Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void swap(qoa qoaVar, int i, int i2) {
        int i3 = qoaVar.get(i);
        qoaVar.set(i, qoaVar.get(i2));
        qoaVar.set(i2, i3);
    }
}
