package androidx.media3.ui;

import defpackage.f4h;
import defpackage.l1b;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public interface g {

    public interface a {
        void onScrubMove(g gVar, long j);

        void onScrubStart(g gVar, long j);

        void onScrubStop(g gVar, long j, boolean z);
    }

    void addListener(a aVar);

    long getPreferredUpdateDelay();

    void removeListener(a aVar);

    void setAdGroupTimesMs(@l1b long[] jArr, @l1b boolean[] zArr, int i);

    void setBufferedPosition(long j);

    void setDuration(long j);

    void setEnabled(boolean z);

    void setKeyCountIncrement(int i);

    void setKeyTimeIncrement(long j);

    void setPosition(long j);
}
