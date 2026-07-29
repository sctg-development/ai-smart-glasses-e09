package androidx.lifecycle;

import androidx.lifecycle.j;
import defpackage.ah8;
import defpackage.dm6;
import defpackage.dza;
import defpackage.fra;
import defpackage.g84;
import defpackage.iu5;
import defpackage.k1b;
import defpackage.mv5;
import defpackage.opd;
import defpackage.p9f;
import defpackage.pqf;
import defpackage.s68;
import defpackage.si3;
import defpackage.t08;
import defpackage.u1h;
import defpackage.uvc;
import defpackage.uy2;
import defpackage.w08;
import defpackage.wm6;
import defpackage.yrf;
import defpackage.yvc;
import defpackage.zr8;

/* JADX INFO: loaded from: classes3.dex */
public final class o {

    @p9f({"SMAP\nLifecycle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Lifecycle.kt\nandroidx/lifecycle/LifecycleKt$eventFlow$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,390:1\n1#2:391\n*E\n"})
    @si3(c = "androidx.lifecycle.LifecycleKt$eventFlow$1", f = "Lifecycle.kt", i = {}, l = {388}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends yrf implements wm6<yvc<? super j.a>, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ j c;

        /* JADX INFO: renamed from: androidx.lifecycle.o$a$a, reason: collision with other inner class name */
        public static final class C0136a extends ah8 implements dm6<u1h> {
            public final /* synthetic */ j a;
            public final /* synthetic */ n b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0136a(j jVar, n nVar) {
                super(0);
                this.a = jVar;
                this.b = nVar;
            }

            @Override // defpackage.dm6
            public /* bridge */ /* synthetic */ u1h invoke() {
                invoke2();
                return u1h.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.a.removeObserver(this.b);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(j jVar, uy2<? super a> uy2Var) {
            super(2, uy2Var);
            this.c = jVar;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            a aVar = new a(this.c, uy2Var);
            aVar.b = obj;
            return aVar;
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza yvc<? super j.a> yvcVar, @k1b uy2<? super u1h> uy2Var) {
            return ((a) create(yvcVar, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                final yvc yvcVar = (yvc) this.b;
                n nVar = new n() { // from class: gs8
                    @Override // androidx.lifecycle.n
                    public final void onStateChanged(js8 js8Var, j.a aVar) {
                        yvcVar.mo1088trySendJP2dKIU(aVar);
                    }
                };
                this.c.addObserver(nVar);
                C0136a c0136a = new C0136a(this.c, nVar);
                this.a = 1;
                if (uvc.awaitClose(yvcVar, c0136a, this) == coroutine_suspended) {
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

    @dza
    public static final zr8 getCoroutineScope(@dza j jVar) {
        l lVar;
        t08.checkNotNullParameter(jVar, "<this>");
        do {
            l lVar2 = (l) jVar.getInternalScopeRef().get();
            if (lVar2 != null) {
                return lVar2;
            }
            lVar = new l(jVar, pqf.m3872SupervisorJob$default((s68) null, 1, (Object) null).plus(g84.getMain().getImmediate()));
        } while (!fra.a(jVar.getInternalScopeRef(), null, lVar));
        lVar.register();
        return lVar;
    }

    @dza
    public static final iu5<j.a> getEventFlow(@dza j jVar) {
        t08.checkNotNullParameter(jVar, "<this>");
        return mv5.flowOn(mv5.callbackFlow(new a(jVar, null)), g84.getMain().getImmediate());
    }
}
