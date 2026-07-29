package defpackage;

import android.os.Handler;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public interface vn0 {
    public static final long a = Long.MIN_VALUE;

    void addEventListener(Handler handler, xn0.a aVar);

    long getBandwidthEstimate();

    void onBytesTransferred(hg3 hg3Var, int i);

    void onNetworkTypeChange(long j);

    void onTransferEnd(hg3 hg3Var);

    void onTransferInitializing(hg3 hg3Var);

    void onTransferStart(hg3 hg3Var);

    void removeEventListener(xn0.a aVar);
}
