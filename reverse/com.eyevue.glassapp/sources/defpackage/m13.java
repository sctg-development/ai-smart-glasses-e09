package defpackage;

import androidx.lifecycle.q;

/* JADX INFO: loaded from: classes3.dex */
public final class m13<T> extends x9a<T> {

    @k1b
    public w41<T> n;

    @k1b
    public iq4 o;

    public static final class a extends ah8 implements dm6<u1h> {
        public final /* synthetic */ m13<T> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(m13<T> m13Var) {
            super(0);
            this.a = m13Var;
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.a.n = null;
        }
    }

    @si3(c = "androidx.lifecycle.CoroutineLiveData", f = "CoroutineLiveData.kt", i = {0}, l = {235}, m = "clearSource$lifecycle_livedata_release", n = {"this"}, s = {"L$0"})
    public static final class b extends xy2 {
        public Object a;
        public /* synthetic */ Object b;
        public final /* synthetic */ m13<T> c;
        public int d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(m13<T> m13Var, uy2<? super b> uy2Var) {
            super(uy2Var);
            this.c = m13Var;
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.b = obj;
            this.d |= Integer.MIN_VALUE;
            return this.c.clearSource$lifecycle_livedata_release(this);
        }
    }

    @si3(c = "androidx.lifecycle.CoroutineLiveData", f = "CoroutineLiveData.kt", i = {0, 0, 1}, l = {rb2.j, rb2.k}, m = "emitSource$lifecycle_livedata_release", n = {"this", "source", "this"}, s = {"L$0", "L$1", "L$0"})
    public static final class c extends xy2 {
        public Object a;
        public Object b;
        public /* synthetic */ Object c;
        public final /* synthetic */ m13<T> d;
        public int e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(m13<T> m13Var, uy2<? super c> uy2Var) {
            super(uy2Var);
            this.d = m13Var;
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.c = obj;
            this.e |= Integer.MIN_VALUE;
            return this.d.emitSource$lifecycle_livedata_release(null, this);
        }
    }

    public /* synthetic */ m13(y03 y03Var, long j, wm6 wm6Var, int i, oo3 oo3Var) {
        this((i & 1) != 0 ? tr4.a : y03Var, (i & 2) != 0 ? 5000L : j, wm6Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @k1b
    public final Object clearSource$lifecycle_livedata_release(@dza uy2<? super u1h> uy2Var) {
        b bVar;
        m13<T> m13Var;
        if (uy2Var instanceof b) {
            bVar = (b) uy2Var;
            int i = bVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                bVar.d = i - Integer.MIN_VALUE;
            } else {
                bVar = new b(this, uy2Var);
            }
        } else {
            bVar = new b(this, uy2Var);
        }
        Object obj = bVar.b;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = bVar.d;
        if (i2 == 0) {
            opd.throwOnFailure(obj);
            iq4 iq4Var = this.o;
            if (iq4Var != null) {
                bVar.a = this;
                bVar.d = 1;
                if (iq4Var.disposeNow(bVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            m13Var = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            m13Var = (m13) bVar.a;
            opd.throwOnFailure(obj);
        }
        m13Var.o = null;
        return u1h.a;
    }

    @Override // defpackage.x9a, androidx.lifecycle.q
    public void d() {
        super.d();
        w41<T> w41Var = this.n;
        if (w41Var != null) {
            w41Var.maybeRun();
        }
    }

    @Override // defpackage.x9a, androidx.lifecycle.q
    public void e() {
        super.e();
        w41<T> w41Var = this.n;
        if (w41Var != null) {
            w41Var.cancel();
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @k1b
    public final Object emitSource$lifecycle_livedata_release(@dza q<T> qVar, @dza uy2<? super b94> uy2Var) {
        c cVar;
        q<T> qVar2;
        m13 m13Var;
        m13 m13Var2;
        if (uy2Var instanceof c) {
            cVar = (c) uy2Var;
            int i = cVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                cVar.e = i - Integer.MIN_VALUE;
            } else {
                cVar = new c(this, uy2Var);
            }
        } else {
            cVar = new c(this, uy2Var);
        }
        Object objAddDisposableSource = cVar.c;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = cVar.e;
        if (i2 != 0) {
            if (i2 == 1) {
                q<T> qVar3 = (q) cVar.b;
                m13 m13Var3 = (m13) cVar.a;
                opd.throwOnFailure(objAddDisposableSource);
                qVar2 = qVar3;
                m13Var = m13Var3;
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                m13 m13Var4 = (m13) cVar.a;
                opd.throwOnFailure(objAddDisposableSource);
                m13Var2 = m13Var4;
            }
            iq4 iq4Var = (iq4) objAddDisposableSource;
            m13Var2.o = iq4Var;
            return iq4Var;
        }
        opd.throwOnFailure(objAddDisposableSource);
        cVar.a = this;
        cVar.b = qVar;
        cVar.e = 1;
        if (clearSource$lifecycle_livedata_release(cVar) == coroutine_suspended) {
            return coroutine_suspended;
        }
        qVar2 = qVar;
        m13Var = this;
        cVar.a = m13Var;
        cVar.b = null;
        cVar.e = 2;
        objAddDisposableSource = n13.addDisposableSource(m13Var, qVar2, cVar);
        m13Var2 = m13Var;
        if (objAddDisposableSource == coroutine_suspended) {
            return coroutine_suspended;
        }
        iq4 iq4Var2 = (iq4) objAddDisposableSource;
        m13Var2.o = iq4Var2;
        return iq4Var2;
    }

    public m13(@dza y03 y03Var, long j, @dza wm6<? super ky8<T>, ? super uy2<? super u1h>, ? extends Object> wm6Var) {
        t08.checkNotNullParameter(y03Var, "context");
        t08.checkNotNullParameter(wm6Var, "block");
        this.n = new w41<>(this, wm6Var, j, s13.CoroutineScope(g84.getMain().getImmediate().plus(y03Var).plus(pqf.m3871SupervisorJob((s68) y03Var.get(s68.y)))), new a(this));
    }
}
