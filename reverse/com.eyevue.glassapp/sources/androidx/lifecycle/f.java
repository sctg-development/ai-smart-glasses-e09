package androidx.lifecycle;

import defpackage.dv5;
import defpackage.dza;
import defpackage.iu5;
import defpackage.k1b;
import defpackage.mv5;
import defpackage.opd;
import defpackage.pfe;
import defpackage.r13;
import defpackage.si3;
import defpackage.t08;
import defpackage.u1h;
import defpackage.uy2;
import defpackage.w08;
import defpackage.wm6;
import defpackage.yrf;
import defpackage.yvc;

/* JADX INFO: loaded from: classes3.dex */
public final class f {

    /* JADX INFO: Add missing generic type declarations: [T] */
    @si3(c = "androidx.lifecycle.FlowExtKt$flowWithLifecycle$1", f = "FlowExt.kt", i = {0}, l = {91}, m = "invokeSuspend", n = {"$this$callbackFlow"}, s = {"L$0"})
    public static final class a<T> extends yrf implements wm6<yvc<? super T>, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ j c;
        public final /* synthetic */ j.b d;
        public final /* synthetic */ iu5<T> e;

        /* JADX INFO: renamed from: androidx.lifecycle.f$a$a, reason: collision with other inner class name */
        @si3(c = "androidx.lifecycle.FlowExtKt$flowWithLifecycle$1$1", f = "FlowExt.kt", i = {}, l = {92}, m = "invokeSuspend", n = {}, s = {})
        public static final class C0130a extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
            public int a;
            public final /* synthetic */ iu5<T> b;
            public final /* synthetic */ yvc<T> c;

            /* JADX INFO: renamed from: androidx.lifecycle.f$a$a$a, reason: collision with other inner class name */
            public static final class C0131a<T> implements dv5 {
                public final /* synthetic */ yvc<T> a;

                /* JADX WARN: Multi-variable type inference failed */
                public C0131a(yvc<? super T> yvcVar) {
                    this.a = yvcVar;
                }

                @Override // defpackage.dv5
                @k1b
                public final Object emit(T t, @dza uy2<? super u1h> uy2Var) {
                    Object objSend = this.a.send(t, uy2Var);
                    return objSend == w08.getCOROUTINE_SUSPENDED() ? objSend : u1h.a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C0130a(iu5<? extends T> iu5Var, yvc<? super T> yvcVar, uy2<? super C0130a> uy2Var) {
                super(2, uy2Var);
                this.b = iu5Var;
                this.c = yvcVar;
            }

            @Override // defpackage.wo0
            @dza
            public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                return new C0130a(this.b, this.c, uy2Var);
            }

            @Override // defpackage.wm6
            @k1b
            public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
                return ((C0130a) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            @k1b
            public final Object invokeSuspend(@dza Object obj) {
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i = this.a;
                if (i == 0) {
                    opd.throwOnFailure(obj);
                    iu5<T> iu5Var = this.b;
                    C0131a c0131a = new C0131a(this.c);
                    this.a = 1;
                    if (iu5Var.collect(c0131a, this) == coroutine_suspended) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(j jVar, j.b bVar, iu5<? extends T> iu5Var, uy2<? super a> uy2Var) {
            super(2, uy2Var);
            this.c = jVar;
            this.d = bVar;
            this.e = iu5Var;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            a aVar = new a(this.c, this.d, this.e, uy2Var);
            aVar.b = obj;
            return aVar;
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza yvc<? super T> yvcVar, @k1b uy2<? super u1h> uy2Var) {
            return ((a) create(yvcVar, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            yvc yvcVar;
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                yvc yvcVar2 = (yvc) this.b;
                j jVar = this.c;
                j.b bVar = this.d;
                C0130a c0130a = new C0130a(this.e, yvcVar2, null);
                this.b = yvcVar2;
                this.a = 1;
                if (v.repeatOnLifecycle(jVar, bVar, c0130a, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                yvcVar = yvcVar2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                yvcVar = (yvc) this.b;
                opd.throwOnFailure(obj);
            }
            pfe.a.close$default(yvcVar, null, 1, null);
            return u1h.a;
        }
    }

    @dza
    public static final <T> iu5<T> flowWithLifecycle(@dza iu5<? extends T> iu5Var, @dza j jVar, @dza j.b bVar) {
        t08.checkNotNullParameter(iu5Var, "<this>");
        t08.checkNotNullParameter(jVar, "lifecycle");
        t08.checkNotNullParameter(bVar, "minActiveState");
        return mv5.callbackFlow(new a(jVar, bVar, iu5Var, null));
    }

    public static /* synthetic */ iu5 flowWithLifecycle$default(iu5 iu5Var, j jVar, j.b bVar, int i, Object obj) {
        if ((i & 2) != 0) {
            bVar = j.b.STARTED;
        }
        return flowWithLifecycle(iu5Var, jVar, bVar);
    }
}
