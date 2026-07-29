package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nInfiniteTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InfiniteTransition.kt\nandroidx/compose/animation/core/InfiniteTransition\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n*L\n1#1,364:1\n1208#2:365\n1187#2,2:366\n81#3:368\n107#3,2:369\n81#3:371\n107#3,2:372\n1223#4,6:374\n1223#4,6:380\n460#5,11:386\n*S KotlinDebug\n*F\n+ 1 InfiniteTransition.kt\nandroidx/compose/animation/core/InfiniteTransition\n*L\n150#1:365\n150#1:366,2\n151#1:368\n151#1:369,2\n153#1:371\n153#1:372,2\n173#1:374,6\n177#1:380,6\n217#1:386,11\n*E\n"})
public final class po7 {
    public static final int f = 8;

    @dza
    public final String a;

    @dza
    public final pqa<a<?, ?>> b = new pqa<>(new a[16], 0);

    @dza
    public final jqa c = o7f.mutableStateOf$default(Boolean.FALSE, null, 2, null);
    public long d = Long.MIN_VALUE;

    @dza
    public final jqa e = o7f.mutableStateOf$default(Boolean.TRUE, null, 2, null);

    @p9f({"SMAP\nInfiniteTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InfiniteTransition.kt\nandroidx/compose/animation/core/InfiniteTransition$TransitionAnimationState\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,364:1\n81#2:365\n107#2,2:366\n*S KotlinDebug\n*F\n+ 1 InfiniteTransition.kt\nandroidx/compose/animation/core/InfiniteTransition$TransitionAnimationState\n*L\n76#1:365\n76#1:366,2\n*E\n"})
    public final class a<T, V extends wy> implements bff<T> {
        public boolean C;
        public boolean F;
        public long H;
        public T a;
        public T b;

        @dza
        public final wtg<T, V> c;

        @dza
        public final String d;

        @dza
        public final jqa e;

        @dza
        public my<T> f;

        @dza
        public rxf<T, V> m;

        public a(T t, @dza T t2, @dza wtg<T, V> wtgVar, @dza my<T> myVar, String str) {
            this.a = t;
            this.b = t2;
            this.c = wtgVar;
            this.d = str;
            this.e = o7f.mutableStateOf$default(t, null, 2, null);
            this.f = myVar;
            this.m = new rxf<>(this.f, wtgVar, this.a, this.b, (wy) null, 16, (oo3) null);
        }

        @dza
        public final rxf<T, V> getAnimation() {
            return this.m;
        }

        @dza
        public final my<T> getAnimationSpec() {
            return this.f;
        }

        public final T getInitialValue$animation_core_release() {
            return this.a;
        }

        @dza
        public final String getLabel() {
            return this.d;
        }

        public final T getTargetValue$animation_core_release() {
            return this.b;
        }

        @dza
        public final wtg<T, V> getTypeConverter() {
            return this.c;
        }

        @Override // defpackage.bff
        public T getValue() {
            return this.e.getValue();
        }

        public final boolean isFinished$animation_core_release() {
            return this.C;
        }

        public final void onPlayTimeChanged$animation_core_release(long j) {
            po7.this.setRefreshChildNeeded(false);
            if (this.F) {
                this.F = false;
                this.H = j;
            }
            long j2 = j - this.H;
            setValue$animation_core_release(this.m.getValueFromNanos(j2));
            this.C = this.m.isFinishedFromNanos(j2);
        }

        public final void reset$animation_core_release() {
            this.F = true;
        }

        public final void setAnimation$animation_core_release(@dza rxf<T, V> rxfVar) {
            this.m = rxfVar;
        }

        public final void setFinished$animation_core_release(boolean z) {
            this.C = z;
        }

        public final void setInitialValue$animation_core_release(T t) {
            this.a = t;
        }

        public final void setTargetValue$animation_core_release(T t) {
            this.b = t;
        }

        public void setValue$animation_core_release(T t) {
            this.e.setValue(t);
        }

        public final void skipToEnd$animation_core_release() {
            setValue$animation_core_release(this.m.getTargetValue());
            this.F = true;
        }

        public final void updateValues$animation_core_release(T t, T t2, @dza my<T> myVar) {
            this.a = t;
            this.b = t2;
            this.f = myVar;
            this.m = new rxf<>(myVar, this.c, t, t2, (wy) null, 16, (oo3) null);
            po7.this.setRefreshChildNeeded(true);
            this.C = false;
            this.F = true;
        }
    }

    @si3(c = "androidx.compose.animation.core.InfiniteTransition$run$1$1", f = "InfiniteTransition.kt", i = {0, 0, 1, 1}, l = {181, 205}, m = "invokeSuspend", n = {"$this$LaunchedEffect", "durationScale", "$this$LaunchedEffect", "durationScale"}, s = {"L$0", "L$1", "L$0", "L$1"})
    public static final class b extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public Object a;
        public int b;
        public /* synthetic */ Object c;
        public final /* synthetic */ jqa<bff<Long>> d;
        public final /* synthetic */ po7 e;

