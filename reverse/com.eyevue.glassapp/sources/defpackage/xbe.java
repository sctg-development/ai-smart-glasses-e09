package defpackage;

import androidx.media3.exoplayer.offline.g;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public interface xbe {
    g<?> create(h1a h1aVar);

    xbe setDurationUs(long j);

    xbe setExecutor(Executor executor);

    xbe setMaxMergedSegmentStartTimeDiffMs(long j);

    xbe setStartPositionUs(long j);
}
