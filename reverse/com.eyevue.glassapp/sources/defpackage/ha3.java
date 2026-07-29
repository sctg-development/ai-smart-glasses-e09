package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nCursorAnimationState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CursorAnimationState.kt\nandroidx/compose/foundation/text/input/internal/CursorAnimationState\n+ 2 SnapshotFloatState.kt\nandroidx/compose/runtime/PrimitiveSnapshotStateKt__SnapshotFloatStateKt\n*L\n1#1,97:1\n76#2:98\n109#2,2:99\n*S KotlinDebug\n*F\n+ 1 CursorAnimationState.kt\nandroidx/compose/foundation/text/input/internal/CursorAnimationState\n*L\n44#1:98\n44#1:99,2\n*E\n"})
public final class ha3 {
    public static final int c = 8;

    @dza
    public AtomicReference<s68> a = new AtomicReference<>(null);

    @dza
    public final loa b = vtc.mutableFloatStateOf(0.0f);

    @si3(c = "androidx.compose.foundation.text.input.internal.CursorAnimationState$snapToVisibleAndAnimate$2", f = "CursorAnimationState.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends yrf implements wm6<r13, uy2<? super Boolean>, Object> {
        public int a;
        public /* synthetic */ Object b;

        /* JADX INFO: renamed from: ha3$a$a, reason: collision with other inner class name */
        @si3(c = "androidx.compose.foundation.text.input.internal.CursorAnimationState$snapToVisibleAndAnimate$2$1", f = "CursorAnimationState.kt", i = {}, l = {69, 77, 79}, m = "invokeSuspend", n = {}, s = {})
        public static final class C0396a extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
            public int a;
            public final /* synthetic */ s68 b;
            public final /* synthetic */ ha3 c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0396a(s68 s68Var, ha3 ha3Var, uy2<? super C0396a> uy2Var) {
                super(2, uy2Var);
                this.b = s68Var;
                this.c = ha3Var;
            }

            @Override // defpackage.wo0
            @dza
            public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                return new C0396a(this.b, this.c, uy2Var);
            }

            @Override // defpackage.wm6
            @k1b
            public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
                return ((C0396a) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
            }

            /* JADX WARN: Code duplicated, block: B:23:0x0049 A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:26:0x0057 A[RETURN] */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0055 -> B:21:0x003a). Please report as a decompilation issue!!! */
            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:23:0x0049
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            @Override // defpackage.wo0
            @defpackage.k1b
            public final java.lang.Object invokeSuspend(@defpackage.dza java.lang.Object r9) {
                /*
                    r8 = this;
                    java.lang.Object r0 = defpackage.w08.getCOROUTINE_SUSPENDED()
                    int r1 = r8.a
                    r2 = 0
                    r3 = 500(0x1f4, double:2.47E-321)
                    r5 = 3
                    r6 = 2
                    r7 = 1
                    if (r1 == 0) goto L2a
                    if (r1 == r7) goto L26
                    if (r1 == r6) goto L22
                    if (r1 != r5) goto L1a
                    defpackage.opd.throwOnFailure(r9)     // Catch: java.lang.Throwable -> L18
                    goto L3a
                L18:
                    r9 = move-exception
                    goto L58
                L1a:
                    java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r9.<init>(r0)
                    throw r9
                L22:
                    defpackage.opd.throwOnFailure(r9)     // Catch: java.lang.Throwable -> L18
                    goto L4a
                L26:
                    defpackage.opd.throwOnFailure(r9)
                    goto L3a
                L2a:
                    defpackage.opd.throwOnFailure(r9)
                    s68 r9 = r8.b
                    if (r9 == 0) goto L3a
                    r8.a = r7
                    java.lang.Object r9 = defpackage.x68.cancelAndJoin(r9, r8)
                    if (r9 != r0) goto L3a
                    return r0
                L3a:
                    ha3 r9 = r8.c     // Catch: java.lang.Throwable -> L18
                    r1 = 1065353216(0x3f800000, float:1.0)
                    defpackage.ha3.access$setCursorAlpha(r9, r1)     // Catch: java.lang.Throwable -> L18
                    r8.a = r6     // Catch: java.lang.Throwable -> L18
                    java.lang.Object r9 = defpackage.qw3.delay(r3, r8)     // Catch: java.lang.Throwable -> L18
                    if (r9 != r0) goto L4a
                    return r0
                L4a:
                    ha3 r9 = r8.c     // Catch: java.lang.Throwable -> L18
                    defpackage.ha3.access$setCursorAlpha(r9, r2)     // Catch: java.lang.Throwable -> L18
                    r8.a = r5     // Catch: java.lang.Throwable -> L18
                    java.lang.Object r9 = defpackage.qw3.delay(r3, r8)     // Catch: java.lang.Throwable -> L18
                    if (r9 != r0) goto L3a
                    return r0
                L58:
                    ha3 r0 = r8.c
                    defpackage.ha3.access$setCursorAlpha(r0, r2)
                    throw r9
                */
                throw new UnsupportedOperationException("Method not decompiled: ha3.a.C0396a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        public a(uy2<? super a> uy2Var) {
            super(2, uy2Var);
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            a aVar = ha3.this.new a(uy2Var);
            aVar.b = obj;
            return aVar;
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza r13 r13Var, @k1b uy2<? super Boolean> uy2Var) {
            return ((a) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            w08.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            opd.throwOnFailure(obj);
            return fb1.boxBoolean(fra.a(ha3.this.a, null, of1.launch$default((r13) this.b, null, null, new C0396a((s68) ha3.this.a.getAndSet(null), ha3.this, null), 3, null)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setCursorAlpha(float f) {
        this.b.setFloatValue(f);
    }

    public final void cancelAndHide() {
        s68 andSet = this.a.getAndSet(null);
        if (andSet != null) {
            s68.a.cancel$default(andSet, (CancellationException) null, 1, (Object) null);
        }
    }

    public final float getCursorAlpha() {
        return this.b.getFloatValue();
    }

    @k1b
    public final Object snapToVisibleAndAnimate(@dza uy2<? super u1h> uy2Var) {
        Object objCoroutineScope = s13.coroutineScope(new a(null), uy2Var);
        return objCoroutineScope == w08.getCOROUTINE_SUSPENDED() ? objCoroutineScope : u1h.a;
    }
}
