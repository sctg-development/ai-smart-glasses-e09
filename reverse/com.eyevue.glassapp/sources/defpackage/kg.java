package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public abstract class kg {

    @dza
    public static final b a = new b(null);

    @p9f({"SMAP\nAdSelectionManagerFutures.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdSelectionManagerFutures.kt\nandroidx/privacysandbox/ads/adservices/java/adselection/AdSelectionManagerFutures$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,392:1\n1#2:393\n*E\n"})
    public static final class b {
        public /* synthetic */ b(oo3 oo3Var) {
            this();
        }

        @lb8
        @k1b
        public final kg from(@dza Context context) {
            t08.checkNotNullParameter(context, "context");
            eg egVarObtain = eg.a.obtain(context);
            if (egVarObtain != null) {
                return new a(egVarObtain);
            }
            return null;
        }

        private b() {
        }
    }

    @lb8
    @k1b
    public static final kg from(@dza Context context) {
        return a.from(context);
    }

    @s55.a
    @dza
    @zmd("android.permission.ACCESS_ADSERVICES_CUSTOM_AUDIENCE")
    public abstract lx8<cr6> getAdSelectionDataAsync(@dza gr6 gr6Var);

    @s55.a
    @dza
    @zmd("android.permission.ACCESS_ADSERVICES_CUSTOM_AUDIENCE")
    public abstract lx8<xg> persistAdSelectionResultAsync(@dza d9c d9cVar);

    @dza
    @s55.d
    @zmd("android.permission.ACCESS_ADSERVICES_CUSTOM_AUDIENCE")
    public abstract lx8<u1h> reportEventAsync(@dza nkd nkdVar);

    @dza
    @zmd("android.permission.ACCESS_ADSERVICES_CUSTOM_AUDIENCE")
    public abstract lx8<u1h> reportImpressionAsync(@dza wkd wkdVar);

    @s55.a
    @dza
    @zmd("android.permission.ACCESS_ADSERVICES_CUSTOM_AUDIENCE")
    public abstract lx8<xg> selectAdsAsync(@dza dg dgVar);

    @dza
    @zmd("android.permission.ACCESS_ADSERVICES_CUSTOM_AUDIENCE")
    public abstract lx8<xg> selectAdsAsync(@dza wf wfVar);

    @dza
    @s55.d
    @zmd("android.permission.ACCESS_ADSERVICES_CUSTOM_AUDIENCE")
    public abstract lx8<u1h> updateAdCounterHistogramAsync(@dza x4h x4hVar);

    public static final class a extends kg {

        @k1b
        public final eg b;

        /* JADX INFO: renamed from: kg$a$a, reason: collision with other inner class name */
        @si3(c = "androidx.privacysandbox.ads.adservices.java.adselection.AdSelectionManagerFutures$Api33Ext4JavaImpl$getAdSelectionDataAsync$1", f = "AdSelectionManagerFutures.kt", i = {}, l = {361}, m = "invokeSuspend", n = {}, s = {})
        public static final class C0468a extends yrf implements wm6<r13, uy2<? super cr6>, Object> {
            public int a;
            public final /* synthetic */ gr6 c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0468a(gr6 gr6Var, uy2<? super C0468a> uy2Var) {
                super(2, uy2Var);
                this.c = gr6Var;
            }

            @Override // defpackage.wo0
            public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
                return a.this.new C0468a(this.c, uy2Var);
            }

            @Override // defpackage.wm6
            public final Object invoke(r13 r13Var, uy2<? super cr6> uy2Var) {
                return ((C0468a) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i = this.a;
                if (i == 0) {
                    opd.throwOnFailure(obj);
                    eg egVar = a.this.b;
                    t08.checkNotNull(egVar);
                    gr6 gr6Var = this.c;
                    this.a = 1;
                    obj = egVar.getAdSelectionData(gr6Var, this);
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

        @si3(c = "androidx.privacysandbox.ads.adservices.java.adselection.AdSelectionManagerFutures$Api33Ext4JavaImpl$persistAdSelectionResultAsync$1", f = "AdSelectionManagerFutures.kt", i = {}, l = {373}, m = "invokeSuspend", n = {}, s = {})
        public static final class b extends yrf implements wm6<r13, uy2<? super xg>, Object> {
            public int a;
            public final /* synthetic */ d9c c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(d9c d9cVar, uy2<? super b> uy2Var) {
                super(2, uy2Var);
                this.c = d9cVar;
            }

            @Override // defpackage.wo0
            public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
                return a.this.new b(this.c, uy2Var);
            }

            @Override // defpackage.wm6
            public final Object invoke(r13 r13Var, uy2<? super xg> uy2Var) {
                return ((b) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i = this.a;
                if (i == 0) {
                    opd.throwOnFailure(obj);
                    eg egVar = a.this.b;
                    t08.checkNotNull(egVar);
                    d9c d9cVar = this.c;
                    this.a = 1;
                    obj = egVar.persistAdSelectionResult(d9cVar, this);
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

        @si3(c = "androidx.privacysandbox.ads.adservices.java.adselection.AdSelectionManagerFutures$Api33Ext4JavaImpl$reportEventAsync$1", f = "AdSelectionManagerFutures.kt", i = {}, l = {350}, m = "invokeSuspend", n = {}, s = {})
        public static final class c extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
            public int a;
            public final /* synthetic */ nkd c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(nkd nkdVar, uy2<? super c> uy2Var) {
                super(2, uy2Var);
                this.c = nkdVar;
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
                    eg egVar = a.this.b;
                    t08.checkNotNull(egVar);
                    nkd nkdVar = this.c;
                    this.a = 1;
                    if (egVar.reportEvent(nkdVar, this) == coroutine_suspended) {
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

        @si3(c = "androidx.privacysandbox.ads.adservices.java.adselection.AdSelectionManagerFutures$Api33Ext4JavaImpl$reportImpressionAsync$1", f = "AdSelectionManagerFutures.kt", i = {}, l = {327}, m = "invokeSuspend", n = {}, s = {})
        public static final class d extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
            public int a;
            public final /* synthetic */ wkd c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(wkd wkdVar, uy2<? super d> uy2Var) {
                super(2, uy2Var);
                this.c = wkdVar;
            }

            @Override // defpackage.wo0
            public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
                return a.this.new d(this.c, uy2Var);
            }

            @Override // defpackage.wm6
            public final Object invoke(r13 r13Var, uy2<? super u1h> uy2Var) {
                return ((d) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i = this.a;
                if (i == 0) {
                    opd.throwOnFailure(obj);
                    eg egVar = a.this.b;
                    t08.checkNotNull(egVar);
                    wkd wkdVar = this.c;
                    this.a = 1;
                    if (egVar.reportImpression(wkdVar, this) == coroutine_suspended) {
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

        @si3(c = "androidx.privacysandbox.ads.adservices.java.adselection.AdSelectionManagerFutures$Api33Ext4JavaImpl$selectAdsAsync$1", f = "AdSelectionManagerFutures.kt", i = {}, l = {306}, m = "invokeSuspend", n = {}, s = {})
        public static final class e extends yrf implements wm6<r13, uy2<? super xg>, Object> {
            public int a;
            public final /* synthetic */ wf c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(wf wfVar, uy2<? super e> uy2Var) {
                super(2, uy2Var);
                this.c = wfVar;
            }

            @Override // defpackage.wo0
            public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
                return a.this.new e(this.c, uy2Var);
            }

            @Override // defpackage.wm6
            public final Object invoke(r13 r13Var, uy2<? super xg> uy2Var) {
                return ((e) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i = this.a;
                if (i == 0) {
                    opd.throwOnFailure(obj);
                    eg egVar = a.this.b;
                    t08.checkNotNull(egVar);
                    wf wfVar = this.c;
                    this.a = 1;
                    obj = egVar.selectAds(wfVar, this);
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

        @si3(c = "androidx.privacysandbox.ads.adservices.java.adselection.AdSelectionManagerFutures$Api33Ext4JavaImpl$selectAdsAsync$2", f = "AdSelectionManagerFutures.kt", i = {}, l = {svg.a.r}, m = "invokeSuspend", n = {}, s = {})
        public static final class f extends yrf implements wm6<r13, uy2<? super xg>, Object> {
            public int a;
            public final /* synthetic */ dg c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public f(dg dgVar, uy2<? super f> uy2Var) {
                super(2, uy2Var);
                this.c = dgVar;
            }

            @Override // defpackage.wo0
            public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
                return a.this.new f(this.c, uy2Var);
            }

            @Override // defpackage.wm6
            public final Object invoke(r13 r13Var, uy2<? super xg> uy2Var) {
                return ((f) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i = this.a;
                if (i == 0) {
                    opd.throwOnFailure(obj);
                    eg egVar = a.this.b;
                    t08.checkNotNull(egVar);
                    dg dgVar = this.c;
                    this.a = 1;
                    obj = egVar.selectAds(dgVar, this);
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

        @si3(c = "androidx.privacysandbox.ads.adservices.java.adselection.AdSelectionManagerFutures$Api33Ext4JavaImpl$updateAdCounterHistogramAsync$1", f = "AdSelectionManagerFutures.kt", i = {}, l = {338}, m = "invokeSuspend", n = {}, s = {})
        public static final class g extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
            public int a;
            public final /* synthetic */ x4h c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public g(x4h x4hVar, uy2<? super g> uy2Var) {
                super(2, uy2Var);
                this.c = x4hVar;
            }

            @Override // defpackage.wo0
            public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
                return a.this.new g(this.c, uy2Var);
            }

            @Override // defpackage.wm6
            public final Object invoke(r13 r13Var, uy2<? super u1h> uy2Var) {
                return ((g) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i = this.a;
                if (i == 0) {
                    opd.throwOnFailure(obj);
                    eg egVar = a.this.b;
                    t08.checkNotNull(egVar);
                    x4h x4hVar = this.c;
                    this.a = 1;
                    if (egVar.updateAdCounterHistogram(x4hVar, this) == coroutine_suspended) {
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

        public a(@k1b eg egVar) {
            this.b = egVar;
        }

        @Override // defpackage.kg
        @la4
        @dza
        @zmd("android.permission.ACCESS_ADSERVICES_CUSTOM_AUDIENCE")
        public lx8<cr6> getAdSelectionDataAsync(@dza gr6 gr6Var) {
            t08.checkNotNullParameter(gr6Var, "getAdSelectionDataRequest");
            return w03.asListenableFuture$default(of1.async$default(s13.CoroutineScope(g84.getDefault()), null, null, new C0468a(gr6Var, null), 3, null), null, 1, null);
        }

        @Override // defpackage.kg
        @la4
        @dza
        @zmd("android.permission.ACCESS_ADSERVICES_CUSTOM_AUDIENCE")
        public lx8<xg> persistAdSelectionResultAsync(@dza d9c d9cVar) {
            t08.checkNotNullParameter(d9cVar, "persistAdSelectionResultRequest");
            return w03.asListenableFuture$default(of1.async$default(s13.CoroutineScope(g84.getDefault()), null, null, new b(d9cVar, null), 3, null), null, 1, null);
        }

        @Override // defpackage.kg
        @la4
        @dza
        @zmd("android.permission.ACCESS_ADSERVICES_CUSTOM_AUDIENCE")
        public lx8<u1h> reportEventAsync(@dza nkd nkdVar) {
            t08.checkNotNullParameter(nkdVar, "reportEventRequest");
            return w03.asListenableFuture$default(of1.async$default(s13.CoroutineScope(g84.getDefault()), null, null, new c(nkdVar, null), 3, null), null, 1, null);
        }

        @Override // defpackage.kg
        @la4
        @dza
        @zmd("android.permission.ACCESS_ADSERVICES_CUSTOM_AUDIENCE")
        public lx8<u1h> reportImpressionAsync(@dza wkd wkdVar) {
            t08.checkNotNullParameter(wkdVar, "reportImpressionRequest");
            return w03.asListenableFuture$default(of1.async$default(s13.CoroutineScope(g84.getDefault()), null, null, new d(wkdVar, null), 3, null), null, 1, null);
        }

        @Override // defpackage.kg
        @la4
        @dza
        @zmd("android.permission.ACCESS_ADSERVICES_CUSTOM_AUDIENCE")
        public lx8<xg> selectAdsAsync(@dza wf wfVar) {
            t08.checkNotNullParameter(wfVar, "adSelectionConfig");
            return w03.asListenableFuture$default(of1.async$default(s13.CoroutineScope(g84.getDefault()), null, null, new e(wfVar, null), 3, null), null, 1, null);
        }

        @Override // defpackage.kg
        @la4
        @dza
        @zmd("android.permission.ACCESS_ADSERVICES_CUSTOM_AUDIENCE")
        public lx8<u1h> updateAdCounterHistogramAsync(@dza x4h x4hVar) {
            t08.checkNotNullParameter(x4hVar, "updateAdCounterHistogramRequest");
            return w03.asListenableFuture$default(of1.async$default(s13.CoroutineScope(g84.getDefault()), null, null, new g(x4hVar, null), 3, null), null, 1, null);
        }

        @Override // defpackage.kg
        @la4
        @dza
        @zmd("android.permission.ACCESS_ADSERVICES_CUSTOM_AUDIENCE")
        public lx8<xg> selectAdsAsync(@dza dg dgVar) {
            t08.checkNotNullParameter(dgVar, "adSelectionFromOutcomesConfig");
            return w03.asListenableFuture$default(of1.async$default(s13.CoroutineScope(g84.getDefault()), null, null, new f(dgVar, null), 3, null), null, 1, null);
        }
    }
}
