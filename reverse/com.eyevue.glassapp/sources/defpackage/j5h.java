package defpackage;

/* JADX INFO: loaded from: classes.dex */
@db8
public final class j5h<T> {

    @dza
    public final jm2 a;

    public static final class a extends ah8 implements wm6<T, u1h, u1h> {
        public final /* synthetic */ gm6<T, u1h> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(gm6<? super T, u1h> gm6Var) {
            super(2);
            this.a = gm6Var;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(Object obj, u1h u1hVar) {
            invoke2(obj, u1hVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(T t, @dza u1h u1hVar) {
            this.a.invoke(t);
        }
    }

    public static final class b extends ah8 implements wm6<T, u1h, u1h> {
        public final /* synthetic */ gm6<T, u1h> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(gm6<? super T, u1h> gm6Var) {
            super(2);
            this.a = gm6Var;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(Object obj, u1h u1hVar) {
            invoke2(obj, u1hVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(T t, @dza u1h u1hVar) {
            this.a.invoke(t);
        }
    }

    private /* synthetic */ j5h(jm2 jm2Var) {
        this.a = jm2Var;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ j5h m2419boximpl(jm2 jm2Var) {
        return new j5h(jm2Var);
    }

    @dza
    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static <T> jm2 m2420constructorimpl(@dza jm2 jm2Var) {
        return jm2Var;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m2421equalsimpl(jm2 jm2Var, Object obj) {
        return (obj instanceof j5h) && t08.areEqual(jm2Var, ((j5h) obj).m2431unboximpl());
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m2422equalsimpl0(jm2 jm2Var, jm2 jm2Var2) {
        return t08.areEqual(jm2Var, jm2Var2);
    }

    @o1d
    public static /* synthetic */ void getComposer$annotations() {
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m2423hashCodeimpl(jm2 jm2Var) {
        return jm2Var.hashCode();
    }

    /* JADX INFO: renamed from: init-impl, reason: not valid java name */
    public static final void m2424initimpl(jm2 jm2Var, @dza gm6<? super T, u1h> gm6Var) {
        if (jm2Var.getInserting()) {
            jm2Var.apply(u1h.a, new a(gm6Var));
        }
    }

    /* JADX INFO: renamed from: reconcile-impl, reason: not valid java name */
    public static final void m2425reconcileimpl(jm2 jm2Var, @dza gm6<? super T, u1h> gm6Var) {
        jm2Var.apply(u1h.a, new b(gm6Var));
    }

    /* JADX INFO: renamed from: set-impl, reason: not valid java name */
    public static final void m2426setimpl(jm2 jm2Var, int i, @dza wm6<? super T, ? super Integer, u1h> wm6Var) {
        if (jm2Var.getInserting() || !t08.areEqual(jm2Var.rememberedValue(), Integer.valueOf(i))) {
            jm2Var.updateRememberedValue(Integer.valueOf(i));
            jm2Var.apply(Integer.valueOf(i), wm6Var);
        }
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m2428toStringimpl(jm2 jm2Var) {
        return "Updater(composer=" + jm2Var + ')';
    }

    /* JADX INFO: renamed from: update-impl, reason: not valid java name */
    public static final void m2429updateimpl(jm2 jm2Var, int i, @dza wm6<? super T, ? super Integer, u1h> wm6Var) {
        boolean inserting = jm2Var.getInserting();
        if (inserting || !t08.areEqual(jm2Var.rememberedValue(), Integer.valueOf(i))) {
            jm2Var.updateRememberedValue(Integer.valueOf(i));
            if (inserting) {
                return;
            }
            jm2Var.apply(Integer.valueOf(i), wm6Var);
        }
    }

    public boolean equals(Object obj) {
        return m2421equalsimpl(this.a, obj);
    }

    public int hashCode() {
        return m2423hashCodeimpl(this.a);
    }

    public String toString() {
        return m2428toStringimpl(this.a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ jm2 m2431unboximpl() {
        return this.a;
    }

    /* JADX INFO: renamed from: set-impl, reason: not valid java name */
    public static final <V> void m2427setimpl(jm2 jm2Var, V v, @dza wm6<? super T, ? super V, u1h> wm6Var) {
        if (jm2Var.getInserting() || !t08.areEqual(jm2Var.rememberedValue(), v)) {
            jm2Var.updateRememberedValue(v);
            jm2Var.apply(v, wm6Var);
        }
    }

    /* JADX INFO: renamed from: update-impl, reason: not valid java name */
    public static final <V> void m2430updateimpl(jm2 jm2Var, V v, @dza wm6<? super T, ? super V, u1h> wm6Var) {
        boolean inserting = jm2Var.getInserting();
        if (inserting || !t08.areEqual(jm2Var.rememberedValue(), v)) {
            jm2Var.updateRememberedValue(v);
            if (inserting) {
                return;
            }
            jm2Var.apply(v, wm6Var);
        }
    }
}
