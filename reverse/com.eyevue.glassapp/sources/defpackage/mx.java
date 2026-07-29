package defpackage;

import androidx.mediarouter.media.j;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nAnimateAsState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimateAsState.kt\nandroidx/compose/animation/core/AnimateAsStateKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,584:1\n1223#2,6:585\n1223#2,6:591\n1223#2,6:597\n1223#2,6:603\n1223#2,6:609\n1223#2,6:615\n1223#2,6:621\n1223#2,6:627\n81#3:633\n81#3:634\n*S KotlinDebug\n*F\n+ 1 AnimateAsState.kt\nandroidx/compose/animation/core/AnimateAsStateKt\n*L\n72#1:585,6\n394#1:591,6\n400#1:597,6\n401#1:603,6\n414#1:609,6\n415#1:615,6\n418#1:621,6\n573#1:627,6\n402#1:633\n403#1:634\n*E\n"})
public final class mx {

    @dza
    public static final pcf<Float> a = ny.spring$default(0.0f, 0.0f, null, 7, null);

    @dza
    public static final pcf<yf4> b = ny.spring$default(0.0f, 0.0f, yf4.m5424boximpl(lkh.getVisibilityThreshold(yf4.b)), 3, null);

    @dza
    public static final pcf<v3f> c = ny.spring$default(0.0f, 0.0f, v3f.m4806boximpl(lkh.getVisibilityThreshold(v3f.b)), 3, null);

    @dza
    public static final pcf<kib> d = ny.spring$default(0.0f, 0.0f, kib.m2888boximpl(lkh.getVisibilityThreshold(kib.b)), 3, null);

    @dza
    public static final pcf<ocd> e = ny.spring$default(0.0f, 0.0f, lkh.getVisibilityThreshold(ocd.e), 3, null);

    @dza
    public static final pcf<Integer> f = ny.spring$default(0.0f, 0.0f, Integer.valueOf(lkh.getVisibilityThreshold(lt7.a)), 3, null);

    @dza
    public static final pcf<gu7> g = ny.spring$default(0.0f, 0.0f, gu7.m2070boximpl(lkh.getVisibilityThreshold(gu7.b)), 3, null);

    @dza
    public static final pcf<xu7> h = ny.spring$default(0.0f, 0.0f, xu7.m5240boximpl(lkh.getVisibilityThreshold(xu7.b)), 3, null);

    public static final class a extends ah8 implements dm6<u1h> {
        public final /* synthetic */ zr1<T> a;
        public final /* synthetic */ T b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(zr1<T> zr1Var, T t) {
            super(0);
            this.a = zr1Var;
            this.b = t;
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.a.mo1088trySendJP2dKIU(this.b);
        }
    }

    @si3(c = "androidx.compose.animation.core.AnimateAsStateKt$animateValueAsState$3$1", f = "AnimateAsState.kt", i = {0}, l = {419}, m = "invokeSuspend", n = {"$this$LaunchedEffect"}, s = {"L$0"})
    public static final class b extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public Object a;
        public int b;
        public /* synthetic */ Object c;
        public final /* synthetic */ zr1<T> d;
        public final /* synthetic */ qw<T, V> e;
        public final /* synthetic */ bff<my<T>> f;
        public final /* synthetic */ bff<gm6<T, u1h>> m;

        @si3(c = "androidx.compose.animation.core.AnimateAsStateKt$animateValueAsState$3$1$1", f = "AnimateAsState.kt", i = {}, l = {428}, m = "invokeSuspend", n = {}, s = {})
        public static final class a extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
            public int a;
            public final /* synthetic */ T b;
            public final /* synthetic */ qw<T, V> c;
            public final /* synthetic */ bff<my<T>> d;
            public final /* synthetic */ bff<gm6<T, u1h>> e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(T t, qw<T, V> qwVar, bff<? extends my<T>> bffVar, bff<? extends gm6<? super T, u1h>> bffVar2, uy2<? super a> uy2Var) {
                super(2, uy2Var);
                this.b = t;
                this.c = qwVar;
                this.d = bffVar;
                this.e = bffVar2;
            }

