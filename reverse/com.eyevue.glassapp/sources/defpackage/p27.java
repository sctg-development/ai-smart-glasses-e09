package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class p27 extends ex3 implements wkc {

    @dza
    public dm6<u1h> g1;

    @dza
    public final kk8 h1 = mm8.lazy(mq8.NONE, (dm6) new a());

    @dza
    public final tnf i1 = (tnf) a(new tnf(new b()));

    public static final class a extends ah8 implements dm6<rl2> {
        public a() {
            super(0);
        }

        @Override // defpackage.dm6
        @dza
        public final rl2 invoke() {
            return yl2.ComposeInputMethodManager(yw3.requireView(p27.this));
        }
    }

    public static final class b extends ah8 implements dm6<Boolean> {
        public b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.dm6
        @dza
        public final Boolean invoke() {
            p27.this.getCallback().invoke();
            p27.this.getComposeImm().prepareStylusHandwritingDelegation();
            return Boolean.TRUE;
        }
    }

    public p27(@dza dm6<u1h> dm6Var) {
        this.g1 = dm6Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final rl2 getComposeImm() {
        return (rl2) this.h1.getValue();
    }

    @dza
    public final dm6<u1h> getCallback() {
        return this.g1;
    }

    @dza
    public final tnf getPointerInputNode() {
        return this.i1;
    }

    @Override // defpackage.wkc
    public void onCancelPointerInput() {
        this.i1.onCancelPointerInput();
    }

    @Override // defpackage.wkc
    /* JADX INFO: renamed from: onPointerEvent-H0pRuoY */
    public void mo288onPointerEventH0pRuoY(@dza akc akcVar, @dza ckc ckcVar, long j) {
        this.i1.mo288onPointerEventH0pRuoY(akcVar, ckcVar, j);
    }

    public final void setCallback(@dza dm6<u1h> dm6Var) {
        this.g1 = dm6Var;
    }
}
