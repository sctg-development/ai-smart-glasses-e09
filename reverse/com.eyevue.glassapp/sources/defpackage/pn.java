package defpackage;

import android.os.Looper;
import androidx.media3.common.a;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public interface pn extends yhc.g, y8a, xn0.a, vj4 {
    void addListener(zn znVar);

    void notifySeekStarted();

    void onAudioCodecError(Exception exc);

    void onAudioDecoderInitialized(String str, long j, long j2);

    void onAudioDecoderReleased(String str);

    void onAudioDisabled(yj3 yj3Var);

    void onAudioEnabled(yj3 yj3Var);

    void onAudioInputFormatChanged(a aVar, @l1b ck3 ck3Var);

    void onAudioPositionAdvancing(long j);

    void onAudioSinkError(Exception exc);

    void onAudioTrackInitialized(pf0.a aVar);

    void onAudioTrackReleased(pf0.a aVar);

    void onAudioUnderrun(int i, long j, long j2);

    void onDroppedFrames(int i, long j);

    void onRenderedFirstFrame(Object obj, long j);

    void onRendererReadyChanged(int i, int i2, boolean z);

    void onVideoCodecError(Exception exc);

    void onVideoDecoderInitialized(String str, long j, long j2);

    void onVideoDecoderReleased(String str);

    void onVideoDisabled(yj3 yj3Var);

    void onVideoEnabled(yj3 yj3Var);

    void onVideoFrameProcessingOffset(long j, int i);

    void onVideoInputFormatChanged(a aVar, @l1b ck3 ck3Var);

    void release();

    void removeListener(zn znVar);

    void setPlayer(yhc yhcVar, Looper looper);

    void updateMediaPeriodQueueInfo(List<q8a.b> list, @l1b q8a.b bVar);
}
