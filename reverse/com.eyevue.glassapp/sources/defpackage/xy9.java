package defpackage;

import android.content.Context;
import android.net.Uri;
import android.view.InputEvent;

/* JADX INFO: loaded from: classes3.dex */
public abstract class xy9 {

    @dza
    public static final b a = new b(null);

    @p9f({"SMAP\nMeasurementManagerFutures.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MeasurementManagerFutures.kt\nandroidx/privacysandbox/ads/adservices/java/measurement/MeasurementManagerFutures$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,208:1\n1#2:209\n*E\n"})
    public static final class b {
        public /* synthetic */ b(oo3 oo3Var) {
            this();
        }

        @lb8
        @k1b
        public final xy9 from(@dza Context context) {
            t08.checkNotNullParameter(context, "context");
            ry9 ry9VarObtain = ry9.a.obtain(context);
            if (ry9VarObtain != null) {
                return new a(ry9VarObtain);
            }
            return null;
        }

        private b() {
        }
    }

    @lb8
    @k1b
    public static final xy9 from(@dza Context context) {
        return a.from(context);
    }

    @dza
    public abstract lx8<u1h> deleteRegistrationsAsync(@dza sy3 sy3Var);

    @dza
    @zmd("android.permission.ACCESS_ADSERVICES_ATTRIBUTION")
    public abstract lx8<Integer> getMeasurementApiStatusAsync();

    @dza
    @zmd("android.permission.ACCESS_ADSERVICES_ATTRIBUTION")
    public abstract lx8<u1h> registerSourceAsync(@dza Uri uri, @k1b InputEvent inputEvent);

    @s55.e
    @dza
    @zmd("android.permission.ACCESS_ADSERVICES_ATTRIBUTION")
    public abstract lx8<u1h> registerSourceAsync(@dza z9f z9fVar);

    @dza
    @zmd("android.permission.ACCESS_ADSERVICES_ATTRIBUTION")
    public abstract lx8<u1h> registerTriggerAsync(@dza Uri uri);

    @dza
    @zmd("android.permission.ACCESS_ADSERVICES_ATTRIBUTION")
    public abstract lx8<u1h> registerWebSourceAsync(@dza dqh dqhVar);

    @dza
    @zmd("android.permission.ACCESS_ADSERVICES_ATTRIBUTION")
    public abstract lx8<u1h> registerWebTriggerAsync(@dza mqh mqhVar);

    public static final class a extends xy9 {

        @dza
        public final ry9 b;

        /* JADX INFO: renamed from: xy9$a$a, reason: collision with other inner class name */
        @si3(c = "androidx.privacysandbox.ads.adservices.java.measurement.MeasurementManagerFutures$Api33Ext5JavaImpl$deleteRegistrationsAsync$1", f = "MeasurementManagerFutures.kt", i = {}, l = {132}, m = "invokeSuspend", n = {}, s = {})
        public static final class C0785a extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
            public int a;
            public final /* synthetic */ sy3 c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0785a(sy3 sy3Var, uy2<? super C0785a> uy2Var) {
                super(2, uy2Var);
                this.c = sy3Var;
            }

            @Override // defpackage.wo0
            public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
                return a.this.new C0785a(this.c, uy2Var);
            }

