package defpackage;

import android.media.AudioTrack;
import android.os.Build;
import androidx.media3.exoplayer.i;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes3.dex */
public final class uf0 {
    public static final int J = 1;
    public static final int K = 2;
    public static final int L = 3;
    public static final long M = 5000000;
    public static final long N = 1000000;
    public static final int O = 10;
    public static final long P = 5;
    public static final long Q = 200;
    public static final int R = 10;
    public static final int S = 30000;
    public static final int T = 500000;
    public long A;
    public long B;
    public long C;
    public boolean D;
    public long E;
    public long F;
    public boolean G;
    public long H;
    public v22 I;
    public final a a;
    public final long[] b;

    @l1b
    public AudioTrack c;
    public int d;

    @l1b
    public rf0 e;
    public int f;
    public boolean g;
    public long h;
    public float i;
    public boolean j;
    public long k;
    public int l;
    public long m;
    public long n;

    @l1b
    public Method o;
    public long p;
    public boolean q;
    public boolean r;
    public long s;
    public long t;
    public long u;
    public long v;
    public long w;
    public int x;
    public int y;
    public long z;

    public interface a {
        void onInvalidLatency(long j);

        void onPositionAdvancing(long j);

        void onPositionFramesMismatch(long j, long j2, long j3, long j4);

        void onSystemTimeUsMismatch(long j, long j2, long j3, long j4);

        void onUnderrun(int i, long j);
    }

    public uf0(a aVar) {
        this.a = (a) r80.checkNotNull(aVar);
        try {
            this.o = AudioTrack.class.getMethod("getLatency", null);
        } catch (NoSuchMethodException unused) {
        }
        this.b = new long[10];
        this.F = ij1.b;
        this.E = ij1.b;
        this.I = v22.a;
    }

    private boolean forceHasPendingData() {
        return this.g && ((AudioTrack) r80.checkNotNull(this.c)).getPlayState() == 2 && getPlaybackHeadPosition() == 0;
    }

    private long getPlaybackHeadPosition() {
        if (this.z != ij1.b) {
            return Math.min(this.C, getSimulatedPlaybackHeadPositionAfterStop());
        }
        long jElapsedRealtime = this.I.elapsedRealtime();
        if (jElapsedRealtime - this.t >= 5) {
            updateRawPlaybackHeadPosition(jElapsedRealtime);
            this.t = jElapsedRealtime;
        }
        return this.u + this.H + (this.v << 32);
    }

    private long getPlaybackHeadPositionEstimateUs(long j) {
        long mediaDurationForPlayoutDuration;
        if (this.y == 0) {
            mediaDurationForPlayoutDuration = this.z != ij1.b ? x8h.sampleCountToDurationUs(getSimulatedPlaybackHeadPositionAfterStop(), this.f) : getPlaybackHeadPositionUs();
        } else {
            mediaDurationForPlayoutDuration = x8h.getMediaDurationForPlayoutDuration(j + this.m, this.i);
        }
        long jMax = Math.max(0L, mediaDurationForPlayoutDuration - this.p);
        return this.z != ij1.b ? Math.min(x8h.sampleCountToDurationUs(this.C, this.f), jMax) : jMax;
    }

    private long getPlaybackHeadPositionUs() {
        return x8h.sampleCountToDurationUs(getPlaybackHeadPosition(), this.f);
    }

    private long getSimulatedPlaybackHeadPositionAfterStop() {
        if (((AudioTrack) r80.checkNotNull(this.c)).getPlayState() == 2) {
            return this.B;
        }
        return this.B + x8h.durationUsToSampleCount(x8h.getMediaDurationForPlayoutDuration(x8h.msToUs(this.I.elapsedRealtime()) - this.z, this.i), this.f);
    }

    @smd(24)
    private boolean hasPendingAudioTrackUnderruns() {
        int underrunCount = ((AudioTrack) r80.checkNotNull(this.c)).getUnderrunCount();
        boolean z = underrunCount > this.l;
        this.l = underrunCount;
        return z;
    }