            @Override // defpackage.wo0
            @dza
            public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                return new a(this.b, this.c, this.d, this.e, uy2Var);
            }

            @Override // defpackage.wm6
            @k1b
            public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
                return ((a) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            @k1b
            public final Object invokeSuspend(@dza Object obj) {
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i = this.a;
                if (i == 0) {
                    opd.throwOnFailure(obj);
                    if (!t08.areEqual(this.b, this.c.getTargetValue())) {
                        qw<T, V> qwVar = this.c;
                        T t = this.b;
                        my myVarAnimateValueAsState$lambda$6 = mx.animateValueAsState$lambda$6(this.d);
                        this.a = 1;
                        if (qw.animateTo$default(qwVar, t, myVarAnimateValueAsState$lambda$6, null, null, this, 12, null) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return u1h.a;
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
                gm6 gm6VarAnimateValueAsState$lambda$4 = mx.animateValueAsState$lambda$4(this.e);
                if (gm6VarAnimateValueAsState$lambda$4 != null) {
                    gm6VarAnimateValueAsState$lambda$4.invoke(this.c.getValue());
                }
                return u1h.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(zr1<T> zr1Var, qw<T, V> qwVar, bff<? extends my<T>> bffVar, bff<? extends gm6<? super T, u1h>> bffVar2, uy2<? super b> uy2Var) {
            super(2, uy2Var);
            this.d = zr1Var;
            this.e = qwVar;
            this.f = bffVar;
            this.m = bffVar2;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            b bVar = new b(this.d, this.e, this.f, this.m, uy2Var);
            bVar.c = obj;
            return bVar;
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
            return ((b) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x003c A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:14:0x0045  */
        /* JADX WARN: Code duplicated, block: B:16:0x0055  */
        /* JADX WARN: Code duplicated, block: B:17:0x0057  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x003a -> B:12:0x003d). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:11:0x003c
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // defpackage.wo0
        @defpackage.k1b
        public final java.lang.Object invokeSuspend(@defpackage.dza java.lang.Object r14) {
            /*
                r13 = this;
                java.lang.Object r0 = defpackage.w08.getCOROUTINE_SUSPENDED()
                int r1 = r13.b
                r2 = 1
                if (r1 == 0) goto L20
                if (r1 != r2) goto L18
                java.lang.Object r1 = r13.a
                ls1 r1 = (defpackage.ls1) r1
                java.lang.Object r3 = r13.c
                r13 r3 = (defpackage.r13) r3
                defpackage.opd.throwOnFailure(r14)
                r4 = r14
                goto L3d
            L18:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L20:
                defpackage.opd.throwOnFailure(r14)
                java.lang.Object r1 = r13.c
                r13 r1 = (defpackage.r13) r1
                zr1<T> r3 = r13.d
                ls1 r3 = r3.iterator()
                r12 = r3
                r3 = r1
                r1 = r12
            L30:
                r13.c = r3
                r13.a = r1
                r13.b = r2
                java.lang.Object r4 = r1.hasNext(r13)
                if (r4 != r0) goto L3d
                return r0
            L3d:
                java.lang.Boolean r4 = (java.lang.Boolean) r4
                boolean r4 = r4.booleanValue()
                if (r4 == 0) goto L6f
                java.lang.Object r4 = r1.next()
                zr1<T> r5 = r13.d
                java.lang.Object r5 = r5.mo878tryReceivePtdJZtk()
                java.lang.Object r5 = defpackage.ts1.m4516getOrNullimpl(r5)
                if (r5 != 0) goto L57
                r7 = r4
                goto L58
            L57:
                r7 = r5
            L58:
                mx$b$a r4 = new mx$b$a
                qw<T, V> r8 = r13.e
                bff<my<T>> r9 = r13.f
                bff<gm6<T, u1h>> r10 = r13.m
                r11 = 0
                r6 = r4
                r6.<init>(r7, r8, r9, r10, r11)
                r9 = 3
                r10 = 0
                r6 = 0
                r7 = 0
                r5 = r3
                r8 = r4
                defpackage.mf1.launch$default(r5, r6, r7, r8, r9, r10)
                goto L30
            L6f:
                u1h r0 = defpackage.u1h.a
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: mx.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @dza
    @rk2
    /* JADX INFO: renamed from: animateDpAsState-AjpBEmI, reason: not valid java name */
    public static final bff<yf4> m3313animateDpAsStateAjpBEmI(float f2, @k1b my<yf4> myVar, @k1b String str, @k1b gm6<? super yf4, u1h> gm6Var, @k1b jm2 jm2Var, int i, int i2) {
        if ((i2 & 2) != 0) {
            myVar = b;
        }
        my<yf4> myVar2 = myVar;
        if ((i2 & 4) != 0) {
            str = "DpAnimation";
        }
        String str2 = str;
        if ((i2 & 8) != 0) {
            gm6Var = null;
        }
        gm6<? super yf4, u1h> gm6Var2 = gm6Var;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-1407150062, i, -1, "androidx.compose.animation.core.animateDpAsState (AnimateAsState.kt:113)");
        }
        int i3 = i << 6;
        bff<yf4> bffVarAnimateValueAsState = animateValueAsState(yf4.m5424boximpl(f2), ibh.getVectorConverter(yf4.b), myVar2, null, str2, gm6Var2, jm2Var, (i & 14) | ((i << 3) & j.b) | (57344 & i3) | (i3 & 458752), 8);
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return bffVarAnimateValueAsState;
    }

    @qz3(level = uz3.HIDDEN, message = "animate*AsState APIs now have a new label parameter added.")
    @rk2
    /* JADX INFO: renamed from: animateDpAsState-Kz89ssw, reason: not valid java name */
    public static final /* synthetic */ bff m3314animateDpAsStateKz89ssw(float f2, my myVar, gm6 gm6Var, jm2 jm2Var, int i, int i2) {
        if ((i2 & 2) != 0) {
            myVar = b;
        }
        my myVar2 = myVar;
        if ((i2 & 4) != 0) {
            gm6Var = null;
        }
        gm6 gm6Var2 = gm6Var;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(704104481, i, -1, "androidx.compose.animation.core.animateDpAsState (AnimateAsState.kt:462)");
        }
        bff bffVarAnimateValueAsState = animateValueAsState(yf4.m5424boximpl(f2), ibh.getVectorConverter(yf4.b), myVar2, null, null, gm6Var2, jm2Var, (i & 14) | ((i << 3) & j.b) | ((i << 9) & 458752), 24);
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return bffVarAnimateValueAsState;
    }

    @dza
    @rk2
    public static final bff<Float> animateFloatAsState(float f2, @k1b my<Float> myVar, float f3, @k1b String str, @k1b gm6<? super Float, u1h> gm6Var, @k1b jm2 jm2Var, int i, int i2) {
        my<Float> myVar2;
        my<Float> myVar3 = (i2 & 2) != 0 ? a : myVar;
        float f4 = (i2 & 4) != 0 ? 0.01f : f3;
        String str2 = (i2 & 8) != 0 ? "FloatAnimation" : str;
        gm6<? super Float, u1h> gm6Var2 = (i2 & 16) != 0 ? null : gm6Var;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(668842840, i, -1, "androidx.compose.animation.core.animateFloatAsState (AnimateAsState.kt:68)");
        }
        if (myVar3 == a) {
            jm2Var.startReplaceGroup(1125598679);
            boolean z = (((i & j.b) ^ 384) > 256 && jm2Var.changed(f4)) || (i & 384) == 256;
            Object objRememberedValue = jm2Var.rememberedValue();
            if (z || objRememberedValue == jm2.a.getEmpty()) {
                objRememberedValue = ny.spring$default(0.0f, 0.0f, Float.valueOf(f4), 3, null);
                jm2Var.updateRememberedValue(objRememberedValue);
            }
            myVar2 = (pcf) objRememberedValue;
            jm2Var.endReplaceGroup();
        } else {
            jm2Var.startReplaceGroup(1125708605);
            jm2Var.endReplaceGroup();
            myVar2 = myVar3;
        }
        int i3 = i << 3;
        bff<Float> bffVarAnimateValueAsState = animateValueAsState(Float.valueOf(f2), ibh.getVectorConverter(ns5.a), myVar2, Float.valueOf(f4), str2, gm6Var2, jm2Var, (i & 14) | (i3 & 7168) | (57344 & i3) | (i3 & 458752), 0);
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return bffVarAnimateValueAsState;
    }

    @dza
    @rk2
    public static final bff<Integer> animateIntAsState(int i, @k1b my<Integer> myVar, @k1b String str, @k1b gm6<? super Integer, u1h> gm6Var, @k1b jm2 jm2Var, int i2, int i3) {
        if ((i3 & 2) != 0) {
            myVar = f;
        }
        my<Integer> myVar2 = myVar;
        if ((i3 & 4) != 0) {
            str = "IntAnimation";
        }
        String str2 = str;
        if ((i3 & 8) != 0) {
            gm6Var = null;
        }
        gm6<? super Integer, u1h> gm6Var2 = gm6Var;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(428074472, i2, -1, "androidx.compose.animation.core.animateIntAsState (AnimateAsState.kt:273)");
        }
        int i4 = i2 << 6;
        bff<Integer> bffVarAnimateValueAsState = animateValueAsState(Integer.valueOf(i), ibh.getVectorConverter(lt7.a), myVar2, null, str2, gm6Var2, jm2Var, (i2 & 14) | ((i2 << 3) & j.b) | (57344 & i4) | (i4 & 458752), 8);
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return bffVarAnimateValueAsState;
    }

    @qz3(level = uz3.HIDDEN, message = "animate*AsState APIs now have a new label parameter added.")
    @rk2
    /* JADX INFO: renamed from: animateIntOffsetAsState-8f6pmRE, reason: not valid java name */
    public static final /* synthetic */ bff m3315animateIntOffsetAsState8f6pmRE(long j, my myVar, gm6 gm6Var, jm2 jm2Var, int i, int i2) {
        if ((i2 & 2) != 0) {
            myVar = g;
        }
        my myVar2 = myVar;
        if ((i2 & 4) != 0) {
            gm6Var = null;
        }
        gm6 gm6Var2 = gm6Var;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(1010307371, i, -1, "androidx.compose.animation.core.animateIntOffsetAsState (AnimateAsState.kt:543)");
        }
        bff bffVarAnimateValueAsState = animateValueAsState(gu7.m2070boximpl(j), ibh.getVectorConverter(gu7.b), myVar2, null, null, gm6Var2, jm2Var, (i & 14) | ((i << 3) & j.b) | ((i << 9) & 458752), 24);
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return bffVarAnimateValueAsState;
    }

    @dza
    @rk2
    /* JADX INFO: renamed from: animateIntOffsetAsState-HyPO7BM, reason: not valid java name */
    public static final bff<gu7> m3316animateIntOffsetAsStateHyPO7BM(long j, @k1b my<gu7> myVar, @k1b String str, @k1b gm6<? super gu7, u1h> gm6Var, @k1b jm2 jm2Var, int i, int i2) {
        my<gu7> myVar2 = (i2 & 2) != 0 ? g : myVar;
        String str2 = (i2 & 4) != 0 ? "IntOffsetAnimation" : str;
        gm6<? super gu7, u1h> gm6Var2 = (i2 & 8) != 0 ? null : gm6Var;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-696782904, i, -1, "androidx.compose.animation.core.animateIntOffsetAsState (AnimateAsState.kt:313)");
        }
        int i3 = i << 6;
        bff<gu7> bffVarAnimateValueAsState = animateValueAsState(gu7.m2070boximpl(j), ibh.getVectorConverter(gu7.b), myVar2, null, str2, gm6Var2, jm2Var, (i & 14) | ((i << 3) & j.b) | (57344 & i3) | (i3 & 458752), 8);
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return bffVarAnimateValueAsState;
    }

    @dza
    @rk2
    /* JADX INFO: renamed from: animateIntSizeAsState-4goxYXU, reason: not valid java name */
    public static final bff<xu7> m3317animateIntSizeAsState4goxYXU(long j, @k1b my<xu7> myVar, @k1b String str, @k1b gm6<? super xu7, u1h> gm6Var, @k1b jm2 jm2Var, int i, int i2) {
        my<xu7> myVar2 = (i2 & 2) != 0 ? h : myVar;
        String str2 = (i2 & 4) != 0 ? "IntSizeAnimation" : str;
        gm6<? super xu7, u1h> gm6Var2 = (i2 & 8) != 0 ? null : gm6Var;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(582576328, i, -1, "androidx.compose.animation.core.animateIntSizeAsState (AnimateAsState.kt:351)");
        }
        int i3 = i << 6;
        bff<xu7> bffVarAnimateValueAsState = animateValueAsState(xu7.m5240boximpl(j), ibh.getVectorConverter(xu7.b), myVar2, null, str2, gm6Var2, jm2Var, (i & 14) | ((i << 3) & j.b) | (57344 & i3) | (i3 & 458752), 8);
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return bffVarAnimateValueAsState;
    }

    @qz3(level = uz3.HIDDEN, message = "animate*AsState APIs now have a new label parameter added.")
    @rk2
    /* JADX INFO: renamed from: animateIntSizeAsState-zTRF_AQ, reason: not valid java name */
    public static final /* synthetic */ bff m3318animateIntSizeAsStatezTRF_AQ(long j, my myVar, gm6 gm6Var, jm2 jm2Var, int i, int i2) {
        if ((i2 & 2) != 0) {
            myVar = h;
        }
        my myVar2 = myVar;
        if ((i2 & 4) != 0) {
            gm6Var = null;
        }
        gm6 gm6Var2 = gm6Var;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-1749239765, i, -1, "androidx.compose.animation.core.animateIntSizeAsState (AnimateAsState.kt:558)");
        }
        bff bffVarAnimateValueAsState = animateValueAsState(xu7.m5240boximpl(j), ibh.getVectorConverter(xu7.b), myVar2, null, null, gm6Var2, jm2Var, (i & 14) | ((i << 3) & j.b) | ((i << 9) & 458752), 24);
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return bffVarAnimateValueAsState;
    }

    @dza
    @rk2
    /* JADX INFO: renamed from: animateOffsetAsState-7362WCg, reason: not valid java name */
    public static final bff<kib> m3319animateOffsetAsState7362WCg(long j, @k1b my<kib> myVar, @k1b String str, @k1b gm6<? super kib, u1h> gm6Var, @k1b jm2 jm2Var, int i, int i2) {
        my<kib> myVar2 = (i2 & 2) != 0 ? d : myVar;
        String str2 = (i2 & 4) != 0 ? "OffsetAnimation" : str;
        gm6<? super kib, u1h> gm6Var2 = (i2 & 8) != 0 ? null : gm6Var;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(357896800, i, -1, "androidx.compose.animation.core.animateOffsetAsState (AnimateAsState.kt:194)");
        }
        int i3 = i << 6;
        bff<kib> bffVarAnimateValueAsState = animateValueAsState(kib.m2888boximpl(j), ibh.getVectorConverter(kib.b), myVar2, null, str2, gm6Var2, jm2Var, (i & 14) | ((i << 3) & j.b) | (57344 & i3) | (i3 & 458752), 8);
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return bffVarAnimateValueAsState;
    }

    @qz3(level = uz3.HIDDEN, message = "animate*AsState APIs now have a new label parameter added.")
    @rk2
    /* JADX INFO: renamed from: animateOffsetAsState-N6fFfp4, reason: not valid java name */
    public static final /* synthetic */ bff m3320animateOffsetAsStateN6fFfp4(long j, my myVar, gm6 gm6Var, jm2 jm2Var, int i, int i2) {
        if ((i2 & 2) != 0) {
            myVar = d;
        }
        my myVar2 = myVar;
        if ((i2 & 4) != 0) {
            gm6Var = null;
        }
        gm6 gm6Var2 = gm6Var;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-456513133, i, -1, "androidx.compose.animation.core.animateOffsetAsState (AnimateAsState.kt:498)");
        }
        bff bffVarAnimateValueAsState = animateValueAsState(kib.m2888boximpl(j), ibh.getVectorConverter(kib.b), myVar2, null, null, gm6Var2, jm2Var, (i & 14) | ((i << 3) & j.b) | ((i << 9) & 458752), 24);
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return bffVarAnimateValueAsState;
    }

    @dza
    @rk2
    public static final bff<ocd> animateRectAsState(@dza ocd ocdVar, @k1b my<ocd> myVar, @k1b String str, @k1b gm6<? super ocd, u1h> gm6Var, @k1b jm2 jm2Var, int i, int i2) {
        if ((i2 & 2) != 0) {
            myVar = e;
        }
        my<ocd> myVar2 = myVar;
        if ((i2 & 4) != 0) {
            str = "RectAnimation";
        }
        String str2 = str;
        if ((i2 & 8) != 0) {
            gm6Var = null;
        }
        gm6<? super ocd, u1h> gm6Var2 = gm6Var;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(536062978, i, -1, "androidx.compose.animation.core.animateRectAsState (AnimateAsState.kt:235)");
        }
        int i3 = i << 6;
        bff<ocd> bffVarAnimateValueAsState = animateValueAsState(ocdVar, ibh.getVectorConverter(ocd.e), myVar2, null, str2, gm6Var2, jm2Var, (i & 14) | ((i << 3) & j.b) | (57344 & i3) | (i3 & 458752), 8);
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return bffVarAnimateValueAsState;
    }

    @qz3(level = uz3.HIDDEN, message = "animate*AsState APIs now have a new label parameter added.")
    @rk2
    /* JADX INFO: renamed from: animateSizeAsState-LjSzlW0, reason: not valid java name */
    public static final /* synthetic */ bff m3321animateSizeAsStateLjSzlW0(long j, my myVar, gm6 gm6Var, jm2 jm2Var, int i, int i2) {
        if ((i2 & 2) != 0) {
            myVar = c;
        }
        my myVar2 = myVar;
        if ((i2 & 4) != 0) {
            gm6Var = null;
        }
        gm6 gm6Var2 = gm6Var;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(875212471, i, -1, "androidx.compose.animation.core.animateSizeAsState (AnimateAsState.kt:480)");
        }
        bff bffVarAnimateValueAsState = animateValueAsState(v3f.m4806boximpl(j), ibh.getVectorConverter(v3f.b), myVar2, null, null, gm6Var2, jm2Var, (i & 14) | ((i << 3) & j.b) | ((i << 9) & 458752), 24);
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return bffVarAnimateValueAsState;
    }

    @dza
    @rk2
    /* JADX INFO: renamed from: animateSizeAsState-YLp_XPw, reason: not valid java name */
    public static final bff<v3f> m3322animateSizeAsStateYLp_XPw(long j, @k1b my<v3f> myVar, @k1b String str, @k1b gm6<? super v3f, u1h> gm6Var, @k1b jm2 jm2Var, int i, int i2) {
        my<v3f> myVar2 = (i2 & 2) != 0 ? c : myVar;
        String str2 = (i2 & 4) != 0 ? "SizeAnimation" : str;
        gm6<? super v3f, u1h> gm6Var2 = (i2 & 8) != 0 ? null : gm6Var;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(1374633148, i, -1, "androidx.compose.animation.core.animateSizeAsState (AnimateAsState.kt:154)");
        }
        int i3 = i << 6;
        bff<v3f> bffVarAnimateValueAsState = animateValueAsState(v3f.m4806boximpl(j), ibh.getVectorConverter(v3f.b), myVar2, null, str2, gm6Var2, jm2Var, (i & 14) | ((i << 3) & j.b) | (57344 & i3) | (i3 & 458752), 8);
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return bffVarAnimateValueAsState;
    }

    @dza
    @rk2
    public static final <T, V extends wy> bff<T> animateValueAsState(T t, @dza wtg<T, V> wtgVar, @k1b my<T> myVar, @k1b T t2, @k1b String str, @k1b gm6<? super T, u1h> gm6Var, @k1b jm2 jm2Var, int i, int i2) {
        my<T> myVarSpring;
        if ((i2 & 4) != 0) {
            Object objRememberedValue = jm2Var.rememberedValue();
            if (objRememberedValue == jm2.a.getEmpty()) {
                objRememberedValue = ny.spring$default(0.0f, 0.0f, null, 7, null);
                jm2Var.updateRememberedValue(objRememberedValue);
            }
            myVarSpring = (pcf) objRememberedValue;
        } else {
            myVarSpring = myVar;
        }
        T t3 = (i2 & 8) != 0 ? null : t2;
        String str2 = (i2 & 16) != 0 ? "ValueAnimation" : str;
        gm6<? super T, u1h> gm6Var2 = (i2 & 32) != 0 ? null : gm6Var;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-1994373980, i, -1, "androidx.compose.animation.core.animateValueAsState (AnimateAsState.kt:397)");
        }
        Object objRememberedValue2 = jm2Var.rememberedValue();
        jm2.a aVar = jm2.a;
        if (objRememberedValue2 == aVar.getEmpty()) {
            objRememberedValue2 = o7f.mutableStateOf$default(null, null, 2, null);
            jm2Var.updateRememberedValue(objRememberedValue2);
        }
        jqa jqaVar = (jqa) objRememberedValue2;
        Object objRememberedValue3 = jm2Var.rememberedValue();
        if (objRememberedValue3 == aVar.getEmpty()) {
            objRememberedValue3 = new qw(t, wtgVar, t3, str2);
            jm2Var.updateRememberedValue(objRememberedValue3);
        }
        qw qwVar = (qw) objRememberedValue3;
        bff bffVarRememberUpdatedState = j7f.rememberUpdatedState(gm6Var2, jm2Var, (i >> 15) & 14);
        if (t3 != null && (myVarSpring instanceof pcf)) {
            pcf pcfVar = (pcf) myVarSpring;
            if (!t08.areEqual(pcfVar.getVisibilityThreshold(), t3)) {
                myVarSpring = ny.spring(pcfVar.getDampingRatio(), pcfVar.getStiffness(), t3);
            }
        }
        bff bffVarRememberUpdatedState2 = j7f.rememberUpdatedState(myVarSpring, jm2Var, 0);
        Object objRememberedValue4 = jm2Var.rememberedValue();
        if (objRememberedValue4 == aVar.getEmpty()) {
            objRememberedValue4 = ms1.Channel$default(-1, null, null, 6, null);
            jm2Var.updateRememberedValue(objRememberedValue4);
        }
        zr1 zr1Var = (zr1) objRememberedValue4;
        boolean zChangedInstance = ((((i & 14) ^ 6) > 4 && jm2Var.changedInstance(t)) || (i & 6) == 4) | jm2Var.changedInstance(zr1Var);
        Object objRememberedValue5 = jm2Var.rememberedValue();
        if (zChangedInstance || objRememberedValue5 == aVar.getEmpty()) {
            objRememberedValue5 = new a(zr1Var, t);
            jm2Var.updateRememberedValue(objRememberedValue5);
        }
        dp4.SideEffect((dm6) objRememberedValue5, jm2Var, 0);
        boolean zChangedInstance2 = jm2Var.changedInstance(zr1Var) | jm2Var.changedInstance(qwVar) | jm2Var.changed(bffVarRememberUpdatedState2) | jm2Var.changed(bffVarRememberUpdatedState);
        Object objRememberedValue6 = jm2Var.rememberedValue();
        if (zChangedInstance2 || objRememberedValue6 == aVar.getEmpty()) {
            objRememberedValue6 = new b(zr1Var, qwVar, bffVarRememberUpdatedState2, bffVarRememberUpdatedState, null);
            jm2Var.updateRememberedValue(objRememberedValue6);
        }
        dp4.LaunchedEffect(zr1Var, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue6, jm2Var, 0);
        bff<T> bffVarAsState = (bff) jqaVar.getValue();
        if (bffVarAsState == null) {
            bffVarAsState = qwVar.asState();
        }
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return bffVarAsState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T> gm6<T, u1h> animateValueAsState$lambda$4(bff<? extends gm6<? super T, u1h>> bffVar) {
        return bffVar.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T> my<T> animateValueAsState$lambda$6(bff<? extends my<T>> bffVar) {
        return bffVar.getValue();
    }

    @qz3(level = uz3.HIDDEN, message = "animate*AsState APIs now have a new label parameter added.")
    @rk2
    public static final /* synthetic */ bff animateRectAsState(ocd ocdVar, my myVar, gm6 gm6Var, jm2 jm2Var, int i, int i2) {
        if ((i2 & 2) != 0) {
            myVar = e;
        }
        my myVar2 = myVar;
        if ((i2 & 4) != 0) {
            gm6Var = null;
        }
        gm6 gm6Var2 = gm6Var;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-782613967, i, -1, "androidx.compose.animation.core.animateRectAsState (AnimateAsState.kt:513)");
        }
        bff bffVarAnimateValueAsState = animateValueAsState(ocdVar, ibh.getVectorConverter(ocd.e), myVar2, null, null, gm6Var2, jm2Var, (i & 14) | ((i << 3) & j.b) | ((i << 9) & 458752), 24);
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return bffVarAnimateValueAsState;
    }

    @qz3(level = uz3.HIDDEN, message = "animate*AsState APIs now have a new label parameter added.")
    @rk2
    public static final /* synthetic */ bff animateIntAsState(int i, my myVar, gm6 gm6Var, jm2 jm2Var, int i2, int i3) {
        if ((i3 & 2) != 0) {
            myVar = f;
        }
        my myVar2 = myVar;
        if ((i3 & 4) != 0) {
            gm6Var = null;
        }
        gm6 gm6Var2 = gm6Var;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-842612981, i2, -1, "androidx.compose.animation.core.animateIntAsState (AnimateAsState.kt:528)");
        }
        bff bffVarAnimateValueAsState = animateValueAsState(Integer.valueOf(i), ibh.getVectorConverter(lt7.a), myVar2, null, null, gm6Var2, jm2Var, (i2 & 14) | ((i2 << 3) & j.b) | ((i2 << 9) & 458752), 24);
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return bffVarAnimateValueAsState;
    }

    @qz3(level = uz3.HIDDEN, message = "animate*AsState APIs now have a new label parameter added.")
    @rk2
    public static final /* synthetic */ bff animateFloatAsState(float f2, my myVar, float f3, gm6 gm6Var, jm2 jm2Var, int i, int i2) {
        if ((i2 & 2) != 0) {
            myVar = a;
        }
        my myVar2 = myVar;
        if ((i2 & 4) != 0) {
            f3 = 0.01f;
        }
        float f4 = f3;
        if ((i2 & 8) != 0) {
            gm6Var = null;
        }
        gm6 gm6Var2 = gm6Var;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(1091643291, i, -1, "androidx.compose.animation.core.animateFloatAsState (AnimateAsState.kt:446)");
        }
        bff<Float> bffVarAnimateFloatAsState = animateFloatAsState(f2, myVar2, f4, null, gm6Var2, jm2Var, (i & zn.b0) | ((i << 3) & 57344), 8);
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return bffVarAnimateFloatAsState;
    }

    @qz3(level = uz3.HIDDEN, message = "animate*AsState APIs now have a new label parameter added.")
    @rk2
    public static final /* synthetic */ bff animateValueAsState(Object obj, wtg wtgVar, my myVar, Object obj2, gm6 gm6Var, jm2 jm2Var, int i, int i2) {
        my myVar2;
        if ((i2 & 4) != 0) {
            Object objRememberedValue = jm2Var.rememberedValue();
            if (objRememberedValue == jm2.a.getEmpty()) {
                objRememberedValue = ny.spring$default(0.0f, 0.0f, null, 7, null);
                jm2Var.updateRememberedValue(objRememberedValue);
            }
            myVar2 = (pcf) objRememberedValue;
        } else {
            myVar2 = myVar;
        }
        Object obj3 = (i2 & 8) != 0 ? null : obj2;
        gm6 gm6Var2 = (i2 & 16) != 0 ? null : gm6Var;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-846382129, i, -1, "androidx.compose.animation.core.animateValueAsState (AnimateAsState.kt:575)");
        }
        int i3 = i & 8;
        bff bffVarAnimateValueAsState = animateValueAsState(obj, wtgVar, myVar2, obj3, "ValueAnimation", gm6Var2, jm2Var, (i3 << 9) | i3 | CpioConstants.C_ISBLK | (i & 14) | (i & 112) | (i & j.b) | (i & 7168) | ((i << 3) & 458752), 0);
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return bffVarAnimateValueAsState;
    }
}
