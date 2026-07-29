package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nProduce.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Produce.kt\nkotlinx/coroutines/channels/ProduceKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,300:1\n1#2:301\n351#3,11:302\n*S KotlinDebug\n*F\n+ 1 Produce.kt\nkotlinx/coroutines/channels/ProduceKt\n*L\n63#1:302,11\n*E\n"})
public final class uvc {

    @si3(c = "kotlinx.coroutines.channels.ProduceKt", f = "Produce.kt", i = {0, 0}, l = {302}, m = "awaitClose", n = {"$this$awaitClose", "block"}, s = {"L$0", "L$1"})
    public static final class a extends xy2 {
        public Object a;
        public Object b;
        public /* synthetic */ Object c;
        public int d;

        public a(uy2<? super a> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.c = obj;
            this.d |= Integer.MIN_VALUE;
            return uvc.awaitClose(null, null, this);
        }
    }

    public static final class b implements gm6<Throwable, u1h> {
        public final /* synthetic */ ko1<u1h> a;

        /* JADX WARN: Multi-variable type inference failed */
        public b(ko1<? super u1h> ko1Var) {
            this.a = ko1Var;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(Throwable th) {
            invoke2(th);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Throwable th) {
            ko1<u1h> ko1Var = this.a;
            lpd.a aVar = lpd.b;
            ko1Var.resumeWith(lpd.m3125constructorimpl(u1h.a));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @k1b
    public static final Object awaitClose(@dza yvc<?> yvcVar, @dza dm6<u1h> dm6Var, @dza uy2<? super u1h> uy2Var) {
        a aVar;
        if (uy2Var instanceof a) {
            aVar = (a) uy2Var;
            int i = aVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                aVar.d = i - Integer.MIN_VALUE;
            } else {
                aVar = new a(uy2Var);
            }
        } else {
            aVar = new a(uy2Var);
        }
        Object obj = aVar.c;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = aVar.d;
        try {
            if (i2 == 0) {
                opd.throwOnFailure(obj);
                if (aVar.getContext().get(s68.y) != yvcVar) {
                    throw new IllegalStateException("awaitClose() can only be invoked from the producer context");
                }
                aVar.a = yvcVar;
                aVar.b = dm6Var;
                aVar.d = 1;
                mo1 mo1Var = new mo1(v08.intercepted(aVar), 1);
                mo1Var.initCancellability();
                yvcVar.invokeOnClose(new b(mo1Var));
                Object result = mo1Var.getResult();
                if (result == w08.getCOROUTINE_SUSPENDED()) {
                    zi3.probeCoroutineSuspended(aVar);
                }
                if (result == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                dm6Var = (dm6) aVar.b;
                opd.throwOnFailure(obj);
            }
            dm6Var.invoke();
            return u1h.a;
        } catch (Throwable th) {
            dm6Var.invoke();
            throw th;
        }
    }

    public static /* synthetic */ Object awaitClose$default(yvc yvcVar, dm6 dm6Var, uy2 uy2Var, int i, Object obj) {
        if ((i & 1) != 0) {
            dm6Var = new dm6() { // from class: tvc
                @Override // defpackage.dm6
                public final Object invoke() {
                    return u1h.a;
                }
            };
        }
        return awaitClose(yvcVar, dm6Var, uy2Var);
    }

    @q55
    @dza
    public static final <E> bad<E> produce(@dza r13 r13Var, @dza y03 y03Var, int i, @lf1 @dza wm6<? super yvc<? super E>, ? super uy2<? super u1h>, ? extends Object> wm6Var) {
        return produce(r13Var, y03Var, i, pe1.SUSPEND, v13.DEFAULT, null, wm6Var);
    }

    public static /* synthetic */ bad produce$default(r13 r13Var, y03 y03Var, int i, wm6 wm6Var, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            y03Var = tr4.a;
        }
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return produce(r13Var, y03Var, i, wm6Var);
    }

    @sx7
    @dza
    public static final <E> bad<E> produce(@dza r13 r13Var, @dza y03 y03Var, int i, @dza v13 v13Var, @k1b gm6<? super Throwable, u1h> gm6Var, @lf1 @dza wm6<? super yvc<? super E>, ? super uy2<? super u1h>, ? extends Object> wm6Var) {
        return produce(r13Var, y03Var, i, pe1.SUSPEND, v13Var, gm6Var, wm6Var);
    }

    @dza
    public static final <E> bad<E> produce(@dza r13 r13Var, @dza y03 y03Var, int i, @dza pe1 pe1Var, @dza v13 v13Var, @k1b gm6<? super Throwable, u1h> gm6Var, @lf1 @dza wm6<? super yvc<? super E>, ? super uy2<? super u1h>, ? extends Object> wm6Var) {
        xvc xvcVar = new xvc(d13.newCoroutineContext(r13Var, y03Var), ms1.Channel$default(i, pe1Var, null, 4, null));
        if (gm6Var != null) {
            xvcVar.invokeOnCompletion(gm6Var);
        }
        xvcVar.start(v13Var, xvcVar, wm6Var);
        return xvcVar;
    }

    public static /* synthetic */ bad produce$default(r13 r13Var, y03 y03Var, int i, v13 v13Var, gm6 gm6Var, wm6 wm6Var, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            y03Var = tr4.a;
        }
        y03 y03Var2 = y03Var;
        if ((i2 & 2) != 0) {
            i = 0;
        }
        int i3 = i;
        if ((i2 & 4) != 0) {
            v13Var = v13.DEFAULT;
        }
        v13 v13Var2 = v13Var;
        if ((i2 & 8) != 0) {
            gm6Var = null;
        }
        return produce(r13Var, y03Var2, i3, v13Var2, gm6Var, wm6Var);
    }

    public static /* synthetic */ bad produce$default(r13 r13Var, y03 y03Var, int i, pe1 pe1Var, v13 v13Var, gm6 gm6Var, wm6 wm6Var, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            y03Var = tr4.a;
        }
        y03 y03Var2 = y03Var;
        if ((i2 & 2) != 0) {
            i = 0;
        }
        int i3 = i;
        if ((i2 & 4) != 0) {
            pe1Var = pe1.SUSPEND;
        }
        pe1 pe1Var2 = pe1Var;
        if ((i2 & 8) != 0) {
            v13Var = v13.DEFAULT;
        }
        v13 v13Var2 = v13Var;
        if ((i2 & 16) != 0) {
            gm6Var = null;
        }
        return produce(r13Var, y03Var2, i3, pe1Var2, v13Var2, gm6Var, wm6Var);
    }
}
