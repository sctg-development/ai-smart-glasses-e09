package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class rv5 {
    @dza
    public static final <T> iu5<T> buffer(@dza iu5<? extends T> iu5Var, int i, @dza pe1 pe1Var) {
        if (i < 0 && i != -2 && i != -1) {
            throw new IllegalArgumentException(("Buffer size should be non-negative, BUFFERED, or CONFLATED, but was " + i).toString());
        }
        if (i == -1 && pe1Var != pe1.SUSPEND) {
            throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow");
        }
        if (i == -1) {
            pe1Var = pe1.DROP_OLDEST;
            i = 0;
        }
        int i2 = i;
        pe1 pe1Var2 = pe1Var;
        if (iu5Var instanceof ro6) {
            return ro6.a.fuse$default((ro6) iu5Var, null, i2, pe1Var2, 1, null);
        }
        return new js1(iu5Var, null, i2, pe1Var2, 2, null);
    }

    public static /* synthetic */ iu5 buffer$default(iu5 iu5Var, int i, pe1 pe1Var, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = -2;
        }
        if ((i2 & 2) != 0) {
            pe1Var = pe1.SUSPEND;
        }
        return mv5.buffer(iu5Var, i, pe1Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @dza
    public static final <T> iu5<T> cancellable(@dza iu5<? extends T> iu5Var) {
        return iu5Var instanceof ro1 ? iu5Var : new so1(iu5Var);
    }

    private static final void checkFlowContext$FlowKt__ContextKt(y03 y03Var) {
        if (y03Var.get(s68.y) == null) {
            return;
        }
        throw new IllegalArgumentException(("Flow context cannot contain job in it. Had " + y03Var).toString());
    }

    @dza
    public static final <T> iu5<T> conflate(@dza iu5<? extends T> iu5Var) {
        return buffer$default(iu5Var, -1, null, 2, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @dza
    public static final <T> iu5<T> flowOn(@dza iu5<? extends T> iu5Var, @dza y03 y03Var) {
        checkFlowContext$FlowKt__ContextKt(y03Var);
        if (t08.areEqual(y03Var, tr4.a)) {
            return iu5Var;
        }
        if (iu5Var instanceof ro6) {
            return ro6.a.fuse$default((ro6) iu5Var, y03Var, 0, null, 6, null);
        }
        return new js1(iu5Var, y03Var, 0, null, 12, null);
    }

    public static /* synthetic */ iu5 buffer$default(iu5 iu5Var, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = -2;
        }
        return buffer(iu5Var, i);
    }

    @qz3(level = uz3.HIDDEN, message = "Since 1.4.0, binary compatibility with earlier versions")
    public static final /* synthetic */ iu5 buffer(iu5 iu5Var, int i) {
        return buffer$default(iu5Var, i, null, 2, null);
    }
}
