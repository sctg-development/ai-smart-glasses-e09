package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nStateFlow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,433:1\n1#2:434\n*E\n"})
public final class gff {

    @dza
    public static final usf a = new usf("NONE");

    @dza
    public static final usf b = new usf("PENDING");

    @dza
    public static final <T> kqa<T> MutableStateFlow(T t) {
        if (t == null) {
            t = (T) d1b.a;
        }
        return new fff(t);
    }

    @dza
    public static final <T> iu5<T> fuseStateFlow(@dza eff<? extends T> effVar, @dza y03 y03Var, int i, @dza pe1 pe1Var) {
        return (((i < 0 || i >= 2) && i != -2) || pe1Var != pe1.DROP_OLDEST) ? vqe.fuseSharedFlow(effVar, y03Var, i, pe1Var) : effVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [T, java.lang.Object] */
    public static final <T> T getAndUpdate(@dza kqa<T> kqaVar, @dza gm6<? super T, ? extends T> gm6Var) {
        ?? r0;
        do {
            r0 = (Object) kqaVar.getValue();
        } while (!kqaVar.compareAndSet(r0, gm6Var.invoke(r0)));
        return r0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> void update(@dza kqa<T> kqaVar, @dza gm6<? super T, ? extends T> gm6Var) {
        a06 a06Var;
        do {
            a06Var = (Object) kqaVar.getValue();
        } while (!kqaVar.compareAndSet(a06Var, gm6Var.invoke(a06Var)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> T updateAndGet(@dza kqa<T> kqaVar, @dza gm6<? super T, ? extends T> gm6Var) {
        a06 a06Var;
        T tInvoke;
        do {
            a06Var = (Object) kqaVar.getValue();
            tInvoke = gm6Var.invoke(a06Var);
        } while (!kqaVar.compareAndSet(a06Var, tInvoke));
        return tInvoke;
    }
}
