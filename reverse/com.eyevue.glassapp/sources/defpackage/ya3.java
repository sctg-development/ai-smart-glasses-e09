package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ya3 {

    @dza
    public static final b a = new b(null);

    public static final class a extends ya3 {

        @k1b
        public final sa3 b;

        /* JADX INFO: renamed from: ya3$a$a, reason: collision with other inner class name */
        @si3(c = "androidx.privacysandbox.ads.adservices.java.customaudience.CustomAudienceManagerFutures$Api33Ext4JavaImpl$fetchAndJoinCustomAudienceAsync$1", f = "CustomAudienceManagerFutures.kt", i = {}, l = {156}, m = "invokeSuspend", n = {}, s = {})
        public static final class C0796a extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
            public int a;
            public final /* synthetic */ sf5 c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0796a(sf5 sf5Var, uy2<? super C0796a> uy2Var) {
                super(2, uy2Var);
                this.c = sf5Var;
            }

            @Override // defpackage.wo0
            public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
                return a.this.new C0796a(this.c, uy2Var);
            }

            @Override // defpackage.wm6
            public final Object invoke(r13 r13Var, uy2<? super u1h> uy2Var) {
                return ((C0796a) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i = this.a;
                if (i == 0) {
                    opd.throwOnFailure(obj);
                    sa3 sa3Var = a.this.b;
                    t08.checkNotNull(sa3Var);
                    sf5 sf5Var = this.c;
                    this.a = 1;
                    if (sa3Var.fetchAndJoinCustomAudience(sf5Var, this) == coroutine_suspended) {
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

        @si3(c = "androidx.privacysandbox.ads.adservices.java.customaudience.CustomAudienceManagerFutures$Api33Ext4JavaImpl$joinCustomAudienceAsync$1", f = "CustomAudienceManagerFutures.kt", i = {}, l = {145}, m = "invokeSuspend", n = {}, s = {})
        public static final class b extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
            public int a;
            public final /* synthetic */ e78 c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(e78 e78Var, uy2<? super b> uy2Var) {
                super(2, uy2Var);
                this.c = e78Var;
            }

            @Override // defpackage.wo0
            public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
                return a.this.new b(this.c, uy2Var);
            }

            @Override // defpackage.wm6
            public final Object invoke(r13 r13Var, uy2<? super u1h> uy2Var) {
                return ((b) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i = this.a;
                if (i == 0) {
                    opd.throwOnFailure(obj);
                    sa3 sa3Var = a.this.b;
                    t08.checkNotNull(sa3Var);
                    e78 e78Var = this.c;
                    this.a = 1;
                    if (sa3Var.joinCustomAudience(e78Var, this) == coroutine_suspended) {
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

        @si3(c = "androidx.privacysandbox.ads.adservices.java.customaudience.CustomAudienceManagerFutures$Api33Ext4JavaImpl$leaveCustomAudienceAsync$1", f = "CustomAudienceManagerFutures.kt", i = {}, l = {uq9.y1}, m = "invokeSuspend", n = {}, s = {})
        public static final class c extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
            public int a;
            public final /* synthetic */ sq8 c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(sq8 sq8Var, uy2<? super c> uy2Var) {
                super(2, uy2Var);
                this.c = sq8Var;
            }

            @Override // defpackage.wo0
            public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
                return a.this.new c(this.c, uy2Var);
            }

            @Override // defpackage.wm6
            public final Object invoke(r13 r13Var, uy2<? super u1h> uy2Var) {
                return ((c) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i = this.a;
                if (i == 0) {
                    opd.throwOnFailure(obj);
                    sa3 sa3Var = a.this.b;
                    t08.checkNotNull(sa3Var);
                    sq8 sq8Var = this.c;
                    this.a = 1;
                    if (sa3Var.leaveCustomAudience(sq8Var, this) == coroutine_suspended) {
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

        public a(@k1b sa3 sa3Var) {
            this.b = sa3Var;
        }

        @Override // defpackage.ya3
        @la4
        @dza
        @zmd("android.permission.ACCESS_ADSERVICES_CUSTOM_AUDIENCE")
        public lx8<u1h> fetchAndJoinCustomAudienceAsync(@dza sf5 sf5Var) {
            t08.checkNotNullParameter(sf5Var, "request");
            return w03.asListenableFuture$default(of1.async$default(s13.CoroutineScope(g84.getDefault()), null, null, new C0796a(sf5Var, null), 3, null), null, 1, null);
        }

        @Override // defpackage.ya3
        @la4
        @dza
        @zmd("android.permission.ACCESS_ADSERVICES_CUSTOM_AUDIENCE")
        public lx8<u1h> joinCustomAudienceAsync(@dza e78 e78Var) {
            t08.checkNotNullParameter(e78Var, "request");
            return w03.asListenableFuture$default(of1.async$default(s13.CoroutineScope(g84.getDefault()), null, null, new b(e78Var, null), 3, null), null, 1, null);
        }

        @Override // defpackage.ya3
        @la4
        @dza
        @zmd("android.permission.ACCESS_ADSERVICES_CUSTOM_AUDIENCE")
        public lx8<u1h> leaveCustomAudienceAsync(@dza sq8 sq8Var) {
            t08.checkNotNullParameter(sq8Var, "request");
            return w03.asListenableFuture$default(of1.async$default(s13.CoroutineScope(g84.getDefault()), null, null, new c(sq8Var, null), 3, null), null, 1, null);
        }
    }

    @p9f({"SMAP\nCustomAudienceManagerFutures.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CustomAudienceManagerFutures.kt\nandroidx/privacysandbox/ads/adservices/java/customaudience/CustomAudienceManagerFutures$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,184:1\n1#2:185\n*E\n"})
    public static final class b {
        public /* synthetic */ b(oo3 oo3Var) {
            this();
        }

        @lb8
        @k1b
        public final ya3 from(@dza Context context) {
            t08.checkNotNullParameter(context, "context");
            sa3 sa3VarObtain = sa3.a.obtain(context);
            if (sa3VarObtain != null) {
                return new a(sa3VarObtain);
            }
            return null;
        }

        private b() {
        }
    }

    @lb8
    @k1b
    public static final ya3 from(@dza Context context) {
        return a.from(context);
    }

    @s55.a
    @dza
    @zmd("android.permission.ACCESS_ADSERVICES_CUSTOM_AUDIENCE")
    public abstract lx8<u1h> fetchAndJoinCustomAudienceAsync(@dza sf5 sf5Var);

    @dza
    @zmd("android.permission.ACCESS_ADSERVICES_CUSTOM_AUDIENCE")
    public abstract lx8<u1h> joinCustomAudienceAsync(@dza e78 e78Var);

    @dza
    @zmd("android.permission.ACCESS_ADSERVICES_CUSTOM_AUDIENCE")
    public abstract lx8<u1h> leaveCustomAudienceAsync(@dza sq8 sq8Var);
}
