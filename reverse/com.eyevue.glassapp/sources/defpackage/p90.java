package defpackage;

import java.util.List;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
@p9f({"SMAP\nFontListFontFamilyTypefaceAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FontListFontFamilyTypefaceAdapter.kt\nandroidx/compose/ui/text/font/AsyncFontListLoader\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,432:1\n81#2:433\n107#2,2:434\n33#3,6:436\n*S KotlinDebug\n*F\n+ 1 FontListFontFamilyTypefaceAdapter.kt\nandroidx/compose/ui/text/font/AsyncFontListLoader\n*L\n256#1:433\n256#1:434,2\n263#1:436,6\n*E\n"})
public final class p90 implements bff<Object> {
    public static final int C = 0;

    @dza
    public final List<fc6> a;

    @dza
    public final iwg b;

    @dza
    public final ma0 c;

    @dza
    public final gm6<kwg.b, u1h> d;

    @dza
    public final wfc e;

    @dza
    public final jqa f;
    public boolean m = true;

    @si3(c = "androidx.compose.ui.text.font.AsyncFontListLoader", f = "FontListFontFamilyTypefaceAdapter.kt", i = {0, 0, 0, 0, 1, 1, 1}, l = {272, 285}, m = "load", n = {"this", "$this$fastForEach$iv", w9a.q, "index$iv", "this", "$this$fastForEach$iv", "index$iv"}, s = {"L$0", "L$1", "L$2", "I$0", "L$0", "L$1", "I$0"})
    public static final class a extends xy2 {
        public int C;
        public Object a;
        public Object b;
        public Object c;
        public int d;
        public int e;
        public /* synthetic */ Object f;

        public a(uy2<? super a> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.f = obj;
            this.C |= Integer.MIN_VALUE;
            return p90.this.load(this);
        }
    }

