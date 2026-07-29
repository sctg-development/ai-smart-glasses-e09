package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class w0h<T> implements dv5<T> {

    @dza
    public final y03 a;

    @dza
    public final Object b;

    @dza
    public final wm6<T, uy2<? super u1h>, Object> c;

    @si3(c = "kotlinx.coroutines.flow.internal.UndispatchedContextCollector$emitRef$1", f = "ChannelFlow.kt", i = {}, l = {208}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends yrf implements wm6<T, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ dv5<T> c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(dv5<? super T> dv5Var, uy2<? super a> uy2Var) {
            super(2, uy2Var);
            this.c = dv5Var;
        }

        @Override // defpackage.wo0
        public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
            a aVar = new a(this.c, uy2Var);
            aVar.b = obj;
            return aVar;
        }

        @Override // defpackage.wm6
        public final Object invoke(T t, uy2<? super u1h> uy2Var) {
            return ((a) create(t, uy2Var)).invokeSuspend(u1h.a);
        }

        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type uy2 to w0h$a for r3v1 'this'  uy2
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // defpackage.wo0
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            /*
                r3 = this;
                java.lang.Object r0 = defpackage.w08.getCOROUTINE_SUSPENDED()
                int r1 = r3.a
                r2 = 1
                if (r1 == 0) goto L17
                if (r1 != r2) goto Lf
                defpackage.opd.throwOnFailure(r4)
                goto L27
            Lf:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r0)
                throw r4
            L17:
                defpackage.opd.throwOnFailure(r4)
                java.lang.Object r4 = r3.b
                dv5<T> r1 = r3.c
                r3.a = r2
                java.lang.Object r4 = r1.emit(r4, r3)
                if (r4 != r0) goto L27
                return r0
            L27:
                u1h r4 = defpackage.u1h.a
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: w0h.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public w0h(@dza dv5<? super T> dv5Var, @dza y03 y03Var) {
        this.a = y03Var;
        this.b = m8g.threadContextElements(y03Var);
        this.c = new a(dv5Var, null);
    }

    @Override // defpackage.dv5
    @k1b
    public Object emit(T t, @dza uy2<? super u1h> uy2Var) {
        Object objWithContextUndispatched = gs1.withContextUndispatched(this.a, t, this.b, this.c, uy2Var);
        return objWithContextUndispatched == w08.getCOROUTINE_SUSPENDED() ? objWithContextUndispatched : u1h.a;
    }
}
