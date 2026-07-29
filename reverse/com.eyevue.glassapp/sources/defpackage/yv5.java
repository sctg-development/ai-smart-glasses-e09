package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class yv5 {

    @dza
    public static final gm6<Object, Object> a = new gm6() { // from class: wv5
        @Override // defpackage.gm6
        public final Object invoke(Object obj) {
            return yv5.defaultKeySelector$lambda$0$FlowKt__DistinctKt(obj);
        }
    };

    @dza
    public static final wm6<Object, Object, Boolean> b = new wm6() { // from class: xv5
        @Override // defpackage.wm6
        public final Object invoke(Object obj, Object obj2) {
            return Boolean.valueOf(t08.areEqual(obj, obj2));
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object defaultKeySelector$lambda$0$FlowKt__DistinctKt(Object obj) {
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @dza
    public static final <T> iu5<T> distinctUntilChanged(@dza iu5<? extends T> iu5Var) {
        return iu5Var instanceof eff ? iu5Var : distinctUntilChangedBy$FlowKt__DistinctKt(iu5Var, a, b);
    }

    @dza
    public static final <T, K> iu5<T> distinctUntilChangedBy(@dza iu5<? extends T> iu5Var, @dza gm6<? super T, ? extends K> gm6Var) {
        return distinctUntilChangedBy$FlowKt__DistinctKt(iu5Var, gm6Var, b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final <T> iu5<T> distinctUntilChangedBy$FlowKt__DistinctKt(iu5<? extends T> iu5Var, gm6<? super T, ? extends Object> gm6Var, wm6<Object, Object, Boolean> wm6Var) {
        if (iu5Var instanceof y94) {
            y94 y94Var = (y94) iu5Var;
            if (y94Var.b == gm6Var && y94Var.c == wm6Var) {
                return iu5Var;
            }
        }
        return new y94(iu5Var, gm6Var, wm6Var);
    }

    @dza
    public static final <T> iu5<T> distinctUntilChanged(@dza iu5<? extends T> iu5Var, @dza wm6<? super T, ? super T, Boolean> wm6Var) {
        gm6<Object, Object> gm6Var = a;
        t08.checkNotNull(wm6Var, "null cannot be cast to non-null type kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Boolean>");
        return distinctUntilChangedBy$FlowKt__DistinctKt(iu5Var, gm6Var, (wm6) kug.beforeCheckcastToFunctionOfArity(wm6Var, 2));
    }
}
