package defpackage;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.media3.common.a;
import java.io.IOException;
import java.text.NumberFormat;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public class wx4 implements zn {
    public static final String r0 = "EventLogger";
    public static final int s0 = 3;
    public static final NumberFormat t0;
    public final String n0;
    public final gcg.d o0;
    public final gcg.b p0;
    public final long q0;

    static {
        NumberFormat numberFormat = NumberFormat.getInstance(Locale.US);
        t0 = numberFormat;
        numberFormat.setMinimumFractionDigits(2);
        numberFormat.setMaximumFractionDigits(2);
        numberFormat.setGroupingUsed(false);
    }

    public wx4() {
        this(r0);
    }

    private static String getAudioTrackConfigString(pf0.a aVar) {
        return aVar.a + "," + aVar.c + "," + aVar.b + "," + aVar.d + "," + aVar.e + "," + aVar.f;
    }

    private static String getDiscontinuityReasonString(int i) {
        switch (i) {
            case 0:
                return "AUTO_TRANSITION";
            case 1:
                return "SEEK";
            case 2:
                return "SEEK_ADJUSTMENT";
            case 3:
                return "SKIP";
            case 4:
                return s74.l1;
            case 5:
                return "INTERNAL";
            case 6:
                return "SILENCE_SKIP";
            default:
                return "?";
        }
    }

    private String getEventString(zn.b bVar, String str, @l1b String str2, @l1b Throwable th) {
        String str3 = str + " [" + getEventTimeString(bVar);
        if (th instanceof hhc) {
            str3 = str3 + ", errorCode=" + ((hhc) th).getErrorCodeName();
        }
        if (str2 != null) {
            str3 = str3 + ", " + str2;
        }
        String throwableString = q49.getThrowableString(th);
        if (!TextUtils.isEmpty(throwableString)) {
            str3 = str3 + "\n  " + throwableString.replace("\n", "\n  ") + '\n';
        }
        return str3 + "]";
    }

    private String getEventTimeString(zn.b bVar) {
        String str = "window=" + bVar.c;
        if (bVar.d != null) {
            str = str + ", period=" + bVar.b.getIndexOfPeriod(bVar.d.a);
            if (bVar.d.isAd()) {
                str = (str + ", adGroup=" + bVar.d.b) + ", ad=" + bVar.d.c;
            }
        }
        return "eventTime=" + getTimeString(bVar.a - this.q0) + ", mediaPos=" + getTimeString(bVar.e) + ", " + str;
    }

    private static String getMediaItemTransitionReasonString(int i) {
        if (i == 0) {
            return "REPEAT";
        }
        if (i == 1) {
            return "AUTO";
        }
        if (i != 2) {
            return i != 3 ? "?" : "PLAYLIST_CHANGED";
        }
        return "SEEK";
    }

    private static String getPlayWhenReadyChangeReasonString(int i) {
        if (i == 1) {
            return "USER_REQUEST";
        }
        if (i == 2) {
            return "AUDIO_FOCUS_LOSS";
        }
        if (i == 3) {
            return "AUDIO_BECOMING_NOISY";
        }
        if (i != 4) {
            return i != 5 ? "?" : "END_OF_MEDIA_ITEM";
        }
        return "REMOTE";
    }

    private static String getPlaybackSuppressionReasonString(int i) {
        if (i == 0) {
            return "NONE";
        }
        if (i == 1) {
            return "TRANSIENT_AUDIO_FOCUS_LOSS";
        }
        if (i != 3) {
            return i != 4 ? "?" : "SCRUBBING";
        }
        return "UNSUITABLE_AUDIO_OUTPUT";
    }

    private static String getRepeatModeString(int i) {
        if (i == 0) {
            return "OFF";
        }
        if (i != 1) {
            return i != 2 ? "?" : "ALL";
        }
        return "ONE";
    }

    private static String getStateString(int i) {
        if (i == 1) {
            return "IDLE";
        }
        if (i == 2) {
            return "BUFFERING";
        }
        if (i != 3) {
            return i != 4 ? "?" : "ENDED";
        }
        return "READY";
    }

    private static String getTimeString(long j) {
        return j == ij1.b ? "?" : t0.format(j / 1000.0f);
    }

    private static String getTimelineChangeReasonString(int i) {
        if (i != 0) {
            return i != 1 ? "?" : "SOURCE_UPDATE";
        }
        return "PLAYLIST_CHANGED";
    }

    private static String getTrackStatusString(boolean z) {
        return z ? "[X]" : "[ ]";
    }

    private void logd(zn.b bVar, String str) {
        a(getEventString(bVar, str, null, null));
    }

    private void loge(zn.b bVar, String str, @l1b Throwable th) {
        b(getEventString(bVar, str, null, th));
    }

    private void printInternalError(zn.b bVar, String str, Exception exc) {
        loge(bVar, "internalError", str, exc);
    }

    private void printMetadata(ada adaVar, String str) {
        for (int i = 0; i < adaVar.length(); i++) {
            a(str + adaVar.get(i));
        }
    }

    @f4h
    public void a(String str) {
        q49.d(this.n0, str);
    }

    @f4h
    public void b(String str) {
        q49.e(this.n0, str);
    }

    @Override // defpackage.zn
    @f4h
    public void onAudioAttributesChanged(zn.b bVar, dc0 dc0Var) {
        logd(bVar, "audioAttributes", dc0Var.a + "," + dc0Var.b + "," + dc0Var.c + "," + dc0Var.d);
    }

    @Override // defpackage.zn
    @f4h
    public void onAudioDecoderInitialized(zn.b bVar, String str, long j, long j2) {
        logd(bVar, "audioDecoderInitialized", str);
    }

    @Override // defpackage.zn
    @f4h
    public void onAudioDecoderReleased(zn.b bVar, String str) {
        logd(bVar, "audioDecoderReleased", str);
    }

    @Override // defpackage.zn
    @f4h
    public void onAudioDisabled(zn.b bVar, yj3 yj3Var) {
        logd(bVar, "audioDisabled");
    }

    @Override // defpackage.zn
    @f4h
    public void onAudioEnabled(zn.b bVar, yj3 yj3Var) {
        logd(bVar, "audioEnabled");
    }

    @Override // defpackage.zn
    @f4h
    public void onAudioInputFormatChanged(zn.b bVar, a aVar, @l1b ck3 ck3Var) {
        logd(bVar, "audioInputFormat", a.toLogString(aVar));
    }

    @Override // defpackage.zn
    @f4h
    public void onAudioPositionAdvancing(zn.b bVar, long j) {
        logd(bVar, "audioPositionAdvancing", "since " + getTimeString(((j - System.currentTimeMillis()) + SystemClock.elapsedRealtime()) - this.q0));
    }

    @Override // defpackage.zn
    @f4h
    public void onAudioSessionIdChanged(zn.b bVar, int i) {
        logd(bVar, "audioSessionId", Integer.toString(i));
    }

    @Override // defpackage.zn
    @f4h
    public void onAudioTrackInitialized(zn.b bVar, pf0.a aVar) {
        logd(bVar, "audioTrackInit", getAudioTrackConfigString(aVar));
    }

    @Override // defpackage.zn
    @f4h
    public void onAudioTrackReleased(zn.b bVar, pf0.a aVar) {
        logd(bVar, "audioTrackReleased", getAudioTrackConfigString(aVar));
    }

    @Override // defpackage.zn
    @f4h
    public void onAudioUnderrun(zn.b bVar, int i, long j, long j2) {
        loge(bVar, "audioTrackUnderrun", i + ", " + j + ", " + j2, null);
    }

    @Override // defpackage.zn
    @f4h
    public void onDownstreamFormatChanged(zn.b bVar, p1a p1aVar) {
        logd(bVar, "downstreamFormat", a.toLogString(p1aVar.c));
    }

    @Override // defpackage.zn
    @f4h
    public void onDrmKeysLoaded(zn.b bVar) {
        logd(bVar, "drmKeysLoaded");
    }

    @Override // defpackage.zn
    @f4h
    public void onDrmKeysRemoved(zn.b bVar) {
        logd(bVar, "drmKeysRemoved");
    }

    @Override // defpackage.zn
    @f4h
    public void onDrmKeysRestored(zn.b bVar) {
        logd(bVar, "drmKeysRestored");
    }

    @Override // defpackage.zn
    @f4h
    public void onDrmSessionAcquired(zn.b bVar, int i) {
        logd(bVar, "drmSessionAcquired", "state=" + i);
    }

    @Override // defpackage.zn
    @f4h
    public void onDrmSessionManagerError(zn.b bVar, Exception exc) {
        printInternalError(bVar, "drmSessionManagerError", exc);
    }

    @Override // defpackage.zn
    @f4h
    public void onDrmSessionReleased(zn.b bVar) {
        logd(bVar, "drmSessionReleased");
    }

    @Override // defpackage.zn
    @f4h
    public void onDroppedVideoFrames(zn.b bVar, int i, long j) {
        logd(bVar, "droppedFrames", Integer.toString(i));
    }

    @Override // defpackage.zn
    @f4h
    public void onIsLoadingChanged(zn.b bVar, boolean z) {
        logd(bVar, "loading", Boolean.toString(z));
    }

    @Override // defpackage.zn
    @f4h
    public void onIsPlayingChanged(zn.b bVar, boolean z) {
        logd(bVar, "isPlaying", Boolean.toString(z));
    }

    @Override // defpackage.zn
    @f4h
    public void onLoadError(zn.b bVar, fz8 fz8Var, p1a p1aVar, IOException iOException, boolean z) {
        printInternalError(bVar, "loadError", iOException);
    }

    @Override // defpackage.zn
    @f4h
    public void onMediaItemTransition(zn.b bVar, @l1b h1a h1aVar, int i) {
        a("mediaItem [" + getEventTimeString(bVar) + ", reason=" + getMediaItemTransitionReasonString(i) + "]");
    }

    @Override // defpackage.zn
    @f4h
    public void onMetadata(zn.b bVar, ada adaVar) {
        a("metadata [" + getEventTimeString(bVar));
        printMetadata(adaVar, ou6.a.d);
        a("]");
    }

    @Override // defpackage.zn
    @f4h
    public void onPlayWhenReadyChanged(zn.b bVar, boolean z, int i) {
        logd(bVar, "playWhenReady", z + ", " + getPlayWhenReadyChangeReasonString(i));
    }

    @Override // defpackage.zn
    @f4h
    public void onPlaybackParametersChanged(zn.b bVar, khc khcVar) {
        logd(bVar, "playbackParameters", khcVar.toString());
    }

    @Override // defpackage.zn
    @f4h
    public void onPlaybackStateChanged(zn.b bVar, int i) {
        logd(bVar, androidx.media3.exoplayer.offline.a.n, getStateString(i));
    }

    @Override // defpackage.zn
    @f4h
    public void onPlaybackSuppressionReasonChanged(zn.b bVar, int i) {
        logd(bVar, "playbackSuppressionReason", getPlaybackSuppressionReasonString(i));
    }

    @Override // defpackage.zn
    @f4h
    public void onPlayerError(zn.b bVar, hhc hhcVar) {
        loge(bVar, "playerFailed", hhcVar);
    }

    @Override // defpackage.zn
    @f4h
    public void onPositionDiscontinuity(zn.b bVar, yhc.k kVar, yhc.k kVar2, int i) {
        logd(bVar, "positionDiscontinuity", "reason=" + getDiscontinuityReasonString(i) + ", PositionInfo:old [" + kVar + "], PositionInfo:new [" + kVar2 + "]");
    }

    @Override // defpackage.zn
    @f4h
    public void onRenderedFirstFrame(zn.b bVar, Object obj, long j) {
        logd(bVar, "renderedFirstFrame", String.valueOf(obj));
    }

    @Override // defpackage.zn
    @f4h
    public void onRendererReadyChanged(zn.b bVar, int i, int i2, boolean z) {
        logd(bVar, "rendererReady", "rendererIndex=" + i + ", " + x8h.getTrackTypeString(i2) + ", " + z);
    }

    @Override // defpackage.zn
    @f4h
    public void onRepeatModeChanged(zn.b bVar, int i) {
        logd(bVar, "repeatMode", getRepeatModeString(i));
    }

    @Override // defpackage.zn
    @f4h
    public void onShuffleModeChanged(zn.b bVar, boolean z) {
        logd(bVar, "shuffleModeEnabled", Boolean.toString(z));
    }

    @Override // defpackage.zn
    @f4h
    public void onSkipSilenceEnabledChanged(zn.b bVar, boolean z) {
        logd(bVar, "skipSilenceEnabled", Boolean.toString(z));
    }

    @Override // defpackage.zn
    @f4h
    public void onSurfaceSizeChanged(zn.b bVar, int i, int i2) {
        logd(bVar, "surfaceSize", "w=" + i + ", h=" + i2);
    }

    @Override // defpackage.zn
    @f4h
    public void onTimelineChanged(zn.b bVar, int i) {
        int periodCount = bVar.b.getPeriodCount();
        int windowCount = bVar.b.getWindowCount();
        a("timeline [" + getEventTimeString(bVar) + ", periodCount=" + periodCount + ", windowCount=" + windowCount + ", reason=" + getTimelineChangeReasonString(i));
        for (int i2 = 0; i2 < Math.min(periodCount, 3); i2++) {
            bVar.b.getPeriod(i2, this.p0);
            a("  period [" + getTimeString(this.p0.getDurationMs()) + "]");
        }
        if (periodCount > 3) {
            a("  ...");
        }
        for (int i3 = 0; i3 < Math.min(windowCount, 3); i3++) {
            bVar.b.getWindow(i3, this.o0);
            a("  window [" + getTimeString(this.o0.getDurationMs()) + ", seekable=" + this.o0.h + ", dynamic=" + this.o0.i + "]");
        }
        if (windowCount > 3) {
            a("  ...");
        }
        a("]");
    }

    @Override // defpackage.zn
    @f4h
    public void onTracksChanged(zn.b bVar, ihg ihgVar) {
        ada adaVar;
        a("tracks [" + getEventTimeString(bVar));
        qk7<ihg.a> groups = ihgVar.getGroups();
        for (int i = 0; i < groups.size(); i++) {
            ihg.a aVar = groups.get(i);
            a("  group [ id=" + aVar.getMediaTrackGroup().b);
            for (int i2 = 0; i2 < aVar.a; i2++) {
                a(x88.a + getTrackStatusString(aVar.isTrackSelected(i2)) + " Track:" + i2 + ", " + a.toLogString(aVar.getTrackFormat(i2)) + ", supported=" + x8h.getFormatSupportString(aVar.getTrackSupport(i2)));
            }
            a("  ]");
        }
        boolean z = false;
        for (int i3 = 0; !z && i3 < groups.size(); i3++) {
            ihg.a aVar2 = groups.get(i3);
            for (int i4 = 0; !z && i4 < aVar2.a; i4++) {
                if (aVar2.isTrackSelected(i4) && (adaVar = aVar2.getTrackFormat(i4).l) != null && adaVar.length() > 0) {
                    a("  Metadata [");
                    printMetadata(adaVar, x88.a);
                    a("  ]");
                    z = true;
                }
            }
        }
        a("]");
    }

    @Override // defpackage.zn
    @f4h
    public void onUpstreamDiscarded(zn.b bVar, p1a p1aVar) {
        logd(bVar, "upstreamDiscarded", a.toLogString(p1aVar.c));
    }

    @Override // defpackage.zn
    @f4h
    public void onVideoDecoderInitialized(zn.b bVar, String str, long j, long j2) {
        logd(bVar, "videoDecoderInitialized", str);
    }

    @Override // defpackage.zn
    @f4h
    public void onVideoDecoderReleased(zn.b bVar, String str) {
        logd(bVar, "videoDecoderReleased", str);
    }

    @Override // defpackage.zn
    @f4h
    public void onVideoDisabled(zn.b bVar, yj3 yj3Var) {
        logd(bVar, "videoDisabled");
    }

    @Override // defpackage.zn
    @f4h
    public void onVideoEnabled(zn.b bVar, yj3 yj3Var) {
        logd(bVar, "videoEnabled");
    }

    @Override // defpackage.zn
    @f4h
    public void onVideoInputFormatChanged(zn.b bVar, a aVar, @l1b ck3 ck3Var) {
        logd(bVar, "videoInputFormat", a.toLogString(aVar));
    }

    @Override // defpackage.zn
    @f4h
    public void onVideoSizeChanged(zn.b bVar, ifh ifhVar) {
        StringBuilder sb = new StringBuilder("w=" + ifhVar.a + ", h=" + ifhVar.b);
        if (ifhVar.d != 1.0f) {
            sb.append(", par=");
            sb.append(ifhVar.d);
        }
        logd(bVar, "videoSize", sb.toString());
    }

    @Override // defpackage.zn
    @f4h
    public void onVolumeChanged(zn.b bVar, float f) {
        logd(bVar, "volume", Float.toString(f));
    }

    public wx4(String str) {
        this.n0 = str;
        this.o0 = new gcg.d();
        this.p0 = new gcg.b();
        this.q0 = SystemClock.elapsedRealtime();
    }

    private void logd(zn.b bVar, String str, String str2) {
        a(getEventString(bVar, str, str2, null));
    }

    private void loge(zn.b bVar, String str, String str2, @l1b Throwable th) {
        b(getEventString(bVar, str, str2, th));
    }

    @f4h
    @Deprecated
    public wx4(@l1b kg9 kg9Var) {
        this(r0);
    }

    @f4h
    @Deprecated
    public wx4(@l1b kg9 kg9Var, String str) {
        this(str);
    }
}
