package defpackage;

import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class ju implements wgc, r13 {
    public static final int e = 8;

    @dza
    public final View a;

    @dza
    public final o4g b;

    @dza
    public final r13 c;

    @dza
    public final AtomicReference<ome.a<Object>> d = ome.m3775constructorimpl();

    @si3(c = "androidx.compose.ui.platform.AndroidPlatformTextInputSession", f = "AndroidPlatformTextInputSession.android.kt", i = {}, l = {73}, m = "startInputMethod", n = {}, s = {})
    public static final class a extends xy2 {
        public /* synthetic */ Object a;
        public int c;

        public a(uy2<? super a> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.a = obj;
            this.c |= Integer.MIN_VALUE;
            return ju.this.startInputMethod(null, this);
        }
    }

    public static final class b extends ah8 implements gm6<r13, gr7> {
        public final /* synthetic */ rgc a;
        public final /* synthetic */ ju b;

        public static final class a extends ah8 implements dm6<u1h> {
            public final /* synthetic */ ju a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ju juVar) {
                super(0);
                this.a = juVar;
            }

            @Override // defpackage.dm6
            public /* bridge */ /* synthetic */ u1h invoke() {
                invoke2();
                return u1h.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                s13.cancel$default(this.a.c, null, 1, null);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(rgc rgcVar, ju juVar) {
            super(1);
            this.a = rgcVar;
            this.b = juVar;
        }

        @Override // defpackage.gm6
        @dza
        public final gr7 invoke(@dza r13 r13Var) {
            return new gr7(this.a, new a(this.b));
        }
    }

    @p9f({"SMAP\nAndroidPlatformTextInputSession.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidPlatformTextInputSession.android.kt\nandroidx/compose/ui/platform/AndroidPlatformTextInputSession$startInputMethod$3\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,184:1\n314#2,11:185\n*S KotlinDebug\n*F\n+ 1 AndroidPlatformTextInputSession.android.kt\nandroidx/compose/ui/platform/AndroidPlatformTextInputSession$startInputMethod$3\n*L\n82#1:185,11\n*E\n"})
    @si3(c = "androidx.compose.ui.platform.AndroidPlatformTextInputSession$startInputMethod$3", f = "AndroidPlatformTextInputSession.android.kt", i = {0}, l = {185}, m = "invokeSuspend", n = {"methodSession"}, s = {"L$0"})
    public static final class c extends yrf implements wm6<gr7, uy2<?>, Object> {
        public Object a;
        public int b;
        public /* synthetic */ Object c;

        public static final class a extends ah8 implements gm6<Throwable, u1h> {
            public final /* synthetic */ gr7 a;
            public final /* synthetic */ ju b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(gr7 gr7Var, ju juVar) {
                super(1);
                this.a = gr7Var;
                this.b = juVar;
            }

            @Override // defpackage.gm6
            public /* bridge */ /* synthetic */ u1h invoke(Throwable th) {
                invoke2(th);
                return u1h.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@k1b Throwable th) {
                this.a.dispose();
                this.b.b.stopInput();
            }
        }

        public c(uy2<? super c> uy2Var) {
            super(2, uy2Var);
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            c cVar = ju.this.new c(uy2Var);
            cVar.c = obj;
            return cVar;
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza gr7 gr7Var, @k1b uy2<?> uy2Var) {
            return ((c) create(gr7Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.b;
            if (i == 0) {
                opd.throwOnFailure(obj);
                gr7 gr7Var = (gr7) this.c;
                ju juVar = ju.this;
                this.c = gr7Var;
                this.a = juVar;
                this.b = 1;
                mo1 mo1Var = new mo1(v08.intercepted(this), 1);
                mo1Var.initCancellability();
                juVar.b.startInput();
                mo1Var.invokeOnCancellation(new a(gr7Var, juVar));
                Object result = mo1Var.getResult();
                if (result == w08.getCOROUTINE_SUSPENDED()) {
                    zi3.probeCoroutineSuspended(this);
                }
                if (result == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
            }
            throw new bg8();
        }
    }

    public ju(@dza View view, @dza o4g o4gVar, @dza r13 r13Var) {
        this.a = view;
        this.b = o4gVar;
        this.c = r13Var;
    }

    @k1b
    public final InputConnection createInputConnection(@dza EditorInfo editorInfo) {
        gr7 gr7Var = (gr7) ome.m3779getCurrentSessionimpl(this.d);
        if (gr7Var != null) {
            return gr7Var.createInputConnection(editorInfo);
        }
        return null;
    }

    @Override // defpackage.r13
    @dza
    public y03 getCoroutineContext() {
        return this.c.getCoroutineContext();
    }

    @Override // defpackage.vgc
    @dza
    public View getView() {
        return this.a;
    }

    public final boolean isReadyForConnection() {
        gr7 gr7Var = (gr7) ome.m3779getCurrentSessionimpl(this.d);
        return gr7Var != null && gr7Var.isActive();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.vgc
    @k1b
    public Object startInputMethod(@dza rgc rgcVar, @dza uy2<?> uy2Var) {
        a aVar;
        if (uy2Var instanceof a) {
            aVar = (a) uy2Var;
            int i = aVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                aVar.c = i - Integer.MIN_VALUE;
            } else {
                aVar = new a(uy2Var);
            }
        } else {
            aVar = new a(uy2Var);
        }
        Object obj = aVar.a;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = aVar.c;
        if (i2 == 0) {
            opd.throwOnFailure(obj);
            AtomicReference<ome.a<Object>> atomicReference = this.d;
            b bVar = new b(rgcVar, this);
            c cVar = new c(null);
            aVar.c = 1;
            if (ome.m3782withSessionCancellingPreviousimpl(atomicReference, bVar, cVar, aVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            opd.throwOnFailure(obj);
        }
        throw new bg8();
    }
}
