package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class ms1 {
    @dza
    public static final <E> zr1<E> Channel(int i, @dza pe1 pe1Var, @k1b gm6<? super E, u1h> gm6Var) {
        zr1<E> te1Var;
        if (i == -2) {
            te1Var = pe1Var == pe1.SUSPEND ? new te1<>(zr1.h.getCHANNEL_DEFAULT_CAPACITY$kotlinx_coroutines_core(), gm6Var) : new wq2<>(1, pe1Var, gm6Var);
        } else {
            if (i == -1) {
                if (pe1Var == pe1.SUSPEND) {
                    return new wq2(1, pe1.DROP_OLDEST, gm6Var);
                }
                throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow");
            }
            if (i != 0) {
                if (i != Integer.MAX_VALUE) {
                    return pe1Var == pe1.SUSPEND ? new te1(i, gm6Var) : new wq2(i, pe1Var, gm6Var);
                }
                return new te1(Integer.MAX_VALUE, gm6Var);
            }
            te1Var = pe1Var == pe1.SUSPEND ? new te1<>(0, gm6Var) : new wq2<>(1, pe1Var, gm6Var);
        }
        return te1Var;
    }

    public static /* synthetic */ zr1 Channel$default(int i, pe1 pe1Var, gm6 gm6Var, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        if ((i2 & 2) != 0) {
            pe1Var = pe1.SUSPEND;
        }
        if ((i2 & 4) != 0) {
            gm6Var = null;
        }
        return Channel(i, pe1Var, gm6Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: getOrElse-WpGqRn0, reason: not valid java name */
    public static final <T> T m3299getOrElseWpGqRn0(@dza Object obj, @dza gm6<? super Throwable, ? extends T> gm6Var) {
        return obj instanceof ts1.c ? gm6Var.invoke(ts1.m4515exceptionOrNullimpl(obj)) : obj;
    }

    @dza
    /* JADX INFO: renamed from: onClosed-WpGqRn0, reason: not valid java name */
    public static final <T> Object m3300onClosedWpGqRn0(@dza Object obj, @dza gm6<? super Throwable, u1h> gm6Var) {
        if (obj instanceof ts1.a) {
            gm6Var.invoke(ts1.m4515exceptionOrNullimpl(obj));
        }
        return obj;
    }

    @dza
    /* JADX INFO: renamed from: onFailure-WpGqRn0, reason: not valid java name */
    public static final <T> Object m3301onFailureWpGqRn0(@dza Object obj, @dza gm6<? super Throwable, u1h> gm6Var) {
        if (obj instanceof ts1.c) {
            gm6Var.invoke(ts1.m4515exceptionOrNullimpl(obj));
        }
        return obj;
    }

    @dza
    /* JADX INFO: renamed from: onSuccess-WpGqRn0, reason: not valid java name */
    public static final <T> Object m3302onSuccessWpGqRn0(@dza Object obj, @dza gm6<? super T, u1h> gm6Var) {
        if (!(obj instanceof ts1.c)) {
            gm6Var.invoke(obj);
        }
        return obj;
    }

    public static /* synthetic */ zr1 Channel$default(int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        return Channel(i);
    }

    @qz3(level = uz3.HIDDEN, message = "Since 1.4.0, binary compatibility with earlier versions")
    public static final /* synthetic */ zr1 Channel(int i) {
        return Channel$default(i, null, null, 6, null);
    }
}
