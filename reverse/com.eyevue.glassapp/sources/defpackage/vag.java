package defpackage;

import java.time.Duration;
import java.time.temporal.ChronoUnit;

/* JADX INFO: loaded from: classes7.dex */
public final class vag {
    private static final long coerceToMillis(Duration duration) {
        if (duration.compareTo(Duration.ZERO) <= 0) {
            return 0L;
        }
        if (duration.compareTo(ChronoUnit.MILLIS.getDuration()) <= 0) {
            return 1L;
        }
        if (duration.getSeconds() < 9223372036854775L || (duration.getSeconds() == 9223372036854775L && duration.getNano() < 807000000)) {
            return duration.toMillis();
        }
        return Long.MAX_VALUE;
    }

    @nw5
    @dza
    public static final <T> iu5<T> debounce(@dza iu5<? extends T> iu5Var, @dza Duration duration) {
        return mv5.debounce(iu5Var, coerceToMillis(duration));
    }

    @k1b
    public static final Object delay(@dza Duration duration, @dza uy2<? super u1h> uy2Var) {
        Object objDelay = qw3.delay(coerceToMillis(duration), uy2Var);
        return objDelay == w08.getCOROUTINE_SUSPENDED() ? objDelay : u1h.a;
    }

    public static final <R> void onTimeout(@dza ece<? super R> eceVar, @dza Duration duration, @dza gm6<? super uy2<? super R>, ? extends Object> gm6Var) {
        znb.onTimeout(eceVar, coerceToMillis(duration), gm6Var);
    }

    @nw5
    @dza
    public static final <T> iu5<T> sample(@dza iu5<? extends T> iu5Var, @dza Duration duration) {
        return mv5.sample(iu5Var, coerceToMillis(duration));
    }

    @k1b
    public static final <T> Object withTimeout(@dza Duration duration, @dza wm6<? super r13, ? super uy2<? super T>, ? extends Object> wm6Var, @dza uy2<? super T> uy2Var) {
        return pcg.withTimeout(coerceToMillis(duration), wm6Var, uy2Var);
    }

    @k1b
    public static final <T> Object withTimeoutOrNull(@dza Duration duration, @dza wm6<? super r13, ? super uy2<? super T>, ? extends Object> wm6Var, @dza uy2<? super T> uy2Var) {
        return pcg.withTimeoutOrNull(coerceToMillis(duration), wm6Var, uy2Var);
    }
}
