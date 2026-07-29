package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public class snf extends ex3 implements wkc, va6 {
    public static final int j1 = 8;

    @dza
    public dm6<Boolean> g1;
    public boolean h1;

    @dza
    public final asf i1 = (asf) a(zrf.SuspendingPointerInputModifierNode(new a(null)));

    @si3(c = "androidx.compose.foundation.text.handwriting.StylusHandwritingNode$suspendingPointerInputModifierNode$1", f = "StylusHandwriting.kt", i = {}, l = {132}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends yrf implements wm6<zkc, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;

        /* JADX INFO: renamed from: snf$a$a, reason: collision with other inner class name */
        @p9f({"SMAP\nStylusHandwriting.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StylusHandwriting.kt\nandroidx/compose/foundation/text/handwriting/StylusHandwritingNode$suspendingPointerInputModifierNode$1$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,223:1\n116#2,2:224\n33#2,6:226\n118#2:232\n116#2,2:233\n33#2,6:235\n118#2:241\n*S KotlinDebug\n*F\n+ 1 StylusHandwriting.kt\nandroidx/compose/foundation/text/handwriting/StylusHandwritingNode$suspendingPointerInputModifierNode$1$1\n*L\n160#1:224,2\n160#1:226,6\n160#1:232\n187#1:233,2\n187#1:235,6\n187#1:241\n*E\n"})
        @si3(c = "androidx.compose.foundation.text.handwriting.StylusHandwritingNode$suspendingPointerInputModifierNode$1$1", f = "StylusHandwriting.kt", i = {0, 1, 1, 1, 2, 2}, l = {134, 158, uq9.V1}, m = "invokeSuspend", n = {"$this$awaitEachGesture", "$this$awaitEachGesture", "firstDown", "pass", "$this$awaitEachGesture", "firstDown"}, s = {"L$0", "L$0", "L$1", "L$2", "L$0", "L$1"})
        public static final class C0650a extends jpd implements wm6<ll0, uy2<? super u1h>, Object> {
            public Object a;
            public Object b;
            public int c;
            public /* synthetic */ Object d;
            public final /* synthetic */ snf e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0650a(snf snfVar, uy2<? super C0650a> uy2Var) {
                super(2, uy2Var);
                this.e = snfVar;
            }

            @Override // defpackage.wo0
            @dza
            public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                C0650a c0650a = new C0650a(this.e, uy2Var);
                c0650a.d = obj;
                return c0650a;
            }

            @Override // defpackage.wm6
            @k1b
            public final Object invoke(@dza ll0 ll0Var, @k1b uy2<? super u1h> uy2Var) {
                return ((C0650a) create(ll0Var, uy2Var)).invokeSuspend(u1h.a);
            }

            /* JADX WARN: Code duplicated, block: B:41:0x00e9 A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:44:0x00f7  */
            /* JADX WARN: Code duplicated, block: B:46:0x0104  */
            /* JADX WARN: Code duplicated, block: B:56:0x0123  */
            /* JADX WARN: Code duplicated, block: B:58:0x0138  */
            /* JADX WARN: Code duplicated, block: B:87:0x01c2  */
            /* JADX WARN: Code duplicated, block: B:94:0x011d A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:95:0x0119 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x00e7 -> B:42:0x00ea). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:67:0x017e -> B:69:0x0181). Please report as a decompilation issue!!! */
            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            @Override // defpackage.wo0
            @defpackage.k1b
            public final java.lang.Object invokeSuspend(@defpackage.dza java.lang.Object r18) {
                /*
                    Method dump skipped, instruction units count: 453
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: snf.a.C0650a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        public a(uy2<? super a> uy2Var) {
            super(2, uy2Var);
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            a aVar = snf.this.new a(uy2Var);
            aVar.b = obj;
            return aVar;
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza zkc zkcVar, @k1b uy2<? super u1h> uy2Var) {
            return ((a) create(zkcVar, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                zkc zkcVar = (zkc) this.b;
                C0650a c0650a = new C0650a(snf.this, null);
                this.a = 1;
                if (wd6.awaitEachGesture(zkcVar, c0650a, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
            }
            return u1h.a;
        }
    }

    public snf(@dza dm6<Boolean> dm6Var) {
        this.g1 = dm6Var;
    }

    @dza
    public final dm6<Boolean> getOnHandwritingSlopExceeded() {
        return this.g1;
    }

    @Override // defpackage.wkc
    public void onCancelPointerInput() {
        this.i1.onCancelPointerInput();
    }

    @Override // defpackage.va6
    public void onFocusEvent(@dza qb6 qb6Var) {
        this.h1 = qb6Var.isFocused();
    }

    @Override // defpackage.wkc
    /* JADX INFO: renamed from: onPointerEvent-H0pRuoY */
    public void mo288onPointerEventH0pRuoY(@dza akc akcVar, @dza ckc ckcVar, long j) {
        this.i1.mo288onPointerEventH0pRuoY(akcVar, ckcVar, j);
    }

    public final void resetPointerInputHandler() {
        this.i1.resetPointerInputHandler();
    }

    public final void setOnHandwritingSlopExceeded(@dza dm6<Boolean> dm6Var) {
        this.g1 = dm6Var;
    }
}
