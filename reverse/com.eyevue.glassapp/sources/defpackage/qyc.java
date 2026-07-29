package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public abstract class qyc {

    @dza
    public static final a a = new a(null);

    @p9f({"SMAP\nProtectedSignalsManagerFutures.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProtectedSignalsManagerFutures.kt\nandroidx/privacysandbox/ads/adservices/java/signals/ProtectedSignalsManagerFutures$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,129:1\n1#2:130\n*E\n"})
    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @lb8
        @k1b
        public final qyc from(@dza Context context) {
            t08.checkNotNullParameter(context, "context");
            pyc pycVarObtain = pyc.a.obtain(context);
            if (pycVarObtain != null) {
                return new b(pycVarObtain);
            }
            return null;
        }

        private a() {
        }
    }

    public static final class b extends qyc {

        @k1b
        public final pyc b;

        @si3(c = "androidx.privacysandbox.ads.adservices.java.signals.ProtectedSignalsManagerFutures$JavaImpl$updateSignalsAsync$1", f = "ProtectedSignalsManagerFutures.kt", i = {}, l = {111}, m = "invokeSuspend", n = {}, s = {})
        public static final class a extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
            public int a;
            public final /* synthetic */ b5h c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(b5h b5hVar, uy2<? super a> uy2Var) {
                super(2, uy2Var);
                this.c = b5hVar;
            }

            @Override // defpackage.wo0
            public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
                return b.this.new a(this.c, uy2Var);
            }

            @Override // defpackage.wm6
            public final Object invoke(r13 r13Var, uy2<? super u1h> uy2Var) {
                return ((a) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i = this.a;
                if (i == 0) {
                    opd.throwOnFailure(obj);
                    pyc pycVar = b.this.b;
                    t08.checkNotNull(pycVar);
                    b5h b5hVar = this.c;
                    this.a = 1;
                    if (pycVar.updateSignals(b5hVar, this) == coroutine_suspended) {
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

        public b(@k1b pyc pycVar) {
            this.b = pycVar;
        }

        @Override // defpackage.qyc
        @la4
        @dza
        @zmd("android.permission.ACCESS_ADSERVICES_PROTECTED_SIGNALS")
        public lx8<u1h> updateSignalsAsync(@dza b5h b5hVar) {
            t08.checkNotNullParameter(b5hVar, "request");
            return w03.asListenableFuture$default(of1.async$default(s13.CoroutineScope(g84.getDefault()), null, null, new a(b5hVar, null), 3, null), null, 1, null);
        }
    }

    @lb8
    @k1b
    public static final qyc from(@dza Context context) {
        return a.from(context);
    }

    @dza
    @zmd("android.permission.ACCESS_ADSERVICES_PROTECTED_SIGNALS")
    public abstract lx8<u1h> updateSignalsAsync(@dza b5h b5hVar);
}
