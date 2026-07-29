package defpackage;

import androidx.lifecycle.q;

/* JADX INFO: loaded from: classes3.dex */
public final class ly8<T> implements ky8<T> {

    @dza
    public m13<T> a;

    @dza
    public final y03 b;

    @si3(c = "androidx.lifecycle.LiveDataScopeImpl$emit$2", f = "CoroutineLiveData.kt", i = {}, l = {99}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;
        public final /* synthetic */ ly8<T> b;
        public final /* synthetic */ T c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ly8<T> ly8Var, T t, uy2<? super a> uy2Var) {
            super(2, uy2Var);
            this.b = ly8Var;
            this.c = t;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            return new a(this.b, this.c, uy2Var);
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
            return ((a) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                m13<T> target$lifecycle_livedata_release = this.b.getTarget$lifecycle_livedata_release();
                this.a = 1;
                if (target$lifecycle_livedata_release.clearSource$lifecycle_livedata_release(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
            }
            this.b.getTarget$lifecycle_livedata_release().setValue(this.c);
            return u1h.a;
        }
    }

    @si3(c = "androidx.lifecycle.LiveDataScopeImpl$emitSource$2", f = "CoroutineLiveData.kt", i = {}, l = {94}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends yrf implements wm6<r13, uy2<? super b94>, Object> {
        public int a;
        public final /* synthetic */ ly8<T> b;
        public final /* synthetic */ q<T> c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ly8<T> ly8Var, q<T> qVar, uy2<? super b> uy2Var) {
            super(2, uy2Var);
            this.b = ly8Var;
            this.c = qVar;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            return new b(this.b, this.c, uy2Var);
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza r13 r13Var, @k1b uy2<? super b94> uy2Var) {
            return ((b) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                m13<T> target$lifecycle_livedata_release = this.b.getTarget$lifecycle_livedata_release();
                q<T> qVar = this.c;
                this.a = 1;
                obj = target$lifecycle_livedata_release.emitSource$lifecycle_livedata_release(qVar, this);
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
    }

    public ly8(@dza m13<T> m13Var, @dza y03 y03Var) {
        t08.checkNotNullParameter(m13Var, "target");
        t08.checkNotNullParameter(y03Var, "context");
        this.a = m13Var;
        this.b = y03Var.plus(g84.getMain().getImmediate());
    }

    @Override // defpackage.ky8
    @k1b
    @nrf({"NullSafeMutableLiveData"})
    public Object emit(T t, @dza uy2<? super u1h> uy2Var) {
        Object objWithContext = mf1.withContext(this.b, new a(this, t, null), uy2Var);
        return objWithContext == w08.getCOROUTINE_SUSPENDED() ? objWithContext : u1h.a;
    }

    @Override // defpackage.ky8
    @k1b
    public Object emitSource(@dza q<T> qVar, @dza uy2<? super b94> uy2Var) {
        return mf1.withContext(this.b, new b(this, qVar, null), uy2Var);
    }

    @Override // defpackage.ky8
    @k1b
    public T getLatestValue() {
        return this.a.getValue();
    }

    @dza
    public final m13<T> getTarget$lifecycle_livedata_release() {
        return this.a;
    }

    public final void setTarget$lifecycle_livedata_release(@dza m13<T> m13Var) {
        t08.checkNotNullParameter(m13Var, "<set-?>");
        this.a = m13Var;
    }
}
