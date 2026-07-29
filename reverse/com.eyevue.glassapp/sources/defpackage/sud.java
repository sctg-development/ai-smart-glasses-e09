package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@p9f({"SMAP\nDataStoreImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataStoreImpl.kt\nandroidx/datastore/core/RunOnce\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,538:1\n120#2,10:539\n*S KotlinDebug\n*F\n+ 1 DataStoreImpl.kt\nandroidx/datastore/core/RunOnce\n*L\n495#1:539,10\n*E\n"})
public abstract class sud {

    @dza
    public final ira a = ora.Mutex$default(false, 1, null);

    @dza
    public final ff2<u1h> b = hf2.CompletableDeferred$default(null, 1, null);

    @si3(c = "androidx.datastore.core.RunOnce", f = "DataStoreImpl.kt", i = {0, 0, 1, 1}, l = {544, 497}, m = "runIfNeeded", n = {"this", "$this$withLock_u24default$iv", "this", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$0", "L$1"})
    public static final class a extends xy2 {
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
            return sud.this.runIfNeeded(this);
        }
    }

    @k1b
    public abstract Object a(@dza uy2<? super u1h> uy2Var);

    @k1b
    public final Object awaitComplete(@dza uy2<? super u1h> uy2Var) {
        Object objAwait = this.b.await(uy2Var);
        return objAwait == w08.getCOROUTINE_SUSPENDED() ? objAwait : u1h.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @k1b
    public final Object runIfNeeded(@dza uy2<? super u1h> uy2Var) throws Throwable {
        a aVar;
        ira iraVar;
        sud sudVar;
        ira iraVar2;
        Throwable th;
        sud sudVar2;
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
                if (this.b.isCompleted()) {
                    return u1h.a;
                }
                iraVar = this.a;
                aVar.a = this;
                aVar.b = iraVar;
                aVar.e = 1;
                if (iraVar.lock(null, aVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                sudVar = this;
            } else {
                if (i2 != 1) {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    iraVar2 = (ira) aVar.b;
                    sudVar2 = (sud) aVar.a;
                    try {
                        opd.throwOnFailure(obj);
                        ff2<u1h> ff2Var = sudVar2.b;
                        u1h u1hVar = u1h.a;
                        ff2Var.complete(u1hVar);
                        iraVar2.unlock(null);
                        return u1hVar;
                    } catch (Throwable th2) {
                        th = th2;
                        iraVar2.unlock(null);
                        throw th;
                    }
                }
                ira iraVar3 = (ira) aVar.b;
                sudVar = (sud) aVar.a;
                opd.throwOnFailure(obj);
                iraVar = iraVar3;
            }
            if (sudVar.b.isCompleted()) {
                u1h u1hVar2 = u1h.a;
                iraVar.unlock(null);
                return u1hVar2;
            }
            aVar.a = sudVar;
            aVar.b = iraVar;
            aVar.e = 2;
            if (sudVar.a(aVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
            iraVar2 = iraVar;
            sudVar2 = sudVar;
            ff2<u1h> ff2Var2 = sudVar2.b;
            u1h u1hVar3 = u1h.a;
            ff2Var2.complete(u1hVar3);
            iraVar2.unlock(null);
            return u1hVar3;
        } catch (Throwable th3) {
            iraVar2 = iraVar;
            th = th3;
            iraVar2.unlock(null);
            throw th;
        }
    }
}
