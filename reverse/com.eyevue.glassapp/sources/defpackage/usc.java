package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class usc {

    @p9f({"SMAP\nPressDownGesture.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PressDownGesture.kt\nandroidx/compose/foundation/text/input/internal/selection/PressDownGestureKt$detectPressDownGesture$2\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,49:1\n101#2,2:50\n33#2,6:52\n103#2:58\n*S KotlinDebug\n*F\n+ 1 PressDownGesture.kt\nandroidx/compose/foundation/text/input/internal/selection/PressDownGestureKt$detectPressDownGesture$2\n*L\n40#1:50,2\n40#1:52,6\n40#1:58\n*E\n"})
    @si3(c = "androidx.compose.foundation.text.input.internal.selection.PressDownGestureKt$detectPressDownGesture$2", f = "PressDownGesture.kt", i = {0, 1, 1}, l = {33, 39}, m = "invokeSuspend", n = {"$this$awaitEachGesture", "$this$awaitEachGesture", "down"}, s = {"L$0", "L$0", "L$1"})
    public static final class a extends jpd implements wm6<ll0, uy2<? super u1h>, Object> {
        public Object a;
        public int b;
        public /* synthetic */ Object c;
        public final /* synthetic */ fxf d;
        public final /* synthetic */ dm6<u1h> e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(fxf fxfVar, dm6<u1h> dm6Var, uy2<? super a> uy2Var) {
            super(2, uy2Var);
            this.d = fxfVar;
            this.e = dm6Var;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            a aVar = new a(this.d, this.e, uy2Var);
            aVar.c = obj;
            return aVar;
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza ll0 ll0Var, @k1b uy2<? super u1h> uy2Var) {
            return ((a) create(ll0Var, uy2Var)).invokeSuspend(u1h.a);
        }

        /* JADX WARN: Code duplicated, block: B:18:0x0061 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:21:0x006f  */
        /* JADX WARN: Code duplicated, block: B:23:0x0083  */
        /* JADX WARN: Code duplicated, block: B:30:0x008d A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:32:0x008a A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x005f -> B:19:0x0062). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:21:0x006f
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // defpackage.wo0
        @defpackage.k1b
        public final java.lang.Object invokeSuspend(@defpackage.dza java.lang.Object r13) {
            /*
                r12 = this;
                java.lang.Object r0 = defpackage.w08.getCOROUTINE_SUSPENDED()
                int r1 = r12.b
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L2a
                if (r1 == r3) goto L22
                if (r1 != r2) goto L1a
                java.lang.Object r1 = r12.a
                okc r1 = (defpackage.okc) r1
                java.lang.Object r4 = r12.c
                ll0 r4 = (defpackage.ll0) r4
                defpackage.opd.throwOnFailure(r13)
                goto L62
            L1a:
                java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r13.<init>(r0)
                throw r13
            L22:
                java.lang.Object r1 = r12.c
                ll0 r1 = (defpackage.ll0) r1
                defpackage.opd.throwOnFailure(r13)
                goto L43
            L2a:
                defpackage.opd.throwOnFailure(r13)
                java.lang.Object r13 = r12.c
                r1 = r13
                ll0 r1 = (defpackage.ll0) r1
                r12.c = r1
                r12.b = r3
                r5 = 0
                r6 = 0
                r8 = 2
                r9 = 0
                r4 = r1
                r7 = r12
                java.lang.Object r13 = defpackage.exf.awaitFirstDown$default(r4, r5, r6, r7, r8, r9)
                if (r13 != r0) goto L43
                return r0
            L43:
                okc r13 = (defpackage.okc) r13
                fxf r4 = r12.d
                long r5 = r13.m3606getPositionF1C5BW0()
                r4.mo1910onEventk4lQ0M(r5)
                dm6<u1h> r4 = r12.e
                if (r4 == 0) goto L92
                r4 = r1
                r1 = r13
            L54:
                r12.c = r4
                r12.a = r1
                r12.b = r2
                r13 = 0
                java.lang.Object r13 = defpackage.ll0.awaitPointerEvent$default(r4, r13, r12, r3, r13)
                if (r13 != r0) goto L62
                return r0
            L62:
                akc r13 = (defpackage.akc) r13
                java.util.List r13 = r13.getChanges()
                int r5 = r13.size()
                r6 = 0
            L6d:
                if (r6 >= r5) goto L8d
                java.lang.Object r7 = r13.get(r6)
                okc r7 = (defpackage.okc) r7
                long r8 = r7.m3604getIdJ3iCeTQ()
                long r10 = r1.m3604getIdJ3iCeTQ()
                boolean r8 = defpackage.mkc.m3288equalsimpl0(r8, r10)
                if (r8 == 0) goto L8a
                boolean r7 = r7.getPressed()
                if (r7 == 0) goto L8a
                goto L54
            L8a:
                int r6 = r6 + 1
                goto L6d
            L8d:
                dm6<u1h> r13 = r12.e
                r13.invoke()
            L92:
                u1h r13 = defpackage.u1h.a
                return r13
            */
            throw new UnsupportedOperationException("Method not decompiled: usc.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @k1b
    public static final Object detectPressDownGesture(@dza zkc zkcVar, @dza fxf fxfVar, @k1b dm6<u1h> dm6Var, @dza uy2<? super u1h> uy2Var) {
        Object objAwaitEachGesture = wd6.awaitEachGesture(zkcVar, new a(fxfVar, dm6Var, null), uy2Var);
        return objAwaitEachGesture == w08.getCOROUTINE_SUSPENDED() ? objAwaitEachGesture : u1h.a;
    }

    public static /* synthetic */ Object detectPressDownGesture$default(zkc zkcVar, fxf fxfVar, dm6 dm6Var, uy2 uy2Var, int i, Object obj) {
        if ((i & 2) != 0) {
            dm6Var = null;
        }
        return detectPressDownGesture(zkcVar, fxfVar, dm6Var, uy2Var);
    }
}
