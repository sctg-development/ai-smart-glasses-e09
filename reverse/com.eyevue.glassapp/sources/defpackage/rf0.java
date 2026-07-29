package defpackage;

import android.media.AudioTimestamp;
import android.media.AudioTrack;
import androidx.media3.exoplayer.i;

/* JADX INFO: loaded from: classes3.dex */
public final class rf0 {
    public static final int j = 0;
    public static final int k = 1;
    public static final int l = 2;
    public static final int m = 3;
    public static final int n = 4;
    public static final int o = 10000;
    public static final int p = 10000000;
    public static final int q = 500000;
    public static final int r = 500000;
    public static final long s = 1000;
    public static final int t = 2000000;
    public static final long u = 5000000;
    public final a a;
    public final int b;
    public final uf0.a c;
    public int d;
    public long e;
    public long f;
    public long g;
    public long h;
    public long i;

    public static final class a {
        public final AudioTrack a;
        public final AudioTimestamp b = new AudioTimestamp();
        public long c;
        public long d;
        public long e;
        public boolean f;
        public long g;

        public a(AudioTrack audioTrack) {
            this.a = audioTrack;
        }

        public void expectTimestampFramePositionReset() {
            this.f = true;
        }

        public long getTimestampPositionFrames() {
            return this.e;
        }

        public long getTimestampSystemTimeUs() {
            return this.b.nanoTime / 1000;
        }

        public boolean maybeUpdateTimestamp() {
            boolean timestamp = this.a.getTimestamp(this.b);
            if (timestamp) {
                long j = this.b.framePosition;
                long j2 = this.d;
                if (j2 > j) {
                    if (this.f) {
                        this.g += j2;
                        this.f = false;
                    } else {
                        this.c++;
                    }
                }
                this.d = j;
                this.e = j + this.g + (this.c << 32);
            }
            return timestamp;
        }
    }

    public rf0(AudioTrack audioTrack, uf0.a aVar) {
        this.a = new a(audioTrack);
        this.b = audioTrack.getSampleRate();
        this.c = aVar;
        reset();
    }

    private void checkTimestampIsPlausibleAndUpdateErrorState(long j2, float f, long j3) {
        long timestampSystemTimeUs = this.a.getTimestampSystemTimeUs();
        long jComputeTimestampPositionUs = computeTimestampPositionUs(j2, f);
        if (Math.abs(timestampSystemTimeUs - j2) > 5000000) {
            this.c.onSystemTimeUsMismatch(this.a.getTimestampPositionFrames(), timestampSystemTimeUs, j2, j3);
            updateState(4);
        } else if (Math.abs(jComputeTimestampPositionUs - j3) > 5000000) {
            this.c.onPositionFramesMismatch(this.a.getTimestampPositionFrames(), timestampSystemTimeUs, j2, j3);
            updateState(4);
        } else if (this.d == 4) {
            reset();
        }
    }

    private long computeTimestampPositionUs(long j2, float f) {
        return computeTimestampPositionUs(this.a.getTimestampPositionFrames(), this.a.getTimestampSystemTimeUs(), j2, f);
    }

    private boolean isTimestampAdvancingFromInitialTimestamp(long j2, float f) {
        long timestampPositionFrames = this.a.getTimestampPositionFrames();
        long j3 = this.h;
        if (timestampPositionFrames <= j3) {
            return false;
        }
        return Math.abs(computeTimestampPositionUs(j2, f) - computeTimestampPositionUs(j3, this.i, j2, f)) < 1000;
    }

    private void updateState(int i) {
        this.d = i;
        if (i == 0) {
            this.g = 0L;
            this.h = -1L;
            this.i = ij1.b;
            this.e = System.nanoTime() / 1000;
            this.f = 10000L;
            return;
        }
        if (i == 1) {
            this.f = 10000L;
            return;
        }
        if (i == 2 || i == 3) {
            this.f = 10000000L;
        } else {
            if (i != 4) {
                throw new IllegalStateException();
            }
            this.f = i.N2;
        }
    }

    public void expectTimestampFramePositionReset() {
        this.a.expectTimestampFramePositionReset();
    }

    public long getTimestampPositionUs(long j2, float f) {
        return computeTimestampPositionUs(j2, f);
    }

    public boolean hasAdvancingTimestamp() {
        return this.d == 2;
    }

    public boolean isWaitingForAdvancingTimestamp() {
        int i = this.d;
        return i == 0 || i == 1;
    }

    public void maybePollTimestamp(long j2, float f, long j3) {
        if (j2 - this.g < this.f) {
            return;
        }
        this.g = j2;
        boolean zMaybeUpdateTimestamp = this.a.maybeUpdateTimestamp();
        if (zMaybeUpdateTimestamp) {
            checkTimestampIsPlausibleAndUpdateErrorState(j2, f, j3);
        }
        int i = this.d;
        if (i == 0) {
            if (!zMaybeUpdateTimestamp) {
                if (j2 - this.e > i.N2) {
                    updateState(3);
                    return;
                }
                return;
            } else {
                if (this.a.getTimestampSystemTimeUs() >= this.e) {
                    this.h = this.a.getTimestampPositionFrames();
                    this.i = this.a.getTimestampSystemTimeUs();
                    updateState(1);
                    return;
                }
                return;
            }
        }
        if (i == 1) {
            if (!zMaybeUpdateTimestamp) {
                reset();
                return;
            }
            if (isTimestampAdvancingFromInitialTimestamp(j2, f)) {
                updateState(2);
                return;
            } else if (j2 - this.e > ote.A) {
                updateState(3);
                return;
            } else {
                this.h = this.a.getTimestampPositionFrames();
                this.i = this.a.getTimestampSystemTimeUs();
                return;
            }
        }
        if (i == 2) {
            if (zMaybeUpdateTimestamp) {
                return;
            }
            reset();
        } else if (i != 3) {
            if (i != 4) {
                throw new IllegalStateException();
            }
        } else if (zMaybeUpdateTimestamp) {
            reset();
        }
    }

    public void reset() {
        updateState(0);
    }

    private long computeTimestampPositionUs(long j2, long j3, long j4, float f) {
        return x8h.sampleCountToDurationUs(j2, this.b) + x8h.getMediaDurationForPlayoutDuration(j4 - j3, f);
    }
}