            @Override // defpackage.wm6
            public final Object invoke(r13 r13Var, uy2<? super u1h> uy2Var) {
                return ((C0785a) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i = this.a;
                if (i == 0) {
                    opd.throwOnFailure(obj);
                    ry9 ry9Var = a.this.b;
                    sy3 sy3Var = this.c;
                    this.a = 1;
                    if (ry9Var.deleteRegistrations(sy3Var, this) == coroutine_suspended) {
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

        @si3(c = "androidx.privacysandbox.ads.adservices.java.measurement.MeasurementManagerFutures$Api33Ext5JavaImpl$getMeasurementApiStatusAsync$1", f = "MeasurementManagerFutures.kt", i = {}, l = {190}, m = "invokeSuspend", n = {}, s = {})
        public static final class b extends yrf implements wm6<r13, uy2<? super Integer>, Object> {
            public int a;

            public b(uy2<? super b> uy2Var) {
                super(2, uy2Var);
            }

            @Override // defpackage.wo0
            public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
                return a.this.new b(uy2Var);
            }

            @Override // defpackage.wm6
            public final Object invoke(r13 r13Var, uy2<? super Integer> uy2Var) {
                return ((b) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i = this.a;
                if (i == 0) {
                    opd.throwOnFailure(obj);
                    ry9 ry9Var = a.this.b;
                    this.a = 1;
                    obj = ry9Var.getMeasurementApiStatus(this);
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

        @si3(c = "androidx.privacysandbox.ads.adservices.java.measurement.MeasurementManagerFutures$Api33Ext5JavaImpl$registerSourceAsync$1", f = "MeasurementManagerFutures.kt", i = {}, l = {143}, m = "invokeSuspend", n = {}, s = {})
        public static final class c extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
            public int a;
            public final /* synthetic */ Uri c;
            public final /* synthetic */ InputEvent d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(Uri uri, InputEvent inputEvent, uy2<? super c> uy2Var) {
                super(2, uy2Var);
                this.c = uri;
                this.d = inputEvent;
            }

            @Override // defpackage.wo0
            public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
                return a.this.new c(this.c, this.d, uy2Var);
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
                    ry9 ry9Var = a.this.b;
                    Uri uri = this.c;
                    InputEvent inputEvent = this.d;
                    this.a = 1;
                    if (ry9Var.registerSource(uri, inputEvent, this) == coroutine_suspended) {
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

        @si3(c = "androidx.privacysandbox.ads.adservices.java.measurement.MeasurementManagerFutures$Api33Ext5JavaImpl$registerSourceAsync$2", f = "MeasurementManagerFutures.kt", i = {}, l = {154}, m = "invokeSuspend", n = {}, s = {})
        public static final class d extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
            public int a;
            public final /* synthetic */ z9f c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(z9f z9fVar, uy2<? super d> uy2Var) {
                super(2, uy2Var);
                this.c = z9fVar;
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
                    ry9 ry9Var = a.this.b;
                    z9f z9fVar = this.c;
                    this.a = 1;
                    if (ry9Var.registerSource(z9fVar, this) == coroutine_suspended) {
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

        @si3(c = "androidx.privacysandbox.ads.adservices.java.measurement.MeasurementManagerFutures$Api33Ext5JavaImpl$registerTriggerAsync$1", f = "MeasurementManagerFutures.kt", i = {}, l = {162}, m = "invokeSuspend", n = {}, s = {})
        public static final class e extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
            public int a;
            public final /* synthetic */ Uri c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(Uri uri, uy2<? super e> uy2Var) {
                super(2, uy2Var);
                this.c = uri;
            }

            @Override // defpackage.wo0
            public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
                return a.this.new e(this.c, uy2Var);
            }

            @Override // defpackage.wm6
            public final Object invoke(r13 r13Var, uy2<? super u1h> uy2Var) {
                return ((e) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i = this.a;
                if (i == 0) {
                    opd.throwOnFailure(obj);
                    ry9 ry9Var = a.this.b;
                    Uri uri = this.c;
                    this.a = 1;
                    if (ry9Var.registerTrigger(uri, this) == coroutine_suspended) {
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

        @si3(c = "androidx.privacysandbox.ads.adservices.java.measurement.MeasurementManagerFutures$Api33Ext5JavaImpl$registerWebSourceAsync$1", f = "MeasurementManagerFutures.kt", i = {}, l = {ftg.N}, m = "invokeSuspend", n = {}, s = {})
        public static final class f extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
            public int a;
            public final /* synthetic */ dqh c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public f(dqh dqhVar, uy2<? super f> uy2Var) {
                super(2, uy2Var);
                this.c = dqhVar;
            }

            @Override // defpackage.wo0
            public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
                return a.this.new f(this.c, uy2Var);
            }

            @Override // defpackage.wm6
            public final Object invoke(r13 r13Var, uy2<? super u1h> uy2Var) {
                return ((f) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i = this.a;
                if (i == 0) {
                    opd.throwOnFailure(obj);
                    ry9 ry9Var = a.this.b;
                    dqh dqhVar = this.c;
                    this.a = 1;
                    if (ry9Var.registerWebSource(dqhVar, this) == coroutine_suspended) {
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

        @si3(c = "androidx.privacysandbox.ads.adservices.java.measurement.MeasurementManagerFutures$Api33Ext5JavaImpl$registerWebTriggerAsync$1", f = "MeasurementManagerFutures.kt", i = {}, l = {l17.r}, m = "invokeSuspend", n = {}, s = {})
        public static final class g extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
            public int a;
            public final /* synthetic */ mqh c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public g(mqh mqhVar, uy2<? super g> uy2Var) {
                super(2, uy2Var);
                this.c = mqhVar;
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
                    ry9 ry9Var = a.this.b;
                    mqh mqhVar = this.c;
                    this.a = 1;
                    if (ry9Var.registerWebTrigger(mqhVar, this) == coroutine_suspended) {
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

        public a(@dza ry9 ry9Var) {
            t08.checkNotNullParameter(ry9Var, "mMeasurementManager");
            this.b = ry9Var;
        }

        @Override // defpackage.xy9
        @la4
        @dza
        @zmd("android.permission.ACCESS_ADSERVICES_ATTRIBUTION")
        public lx8<u1h> deleteRegistrationsAsync(@dza sy3 sy3Var) {
            t08.checkNotNullParameter(sy3Var, "deletionRequest");
            return w03.asListenableFuture$default(of1.async$default(s13.CoroutineScope(g84.getDefault()), null, null, new C0785a(sy3Var, null), 3, null), null, 1, null);
        }

        @Override // defpackage.xy9
        @la4
        @dza
        @zmd("android.permission.ACCESS_ADSERVICES_ATTRIBUTION")
        public lx8<Integer> getMeasurementApiStatusAsync() {
            return w03.asListenableFuture$default(of1.async$default(s13.CoroutineScope(g84.getDefault()), null, null, new b(null), 3, null), null, 1, null);
        }

        @Override // defpackage.xy9
        @la4
        @dza
        @zmd("android.permission.ACCESS_ADSERVICES_ATTRIBUTION")
        public lx8<u1h> registerSourceAsync(@dza Uri uri, @k1b InputEvent inputEvent) {
            t08.checkNotNullParameter(uri, "attributionSource");
            return w03.asListenableFuture$default(of1.async$default(s13.CoroutineScope(g84.getDefault()), null, null, new c(uri, inputEvent, null), 3, null), null, 1, null);
        }

        @Override // defpackage.xy9
        @la4
        @dza
        @zmd("android.permission.ACCESS_ADSERVICES_ATTRIBUTION")
        public lx8<u1h> registerTriggerAsync(@dza Uri uri) {
            t08.checkNotNullParameter(uri, "trigger");
            return w03.asListenableFuture$default(of1.async$default(s13.CoroutineScope(g84.getDefault()), null, null, new e(uri, null), 3, null), null, 1, null);
        }

        @Override // defpackage.xy9
        @la4
        @dza
        @zmd("android.permission.ACCESS_ADSERVICES_ATTRIBUTION")
        public lx8<u1h> registerWebSourceAsync(@dza dqh dqhVar) {
            t08.checkNotNullParameter(dqhVar, "request");
            return w03.asListenableFuture$default(of1.async$default(s13.CoroutineScope(g84.getDefault()), null, null, new f(dqhVar, null), 3, null), null, 1, null);
        }

        @Override // defpackage.xy9
        @la4
        @dza
        @zmd("android.permission.ACCESS_ADSERVICES_ATTRIBUTION")
        public lx8<u1h> registerWebTriggerAsync(@dza mqh mqhVar) {
            t08.checkNotNullParameter(mqhVar, "request");
            return w03.asListenableFuture$default(of1.async$default(s13.CoroutineScope(g84.getDefault()), null, null, new g(mqhVar, null), 3, null), null, 1, null);
        }

        @Override // defpackage.xy9
        @la4
        @s55.e
        @dza
        @zmd("android.permission.ACCESS_ADSERVICES_ATTRIBUTION")
        public lx8<u1h> registerSourceAsync(@dza z9f z9fVar) {
            t08.checkNotNullParameter(z9fVar, "request");
            return w03.asListenableFuture$default(of1.async$default(s13.CoroutineScope(g84.getDefault()), null, null, new d(z9fVar, null), 3, null), null, 1, null);
        }
    }
}
