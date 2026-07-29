package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nSharedFlow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedFlow.kt\nkotlinx/coroutines/flow/SharedFlowKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,746:1\n1#2:747\n*E\n"})
public final class vqe {

    @dza
    @cb8
    public static final usf a = new usf("NO_VALUE");

    @dza
    public static final <T> fqa<T> MutableSharedFlow(int i, int i2, @dza pe1 pe1Var) {
        if (i < 0) {
            throw new IllegalArgumentException(("replay cannot be negative, but was " + i).toString());
        }
        if (i2 < 0) {
            throw new IllegalArgumentException(("extraBufferCapacity cannot be negative, but was " + i2).toString());
        }
        if (i > 0 || i2 > 0 || pe1Var == pe1.SUSPEND) {
            int i3 = i2 + i;
            if (i3 < 0) {
                i3 = Integer.MAX_VALUE;
            }
            return new uqe(i, i3, pe1Var);
        }
        throw new IllegalArgumentException(("replay or extraBufferCapacity must be positive with non-default onBufferOverflow strategy " + pe1Var).toString());
    }

    public static /* synthetic */ fqa MutableSharedFlow$default(int i, int i2, pe1 pe1Var, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        if ((i3 & 4) != 0) {
            pe1Var = pe1.SUSPEND;
        }
        return MutableSharedFlow(i, i2, pe1Var);
    }

    @dza
    public static final <T> iu5<T> fuseSharedFlow(@dza tqe<? extends T> tqeVar, @dza y03 y03Var, int i, @dza pe1 pe1Var) {
        return ((i == 0 || i == -3) && pe1Var == pe1.SUSPEND) ? tqeVar : new js1(tqeVar, y03Var, i, pe1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object getBufferAt(Object[] objArr, long j) {
        return objArr[((int) j) & (objArr.length - 1)];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setBufferAt(Object[] objArr, long j, Object obj) {
        objArr[((int) j) & (objArr.length - 1)] = obj;
    }
}
