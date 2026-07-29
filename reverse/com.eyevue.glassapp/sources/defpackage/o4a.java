package defpackage;

import androidx.media3.common.StreamKey;
import androidx.media3.exoplayer.k;
import java.io.IOException;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public interface o4a extends bge {

    public interface a extends bge.a<o4a> {
        void onPrepared(o4a o4aVar);
    }

    @Override // defpackage.bge
    boolean continueLoading(k kVar);

    void discardBuffer(long j, boolean z);

    long getAdjustedSeekPositionUs(long j, mbe mbeVar);

    @Override // defpackage.bge
    long getBufferedPositionUs();

    @Override // defpackage.bge
    long getNextLoadPositionUs();

    default List<StreamKey> getStreamKeys(List<l45> list) {
        return Collections.emptyList();
    }

    pgg getTrackGroups();

    @Override // defpackage.bge
    boolean isLoading();

    void maybeThrowPrepareError() throws IOException;

    void prepare(a aVar, long j);

    long readDiscontinuity();

    @Override // defpackage.bge
    void reevaluateBuffer(long j);

    long seekToUs(long j);

    long selectTracks(l45[] l45VarArr, boolean[] zArr, y2e[] y2eVarArr, boolean[] zArr2, long j);
}
