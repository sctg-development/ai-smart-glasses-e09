package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ny {
    /* JADX INFO: Access modifiers changed from: private */
    public static final <T, V extends wy> V convert(wtg<T, V> wtgVar, T t) {
        if (t == null) {
            return null;
        }
        return wtgVar.getConvertToVector().invoke(t);
    }

    @dza
    @edf
    public static final <T> my<T> delayed(@dza my<T> myVar, long j) {
        return new lef(myVar, j);
    }

    @qz3(level = uz3.HIDDEN, message = "This method has been deprecated in favor of the infinite repeatable function that accepts start offset.")
    @edf
    public static final /* synthetic */ oo7 infiniteRepeatable(el4 el4Var, rjd rjdVar) {
        return new oo7(el4Var, rjdVar, nef.m3408constructorimpl$default(0, 0, 2, null), (oo3) null);
    }

    public static /* synthetic */ oo7 infiniteRepeatable$default(el4 el4Var, rjd rjdVar, int i, Object obj) {
        if ((i & 2) != 0) {
            rjdVar = rjd.Restart;
        }
        return infiniteRepeatable(el4Var, rjdVar);
    }

    @dza
    @edf
    /* JADX INFO: renamed from: infiniteRepeatable-9IiC70o, reason: not valid java name */
    public static final <T> oo7<T> m3520infiniteRepeatable9IiC70o(@dza el4<T> el4Var, @dza rjd rjdVar, long j) {
        return new oo7<>(el4Var, rjdVar, j, (oo3) null);
    }

    /* JADX INFO: renamed from: infiniteRepeatable-9IiC70o$default, reason: not valid java name */
    public static /* synthetic */ oo7 m3521infiniteRepeatable9IiC70o$default(el4 el4Var, rjd rjdVar, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            rjdVar = rjd.Restart;
        }
        if ((i & 4) != 0) {
            j = nef.m3408constructorimpl$default(0, 0, 2, null);
        }
        return m3520infiniteRepeatable9IiC70o(el4Var, rjdVar, j);
    }

    @dza
    @edf
    public static final <T> uf8<T> keyframes(@dza gm6<? super uf8.b<T>, u1h> gm6Var) {
        uf8.b bVar = new uf8.b();
        gm6Var.invoke(bVar);
        return new uf8<>(bVar);
    }

    @dza
    @f55
    public static final <T> wf8<T> keyframesWithSpline(@dza gm6<? super wf8.a<T>, u1h> gm6Var) {
        wf8.a aVar = new wf8.a();
        gm6Var.invoke(aVar);
        return new wf8<>(aVar);
    }

    @qz3(level = uz3.HIDDEN, message = "This method has been deprecated in favor of the repeatable function that accepts start offset.")
    @edf
    public static final /* synthetic */ vjd repeatable(int i, el4 el4Var, rjd rjdVar) {
        return new vjd(i, el4Var, rjdVar, nef.m3408constructorimpl$default(0, 0, 2, null), (oo3) null);
    }

    public static /* synthetic */ vjd repeatable$default(int i, el4 el4Var, rjd rjdVar, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            rjdVar = rjd.Restart;
        }
        return repeatable(i, el4Var, rjdVar);
    }

    @dza
    @edf
    /* JADX INFO: renamed from: repeatable-91I0pcU, reason: not valid java name */
    public static final <T> vjd<T> m3522repeatable91I0pcU(int i, @dza el4<T> el4Var, @dza rjd rjdVar, long j) {
        return new vjd<>(i, el4Var, rjdVar, j, (oo3) null);
    }

    /* JADX INFO: renamed from: repeatable-91I0pcU$default, reason: not valid java name */
    public static /* synthetic */ vjd m3523repeatable91I0pcU$default(int i, el4 el4Var, rjd rjdVar, long j, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            rjdVar = rjd.Restart;
        }
        if ((i2 & 8) != 0) {
            j = nef.m3408constructorimpl$default(0, 0, 2, null);
        }
        return m3522repeatable91I0pcU(i, el4Var, rjdVar, j);
    }

    @dza
    @edf
    public static final <T> f6f<T> snap(int i) {
        return new f6f<>(i);
    }

    public static /* synthetic */ f6f snap$default(int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        return snap(i);
    }

    @dza
    @edf
    public static final <T> pcf<T> spring(float f, float f2, @k1b T t) {
        return new pcf<>(f, f2, t);
    }

    public static /* synthetic */ pcf spring$default(float f, float f2, Object obj, int i, Object obj2) {
        if ((i & 1) != 0) {
            f = 1.0f;
        }
        if ((i & 2) != 0) {
            f2 = 1500.0f;
        }
        if ((i & 4) != 0) {
            obj = null;
        }
        return spring(f, f2, obj);
    }

    @dza
    @edf
    public static final <T> stg<T> tween(int i, int i2, @dza en4 en4Var) {
        return new stg<>(i, i2, en4Var);
    }

    public static /* synthetic */ stg tween$default(int i, int i2, en4 en4Var, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 300;
        }
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        if ((i3 & 4) != 0) {
            en4Var = nn4.getFastOutSlowInEasing();
        }
        return tween(i, i2, en4Var);
    }

    @dza
    @f55
    public static final <T> wf8<T> keyframesWithSpline(@it5(from = 0.0d, to = 1.0d) float f, @dza gm6<? super wf8.a<T>, u1h> gm6Var) {
        wf8.a aVar = new wf8.a();
        gm6Var.invoke(aVar);
        return new wf8<>(aVar, f);
    }
}
