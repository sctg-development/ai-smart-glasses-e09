package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nProduceState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProduceState.kt\nandroidx/compose/runtime/ProduceStateScopeImpl\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,223:1\n314#2,11:224\n*S KotlinDebug\n*F\n+ 1 ProduceState.kt\nandroidx/compose/runtime/ProduceStateScopeImpl\n*L\n50#1:224,11\n*E\n"})
public final class wvc<T> implements vvc<T>, jqa<T> {

    @dza
    public final y03 a;
    public final /* synthetic */ jqa<T> b;

    @si3(c = "androidx.compose.runtime.ProduceStateScopeImpl", f = "ProduceState.kt", i = {0}, l = {224}, m = "awaitDispose", n = {"onDispose"}, s = {"L$0"})
    public static final class a extends xy2 {
        public Object a;
        public /* synthetic */ Object b;
        public final /* synthetic */ wvc<T> c;
        public int d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(wvc<T> wvcVar, uy2<? super a> uy2Var) {
            super(uy2Var);
            this.c = wvcVar;
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.b = obj;
            this.d |= Integer.MIN_VALUE;
            return this.c.awaitDispose(null, this);
        }
    }

    public wvc(@dza jqa<T> jqaVar, @dza y03 y03Var) {
        this.a = y03Var;
        this.b = jqaVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.vvc
    @k1b
    public Object awaitDispose(@dza dm6<u1h> dm6Var, @dza uy2<?> uy2Var) {
        a aVar;
        if (uy2Var instanceof a) {
            aVar = (a) uy2Var;
            int i = aVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                aVar.d = i - Integer.MIN_VALUE;
            } else {
                aVar = new a(this, uy2Var);
            }
        } else {
            aVar = new a(this, uy2Var);
        }
        Object obj = aVar.b;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = aVar.d;
        try {
            if (i2 == 0) {
                opd.throwOnFailure(obj);
                aVar.a = dm6Var;
                aVar.d = 1;
                mo1 mo1Var = new mo1(v08.intercepted(aVar), 1);
                mo1Var.initCancellability();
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
                dm6Var = (dm6) aVar.a;
                opd.throwOnFailure(obj);
            }
            throw new bg8();
        } catch (Throwable th) {
            dm6Var.invoke();
            throw th;
        }
    }

    @Override // defpackage.jqa
    public T component1() {
        return this.b.component1();
    }

    @Override // defpackage.jqa
    @dza
    public gm6<T, u1h> component2() {
        return this.b.component2();
    }

    @Override // defpackage.r13
    @dza
    public y03 getCoroutineContext() {
        return this.a;
    }

    @Override // defpackage.jqa, defpackage.bff
    public T getValue() {
        return this.b.getValue();
    }

    @Override // defpackage.jqa
    public void setValue(T t) {
        this.b.setValue(t);
    }
}
