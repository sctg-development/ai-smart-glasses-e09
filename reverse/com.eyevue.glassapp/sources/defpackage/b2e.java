package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class b2e {

    /* JADX INFO: Add missing generic type declarations: [T] */
    public static final class a<T> implements iu5<T> {
        public final /* synthetic */ wm6<dv5<? super T>, uy2<? super u1h>, Object> a;

        /* JADX INFO: renamed from: b2e$a$a, reason: collision with other inner class name */
        public static final class C0196a extends xy2 {
            public /* synthetic */ Object a;
            public int c;

            public C0196a(uy2<? super C0196a> uy2Var) {
                super(uy2Var);
            }

            @Override // defpackage.wo0
            public final Object invokeSuspend(Object obj) {
                this.a = obj;
                this.c |= Integer.MIN_VALUE;
                return a.this.collect(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(wm6<? super dv5<? super T>, ? super uy2<? super u1h>, ? extends Object> wm6Var) {
            this.a = wm6Var;
        }

        @Override // defpackage.iu5
        public Object collect(dv5<? super T> dv5Var, uy2<? super u1h> uy2Var) {
            Object objInvoke = this.a.invoke(dv5Var, uy2Var);
            return objInvoke == w08.getCOROUTINE_SUSPENDED() ? objInvoke : u1h.a;
        }

        public Object collect$$forInline(dv5<? super T> dv5Var, uy2<? super u1h> uy2Var) {
            wp7.mark(4);
            new C0196a(uy2Var);
            wp7.mark(5);
            this.a.invoke(dv5Var, uy2Var);
            return u1h.a;
        }
    }

    @fb8(name = "checkContext")
    public static final void checkContext(@dza final y1e<?> y1eVar, @dza y03 y03Var) {
        if (((Number) y03Var.fold(0, new wm6() { // from class: a2e
            @Override // defpackage.wm6
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(b2e.checkContext$lambda$0(y1eVar, ((Integer) obj).intValue(), (y03.b) obj2));
            }
        })).intValue() == y1eVar.c) {
            return;
        }
        throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + y1eVar.b + ",\n\t\tbut emission happened in " + y03Var + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int checkContext$lambda$0(y1e y1eVar, int i, y03.b bVar) {
        y03.c<?> key = bVar.getKey();
        y03.b bVar2 = y1eVar.b.get(key);
        if (key != s68.y) {
            if (bVar != bVar2) {
                return Integer.MIN_VALUE;
            }
            return i + 1;
        }
        s68 s68Var = (s68) bVar2;
        t08.checkNotNull(bVar, "null cannot be cast to non-null type kotlinx.coroutines.Job");
        s68 s68VarTransitiveCoroutineParent = transitiveCoroutineParent((s68) bVar, s68Var);
        if (s68VarTransitiveCoroutineParent == s68Var) {
            return s68Var == null ? i : i + 1;
        }
        throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + s68VarTransitiveCoroutineParent + ", expected child of " + s68Var + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
    }

    @k1b
    public static final s68 transitiveCoroutineParent(@k1b s68 s68Var, @k1b s68 s68Var2) {
        while (s68Var != null) {
            if (s68Var == s68Var2 || !(s68Var instanceof c8e)) {
                return s68Var;
            }
            s68Var = ((c8e) s68Var).getParent();
        }
        return null;
    }

    @dza
    @o1d
    public static final <T> iu5<T> unsafeFlow(@lf1 @dza wm6<? super dv5<? super T>, ? super uy2<? super u1h>, ? extends Object> wm6Var) {
        return new a(wm6Var);
    }
}
