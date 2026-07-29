package defpackage;

import android.util.Half;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nHalf.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Half.kt\nandroidx/core/util/HalfKt\n*L\n1#1,60:1\n43#1:61\n*S KotlinDebug\n*F\n+ 1 Half.kt\nandroidx/core/util/HalfKt\n*L\n51#1:61\n*E\n"})
@nrf({"ClassVerificationFailure"})
public final class p17 {
    @smd(26)
    @dza
    public static final Half toHalf(short s) {
        return Half.valueOf(s);
    }

    @smd(26)
    @dza
    public static final Half toHalf(float f) {
        return Half.valueOf(f);
    }

    @smd(26)
    @dza
    public static final Half toHalf(@dza String str) {
        return Half.valueOf(str);
    }

    @smd(26)
    @dza
    public static final Half toHalf(double d) {
        return Half.valueOf((float) d);
    }
}
