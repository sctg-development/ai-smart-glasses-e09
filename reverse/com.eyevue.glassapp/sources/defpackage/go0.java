package defpackage;

import android.view.Surface;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public abstract class go0 implements es, srf {

    @dza
    public final r13 a;

    @k1b
    public hn6<? super qrf, ? super Surface, ? super Integer, ? super Integer, ? super uy2<? super u1h>, ? extends Object> b;

    @k1b
    public an6<? super Surface, ? super Integer, ? super Integer, u1h> c;

    @k1b
    public gm6<? super Surface, u1h> d;

    @k1b
    public s68 e;

    @si3(c = "androidx.compose.foundation.BaseAndroidExternalSurfaceState$dispatchSurfaceCreated$1", f = "AndroidExternalSurface.android.kt", i = {0}, l = {132, 137}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
    public static final class a extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ Surface d;
        public final /* synthetic */ int e;
        public final /* synthetic */ int f;

        /* JADX INFO: renamed from: go0$a$a, reason: collision with other inner class name */
        public static final class C0378a implements qrf, srf, r13 {
            public final /* synthetic */ go0 a;
            public final /* synthetic */ r13 b;

            public C0378a(go0 go0Var, r13 r13Var) {
                this.a = go0Var;
                this.b = r13Var;
            }

            @Override // defpackage.r13
            @dza
            public y03 getCoroutineContext() {
                return this.b.getCoroutineContext();
            }

            @Override // defpackage.srf
            public void onChanged(@dza Surface surface, @dza an6<? super Surface, ? super Integer, ? super Integer, u1h> an6Var) {
                this.a.onChanged(surface, an6Var);
            }

            @Override // defpackage.srf
            public void onDestroyed(@dza Surface surface, @dza gm6<? super Surface, u1h> gm6Var) {
                this.a.onDestroyed(surface, gm6Var);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Surface surface, int i, int i2, uy2<? super a> uy2Var) {
            super(2, uy2Var);
            this.d = surface;
            this.e = i;
            this.f = i2;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            a aVar = go0.this.new a(this.d, this.e, this.f, uy2Var);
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
            r13 r13Var;
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i != 0) {
                if (i == 1) {
                    r13Var = (r13) this.b;
                    opd.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    opd.throwOnFailure(obj);
                }
                return u1h.a;
            }
            opd.throwOnFailure(obj);
            r13Var = (r13) this.b;
            s68 s68Var = go0.this.e;
            if (s68Var != null) {
                this.b = r13Var;
                this.a = 1;
                if (x68.cancelAndJoin(s68Var, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            C0378a c0378a = new C0378a(go0.this, r13Var);
            hn6 hn6Var = go0.this.b;
            if (hn6Var != null) {
                Surface surface = this.d;
                Integer numBoxInt = fb1.boxInt(this.e);
                Integer numBoxInt2 = fb1.boxInt(this.f);
                this.b = null;
                this.a = 2;
                if (hn6Var.invoke(c0378a, surface, numBoxInt, numBoxInt2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return u1h.a;
        }
    }

    public go0(@dza r13 r13Var) {
        this.a = r13Var;
    }

    public final void dispatchSurfaceChanged(@dza Surface surface, int i, int i2) {
        an6<? super Surface, ? super Integer, ? super Integer, u1h> an6Var = this.c;
        if (an6Var != null) {
            an6Var.invoke(surface, Integer.valueOf(i), Integer.valueOf(i2));
        }
    }

    public final void dispatchSurfaceCreated(@dza Surface surface, int i, int i2) {
        if (this.b != null) {
            this.e = of1.launch$default(this.a, null, v13.UNDISPATCHED, new a(surface, i, i2, null), 1, null);
        }
    }

    public final void dispatchSurfaceDestroyed(@dza Surface surface) {
        gm6<? super Surface, u1h> gm6Var = this.d;
        if (gm6Var != null) {
            gm6Var.invoke(surface);
        }
        s68 s68Var = this.e;
        if (s68Var != null) {
            s68.a.cancel$default(s68Var, (CancellationException) null, 1, (Object) null);
        }
        this.e = null;
    }

    @dza
    public final r13 getScope() {
        return this.a;
    }

    @Override // defpackage.srf
    public void onChanged(@dza Surface surface, @dza an6<? super Surface, ? super Integer, ? super Integer, u1h> an6Var) {
        this.c = an6Var;
    }

    @Override // defpackage.srf
    public void onDestroyed(@dza Surface surface, @dza gm6<? super Surface, u1h> gm6Var) {
        this.d = gm6Var;
    }

    @Override // defpackage.es
    public void onSurface(@dza hn6<? super qrf, ? super Surface, ? super Integer, ? super Integer, ? super uy2<? super u1h>, ? extends Object> hn6Var) {
        this.b = hn6Var;
    }
}
