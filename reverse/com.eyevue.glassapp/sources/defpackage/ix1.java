package defpackage;

import androidx.media3.exoplayer.k;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public interface ix1 {
    long getAdjustedSeekPositionUs(long j, mbe mbeVar);

    void getNextChunk(k kVar, long j, List<? extends lz9> list, dx1 dx1Var);

    int getPreferredQueueSize(long j, List<? extends lz9> list);

    void maybeThrowError() throws IOException;

    void onChunkLoadCompleted(bx1 bx1Var);

    boolean onChunkLoadError(bx1 bx1Var, boolean z, ez8.d dVar, ez8 ez8Var);

    void release();

    boolean shouldCancelLoad(long j, bx1 bx1Var, List<? extends lz9> list);
}
