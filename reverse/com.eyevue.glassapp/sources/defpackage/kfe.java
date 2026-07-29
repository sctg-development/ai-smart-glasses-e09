package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class kfe {
    public static final int a = cvf.systemProp$default("kotlinx.coroutines.semaphore.maxSpinCycles", 100, 0, 0, 12, (Object) null);

    @dza
    public static final usf b = new usf("PERMIT");

    @dza
    public static final usf c = new usf("TAKEN");

    @dza
    public static final usf d = new usf("BROKEN");

    @dza
    public static final usf e = new usf("CANCELLED");
    public static final int f = cvf.systemProp$default("kotlinx.coroutines.semaphore.segmentSize", 16, 0, 0, 12, (Object) null);

    @si3(c = "kotlinx.coroutines.sync.SemaphoreKt", f = "Semaphore.kt", i = {0, 0}, l = {81}, m = "withPermit", n = {"$this$withPermit", "action"}, s = {"L$0", "L$1"})
    public static final class a<T> extends xy2 {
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
            return kfe.withPermit(null, null, this);
        }
    }

    @dza
    public static final gfe Semaphore(int i, int i2) {
        return new jfe(i, i2);
    }

    public static /* synthetic */ gfe Semaphore$default(int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        return Semaphore(i, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final lfe createSegment(long j, lfe lfeVar) {
        return new lfe(j, lfeVar, 0);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @k1b
    public static final <T> Object withPermit(@dza gfe gfeVar, @dza dm6<? extends T> dm6Var, @dza uy2<? super T> uy2Var) {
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
        if (i2 == 0) {
            opd.throwOnFailure(obj);
            aVar.a = gfeVar;
            aVar.b = dm6Var;
            aVar.d = 1;
            if (gfeVar.acquire(aVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            dm6Var = (dm6) aVar.b;
            gfeVar = (gfe) aVar.a;
            opd.throwOnFailure(obj);
        }
        try {
            return dm6Var.invoke();
        } finally {
            wp7.finallyStart(1);
            gfeVar.release();
            wp7.finallyEnd(1);
        }
    }

    private static final <T> Object withPermit$$forInline(gfe gfeVar, dm6<? extends T> dm6Var, uy2<? super T> uy2Var) {
        wp7.mark(0);
        gfeVar.acquire(uy2Var);
        wp7.mark(1);
        try {
            return dm6Var.invoke();
        } finally {
            wp7.finallyStart(1);
            gfeVar.release();
            wp7.finallyEnd(1);
        }
    }
}