        @p9f({"SMAP\nInfiniteTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InfiniteTransition.kt\nandroidx/compose/animation/core/InfiniteTransition$run$1$1$1\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n*L\n1#1,364:1\n460#2,11:365\n460#2,11:376\n*S KotlinDebug\n*F\n+ 1 InfiniteTransition.kt\nandroidx/compose/animation/core/InfiniteTransition$run$1$1$1\n*L\n187#1:365,11\n194#1:376,11\n*E\n"})
        public static final class a extends ah8 implements gm6<Long, u1h> {
            public final /* synthetic */ jqa<bff<Long>> a;
            public final /* synthetic */ po7 b;
            public final /* synthetic */ gdd.e c;
            public final /* synthetic */ r13 d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(jqa<bff<Long>> jqaVar, po7 po7Var, gdd.e eVar, r13 r13Var) {
                super(1);
                this.a = jqaVar;
                this.b = po7Var;
                this.c = eVar;
                this.d = r13Var;
            }

            @Override // defpackage.gm6
            public /* bridge */ /* synthetic */ u1h invoke(Long l) {
                invoke(l.longValue());
                return u1h.a;
            }

            public final void invoke(long j) {
                bff<Long> value = this.a.getValue();
                long jLongValue = value != null ? value.getValue().longValue() : j;
                int i = 0;
                if (this.b.d == Long.MIN_VALUE || this.c.a != vrf.getDurationScale(this.d.getCoroutineContext())) {
                    this.b.d = j;
                    pqa pqaVar = this.b.b;
                    int size = pqaVar.getSize();
                    if (size > 0) {
                        Object[] content = pqaVar.getContent();
                        int i2 = 0;
                        do {
                            ((a) content[i2]).reset$animation_core_release();
                            i2++;
                        } while (i2 < size);
                    }
                    this.c.a = vrf.getDurationScale(this.d.getCoroutineContext());
                }
                if (this.c.a != 0.0f) {
                    this.b.onFrame((long) ((jLongValue - this.b.d) / this.c.a));
                    return;
                }
                pqa pqaVar2 = this.b.b;
                int size2 = pqaVar2.getSize();
                if (size2 > 0) {
                    Object[] content2 = pqaVar2.getContent();
                    do {
                        ((a) content2[i]).skipToEnd$animation_core_release();
                        i++;
                    } while (i < size2);
                }
            }
        }

        /* JADX INFO: renamed from: po7$b$b, reason: collision with other inner class name */
        public static final class C0600b extends ah8 implements dm6<Float> {
            public final /* synthetic */ r13 a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0600b(r13 r13Var) {
                super(0);
                this.a = r13Var;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // defpackage.dm6
            @dza
            public final Float invoke() {
                return Float.valueOf(vrf.getDurationScale(this.a.getCoroutineContext()));
            }
        }

        @si3(c = "androidx.compose.animation.core.InfiniteTransition$run$1$1$3", f = "InfiniteTransition.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class c extends yrf implements wm6<Float, uy2<? super Boolean>, Object> {
            public int a;
            public /* synthetic */ float b;

            public c(uy2<? super c> uy2Var) {
                super(2, uy2Var);
            }

            @Override // defpackage.wo0
            @dza
            public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                c cVar = new c(uy2Var);
                cVar.b = ((Number) obj).floatValue();
                return cVar;
            }

