package defpackage;

import android.os.Looper;
import android.widget.TextView;
import androidx.media3.exoplayer.ExoPlayer;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public class bj3 {
    public static final int e = 1000;
    public final ExoPlayer a;
    public final TextView b;
    public final b c;
    public boolean d;

    public final class b implements yhc.g, Runnable {
        private b() {
        }

        @Override // yhc.g
        public void onPlayWhenReadyChanged(boolean z, int i) {
            bj3.this.e();
        }

        @Override // yhc.g
        public void onPlaybackStateChanged(int i) {
            bj3.this.e();
        }

        @Override // yhc.g
        public void onPositionDiscontinuity(yhc.k kVar, yhc.k kVar2, int i) {
            bj3.this.e();
        }

        @Override // java.lang.Runnable
        public void run() {
            bj3.this.e();
        }
    }

    public bj3(ExoPlayer exoPlayer, TextView textView) {
        r80.checkArgument(exoPlayer.getApplicationLooper() == Looper.getMainLooper());
        this.a = exoPlayer;
        this.b = textView;
        this.c = new b();
    }

    private static String getColorInfoString(@l1b l92 l92Var) {
        if (l92Var == null || !l92Var.isValid()) {
            return "";
        }
        return " colr:" + l92Var.toLogString();
    }

    private static String getDecoderCountersBufferCountString(yj3 yj3Var) {
        if (yj3Var == null) {
            return "";
        }
        yj3Var.ensureUpdated();
        return " sib:" + yj3Var.d + " sb:" + yj3Var.f + " rb:" + yj3Var.e + " dib:" + yj3Var.h + " db:" + yj3Var.g + " mcdb:" + yj3Var.i + " dk:" + yj3Var.j;
    }

    private static String getPixelAspectRatioString(float f) {
        if (f == -1.0f || f == 1.0f) {
            return "";
        }
        return " par:" + String.format(Locale.US, "%.02f", Float.valueOf(f));
    }

    private static String getVideoFrameProcessingOffsetAverageString(long j, int i) {
        return i == 0 ? "N/A" : String.valueOf((long) (j / ((double) i)));
    }

    @f4h
    public String a() {
        androidx.media3.common.a audioFormat = this.a.getAudioFormat();
        yj3 audioDecoderCounters = this.a.getAudioDecoderCounters();
        if (audioFormat == null || audioDecoderCounters == null) {
            return "";
        }
        return "\n" + audioFormat.o + "(id:" + audioFormat.a + " hz:" + audioFormat.H + " ch:" + audioFormat.G + getDecoderCountersBufferCountString(audioDecoderCounters) + wja.d;
    }

    @f4h
    public String b() {
        return c() + d() + a();
    }

    @f4h
    public String c() {
        String str;
        int playbackState = this.a.getPlaybackState();
        if (playbackState == 1) {
            str = "idle";
        } else if (playbackState == 2) {
            str = "buffering";
        } else if (playbackState != 3) {
            str = playbackState != 4 ? "unknown" : "ended";
        } else {
            str = "ready";
        }
        return String.format("playWhenReady:%s playbackState:%s item:%s", Boolean.valueOf(this.a.getPlayWhenReady()), str, Integer.valueOf(this.a.getCurrentMediaItemIndex()));
    }

    @f4h
    public String d() {
        androidx.media3.common.a videoFormat = this.a.getVideoFormat();
        ifh videoSize = this.a.getVideoSize();
        yj3 videoDecoderCounters = this.a.getVideoDecoderCounters();
        if (videoFormat == null || videoDecoderCounters == null) {
            return "";
        }
        return "\n" + videoFormat.o + "(id:" + videoFormat.a + " r:" + videoSize.a + "x" + videoSize.b + getColorInfoString(videoFormat.E) + getPixelAspectRatioString(videoSize.d) + getDecoderCountersBufferCountString(videoDecoderCounters) + " vfpo: " + getVideoFrameProcessingOffsetAverageString(videoDecoderCounters.k, videoDecoderCounters.l) + wja.d;
    }

    @f4h
    @nrf({"SetTextI18n"})
    public final void e() {
        this.b.setText(b());
        this.b.removeCallbacks(this.c);
        this.b.postDelayed(this.c, 1000L);
    }

    public final void start() {
        if (this.d) {
            return;
        }
        this.d = true;
        this.a.addListener(this.c);
        e();
    }

    public final void stop() {
        if (this.d) {
            this.d = false;
            this.a.removeListener(this.c);
            this.b.removeCallbacks(this.c);
        }
    }
}
