package defpackage;

/* JADX INFO: loaded from: classes.dex */
@edf
public abstract class uzc<T> extends qn2<T> {
    public static final int c = 0;

    public uzc(@dza dm6<? extends T> dm6Var) {
        super(dm6Var, null);
    }

    private final pah<T> valueHolderOf(yzc<T> yzcVar) {
        if (!yzcVar.isDynamic$runtime_release()) {
            if (yzcVar.getCompute$runtime_release() != null) {
                return new ap2(yzcVar.getCompute$runtime_release());
            }
            return yzcVar.getState$runtime_release() != null ? new ym4(yzcVar.getState$runtime_release()) : new ugf(yzcVar.getEffectiveValue$runtime_release());
        }
        jqa<T> state$runtime_release = yzcVar.getState$runtime_release();
        if (state$runtime_release == null) {
            T value = yzcVar.getValue();
            h7f<T> mutationPolicy$runtime_release = yzcVar.getMutationPolicy$runtime_release();
            if (mutationPolicy$runtime_release == null) {
                mutationPolicy$runtime_release = j7f.structuralEqualityPolicy();
            }
            state$runtime_release = j7f.mutableStateOf(value, mutationPolicy$runtime_release);
        }
        return new ym4(state$runtime_release);
    }

    @dza
    public abstract yzc<T> defaultProvidedValue$runtime_release(T t);

    @dza
    public final yzc<T> provides(T t) {
        return defaultProvidedValue$runtime_release(t);
    }

    @dza
    public final yzc<T> providesComputed(@dza gm6<? super rn2, ? extends T> gm6Var) {
        return new yzc<>(this, null, false, null, null, gm6Var, false);
    }

    @dza
    public final yzc<T> providesDefault(T t) {
        return defaultProvidedValue$runtime_release(t).ifNotAlreadyProvided$runtime_release();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0034 A[PHI: r5
      0x0034: PHI (r5v2 java.lang.Object) = (r5v5 java.lang.Object), (r5v6 java.lang.Object) binds: [B:17:0x0044, B:12:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.qn2
    @dza
    public pah<T> updatedStateOf$runtime_release(@dza yzc<T> yzcVar, @k1b pah<T> pahVar) {
        ap2 ap2Var;
        ugf ugfVar;
        ym4 ym4Var = null;
        if (pahVar instanceof ym4) {
            if (yzcVar.isDynamic$runtime_release()) {
                ym4Var = (ym4) pahVar;
                ym4Var.getState().setValue(yzcVar.getEffectiveValue$runtime_release());
            }
        } else if (pahVar instanceof ugf) {
            if (yzcVar.isStatic$runtime_release()) {
                ugfVar = (ugf) pahVar;
                if (t08.areEqual(yzcVar.getEffectiveValue$runtime_release(), ugfVar.getValue())) {
                    Object obj = ap2Var;
                    obj = ugfVar;
                    ym4Var = (pah<T>) obj;
                }
            }
        } else if (pahVar instanceof ap2) {
            ap2Var = (ap2) pahVar;
            if (yzcVar.getCompute$runtime_release() == ap2Var.getCompute()) {
                Object obj2 = ap2Var;
                obj2 = ugfVar;
                ym4Var = (pah<T>) obj2;
            }
        }
        return ym4Var == null ? valueHolderOf(yzcVar) : ym4Var;
    }
}