            @k1b
            public final Object invoke(float f, @k1b uy2<? super Boolean> uy2Var) {
                return ((c) create(Float.valueOf(f), uy2Var)).invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            @k1b
            public final Object invokeSuspend(@dza Object obj) {
                w08.getCOROUTINE_SUSPENDED();
                if (this.a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
                return fb1.boxBoolean(this.b > 0.0f);
            }

            @Override // defpackage.wm6
            public /* bridge */ /* synthetic */ Object invoke(Float f, uy2<? super Boolean> uy2Var) {
                return invoke(f.floatValue(), uy2Var);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(jqa<bff<Long>> jqaVar, po7 po7Var, uy2<? super b> uy2Var) {
            super(2, uy2Var);
            this.d = jqaVar;
            this.e = po7Var;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            b bVar = new b(this.d, this.e, uy2Var);
            bVar.c = obj;
            return bVar;
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
            return ((b) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        /* JADX WARN: Code duplicated, block: B:13:0x0055 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:16:0x005d  */
        /* JADX WARN: Code duplicated, block: B:18:0x0078 A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x005b -> B:11:0x0040). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0076 -> B:11:0x0040). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:0:?
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // defpackage.wo0
        @defpackage.k1b
        public final java.lang.Object invokeSuspend(@defpackage.dza java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = defpackage.w08.getCOROUTINE_SUSPENDED()
                int r1 = r7.b
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L30
                if (r1 == r3) goto L23
                if (r1 != r2) goto L1b
                java.lang.Object r1 = r7.a
                gdd$e r1 = (gdd.e) r1
                java.lang.Object r4 = r7.c
                r13 r4 = (defpackage.r13) r4
                defpackage.opd.throwOnFailure(r8)
                r8 = r4
                goto L40
            L1b:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            L23:
                java.lang.Object r1 = r7.a
                gdd$e r1 = (gdd.e) r1
                java.lang.Object r4 = r7.c
                r13 r4 = (defpackage.r13) r4
                defpackage.opd.throwOnFailure(r8)
                r8 = r4
                goto L56
            L30:
                defpackage.opd.throwOnFailure(r8)
                java.lang.Object r8 = r7.c
                r13 r8 = (defpackage.r13) r8
                gdd$e r1 = new gdd$e
                r1.<init>()
                r4 = 1065353216(0x3f800000, float:1.0)
                r1.a = r4
            L40:
                po7$b$a r4 = new po7$b$a
                jqa<bff<java.lang.Long>> r5 = r7.d
                po7 r6 = r7.e
                r4.<init>(r5, r6, r1, r8)
                r7.c = r8
                r7.a = r1
                r7.b = r3
                java.lang.Object r4 = defpackage.mo7.withInfiniteAnimationFrameNanos(r4, r7)
                if (r4 != r0) goto L56
                return r0
            L56:
                float r4 = r1.a
                r5 = 0
                int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
                if (r4 != 0) goto L40
                po7$b$b r4 = new po7$b$b
                r4.<init>(r8)
                iu5 r4 = defpackage.j7f.snapshotFlow(r4)
                po7$b$c r5 = new po7$b$c
                r6 = 0
                r5.<init>(r6)
                r7.c = r8
                r7.a = r1
                r7.b = r2
                java.lang.Object r4 = defpackage.mv5.first(r4, r5, r7)
                if (r4 != r0) goto L40
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: po7.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static final class c extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ int b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(int i) {
            super(2);
            this.b = i;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            po7.this.run$animation_core_release(jm2Var, oad.updateChangedFlags(this.b | 1));
        }
    }

    public po7(@dza String str) {
        this.a = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean getRefreshChildNeeded() {
        return ((Boolean) this.c.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean isRunning() {
        return ((Boolean) this.e.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onFrame(long j) {
        boolean z;
        pqa<a<?, ?>> pqaVar = this.b;
        int size = pqaVar.getSize();
        if (size > 0) {
            a<?, ?>[] content = pqaVar.getContent();
            z = true;
            int i = 0;
            do {
                a<?, ?> aVar = content[i];
                if (!aVar.isFinished$animation_core_release()) {
                    aVar.onPlayTimeChanged$animation_core_release(j);
                }
                if (!aVar.isFinished$animation_core_release()) {
                    z = false;
                }
                i++;
            } while (i < size);
        } else {
            z = true;
        }
        setRunning(!z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setRefreshChildNeeded(boolean z) {
        this.c.setValue(Boolean.valueOf(z));
    }

    private final void setRunning(boolean z) {
        this.e.setValue(Boolean.valueOf(z));
    }

    public final void addAnimation$animation_core_release(@dza a<?, ?> aVar) {
        this.b.add(aVar);
        setRefreshChildNeeded(true);
    }

    @dza
    public final List<a<?, ?>> getAnimations() {
        return this.b.asMutableList();
    }

    @dza
    public final String getLabel() {
        return this.a;
    }

    public final void removeAnimation$animation_core_release(@dza a<?, ?> aVar) {
        this.b.remove(aVar);
    }

    @rk2
    public final void run$animation_core_release(@k1b jm2 jm2Var, int i) {
        int i2;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(-318043801);
        if ((i & 6) == 0) {
            i2 = (jm2VarStartRestartGroup.changedInstance(this) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && jm2VarStartRestartGroup.getSkipping()) {
            jm2VarStartRestartGroup.skipToGroupEnd();
        } else {
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-318043801, i2, -1, "androidx.compose.animation.core.InfiniteTransition.run (InfiniteTransition.kt:171)");
            }
            Object objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
            jm2.a aVar = jm2.a;
            if (objRememberedValue == aVar.getEmpty()) {
                objRememberedValue = o7f.mutableStateOf$default(null, null, 2, null);
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            jqa jqaVar = (jqa) objRememberedValue;
            if (isRunning() || getRefreshChildNeeded()) {
                jm2VarStartRestartGroup.startReplaceGroup(1719915818);
                boolean zChangedInstance = jm2VarStartRestartGroup.changedInstance(this);
                Object objRememberedValue2 = jm2VarStartRestartGroup.rememberedValue();
                if (zChangedInstance || objRememberedValue2 == aVar.getEmpty()) {
                    objRememberedValue2 = new b(jqaVar, this, null);
                    jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                dp4.LaunchedEffect(this, (wm6<? super r13, ? super uy2<? super u1h>, ? extends Object>) objRememberedValue2, jm2VarStartRestartGroup, i2 & 14);
                jm2VarStartRestartGroup.endReplaceGroup();
            } else {
                jm2VarStartRestartGroup.startReplaceGroup(1721436120);
                jm2VarStartRestartGroup.endReplaceGroup();
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
        i8e i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new c(i));
        }
    }
}
