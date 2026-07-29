package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nComposables.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,488:1\n1223#2,6:489\n1223#2,6:495\n1223#2,6:501\n1223#2,6:507\n1223#2,6:513\n*S KotlinDebug\n*F\n+ 1 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n*L\n25#1:489,6\n37#1:495,6\n51#1:501,6\n69#1:507,6\n89#1:513,6\n*E\n"})
public final class nl2 {
    @rk2
    public static final /* synthetic */ <T, E extends l40<?>> void ComposeNode(dm6<? extends T> dm6Var, gm6<? super j5h<T>, u1h> gm6Var, jm2 jm2Var, int i) {
        l40<?> applier = jm2Var.getApplier();
        t08.reifiedOperationMarker(3, b15.S4);
        if (applier == null) {
            invalidApplier();
        }
        jm2Var.startNode();
        if (jm2Var.getInserting()) {
            jm2Var.createNode(dm6Var);
        } else {
            jm2Var.useNode();
        }
        gm6Var.invoke(j5h.m2419boximpl(j5h.m2420constructorimpl(jm2Var)));
        jm2Var.endNode();
    }

    @rk2
    public static final /* synthetic */ <T, E extends l40<?>> void ReusableComposeNode(dm6<? extends T> dm6Var, gm6<? super j5h<T>, u1h> gm6Var, jm2 jm2Var, int i) {
        l40<?> applier = jm2Var.getApplier();
        t08.reifiedOperationMarker(3, b15.S4);
        if (applier == null) {
            invalidApplier();
        }
        jm2Var.startReusableNode();
        if (jm2Var.getInserting()) {
            jm2Var.createNode(dm6Var);
        } else {
            jm2Var.useNode();
        }
        gm6Var.invoke(j5h.m2419boximpl(j5h.m2420constructorimpl(jm2Var)));
        jm2Var.endNode();
    }

    @rk2
    public static final void ReusableContent(@k1b Object obj, @dza wm6<? super jm2, ? super Integer, u1h> wm6Var, @k1b jm2 jm2Var, int i) {
        jm2Var.startReusableGroup(qm2.q, obj);
        wm6Var.invoke(jm2Var, Integer.valueOf((i >> 3) & 14));
        jm2Var.endReusableGroup();
    }

    @sk2(scheme = "[0[0]]")
    @rk2
    public static final void ReusableContentHost(boolean z, @dza wm6<? super jm2, ? super Integer, u1h> wm6Var, @k1b jm2 jm2Var, int i) {
        jm2Var.startReusableGroup(qm2.q, Boolean.valueOf(z));
        boolean zChanged = jm2Var.changed(z);
        jm2Var.startReplaceGroup(-869707859);
        if (z) {
            wm6Var.invoke(jm2Var, Integer.valueOf((i >> 3) & 14));
        } else {
            jm2Var.deactivateToEndGroup(zChanged);
        }
        jm2Var.endReplaceGroup();
        jm2Var.endReusableGroup();
    }

