package cn.watchfun.videostabilizer;

import com.arthenica.ffmpegkit.Statistics;
import com.arthenica.ffmpegkit.StatisticsCallback;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements StatisticsCallback {
    public final /* synthetic */ int[] a;
    public final /* synthetic */ int b;
    public final /* synthetic */ WQVideoStabilizer c;

    public a(WQVideoStabilizer wQVideoStabilizer, int[] iArr, int i) {
        this.c = wQVideoStabilizer;
        this.a = iArr;
        this.b = i;
    }

    @Override // com.arthenica.ffmpegkit.StatisticsCallback
    public final void apply(Statistics statistics) {
        int videoFrameNumber = statistics.getVideoFrameNumber();
        int[] iArr = this.a;
        if (videoFrameNumber - iArr[0] >= 10) {
            iArr[0] = videoFrameNumber;
            int i = this.b;
            this.c.a(1, videoFrameNumber, i, (videoFrameNumber / i) * 50.0f, "");
        }
    }
}
