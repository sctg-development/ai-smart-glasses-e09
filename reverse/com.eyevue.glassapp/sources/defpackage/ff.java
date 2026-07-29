package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ff {

    @dza
    public static final b a = new b(null);

    public static final class a extends ff {

        @dza
        public final ze b;

        /* JADX INFO: renamed from: ff$a$a, reason: collision with other inner class name */
        @si3(c = "androidx.privacysandbox.ads.adservices.java.adid.AdIdManagerFutures$Api33Ext4JavaImpl$getAdIdAsync$1", f = "AdIdManagerFutures.kt", i = {}, l = {54}, m = "invokeSuspend", n = {}, s = {})
        public static final class C0362a extends yrf implements wm6<r13, uy2<? super ye>, Object> {
            public int a;

            public C0362a(uy2<? super C0362a> uy2Var) {
                super(2, uy2Var);
            }

            @Override // defpackage.wo0
            public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
                return a.this.new C0362a(uy2Var);
            }

            @Override // defpackage.wm6
            public final Object invoke(r13 r13Var, uy2<? super ye> uy2Var) {
                return ((C0362a) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i = this.a;
                if (i == 0) {
                    opd.throwOnFailure(obj);
                    ze zeVar = a.this.b;
                    this.a = 1;
                    obj = zeVar.getAdId(this);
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

        public a(@dza ze zeVar) {
            t08.checkNotNullParameter(zeVar, "mAdIdManager");
            this.b = zeVar;
        }

        @Override // defpackage.ff
        @la4
        @dza
        @zmd("android.permission.ACCESS_ADSERVICES_AD_ID")
        public lx8<ye> getAdIdAsync() {
            return w03.asListenableFuture$default(of1.async$default(s13.CoroutineScope(g84.getDefault()), null, null, new C0362a(null), 3, null), null, 1, null);
        }
    }

    @p9f({"SMAP\nAdIdManagerFutures.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdIdManagerFutures.kt\nandroidx/privacysandbox/ads/adservices/java/adid/AdIdManagerFutures$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,72:1\n1#2:73\n*E\n"})
    public static final class b {
        public /* synthetic */ b(oo3 oo3Var) {
            this();
        }

        @lb8
        @k1b
        public final ff from(@dza Context context) {
            t08.checkNotNullParameter(context, "context");
            ze zeVarObtain = ze.a.obtain(context);
            if (zeVarObtain != null) {
                return new a(zeVarObtain);
            }
            return null;
        }

        private b() {
        }
    }

    @lb8
    @k1b
    public static final ff from(@dza Context context) {
        return a.from(context);
    }

    @dza
    @zmd("android.permission.ACCESS_ADSERVICES_AD_ID")
    public abstract lx8<ye> getAdIdAsync();
}
