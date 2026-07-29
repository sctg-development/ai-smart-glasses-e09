package defpackage;

import androidx.compose.ui.focus.n;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class bc6 extends ex3 implements va6, qee, cv6, ob6 {
    public static final int l1 = 8;
    public final boolean g1;

    @k1b
    public qb6 h1;

    @dza
    public final ac6 i1;

    @dza
    public final cc6 j1 = (cc6) a(new cc6());

    @dza
    public final dc6 k1 = (dc6) a(new dc6());

    public static final class a extends ah8 implements dm6<Boolean> {
        public a() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.dm6
        @dza
        public final Boolean invoke() {
            return Boolean.valueOf(n.requestFocus(bc6.this));
        }
    }

    @si3(c = "androidx.compose.foundation.FocusableNode$onFocusEvent$1", f = "Focusable.kt", i = {}, l = {222}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;

        public b(uy2<? super b> uy2Var) {
            super(2, uy2Var);
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            return bc6.this.new b(uy2Var);
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
            return ((b) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                bc6 bc6Var = bc6.this;
                this.a = 1;
                if (a9e.scrollIntoView$default(bc6Var, null, this, 1, null) == coroutine_suspended) {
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

    public bc6(@k1b voa voaVar) {
        this.i1 = (ac6) a(new ac6(voaVar));
        a(ub6.FocusTargetModifierNode());
    }

    @Override // defpackage.qee
    public void applySemantics(@dza dfe dfeVar) {
        qb6 qb6Var = this.h1;
        boolean z = false;
        if (qb6Var != null && qb6Var.isFocused()) {
            z = true;
        }
        afe.setFocused(dfeVar, z);
        afe.requestFocus$default(dfeVar, null, new a(), 1, null);
    }

    @Override // androidx.compose.ui.e.d
    public boolean getShouldAutoInvalidate() {
        return this.g1;
    }

    @Override // defpackage.va6
    public void onFocusEvent(@dza qb6 qb6Var) {
        if (t08.areEqual(this.h1, qb6Var)) {
            return;
        }
        boolean zIsFocused = qb6Var.isFocused();
        if (zIsFocused) {
            of1.launch$default(getCoroutineScope(), null, null, new b(null), 3, null);
        }
        if (isAttached()) {
            ree.invalidateSemantics(this);
        }
        this.i1.setFocus(zIsFocused);
        this.k1.setFocus(zIsFocused);
        this.j1.setFocus(zIsFocused);
        this.h1 = qb6Var;
    }

    @Override // defpackage.cv6
    public void onGloballyPositioned(@dza ri8 ri8Var) {
        this.k1.onGloballyPositioned(ri8Var);
    }

    public final void update(@k1b voa voaVar) {
        this.i1.update(voaVar);
    }
}
