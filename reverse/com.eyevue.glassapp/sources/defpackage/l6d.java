package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nRandom.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Random.kt\nkotlin/random/RandomKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,383:1\n1#2:384\n*E\n"})
public final class l6d {
    @dza
    @nxe(version = "1.3")
    public static final j6d Random(int i) {
        return new f0i(i, i >> 31);
    }

    @dza
    public static final String boundsErrorMessage(@dza Object obj, @dza Object obj2) {
        t08.checkNotNullParameter(obj, svg.h.c);
        t08.checkNotNullParameter(obj2, "until");
        return "Random range is empty: [" + obj + ", " + obj2 + ").";
    }

    public static final void checkRangeBounds(int i, int i2) {
        if (i2 <= i) {
            throw new IllegalArgumentException(boundsErrorMessage(Integer.valueOf(i), Integer.valueOf(i2)).toString());
        }
    }

    public static final int fastLog2(int i) {
        return 31 - Integer.numberOfLeadingZeros(i);
    }

    @nxe(version = "1.3")
    public static final int nextInt(@dza j6d j6dVar, @dza lu7 lu7Var) {
        t08.checkNotNullParameter(j6dVar, "<this>");
        t08.checkNotNullParameter(lu7Var, "range");
        if (!lu7Var.isEmpty()) {
            if (lu7Var.getLast() < Integer.MAX_VALUE) {
                return j6dVar.nextInt(lu7Var.getFirst(), lu7Var.getLast() + 1);
            }
            return lu7Var.getFirst() > Integer.MIN_VALUE ? j6dVar.nextInt(lu7Var.getFirst() - 1, lu7Var.getLast()) + 1 : j6dVar.nextInt();
        }
        throw new IllegalArgumentException("Cannot get random in empty range: " + lu7Var);
    }

    @nxe(version = "1.3")
    public static final long nextLong(@dza j6d j6dVar, @dza l89 l89Var) {
        t08.checkNotNullParameter(j6dVar, "<this>");
        t08.checkNotNullParameter(l89Var, "range");
        if (!l89Var.isEmpty()) {
            if (l89Var.getLast() < Long.MAX_VALUE) {
                return j6dVar.nextLong(l89Var.getFirst(), l89Var.getLast() + 1);
            }
            return l89Var.getFirst() > Long.MIN_VALUE ? j6dVar.nextLong(l89Var.getFirst() - 1, l89Var.getLast()) + 1 : j6dVar.nextLong();
        }
        throw new IllegalArgumentException("Cannot get random in empty range: " + l89Var);
    }

    public static final int takeUpperBits(int i, int i2) {
        return (i >>> (32 - i2)) & ((-i2) >> 31);
    }

    @dza
    @nxe(version = "1.3")
    public static final j6d Random(long j) {
        return new f0i((int) j, (int) (j >> 32));
    }

    public static final void checkRangeBounds(long j, long j2) {
        if (j2 <= j) {
            throw new IllegalArgumentException(boundsErrorMessage(Long.valueOf(j), Long.valueOf(j2)).toString());
        }
    }

    public static final void checkRangeBounds(double d, double d2) {
        if (d2 <= d) {
            throw new IllegalArgumentException(boundsErrorMessage(Double.valueOf(d), Double.valueOf(d2)).toString());
        }
    }
}
