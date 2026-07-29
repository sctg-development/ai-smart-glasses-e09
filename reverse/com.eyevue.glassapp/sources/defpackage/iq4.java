package defpackage;

import androidx.lifecycle.q;

/* JADX INFO: loaded from: classes3.dex */
public final class iq4 implements b94 {

    @dza
    public final q<?> a;

    @dza
    public final x9a<?> b;
    public boolean c;

    @si3(c = "androidx.lifecycle.EmittedSource$dispose$1", f = "CoroutineLiveData.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;

        public a(uy2<? super a> uy2Var) {
            super(2, uy2Var);
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            return iq4.this.new a(uy2Var);
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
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
            iq4.this.removeSource();
            return u1h.a;
        }
    }

    @si3(c = "androidx.lifecycle.EmittedSource$disposeNow$2", f = "CoroutineLiveData.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;

        public b(uy2<? super b> uy2Var) {
            super(2, uy2Var);
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            return iq4.this.new b(uy2Var);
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
            iq4.this.removeSource();
            return u1h.a;
        }
    }

    public iq4(@dza q<?> qVar, @dza x9a<?> x9aVar) {
        t08.checkNotNullParameter(qVar, "source");
        t08.checkNotNullParameter(x9aVar, "mediator");
        this.a = qVar;
        this.b = x9aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @be9
    public final void removeSource() {
        if (this.c) {
            return;
        }
        this.b.removeSource(this.a);
        this.c = true;
    }

    @Override // defpackage.b94
    public void dispose() {
        of1.launch$default(s13.CoroutineScope(g84.getMain().getImmediate()), null, null, new a(null), 3, null);
    }

    @k1b
    public final Object disposeNow(@dza uy2<? super u1h> uy2Var) {
        Object objWithContext = mf1.withContext(g84.getMain().getImmediate(), new b(null), uy2Var);
        return objWithContext == w08.getCOROUTINE_SUSPENDED() ? objWithContext : u1h.a;
    }
}
