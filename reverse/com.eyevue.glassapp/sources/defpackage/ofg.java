package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ofg {

    @dza
    public static final b a = new b(null);

    public static final class a extends ofg {

        @dza
        public final ffg b;

        /* JADX INFO: renamed from: ofg$a$a, reason: collision with other inner class name */
        @si3(c = "androidx.privacysandbox.ads.adservices.java.topics.TopicsManagerFutures$CommonApiJavaImpl$getTopicsAsync$1", f = "TopicsManagerFutures.kt", i = {}, l = {55}, m = "invokeSuspend", n = {}, s = {})
        public static final class C0578a extends yrf implements wm6<r13, uy2<? super et6>, Object> {
            public int a;
            public final /* synthetic */ ys6 c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0578a(ys6 ys6Var, uy2<? super C0578a> uy2Var) {
                super(2, uy2Var);
                this.c = ys6Var;
            }

            @Override // defpackage.wo0
            public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
                return a.this.new C0578a(this.c, uy2Var);
            }

            @Override // defpackage.wm6
            public final Object invoke(r13 r13Var, uy2<? super et6> uy2Var) {
                return ((C0578a) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i = this.a;
                if (i == 0) {
                    opd.throwOnFailure(obj);
                    ffg ffgVar = a.this.b;
                    ys6 ys6Var = this.c;
                    this.a = 1;
                    obj = ffgVar.getTopics(ys6Var, this);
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

        public a(@dza ffg ffgVar) {
            t08.checkNotNullParameter(ffgVar, "mTopicsManager");
            this.b = ffgVar;
        }

        @Override // defpackage.ofg
        @la4
        @dza
        @zmd("android.permission.ACCESS_ADSERVICES_TOPICS")
        public lx8<et6> getTopicsAsync(@dza ys6 ys6Var) {
            t08.checkNotNullParameter(ys6Var, "request");
            return w03.asListenableFuture$default(of1.async$default(s13.CoroutineScope(g84.getMain()), null, null, new C0578a(ys6Var, null), 3, null), null, 1, null);
        }
    }

    @p9f({"SMAP\nTopicsManagerFutures.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TopicsManagerFutures.kt\nandroidx/privacysandbox/ads/adservices/java/topics/TopicsManagerFutures$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,73:1\n1#2:74\n*E\n"})
    public static final class b {
        public /* synthetic */ b(oo3 oo3Var) {
            this();
        }

        @lb8
        @k1b
        public final ofg from(@dza Context context) {
            t08.checkNotNullParameter(context, "context");
            ffg ffgVarObtain = ffg.a.obtain(context);
            if (ffgVarObtain != null) {
                return new a(ffgVarObtain);
            }
            return null;
        }

        private b() {
        }
    }

    @lb8
    @k1b
    public static final ofg from(@dza Context context) {
        return a.from(context);
    }

    @dza
    @zmd("android.permission.ACCESS_ADSERVICES_TOPICS")
    public abstract lx8<et6> getTopicsAsync(@dza ys6 ys6Var);
}
