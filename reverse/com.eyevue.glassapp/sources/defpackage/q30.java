package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public abstract class q30 {

    @dza
    public static final b a = new b(null);

    public static final class a extends q30 {

        @dza
        public final k30 b;

        /* JADX INFO: renamed from: q30$a$a, reason: collision with other inner class name */
        @si3(c = "androidx.privacysandbox.ads.adservices.java.appsetid.AppSetIdManagerFutures$Api33Ext4JavaImpl$getAppSetIdAsync$1", f = "AppSetIdManagerFutures.kt", i = {}, l = {49}, m = "invokeSuspend", n = {}, s = {})
        public static final class C0610a extends yrf implements wm6<r13, uy2<? super j30>, Object> {
            public int a;

            public C0610a(uy2<? super C0610a> uy2Var) {
                super(2, uy2Var);
            }

            @Override // defpackage.wo0
            public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
                return a.this.new C0610a(uy2Var);
            }

            @Override // defpackage.wm6
            public final Object invoke(r13 r13Var, uy2<? super j30> uy2Var) {
                return ((C0610a) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i = this.a;
                if (i == 0) {
                    opd.throwOnFailure(obj);
                    k30 k30Var = a.this.b;
                    this.a = 1;
                    obj = k30Var.getAppSetId(this);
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

        public a(@dza k30 k30Var) {
            t08.checkNotNullParameter(k30Var, "mAppSetIdManager");
            this.b = k30Var;
        }

        @Override // defpackage.q30
        @la4
        @dza
        public lx8<j30> getAppSetIdAsync() {
            return w03.asListenableFuture$default(of1.async$default(s13.CoroutineScope(g84.getDefault()), null, null, new C0610a(null), 3, null), null, 1, null);
        }
    }

    @p9f({"SMAP\nAppSetIdManagerFutures.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppSetIdManagerFutures.kt\nandroidx/privacysandbox/ads/adservices/java/appsetid/AppSetIdManagerFutures$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,67:1\n1#2:68\n*E\n"})
    public static final class b {
        public /* synthetic */ b(oo3 oo3Var) {
            this();
        }

        @lb8
        @k1b
        public final q30 from(@dza Context context) {
            t08.checkNotNullParameter(context, "context");
            k30 k30VarObtain = k30.a.obtain(context);
            if (k30VarObtain != null) {
                return new a(k30VarObtain);
            }
            return null;
        }

        private b() {
        }
    }

    @lb8
    @k1b
    public static final q30 from(@dza Context context) {
        return a.from(context);
    }

    @dza
    public abstract lx8<j30> getAppSetIdAsync();
}
