package defpackage;

import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
public final class z37 extends e.d implements va6 {

    @k1b
    public qb6 X;

    @dza
    public final kk8 Y = mm8.lazy(mq8.NONE, (dm6) new a());

    public static final class a extends ah8 implements dm6<rl2> {
        public a() {
            super(0);
        }

        @Override // defpackage.dm6
        @dza
        public final rl2 invoke() {
            return yl2.ComposeInputMethodManager(yw3.requireView(z37.this));
        }
    }

    @si3(c = "androidx.compose.foundation.text.handwriting.HandwritingHandlerNode$onFocusEvent$1", f = "HandwritingHandler.android.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;

        public b(uy2<? super b> uy2Var) {
            super(2, uy2Var);
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            return z37.this.new b(uy2Var);
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
            return ((b) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            w08.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            opd.throwOnFailure(obj);
            z37.this.getComposeImm().acceptStylusHandwritingDelegation();
            return u1h.a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final rl2 getComposeImm() {
        return (rl2) this.Y.getValue();
    }

    @Override // defpackage.va6
    public void onFocusEvent(@dza qb6 qb6Var) {
        if (t08.areEqual(this.X, qb6Var)) {
            return;
        }
        this.X = qb6Var;
        if (qb6Var.getHasFocus()) {
            of1.launch$default(getCoroutineScope(), null, null, new b(null), 3, null);
        }
    }
}
