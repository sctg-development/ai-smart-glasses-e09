package androidx.lifecycle;

import defpackage.dza;
import defpackage.g84;
import defpackage.js8;
import defpackage.k1b;
import defpackage.of1;
import defpackage.opd;
import defpackage.r13;
import defpackage.si3;
import defpackage.t08;
import defpackage.u1h;
import defpackage.uy2;
import defpackage.w08;
import defpackage.wm6;
import defpackage.y03;
import defpackage.yrf;
import defpackage.z68;
import defpackage.zr8;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes3.dex */
public final class l extends zr8 implements n {

    @dza
    public final j a;

    @dza
    public final y03 b;

    @si3(c = "androidx.lifecycle.LifecycleCoroutineScopeImpl$register$1", f = "Lifecycle.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;

        public a(uy2<? super a> uy2Var) {
            super(2, uy2Var);
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            a aVar = l.this.new a(uy2Var);
            aVar.b = obj;
            return aVar;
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
            r13 r13Var = (r13) this.b;
            if (l.this.getLifecycle$lifecycle_common().getCurrentState().compareTo(j.b.INITIALIZED) >= 0) {
                l.this.getLifecycle$lifecycle_common().addObserver(l.this);
            } else {
                z68.cancel$default(r13Var.getCoroutineContext(), (CancellationException) null, 1, (Object) null);
            }
            return u1h.a;
        }
    }

    public l(@dza j jVar, @dza y03 y03Var) {
        t08.checkNotNullParameter(jVar, "lifecycle");
        t08.checkNotNullParameter(y03Var, "coroutineContext");
        this.a = jVar;
        this.b = y03Var;
        if (getLifecycle$lifecycle_common().getCurrentState() == j.b.DESTROYED) {
            z68.cancel$default(getCoroutineContext(), (CancellationException) null, 1, (Object) null);
        }
    }

    @Override // defpackage.r13
    @dza
    public y03 getCoroutineContext() {
        return this.b;
    }

    @Override // defpackage.zr8
    @dza
    public j getLifecycle$lifecycle_common() {
        return this.a;
    }

    @Override // androidx.lifecycle.n
    public void onStateChanged(@dza js8 js8Var, @dza j.a aVar) {
        t08.checkNotNullParameter(js8Var, "source");
        t08.checkNotNullParameter(aVar, "event");
        if (getLifecycle$lifecycle_common().getCurrentState().compareTo(j.b.DESTROYED) <= 0) {
            getLifecycle$lifecycle_common().removeObserver(this);
            z68.cancel$default(getCoroutineContext(), (CancellationException) null, 1, (Object) null);
        }
    }

    public final void register() {
        of1.launch$default(this, g84.getMain().getImmediate(), null, new a(null), 2, null);
    }
}
