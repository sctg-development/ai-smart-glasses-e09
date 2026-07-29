package defpackage;

import android.util.Pair;

/* JADX INFO: loaded from: classes.dex */
public final class bwb {
    @nrf({"UnknownNullness"})
    public static final <F, S> F component1(@dza awb<F, S> awbVar) {
        return awbVar.a;
    }

    @nrf({"UnknownNullness"})
    public static final <F, S> S component2(@dza awb<F, S> awbVar) {
        return awbVar.b;
    }

    @dza
    public static final <F, S> Pair<F, S> toAndroidPair(@dza zvb<? extends F, ? extends S> zvbVar) {
        return new Pair<>(zvbVar.getFirst(), zvbVar.getSecond());
    }

    @dza
    public static final <F, S> awb<F, S> toAndroidXPair(@dza zvb<? extends F, ? extends S> zvbVar) {
        return new awb<>(zvbVar.getFirst(), zvbVar.getSecond());
    }

    @dza
    public static final <F, S> zvb<F, S> toKotlinPair(@dza awb<F, S> awbVar) {
        return new zvb<>(awbVar.a, awbVar.b);
    }

    @nrf({"UnknownNullness"})
    public static final <F, S> F component1(@dza Pair<F, S> pair) {
        return (F) pair.first;
    }

    @nrf({"UnknownNullness"})
    public static final <F, S> S component2(@dza Pair<F, S> pair) {
        return (S) pair.second;
    }

    @dza
    public static final <F, S> zvb<F, S> toKotlinPair(@dza Pair<F, S> pair) {
        return new zvb<>(pair.first, pair.second);
    }
}
