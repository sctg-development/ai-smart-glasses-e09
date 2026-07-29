package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@p9f({"SMAP\nSingleProcessCoordinator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SingleProcessCoordinator.kt\nandroidx/datastore/core/SingleProcessCoordinator\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 3 MutexUtils.kt\nandroidx/datastore/core/MutexUtilsKt\n*L\n1#1,60:1\n120#2,10:61\n32#3,10:71\n*S KotlinDebug\n*F\n+ 1 SingleProcessCoordinator.kt\nandroidx/datastore/core/SingleProcessCoordinator\n*L\n40#1:61,10\n49#1:71,10\n*E\n"})
public final class y1f implements sw7 {

    @dza
    public final String a;

    @dza
    public final ira b;

    @dza
    public final gb0 c;

    @dza
    public final iu5<u1h> d;

    @si3(c = "androidx.datastore.core.SingleProcessCoordinator", f = "SingleProcessCoordinator.kt", i = {0, 0, 1}, l = {66, 41}, m = "lock", n = {"block", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$0"})
    public static final class a<T> extends xy2 {
        public Object a;
        public Object b;
        public /* synthetic */ Object c;
        public int e;

        public a(uy2<? super a> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.c = obj;
            this.e |= Integer.MIN_VALUE;
            return y1f.this.lock(null, this);
        }
    }

    @si3(c = "androidx.datastore.core.SingleProcessCoordinator", f = "SingleProcessCoordinator.kt", i = {0, 0}, l = {50}, m = "tryLock", n = {"$this$withTryLock_u24default$iv", "locked$iv"}, s = {"L$0", "Z$0"})
    public static final class b<T> extends xy2 {
        public Object a;
        public boolean b;
        public /* synthetic */ Object c;
        public int e;

        public b(uy2<? super b> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.c = obj;
            this.e |= Integer.MIN_VALUE;
            return y1f.this.tryLock(null, this);
        }
    }

    @si3(c = "androidx.datastore.core.SingleProcessCoordinator$updateNotifications$1", f = "SingleProcessCoordinator.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class c extends yrf implements wm6<dv5<? super u1h>, uy2<? super u1h>, Object> {
        public int a;

        public c(uy2<? super c> uy2Var) {
            super(2, uy2Var);
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            return new c(uy2Var);
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza dv5<? super u1h> dv5Var, @k1b uy2<? super u1h> uy2Var) {
            return ((c) create(dv5Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            w08.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            opd.throwOnFailure(obj);
            return u1h.a;
        }
    }

    public y1f(@dza String str) {
        t08.checkNotNullParameter(str, "filePath");
        this.a = str;
        this.b = ora.Mutex$default(false, 1, null);
        this.c = new gb0(0);
        this.d = mv5.flow(new c(null));
    }

    @Override // defpackage.sw7
    @dza
    public iu5<u1h> getUpdateNotifications() {
        return this.d;
    }

    @Override // defpackage.sw7
    @k1b
    public Object getVersion(@dza uy2<? super Integer> uy2Var) {
        return fb1.boxInt(this.c.get());
    }

    @Override // defpackage.sw7
    @k1b
    public Object incrementAndGetVersion(@dza uy2<? super Integer> uy2Var) {
        return fb1.boxInt(this.c.incrementAndGet());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.sw7
    @k1b
    public <T> Object lock(@dza gm6<? super uy2<? super T>, ? extends Object> gm6Var, @dza uy2<? super T> uy2Var) throws Throwable {
        a aVar;
        ira iraVar;
        Throwable th;
        ira iraVar2;
        if (uy2Var instanceof a) {
            aVar = (a) uy2Var;
            int i = aVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                aVar.e = i - Integer.MIN_VALUE;
            } else {
                aVar = new a(uy2Var);
            }
        } else {
            aVar = new a(uy2Var);
        }
        Object obj = aVar.c;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = aVar.e;
        try {
            if (i2 == 0) {
                opd.throwOnFailure(obj);
                iraVar = this.b;
                aVar.a = gm6Var;
                aVar.b = iraVar;
                aVar.e = 1;
                if (iraVar.lock(null, aVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    iraVar2 = (ira) aVar.a;
                    try {
                        opd.throwOnFailure(obj);
                        iraVar2.unlock(null);
                        return obj;
                    } catch (Throwable th2) {
                        th = th2;
                        iraVar2.unlock(null);
                        throw th;
                    }
                }
                ira iraVar3 = (ira) aVar.b;
                gm6<? super uy2<? super T>, ? extends Object> gm6Var2 = (gm6) aVar.a;
                opd.throwOnFailure(obj);
                iraVar = iraVar3;
                gm6Var = gm6Var2;
            }
            aVar.a = iraVar;
            aVar.b = null;
            aVar.e = 2;
            Object objInvoke = gm6Var.invoke(aVar);
            if (objInvoke == coroutine_suspended) {
                return coroutine_suspended;
            }
            ira iraVar4 = iraVar;
            obj = objInvoke;
            iraVar2 = iraVar4;
            iraVar2.unlock(null);
            return obj;
        } catch (Throwable th3) {
            ira iraVar5 = iraVar;
            th = th3;
            iraVar2 = iraVar5;
            iraVar2.unlock(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0059  */
    /* JADX WARN: Code duplicated, block: B:29:0x0063  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.sw7
    @k1b
    public <T> Object tryLock(@dza wm6<? super Boolean, ? super uy2<? super T>, ? extends Object> wm6Var, @dza uy2<? super T> uy2Var) throws Throwable {
        b bVar;
        ira iraVar;
        Throwable th;
        boolean z;
        if (uy2Var instanceof b) {
            bVar = (b) uy2Var;
            int i = bVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                bVar.e = i - Integer.MIN_VALUE;
            } else {
                bVar = new b(uy2Var);
            }
        } else {
            bVar = new b(uy2Var);
        }
        Object obj = bVar.c;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = bVar.e;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z = bVar.b;
            iraVar = (ira) bVar.a;
            try {
                opd.throwOnFailure(obj);
                if (z) {
                    iraVar.unlock(null);
                }
                return obj;
            } catch (Throwable th2) {
                th = th2;
                if (z) {
                    iraVar.unlock(null);
                }
                throw th;
            }
        }
        opd.throwOnFailure(obj);
        ira iraVar2 = this.b;
        boolean zTryLock = iraVar2.tryLock(null);
        try {
            Boolean boolBoxBoolean = fb1.boxBoolean(zTryLock);
            bVar.a = iraVar2;
            bVar.b = zTryLock;
            bVar.e = 1;
            Object objInvoke = wm6Var.invoke(boolBoxBoolean, bVar);
            if (objInvoke == coroutine_suspended) {
                return coroutine_suspended;
            }
            iraVar = iraVar2;
            obj = objInvoke;
            z = zTryLock;
            if (z) {
                iraVar.unlock(null);
            }
            return obj;
        } catch (Throwable th3) {
            iraVar = iraVar2;
            th = th3;
            z = zTryLock;
            if (z) {
                iraVar.unlock(null);
            }
            throw th;
        }
    }
}
