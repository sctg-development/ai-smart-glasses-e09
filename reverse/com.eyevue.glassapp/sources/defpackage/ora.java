package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class ora {

    @dza
    public static final usf a = new usf("NO_OWNER");

    @dza
    public static final usf b = new usf("ALREADY_LOCKED_BY_OWNER");
    public static final int c = 0;
    public static final int d = 1;
    public static final int e = 2;
    public static final int f = 0;
    public static final int g = 1;
    public static final int h = 2;

    @si3(c = "kotlinx.coroutines.sync.MutexKt", f = "Mutex.kt", i = {0, 0, 0}, l = {121}, m = "withLock", n = {"$this$withLock", "owner", "action"}, s = {"L$0", "L$1", "L$2"})
    public static final class a<T> extends xy2 {
        public Object a;
        public Object b;
        public Object c;
        public /* synthetic */ Object d;
        public int e;

        public a(uy2<? super a> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.d = obj;
            this.e |= Integer.MIN_VALUE;
            return ora.withLock(null, null, null, this);
        }
    }

    @dza
    public static final ira Mutex(boolean z) {
        return new nra(z);
    }

    public static /* synthetic */ ira Mutex$default(boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return Mutex(z);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @k1b
    public static final <T> Object withLock(@dza ira iraVar, @k1b Object obj, @dza dm6<? extends T> dm6Var, @dza uy2<? super T> uy2Var) {
        a aVar;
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
        Object obj2 = aVar.d;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = aVar.e;
        if (i2 == 0) {
            opd.throwOnFailure(obj2);
            aVar.a = iraVar;
            aVar.b = obj;
            aVar.c = dm6Var;
            aVar.e = 1;
            if (iraVar.lock(obj, aVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            dm6Var = (dm6) aVar.c;
            obj = aVar.b;
            iraVar = (ira) aVar.a;
            opd.throwOnFailure(obj2);
        }
        try {
            return dm6Var.invoke();
        } finally {
            wp7.finallyStart(1);
            iraVar.unlock(obj);
            wp7.finallyEnd(1);
        }
    }

    private static final <T> Object withLock$$forInline(ira iraVar, Object obj, dm6<? extends T> dm6Var, uy2<? super T> uy2Var) {
        wp7.mark(0);
        iraVar.lock(obj, uy2Var);
        wp7.mark(1);
        try {
            return dm6Var.invoke();
        } finally {
            wp7.finallyStart(1);
            iraVar.unlock(obj);
            wp7.finallyEnd(1);
        }
    }

    public static /* synthetic */ Object withLock$default(ira iraVar, Object obj, dm6 dm6Var, uy2 uy2Var, int i, Object obj2) {
        if ((i & 1) != 0) {
            obj = null;
        }
        wp7.mark(0);
        iraVar.lock(obj, uy2Var);
        wp7.mark(1);
        try {
            return dm6Var.invoke();
        } finally {
            wp7.finallyStart(1);
            iraVar.unlock(obj);
            wp7.finallyEnd(1);
        }
    }
}
