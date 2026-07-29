package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class d13 {

    @dza
    public static final String a = " @";

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [T, java.lang.Object] */
    private static final y03 foldCopies(y03 y03Var, y03 y03Var2, final boolean z) {
        boolean zHasCopyableElements = hasCopyableElements(y03Var);
        boolean zHasCopyableElements2 = hasCopyableElements(y03Var2);
        if (!zHasCopyableElements && !zHasCopyableElements2) {
            return y03Var.plus(y03Var2);
        }
        final gdd.h hVar = new gdd.h();
        hVar.a = y03Var2;
        tr4 tr4Var = tr4.a;
        y03 y03Var3 = (y03) y03Var.fold(tr4Var, new wm6() { // from class: b13
            @Override // defpackage.wm6
            public final Object invoke(Object obj, Object obj2) {
                return d13.foldCopies$lambda$1(hVar, z, (y03) obj, (y03.b) obj2);
            }
        });
        if (zHasCopyableElements2) {
            hVar.a = ((y03) hVar.a).fold(tr4Var, new wm6() { // from class: c13
                @Override // defpackage.wm6
                public final Object invoke(Object obj, Object obj2) {
                    return d13.foldCopies$lambda$2((y03) obj, (y03.b) obj2);
                }
            });
        }
        return y03Var3.plus((y03) hVar.a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r3v3, types: [T, y03] */
    public static final y03 foldCopies$lambda$1(gdd.h hVar, boolean z, y03 y03Var, y03.b bVar) {
        if (!(bVar instanceof a03)) {
            return y03Var.plus(bVar);
        }
        y03.b bVar2 = ((y03) hVar.a).get(bVar.getKey());
        if (bVar2 == null) {
            return y03Var.plus(z ? ((a03) bVar).copyForChild() : (a03) bVar);
        }
        hVar.a = ((y03) hVar.a).minusKey(bVar.getKey());
        return y03Var.plus(((a03) bVar).mergeForChild(bVar2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y03 foldCopies$lambda$2(y03 y03Var, y03.b bVar) {
        return bVar instanceof a03 ? y03Var.plus(((a03) bVar).copyForChild()) : y03Var.plus(bVar);
    }

    @k1b
    public static final String getCoroutineName(@dza y03 y03Var) {
        return null;
    }

    private static final boolean hasCopyableElements(y03 y03Var) {
        return ((Boolean) y03Var.fold(Boolean.FALSE, new wm6() { // from class: a13
            @Override // defpackage.wm6
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(d13.hasCopyableElements$lambda$0(((Boolean) obj).booleanValue(), (y03.b) obj2));
            }
        })).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean hasCopyableElements$lambda$0(boolean z, y03.b bVar) {
        return z || (bVar instanceof a03);
    }

    @q55
    @dza
    public static final y03 newCoroutineContext(@dza r13 r13Var, @dza y03 y03Var) {
        y03 y03VarFoldCopies = foldCopies(r13Var.getCoroutineContext(), y03Var, true);
        return (y03VarFoldCopies == g84.getDefault() || y03VarFoldCopies.get(yy2.s) != null) ? y03VarFoldCopies : y03VarFoldCopies.plus(g84.getDefault());
    }

    @k1b
    public static final x0h<?> undispatchedCompletion(@dza u13 u13Var) {
        while (!(u13Var instanceof a84) && (u13Var = u13Var.getCallerFrame()) != null) {
            if (u13Var instanceof x0h) {
                return (x0h) u13Var;
            }
        }
        return null;
    }

    @k1b
    public static final x0h<?> updateUndispatchedCompletion(@dza uy2<?> uy2Var, @dza y03 y03Var, @k1b Object obj) {
        if (!(uy2Var instanceof u13) || y03Var.get(z0h.a) == null) {
            return null;
        }
        x0h<?> x0hVarUndispatchedCompletion = undispatchedCompletion((u13) uy2Var);
        if (x0hVarUndispatchedCompletion != null) {
            x0hVarUndispatchedCompletion.saveThreadContext(y03Var, obj);
        }
        return x0hVarUndispatchedCompletion;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0022 A[DONT_GENERATE] */
    public static final <T> T withContinuationContext(@dza uy2<?> uy2Var, @k1b Object obj, @dza dm6<? extends T> dm6Var) {
        y03 context = uy2Var.getContext();
        Object objUpdateThreadContext = m8g.updateThreadContext(context, obj);
        x0h<?> x0hVarUpdateUndispatchedCompletion = objUpdateThreadContext != m8g.a ? updateUndispatchedCompletion(uy2Var, context, objUpdateThreadContext) : null;
        try {
            return dm6Var.invoke();
        } finally {
            wp7.finallyStart(1);
            if (x0hVarUpdateUndispatchedCompletion == null || x0hVarUpdateUndispatchedCompletion.clearThreadContext()) {
                m8g.restoreThreadContext(context, objUpdateThreadContext);
            }
            wp7.finallyEnd(1);
        }
    }

    public static final <T> T withCoroutineContext(@dza y03 y03Var, @k1b Object obj, @dza dm6<? extends T> dm6Var) {
        Object objUpdateThreadContext = m8g.updateThreadContext(y03Var, obj);
        try {
            return dm6Var.invoke();
        } finally {
            wp7.finallyStart(1);
            m8g.restoreThreadContext(y03Var, objUpdateThreadContext);
            wp7.finallyEnd(1);
        }
    }

    @sx7
    @dza
    public static final y03 newCoroutineContext(@dza y03 y03Var, @dza y03 y03Var2) {
        return !hasCopyableElements(y03Var2) ? y03Var.plus(y03Var2) : foldCopies(y03Var, y03Var2, false);
    }
}