    @q8d
    @dza
    @rk2
    @fb8(name = "getCurrentComposer")
    public static final jm2 getCurrentComposer(@k1b jm2 jm2Var, int i) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-554250212, i, -1, "androidx.compose.runtime.<get-currentComposer> (Composables.kt:187)");
        }
        throw new bza("Implemented as an intrinsic");
    }

    @fb8(name = "getCurrentCompositeKeyHash")
    @rk2
    public static final int getCurrentCompositeKeyHash(@k1b jm2 jm2Var, int i) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(524444915, i, -1, "androidx.compose.runtime.<get-currentCompositeKeyHash> (Composables.kt:228)");
        }
        int compoundKeyHash = jm2Var.getCompoundKeyHash();
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return compoundKeyHash;
    }

    @fb8(name = "getCurrentCompositionLocalContext")
    @dza
    @rk2
    public static final un2 getCurrentCompositionLocalContext(@k1b jm2 jm2Var, int i) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-43352356, i, -1, "androidx.compose.runtime.<get-currentCompositionLocalContext> (Composables.kt:211)");
        }
        un2 un2Var = new un2(jm2Var.buildContext().getCompositionLocalScope$runtime_release());
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return un2Var;
    }

    public static /* synthetic */ void getCurrentCompositionLocalContext$annotations() {
    }

    @q8d
    @dza
    @rk2
    @fb8(name = "getCurrentRecomposeScope")
    public static final mad getCurrentRecomposeScope(@k1b jm2 jm2Var, int i) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(394957799, i, -1, "androidx.compose.runtime.<get-currentRecomposeScope> (Composables.kt:196)");
        }
        mad recomposeScope = jm2Var.getRecomposeScope();
        if (recomposeScope == null) {
            throw new IllegalStateException("no recompose scope found");
        }
        jm2Var.recordUsed(recomposeScope);
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return recomposeScope;
    }

    @o1d
    public static final void invalidApplier() {
        throw new IllegalStateException("Invalid applier");
    }

    @sk2(scheme = "[0[0]]")
    @rk2
    public static final <T> T key(@dza Object[] objArr, @dza wm6<? super jm2, ? super Integer, ? extends T> wm6Var, @k1b jm2 jm2Var, int i) {
        return wm6Var.invoke(jm2Var, Integer.valueOf((i >> 3) & 14));
    }

    @rk2
    public static final <T> T remember(@k1b Object obj, @dza dm6<? extends T> dm6Var, @k1b jm2 jm2Var, int i) {
        boolean zChanged = jm2Var.changed(obj);
        T t = (T) jm2Var.rememberedValue();
        if (!zChanged && t != jm2.a.getEmpty()) {
            return t;
        }
        T tInvoke = dm6Var.invoke();
        jm2Var.updateRememberedValue(tInvoke);
        return tInvoke;
    }

    @dza
    @rk2
    public static final jn2 rememberCompositionContext(@k1b jm2 jm2Var, int i) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-1165786124, i, -1, "androidx.compose.runtime.rememberCompositionContext (Composables.kt:484)");
        }
        jn2 jn2VarBuildContext = jm2Var.buildContext();
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return jn2VarBuildContext;
    }

    @rk2
    public static final <T> T remember(@k1b Object obj, @k1b Object obj2, @dza dm6<? extends T> dm6Var, @k1b jm2 jm2Var, int i) {
        boolean zChanged = jm2Var.changed(obj) | jm2Var.changed(obj2);
        T t = (T) jm2Var.rememberedValue();
        if (!zChanged && t != jm2.a.getEmpty()) {
            return t;
        }
        T tInvoke = dm6Var.invoke();
        jm2Var.updateRememberedValue(tInvoke);
        return tInvoke;
    }

    @sk2(scheme = "[0[0]]")
    @rk2
    public static final /* synthetic */ <T, E extends l40<?>> void ComposeNode(dm6<? extends T> dm6Var, gm6<? super j5h<T>, u1h> gm6Var, wm6<? super jm2, ? super Integer, u1h> wm6Var, jm2 jm2Var, int i) {
        l40<?> applier = jm2Var.getApplier();
        t08.reifiedOperationMarker(3, b15.S4);
        if (applier == null) {
            invalidApplier();
        }
        jm2Var.startNode();
        if (jm2Var.getInserting()) {
            jm2Var.createNode(dm6Var);
        } else {
            jm2Var.useNode();
        }
        gm6Var.invoke(j5h.m2419boximpl(j5h.m2420constructorimpl(jm2Var)));
        wm6Var.invoke(jm2Var, Integer.valueOf((i >> 6) & 14));
        jm2Var.endNode();
    }

    @sk2(scheme = "[0[0]]")
    @rk2
    public static final /* synthetic */ <T, E extends l40<?>> void ReusableComposeNode(dm6<? extends T> dm6Var, gm6<? super j5h<T>, u1h> gm6Var, wm6<? super jm2, ? super Integer, u1h> wm6Var, jm2 jm2Var, int i) {
        l40<?> applier = jm2Var.getApplier();
        t08.reifiedOperationMarker(3, b15.S4);
        if (applier == null) {
            invalidApplier();
        }
        jm2Var.startReusableNode();
        if (jm2Var.getInserting()) {
            jm2Var.createNode(dm6Var);
        } else {
            jm2Var.useNode();
        }
        gm6Var.invoke(j5h.m2419boximpl(j5h.m2420constructorimpl(jm2Var)));
        wm6Var.invoke(jm2Var, Integer.valueOf((i >> 6) & 14));
        jm2Var.endNode();
    }

    @rk2
    public static final <T> T remember(@k1b Object obj, @k1b Object obj2, @k1b Object obj3, @dza dm6<? extends T> dm6Var, @k1b jm2 jm2Var, int i) {
        boolean zChanged = jm2Var.changed(obj) | jm2Var.changed(obj2) | jm2Var.changed(obj3);
        T t = (T) jm2Var.rememberedValue();
        if (!zChanged && t != jm2.a.getEmpty()) {
            return t;
        }
        T tInvoke = dm6Var.invoke();
        jm2Var.updateRememberedValue(tInvoke);
        return tInvoke;
    }

    @sk2(scheme = "[0[0][0]]")
    @rk2
    public static final /* synthetic */ <T, E extends l40<?>> void ComposeNode(dm6<? extends T> dm6Var, gm6<? super j5h<T>, u1h> gm6Var, an6<? super n4f<T>, ? super jm2, ? super Integer, u1h> an6Var, wm6<? super jm2, ? super Integer, u1h> wm6Var, jm2 jm2Var, int i) {
        l40<?> applier = jm2Var.getApplier();
        t08.reifiedOperationMarker(3, b15.S4);
        if (applier == null) {
            invalidApplier();
        }
        jm2Var.startNode();
        if (jm2Var.getInserting()) {
            jm2Var.createNode(dm6Var);
        } else {
            jm2Var.useNode();
        }
        gm6Var.invoke(j5h.m2419boximpl(j5h.m2420constructorimpl(jm2Var)));
        an6Var.invoke(n4f.m3356boximpl(n4f.m3357constructorimpl(jm2Var)), jm2Var, Integer.valueOf((i >> 3) & 112));
        jm2Var.startReplaceableGroup(2058660585);
        wm6Var.invoke(jm2Var, Integer.valueOf((i >> 9) & 14));
        jm2Var.endReplaceableGroup();
        jm2Var.endNode();
    }

    @sk2(scheme = "[0[0][0]]")
    @rk2
    public static final /* synthetic */ <T, E extends l40<?>> void ReusableComposeNode(dm6<? extends T> dm6Var, gm6<? super j5h<T>, u1h> gm6Var, an6<? super n4f<T>, ? super jm2, ? super Integer, u1h> an6Var, wm6<? super jm2, ? super Integer, u1h> wm6Var, jm2 jm2Var, int i) {
        l40<?> applier = jm2Var.getApplier();
        t08.reifiedOperationMarker(3, b15.S4);
        if (applier == null) {
            invalidApplier();
        }
        jm2Var.startReusableNode();
        if (jm2Var.getInserting()) {
            jm2Var.createNode(dm6Var);
        } else {
            jm2Var.useNode();
        }
        gm6Var.invoke(j5h.m2419boximpl(j5h.m2420constructorimpl(jm2Var)));
        an6Var.invoke(n4f.m3356boximpl(n4f.m3357constructorimpl(jm2Var)), jm2Var, Integer.valueOf((i >> 3) & 112));
        jm2Var.startReplaceableGroup(2058660585);
        wm6Var.invoke(jm2Var, Integer.valueOf((i >> 9) & 14));
        jm2Var.endReplaceableGroup();
        jm2Var.endNode();
    }

    @rk2
    public static final <T> T remember(@dza Object[] objArr, @dza dm6<? extends T> dm6Var, @k1b jm2 jm2Var, int i) {
        boolean zChanged = false;
        for (Object obj : objArr) {
            zChanged |= jm2Var.changed(obj);
        }
        T t = (T) jm2Var.rememberedValue();
        if (!zChanged && t != jm2.a.getEmpty()) {
            return t;
        }
        T tInvoke = dm6Var.invoke();
        jm2Var.updateRememberedValue(tInvoke);
        return tInvoke;
    }

    @rk2
    public static final <T> T remember(@dza dm6<? extends T> dm6Var, @k1b jm2 jm2Var, int i) {
        T t = (T) jm2Var.rememberedValue();
        if (t != jm2.a.getEmpty()) {
            return t;
        }
        T tInvoke = dm6Var.invoke();
        jm2Var.updateRememberedValue(tInvoke);
        return tInvoke;
    }
}
