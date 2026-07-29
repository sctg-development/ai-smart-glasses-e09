package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nProduceState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProduceState.kt\nandroidx/compose/runtime/SnapshotStateKt__ProduceStateKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,223:1\n1223#2,6:224\n1223#2,6:230\n1223#2,6:236\n1223#2,6:242\n1223#2,6:248\n1223#2,6:254\n1223#2,6:260\n1223#2,6:266\n1223#2,6:272\n1223#2,6:278\n*S KotlinDebug\n*F\n+ 1 ProduceState.kt\nandroidx/compose/runtime/SnapshotStateKt__ProduceStateKt\n*L\n81#1:224,6\n82#1:230,6\n114#1:236,6\n115#1:242,6\n148#1:248,6\n149#1:254,6\n183#1:260,6\n184#1:266,6\n216#1:272,6\n218#1:278,6\n*E\n"})
public final /* synthetic */ class l7f {

    @si3(c = "androidx.compose.runtime.SnapshotStateKt__ProduceStateKt$produceState$1$1", f = "ProduceState.kt", i = {}, l = {83}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ wm6<vvc<T>, uy2<? super u1h>, Object> c;
        public final /* synthetic */ jqa<T> d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(wm6<? super vvc<T>, ? super uy2<? super u1h>, ? extends Object> wm6Var, jqa<T> jqaVar, uy2<? super a> uy2Var) {
            super(2, uy2Var);
            this.c = wm6Var;
            this.d = jqaVar;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            a aVar = new a(this.c, this.d, uy2Var);
            aVar.b = obj;
            return aVar;
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
            return ((a) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to l7f$a for r5v1 'this'  java.lang.Object
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // defpackage.wo0
        @defpackage.k1b
        public final java.lang.Object invokeSuspend(@defpackage.dza java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = defpackage.w08.getCOROUTINE_SUSPENDED()
                int r1 = r5.a
                r2 = 1
                if (r1 == 0) goto L17
                if (r1 != r2) goto Lf
                defpackage.opd.throwOnFailure(r6)
                goto L34
            Lf:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L17:
                defpackage.opd.throwOnFailure(r6)
                java.lang.Object r6 = r5.b
                r13 r6 = (defpackage.r13) r6
                wm6<vvc<T>, uy2<? super u1h>, java.lang.Object> r1 = r5.c
                wvc r3 = new wvc
                jqa<T> r4 = r5.d
                y03 r6 = r6.getCoroutineContext()
                r3.<init>(r4, r6)
                r5.a = r2
                java.lang.Object r6 = r1.invoke(r3, r5)
                if (r6 != r0) goto L34
                return r0
            L34:
                u1h r6 = defpackage.u1h.a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: l7f.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @si3(c = "androidx.compose.runtime.SnapshotStateKt__ProduceStateKt$produceState$2$1", f = "ProduceState.kt", i = {}, l = {116}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ wm6<vvc<T>, uy2<? super u1h>, Object> c;
        public final /* synthetic */ jqa<T> d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(wm6<? super vvc<T>, ? super uy2<? super u1h>, ? extends Object> wm6Var, jqa<T> jqaVar, uy2<? super b> uy2Var) {
            super(2, uy2Var);
            this.c = wm6Var;
            this.d = jqaVar;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            b bVar = new b(this.c, this.d, uy2Var);
            bVar.b = obj;
            return bVar;
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
            return ((b) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to l7f$b for r5v1 'this'  java.lang.Object
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // defpackage.wo0
        @defpackage.k1b
        public final java.lang.Object invokeSuspend(@defpackage.dza java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = defpackage.w08.getCOROUTINE_SUSPENDED()
                int r1 = r5.a
                r2 = 1
                if (r1 == 0) goto L17
                if (r1 != r2) goto Lf
                defpackage.opd.throwOnFailure(r6)
                goto L34
            Lf:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L17:
                defpackage.opd.throwOnFailure(r6)
                java.lang.Object r6 = r5.b
                r13 r6 = (defpackage.r13) r6
                wm6<vvc<T>, uy2<? super u1h>, java.lang.Object> r1 = r5.c
                wvc r3 = new wvc
                jqa<T> r4 = r5.d
                y03 r6 = r6.getCoroutineContext()
                r3.<init>(r4, r6)
                r5.a = r2
                java.lang.Object r6 = r1.invoke(r3, r5)
                if (r6 != r0) goto L34
                return r0
            L34:
                u1h r6 = defpackage.u1h.a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: l7f.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @si3(c = "androidx.compose.runtime.SnapshotStateKt__ProduceStateKt$produceState$3$1", f = "ProduceState.kt", i = {}, l = {150}, m = "invokeSuspend", n = {}, s = {})
    public static final class c extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ wm6<vvc<T>, uy2<? super u1h>, Object> c;
        public final /* synthetic */ jqa<T> d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(wm6<? super vvc<T>, ? super uy2<? super u1h>, ? extends Object> wm6Var, jqa<T> jqaVar, uy2<? super c> uy2Var) {
            super(2, uy2Var);
            this.c = wm6Var;
            this.d = jqaVar;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            c cVar = new c(this.c, this.d, uy2Var);
            cVar.b = obj;
            return cVar;
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
            return ((c) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to l7f$c for r5v1 'this'  java.lang.Object
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // defpackage.wo0
        @defpackage.k1b
        public final java.lang.Object invokeSuspend(@defpackage.dza java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = defpackage.w08.getCOROUTINE_SUSPENDED()
                int r1 = r5.a
                r2 = 1
                if (r1 == 0) goto L17
                if (r1 != r2) goto Lf
                defpackage.opd.throwOnFailure(r6)
                goto L34
            Lf:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L17:
                defpackage.opd.throwOnFailure(r6)
                java.lang.Object r6 = r5.b
                r13 r6 = (defpackage.r13) r6
                wm6<vvc<T>, uy2<? super u1h>, java.lang.Object> r1 = r5.c
                wvc r3 = new wvc
                jqa<T> r4 = r5.d
                y03 r6 = r6.getCoroutineContext()
                r3.<init>(r4, r6)
                r5.a = r2
                java.lang.Object r6 = r1.invoke(r3, r5)
                if (r6 != r0) goto L34
                return r0
            L34:
                u1h r6 = defpackage.u1h.a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: l7f.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @si3(c = "androidx.compose.runtime.SnapshotStateKt__ProduceStateKt$produceState$4$1", f = "ProduceState.kt", i = {}, l = {185}, m = "invokeSuspend", n = {}, s = {})
    public static final class d extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ wm6<vvc<T>, uy2<? super u1h>, Object> c;
        public final /* synthetic */ jqa<T> d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(wm6<? super vvc<T>, ? super uy2<? super u1h>, ? extends Object> wm6Var, jqa<T> jqaVar, uy2<? super d> uy2Var) {
            super(2, uy2Var);
            this.c = wm6Var;
            this.d = jqaVar;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            d dVar = new d(this.c, this.d, uy2Var);
            dVar.b = obj;
            return dVar;
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
            return ((d) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to l7f$d for r5v1 'this'  java.lang.Object
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // defpackage.wo0
        @defpackage.k1b
        public final java.lang.Object invokeSuspend(@defpackage.dza java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = defpackage.w08.getCOROUTINE_SUSPENDED()
                int r1 = r5.a
                r2 = 1
                if (r1 == 0) goto L17
                if (r1 != r2) goto Lf
                defpackage.opd.throwOnFailure(r6)
                goto L34
            Lf:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L17:
                defpackage.opd.throwOnFailure(r6)
                java.lang.Object r6 = r5.b
                r13 r6 = (defpackage.r13) r6
                wm6<vvc<T>, uy2<? super u1h>, java.lang.Object> r1 = r5.c
                wvc r3 = new wvc
                jqa<T> r4 = r5.d
                y03 r6 = r6.getCoroutineContext()
                r3.<init>(r4, r6)
                r5.a = r2
                java.lang.Object r6 = r1.invoke(r3, r5)
                if (r6 != r0) goto L34
                return r0
            L34:
                u1h r6 = defpackage.u1h.a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: l7f.d.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @si3(c = "androidx.compose.runtime.SnapshotStateKt__ProduceStateKt$produceState$5$1", f = "ProduceState.kt", i = {}, l = {219}, m = "invokeSuspend", n = {}, s = {})
    public static final class e extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ wm6<vvc<T>, uy2<? super u1h>, Object> c;
        public final /* synthetic */ jqa<T> d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(wm6<? super vvc<T>, ? super uy2<? super u1h>, ? extends Object> wm6Var, jqa<T> jqaVar, uy2<? super e> uy2Var) {
            super(2, uy2Var);
            this.c = wm6Var;
            this.d = jqaVar;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            e eVar = new e(this.c, this.d, uy2Var);
            eVar.b = obj;
            return eVar;
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
            return ((e) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to l7f$e for r5v1 'this'  java.lang.Object
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // defpackage.wo0
        @defpackage.k1b
        public final java.lang.Object invokeSuspend(@defpackage.dza java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = defpackage.w08.getCOROUTINE_SUSPENDED()
                int r1 = r5.a
                r2 = 1
                if (r1 == 0) goto L17
                if (r1 != r2) goto Lf
                defpackage.opd.throwOnFailure(r6)
                goto L34
            Lf:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L17:
                defpackage.opd.throwOnFailure(r6)
                java.lang.Object r6 = r5.b
                r13 r6 = (defpackage.r13) r6
                wm6<vvc<T>, uy2<? super u1h>, java.lang.Object> r1 = r5.c
                wvc r3 = new wvc
                jqa<T> r4 = r5.d
                y03 r6 = r6.getCoroutineContext()
                r3.<init>(r4, r6)
                r5.a = r2
                java.lang.Object r6 = r1.invoke(r3, r5)
                if (r6 != r0) goto L34
                return r0
            L34:
                u1h r6 = defpackage.u1h.a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: l7f.e.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @dza
    @rk2
    public static final <T> bff<T> produceState(T t, @dza wm6<? super vvc<T>, ? super uy2<? super u1h>, ? extends Object> wm6Var, @k1b jm2 jm2Var, int i) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(10454275, i, -1, "androidx.compose.runtime.produceState (ProduceState.kt:79)");
        }
        Object objRememberedValue = jm2Var.rememberedValue();
        jm2.a aVar = jm2.a;
        if (objRememberedValue == aVar.getEmpty()) {
            objRememberedValue = o7f.mutableStateOf$default(t, null, 2, null);
            jm2Var.updateRememberedValue(objRememberedValue);
        }
        jqa jqaVar = (jqa) objRememberedValue;
        u1h u1hVar = u1h.a;
        boolean zChangedInstance = jm2Var.changedInstance(wm6Var);
        Object objRememberedValue2 = jm2Var.rememberedValue();
        if (zChangedInstance || objRememberedValue2 == aVar.getEmpty()) {
            objRememberedValue2 = new a(wm6Var, jqaVar, null);
            jm2Var.updateRememberedValue(objRememberedValue2);
        }
        dp4.LaunchedEffect(u1hVar, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue2, jm2Var, 6);
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return jqaVar;
    }

    @dza
    @rk2
    public static final <T> bff<T> produceState(T t, @k1b Object obj, @dza wm6<? super vvc<T>, ? super uy2<? super u1h>, ? extends Object> wm6Var, @k1b jm2 jm2Var, int i) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-1928268701, i, -1, "androidx.compose.runtime.produceState (ProduceState.kt:112)");
        }
        Object objRememberedValue = jm2Var.rememberedValue();
        jm2.a aVar = jm2.a;
        if (objRememberedValue == aVar.getEmpty()) {
            objRememberedValue = o7f.mutableStateOf$default(t, null, 2, null);
            jm2Var.updateRememberedValue(objRememberedValue);
        }
        jqa jqaVar = (jqa) objRememberedValue;
        boolean zChangedInstance = jm2Var.changedInstance(wm6Var);
        Object objRememberedValue2 = jm2Var.rememberedValue();
        if (zChangedInstance || objRememberedValue2 == aVar.getEmpty()) {
            objRememberedValue2 = new b(wm6Var, jqaVar, null);
            jm2Var.updateRememberedValue(objRememberedValue2);
        }
        dp4.LaunchedEffect(obj, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue2, jm2Var, (i >> 3) & 14);
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return jqaVar;
    }

    @dza
    @rk2
    public static final <T> bff<T> produceState(T t, @k1b Object obj, @k1b Object obj2, @dza wm6<? super vvc<T>, ? super uy2<? super u1h>, ? extends Object> wm6Var, @k1b jm2 jm2Var, int i) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-1703169085, i, -1, "androidx.compose.runtime.produceState (ProduceState.kt:146)");
        }
        Object objRememberedValue = jm2Var.rememberedValue();
        jm2.a aVar = jm2.a;
        if (objRememberedValue == aVar.getEmpty()) {
            objRememberedValue = o7f.mutableStateOf$default(t, null, 2, null);
            jm2Var.updateRememberedValue(objRememberedValue);
        }
        jqa jqaVar = (jqa) objRememberedValue;
        boolean zChangedInstance = jm2Var.changedInstance(wm6Var);
        Object objRememberedValue2 = jm2Var.rememberedValue();
        if (zChangedInstance || objRememberedValue2 == aVar.getEmpty()) {
            objRememberedValue2 = new c(wm6Var, jqaVar, null);
            jm2Var.updateRememberedValue(objRememberedValue2);
        }
        dp4.LaunchedEffect(obj, obj2, (wm6) objRememberedValue2, jm2Var, (i >> 3) & 126);
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return jqaVar;
    }

    @dza
    @rk2
    public static final <T> bff<T> produceState(T t, @k1b Object obj, @k1b Object obj2, @k1b Object obj3, @dza wm6<? super vvc<T>, ? super uy2<? super u1h>, ? extends Object> wm6Var, @k1b jm2 jm2Var, int i) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(1807205155, i, -1, "androidx.compose.runtime.produceState (ProduceState.kt:181)");
        }
        Object objRememberedValue = jm2Var.rememberedValue();
        jm2.a aVar = jm2.a;
        if (objRememberedValue == aVar.getEmpty()) {
            objRememberedValue = o7f.mutableStateOf$default(t, null, 2, null);
            jm2Var.updateRememberedValue(objRememberedValue);
        }
        jqa jqaVar = (jqa) objRememberedValue;
        boolean zChangedInstance = jm2Var.changedInstance(wm6Var);
        Object objRememberedValue2 = jm2Var.rememberedValue();
        if (zChangedInstance || objRememberedValue2 == aVar.getEmpty()) {
            objRememberedValue2 = new d(wm6Var, jqaVar, null);
            jm2Var.updateRememberedValue(objRememberedValue2);
        }
        dp4.LaunchedEffect(obj, obj2, obj3, (wm6) objRememberedValue2, jm2Var, (i >> 3) & zn.b0);
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return jqaVar;
    }

    @dza
    @rk2
    public static final <T> bff<T> produceState(T t, @dza Object[] objArr, @dza wm6<? super vvc<T>, ? super uy2<? super u1h>, ? extends Object> wm6Var, @k1b jm2 jm2Var, int i) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(490154582, i, -1, "androidx.compose.runtime.produceState (ProduceState.kt:214)");
        }
        Object objRememberedValue = jm2Var.rememberedValue();
        jm2.a aVar = jm2.a;
        if (objRememberedValue == aVar.getEmpty()) {
            objRememberedValue = o7f.mutableStateOf$default(t, null, 2, null);
            jm2Var.updateRememberedValue(objRememberedValue);
        }
        jqa jqaVar = (jqa) objRememberedValue;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        boolean zChangedInstance = jm2Var.changedInstance(wm6Var);
        Object objRememberedValue2 = jm2Var.rememberedValue();
        if (zChangedInstance || objRememberedValue2 == aVar.getEmpty()) {
            objRememberedValue2 = new e(wm6Var, jqaVar, null);
            jm2Var.updateRememberedValue(objRememberedValue2);
        }
        dp4.LaunchedEffect(objArrCopyOf, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue2, jm2Var, 0);
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return jqaVar;
    }
}
