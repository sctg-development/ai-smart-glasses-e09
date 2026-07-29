package defpackage;

import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class hbe {
    public static final int f = 8;

    @dza
    public final bff<Character> a;

    @dza
    public final r1c b = new r1c(new c(this));

    @dza
    public final w42 c = new w42() { // from class: gbe
        @Override // defpackage.w42
        public final int transform(int i, int i2) {
            return hbe.codepointTransformation$lambda$0(this.b, i, i2);
        }
    };

    @dza
    public final e d = androidx.compose.ui.focus.b.onFocusChanged(e.m0, new a());

    @dza
    public final zr1<u1h> e = ms1.Channel$default(Integer.MAX_VALUE, null, null, 6, null);

    public static final class a extends ah8 implements gm6<qb6, u1h> {
        public a() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(qb6 qb6Var) {
            invoke2(qb6Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza qb6 qb6Var) {
            if (qb6Var.isFocused()) {
                return;
            }
            hbe.this.getPasswordInputTransformation().hide();
        }
    }

    @si3(c = "androidx.compose.foundation.text.SecureTextFieldController$observeHideEvents$2", f = "BasicSecureTextField.kt", i = {}, l = {242}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends yrf implements wm6<u1h, uy2<? super u1h>, Object> {
        public int a;

        public b(uy2<? super b> uy2Var) {
            super(2, uy2Var);
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            return hbe.this.new b(uy2Var);
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza u1h u1hVar, @k1b uy2<? super u1h> uy2Var) {
            return ((b) create(u1hVar, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                this.a = 1;
                if (qw3.delay(1500L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
            }
            hbe.this.getPasswordInputTransformation().hide();
            return u1h.a;
        }
    }

    public /* synthetic */ class c extends eo6 implements dm6<u1h> {
        public c(Object obj) {
            super(0, obj, hbe.class, "scheduleHide", "scheduleHide()V", 0);
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((hbe) this.receiver).scheduleHide();
        }
    }

    public hbe(@dza bff<Character> bffVar) {
        this.a = bffVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int codepointTransformation$lambda$0(hbe hbeVar, int i, int i2) {
        return i == hbeVar.b.getRevealCodepointIndex$foundation_release() ? i2 : hbeVar.a.getValue().charValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void scheduleHide() {
        if (ts1.m4520isFailureimpl(this.e.mo1088trySendJP2dKIU(u1h.a))) {
            this.b.hide();
        }
    }

    @dza
    public final w42 getCodepointTransformation() {
        return this.c;
    }

    @dza
    public final e getFocusChangeModifier() {
        return this.d;
    }

    @dza
    public final r1c getPasswordInputTransformation() {
        return this.b;
    }

    @k1b
    public final Object observeHideEvents(@dza uy2<? super u1h> uy2Var) {
        Object objCollectLatest = mv5.collectLatest(mv5.consumeAsFlow(this.e), new b(null), uy2Var);
        return objCollectLatest == w08.getCOROUTINE_SUSPENDED() ? objCollectLatest : u1h.a;
    }
}
