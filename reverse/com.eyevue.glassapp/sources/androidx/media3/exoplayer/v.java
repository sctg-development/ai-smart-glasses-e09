package androidx.media3.exoplayer;

import android.content.Context;
import android.os.Looper;
import defpackage.f4h;
import defpackage.fpd;
import defpackage.v22;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY_GROUP})
@f4h
public interface v {

    public interface a {
        void onSelectedOutputSuitabilityChanged(boolean z);
    }

    void disable();

    void enable(a aVar, Context context, Looper looper, Looper looper2, v22 v22Var);

    boolean isSelectedOutputSuitableForPlayback();
}
