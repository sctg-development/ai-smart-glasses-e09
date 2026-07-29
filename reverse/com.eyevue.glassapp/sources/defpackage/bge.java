package defpackage;

import androidx.media3.exoplayer.k;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public interface bge {

    public interface a<T extends bge> {
        void onContinueLoadingRequested(T t);
    }

    boolean continueLoading(k kVar);

    long getBufferedPositionUs();

    long getNextLoadPositionUs();

    boolean isLoading();

    void reevaluateBuffer(long j);
}