    @si3(c = "androidx.compose.ui.text.font.AsyncFontListLoader$load$2$typeface$1", f = "FontListFontFamilyTypefaceAdapter.kt", i = {}, l = {273}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends yrf implements gm6<uy2<? super Object>, Object> {
        public int a;
        public final /* synthetic */ fc6 c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(fc6 fc6Var, uy2<? super b> uy2Var) {
            super(1, uy2Var);
            this.c = fc6Var;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@dza uy2<?> uy2Var) {
            return p90.this.new b(this.c, uy2Var);
        }

        @k1b
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(@k1b uy2<Object> uy2Var) {
            return ((b) create(uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                p90 p90Var = p90.this;
                fc6 fc6Var = this.c;
                this.a = 1;
                obj = p90Var.loadWithTimeoutOrNull$ui_text_release(fc6Var, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
            }
            return obj;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ Object invoke(uy2<? super Object> uy2Var) {
            return invoke2((uy2<Object>) uy2Var);
        }
    }

    @si3(c = "androidx.compose.ui.text.font.AsyncFontListLoader", f = "FontListFontFamilyTypefaceAdapter.kt", i = {0}, l = {304}, m = "loadWithTimeoutOrNull$ui_text_release", n = {"$this$loadWithTimeoutOrNull"}, s = {"L$0"})
    public static final class c extends xy2 {
        public Object a;
        public /* synthetic */ Object b;
        public int d;

        public c(uy2<? super c> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.b = obj;
            this.d |= Integer.MIN_VALUE;
            return p90.this.loadWithTimeoutOrNull$ui_text_release(null, this);
        }
    }

    @si3(c = "androidx.compose.ui.text.font.AsyncFontListLoader$loadWithTimeoutOrNull$2", f = "FontListFontFamilyTypefaceAdapter.kt", i = {}, l = {305}, m = "invokeSuspend", n = {}, s = {})
    public static final class d extends yrf implements wm6<r13, uy2<? super Object>, Object> {
        public int a;
        public final /* synthetic */ fc6 c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(fc6 fc6Var, uy2<? super d> uy2Var) {
            super(2, uy2Var);
            this.c = fc6Var;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            return p90.this.new d(this.c, uy2Var);
        }

        @k1b
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(@dza r13 r13Var, @k1b uy2<Object> uy2Var) {
            return ((d) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                wfc wfcVar = p90.this.e;
                fc6 fc6Var = this.c;
                this.a = 1;
                obj = wfcVar.awaitLoad(fc6Var, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
            }
            return obj;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ Object invoke(r13 r13Var, uy2<? super Object> uy2Var) {
            return invoke2(r13Var, (uy2<Object>) uy2Var);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public p90(@dza List<? extends fc6> list, @dza Object obj, @dza iwg iwgVar, @dza ma0 ma0Var, @dza gm6<? super kwg.b, u1h> gm6Var, @dza wfc wfcVar) {
        this.a = list;
        this.b = iwgVar;
        this.c = ma0Var;
        this.d = gm6Var;
        this.e = wfcVar;
        this.f = o7f.mutableStateOf$default(obj, null, 2, null);
    }

    private void setValue(Object obj) {
        this.f.setValue(obj);
    }

    public final boolean getCacheable$ui_text_release() {
        return this.m;
    }

    @Override // defpackage.bff
    @dza
    public Object getValue() {
        return this.f.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:30:0x008c A[Catch: all -> 0x00f2, TryCatch #0 {all -> 0x00f2, blocks: (B:28:0x0075, B:30:0x008c, B:35:0x00be, B:40:0x00f5), top: B:53:0x0075 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x00b5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:35:0x00be A[Catch: all -> 0x00f2, TRY_LEAVE, TryCatch #0 {all -> 0x00f2, blocks: (B:28:0x0075, B:30:0x008c, B:35:0x00be, B:40:0x00f5), top: B:53:0x0075 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00f5 A[Catch: all -> 0x00f2, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x00f2, blocks: (B:28:0x0075, B:30:0x008c, B:35:0x00be, B:40:0x00f5), top: B:53:0x0075 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x0107 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:43:0x0108  */
    /* JADX WARN: Code duplicated, block: B:45:0x010d  */
    /* JADX WARN: Code duplicated, block: B:53:0x0075 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x0108 -> B:44:0x0109). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x010d -> B:46:0x010f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @defpackage.k1b
    public final java.lang.Object load(@defpackage.dza defpackage.uy2<? super defpackage.u1h> r20) {
        /*
            Method dump skipped, instruction units count: 328
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p90.load(uy2):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @k1b
    public final Object loadWithTimeoutOrNull$ui_text_release(@dza fc6 fc6Var, @dza uy2<Object> uy2Var) {
        c cVar;
        if (uy2Var instanceof c) {
            cVar = (c) uy2Var;
            int i = cVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                cVar.d = i - Integer.MIN_VALUE;
            } else {
                cVar = new c(uy2Var);
            }
        } else {
            cVar = new c(uy2Var);
        }
        Object objWithTimeoutOrNull = cVar.b;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = cVar.d;
        Object obj = null;
        try {
            if (i2 == 0) {
                opd.throwOnFailure(objWithTimeoutOrNull);
                d dVar = new d(fc6Var, null);
                cVar.a = fc6Var;
                cVar.d = 1;
                objWithTimeoutOrNull = pcg.withTimeoutOrNull(15000L, dVar, cVar);
                if (objWithTimeoutOrNull == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fc6Var = (fc6) cVar.a;
                opd.throwOnFailure(objWithTimeoutOrNull);
            }
            obj = objWithTimeoutOrNull;
            return obj;
        } catch (CancellationException e) {
            if (x68.isActive(cVar.getContext())) {
                return obj;
            }
            throw e;
        } catch (Exception e2) {
            h13 h13Var = (h13) cVar.getContext().get(h13.t);
            if (h13Var == null) {
                return obj;
            }
            h13Var.handleException(cVar.getContext(), new IllegalStateException("Unable to load font " + fc6Var, e2));
            return obj;
        }
    }

    public final void setCacheable$ui_text_release(boolean z) {
        this.m = z;
    }
}