    private void maybeSampleSyncParams() {
        long jNanoTime = this.I.nanoTime() / 1000;
        if (jNanoTime - this.n >= 30000) {
            long playbackHeadPositionUs = getPlaybackHeadPositionUs();
            if (playbackHeadPositionUs != 0) {
                this.b[this.x] = x8h.getPlayoutDurationForMediaDuration(playbackHeadPositionUs, this.i) - jNanoTime;
                this.x = (this.x + 1) % 10;
                int i = this.y;
                if (i < 10) {
                    this.y = i + 1;
                }
                this.n = jNanoTime;
                this.m = 0L;
                int i2 = 0;
                while (true) {
                    int i3 = this.y;
                    if (i2 >= i3) {
                        break;
                    }
                    this.m += this.b[i2] / ((long) i3);
                    i2++;
                }
            } else {
                return;
            }
        }
        if (this.g) {
            return;
        }
        maybeUpdateLatency(jNanoTime);
        ((rf0) r80.checkNotNull(this.e)).maybePollTimestamp(jNanoTime, this.i, getPlaybackHeadPositionEstimateUs(jNanoTime));
    }

    private void maybeTriggerOnPositionAdvancingCallback(long j) {
        if (this.D) {
            long j2 = this.k;
            if (j2 == ij1.b || j < j2) {
                return;
            }
            long jCurrentTimeMillis = this.I.currentTimeMillis() - x8h.usToMs(x8h.getPlayoutDurationForMediaDuration(j - j2, this.i));
            this.k = ij1.b;
            this.a.onPositionAdvancing(jCurrentTimeMillis);
        }
    }

    private void maybeUpdateLatency(long j) {
        Method method;
        if (!this.r || (method = this.o) == null || j - this.s < i.N2) {
            return;
        }
        try {
            long jIntValue = (((long) ((Integer) x8h.castNonNull((Integer) method.invoke(r80.checkNotNull(this.c), null))).intValue()) * 1000) - this.h;
            this.p = jIntValue;
            long jMax = Math.max(jIntValue, 0L);
            this.p = jMax;
            if (jMax > 5000000) {
                this.a.onInvalidLatency(jMax);
                this.p = 0L;
            }
        } catch (Exception unused) {
            this.o = null;
        }
        this.s = j;
    }

    private static boolean needsPassthroughWorkarounds(int i) {
        return false;
    }

    private void resetSyncParams() {
        this.m = 0L;
        this.y = 0;
        this.x = 0;
        this.n = 0L;
        this.E = ij1.b;
        this.F = ij1.b;
        this.j = false;
    }

    private void updateRawPlaybackHeadPosition(long j) {
        AudioTrack audioTrack = (AudioTrack) r80.checkNotNull(this.c);
        int playState = audioTrack.getPlayState();
        if (playState == 1) {
            return;
        }
        long playbackHeadPosition = ((long) audioTrack.getPlaybackHeadPosition()) & 4294967295L;
        if (this.g) {
            if (playState == 2 && playbackHeadPosition == 0) {
                this.w = this.u;
            }
            playbackHeadPosition += this.w;
        }
        if (Build.VERSION.SDK_INT <= 29) {
            if (playbackHeadPosition == 0 && this.u > 0 && playState == 3) {
                if (this.A == ij1.b) {
                    this.A = j;
                    return;
                }
                return;
            }
            this.A = ij1.b;
        }
        long j2 = this.u;
        if (j2 > playbackHeadPosition) {
            if (this.G) {
                this.H += j2;
                this.G = false;
            } else {
                this.v++;
            }
        }
        this.u = playbackHeadPosition;
    }

    public void expectRawPlaybackHeadReset() {
        this.G = true;
        rf0 rf0Var = this.e;
        if (rf0Var != null) {
            rf0Var.expectTimestampFramePositionReset();
        }
    }

    public long getCurrentPositionUs() {
        AudioTrack audioTrack = (AudioTrack) r80.checkNotNull(this.c);
        if (audioTrack.getPlayState() == 3) {
            maybeSampleSyncParams();
        }
        long jNanoTime = this.I.nanoTime() / 1000;
        rf0 rf0Var = (rf0) r80.checkNotNull(this.e);
        boolean zHasAdvancingTimestamp = rf0Var.hasAdvancingTimestamp();
        long timestampPositionUs = zHasAdvancingTimestamp ? rf0Var.getTimestampPositionUs(jNanoTime, this.i) : getPlaybackHeadPositionEstimateUs(jNanoTime);
        int playState = audioTrack.getPlayState();
        if (playState == 3) {
            if (zHasAdvancingTimestamp || !rf0Var.isWaitingForAdvancingTimestamp()) {
                maybeTriggerOnPositionAdvancingCallback(timestampPositionUs);
            }
            long j = this.F;
            if (j != ij1.b) {
                long j2 = timestampPositionUs - this.E;
                long mediaDurationForPlayoutDuration = x8h.getMediaDurationForPlayoutDuration(jNanoTime - j, this.i);
                long j3 = this.E + mediaDurationForPlayoutDuration;
                long jAbs = Math.abs(j3 - timestampPositionUs);
                if (j2 != 0 && jAbs < 1000000) {
                    long j4 = (mediaDurationForPlayoutDuration * 10) / 100;
                    timestampPositionUs = x8h.constrainValue(timestampPositionUs, j3 - j4, j3 + j4);
                }
            }
            if (!this.D && !this.j) {
                long j5 = this.E;
                if (j5 != ij1.b && timestampPositionUs > j5) {
                    this.j = true;
                    this.a.onPositionAdvancing(this.I.currentTimeMillis() - x8h.usToMs(x8h.getPlayoutDurationForMediaDuration(x8h.usToMs(timestampPositionUs - j5), this.i)));
                }
            }
            this.F = jNanoTime;
            this.E = timestampPositionUs;
        } else if (playState == 1) {
            maybeTriggerOnPositionAdvancingCallback(timestampPositionUs);
        }
        return timestampPositionUs;
    }

    public void handleEndOfStream(long j) {
        this.B = getPlaybackHeadPosition();
        this.z = x8h.msToUs(this.I.elapsedRealtime());
        this.C = j;
    }

    public boolean hasPendingData(long j) {
        return j > x8h.durationUsToSampleCount(getCurrentPositionUs(), this.f) || forceHasPendingData();
    }

    public boolean isPlaying() {
        return ((AudioTrack) r80.checkNotNull(this.c)).getPlayState() == 3;
    }

    public boolean isStalled(long j) {
        return this.A != ij1.b && j > 0 && this.I.elapsedRealtime() - this.A >= 200;
    }

    public boolean mayHandleBuffer(long j) {
        int playState = ((AudioTrack) r80.checkNotNull(this.c)).getPlayState();
        if (this.g) {
            if (playState == 2) {
                this.q = false;
                return false;
            }
            if (playState == 1 && getPlaybackHeadPosition() == 0) {
                return false;
            }
        }
        if (hasPendingAudioTrackUnderruns()) {
            this.a.onUnderrun(this.d, x8h.usToMs(this.h));
        }
        return true;
    }

    public void pause() {
        resetSyncParams();
        if (this.z == ij1.b) {
            ((rf0) r80.checkNotNull(this.e)).reset();
        }
        this.B = getPlaybackHeadPosition();
    }

    public void reset() {
        resetSyncParams();
        this.c = null;
        this.e = null;
    }

    public void setAudioTrack(AudioTrack audioTrack, boolean z, int i, int i2, int i3, boolean z2) {
        this.c = audioTrack;
        this.d = i3;
        this.e = new rf0(audioTrack, this.a);
        this.f = audioTrack.getSampleRate();
        this.g = z && needsPassthroughWorkarounds(i);
        boolean zIsEncodingLinearPcm = x8h.isEncodingLinearPcm(i);
        this.r = zIsEncodingLinearPcm;
        this.h = zIsEncodingLinearPcm ? x8h.sampleCountToDurationUs(i3 / i2, this.f) : -9223372036854775807L;
        this.u = 0L;
        this.v = 0L;
        this.G = false;
        this.H = 0L;
        this.w = 0L;
        this.q = false;
        this.z = ij1.b;
        this.A = ij1.b;
        this.s = 0L;
        this.p = 0L;
        this.i = 1.0f;
        this.l = 0;
        this.k = ij1.b;
        this.D = z2;
    }

    public void setAudioTrackPlaybackSpeed(float f) {
        this.i = f;
        rf0 rf0Var = this.e;
        if (rf0Var != null) {
            rf0Var.reset();
        }
        resetSyncParams();
    }

    public void setClock(v22 v22Var) {
        this.I = v22Var;
    }

    public void start() {
        if (this.z != ij1.b) {
            this.z = x8h.msToUs(this.I.elapsedRealtime());
        }
        this.k = getPlaybackHeadPositionUs();
        ((rf0) r80.checkNotNull(this.e)).reset();
    }
}
