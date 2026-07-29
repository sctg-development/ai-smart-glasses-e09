package defpackage;

import android.net.Uri;
import androidx.media3.exoplayer.k;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class nte extends dq0 {
    public static final String H = "SilenceMediaSource";
    public static final int L = 44100;
    public static final int M = 2;
    public static final int N = 2;
    public static final androidx.media3.common.a Q;
    public static final h1a X;
    public static final byte[] Y;
    public final long C;

    @k07("this")
    public h1a F;

    public static final class b {
        public long a;

        @l1b
        public Object b;

        public nte createMediaSource() {
            r80.checkState(this.a > 0);
            return new nte(this.a, nte.X.buildUpon().setTag(this.b).build());
        }

        @vn1
        public b setDurationUs(@nu7(from = 1) long j) {
            this.a = j;
            return this;
        }

        @vn1
        public b setTag(@l1b Object obj) {
            this.b = obj;
            return this;
        }
    }

    public static final class c implements o4a {
        public static final pgg c = new pgg(new lgg(nte.Q));
        public final long a;
        public final ArrayList<y2e> b = new ArrayList<>();

        public c(long j) {
            this.a = j;
        }

        private long constrainSeekPosition(long j) {
            return x8h.constrainValue(j, 0L, this.a);
        }

        @Override // defpackage.o4a, defpackage.bge
        public boolean continueLoading(k kVar) {
            return false;
        }

        @Override // defpackage.o4a
        public void discardBuffer(long j, boolean z) {
        }

        @Override // defpackage.o4a
        public long getAdjustedSeekPositionUs(long j, mbe mbeVar) {
            return constrainSeekPosition(j);
        }

        @Override // defpackage.o4a, defpackage.bge
        public long getBufferedPositionUs() {
            return Long.MIN_VALUE;
        }

        @Override // defpackage.o4a, defpackage.bge
        public long getNextLoadPositionUs() {
            return Long.MIN_VALUE;
        }

        @Override // defpackage.o4a
        public pgg getTrackGroups() {
            return c;
        }

        @Override // defpackage.o4a, defpackage.bge
        public boolean isLoading() {
            return false;
        }

        @Override // defpackage.o4a
        public void maybeThrowPrepareError() {
        }

        @Override // defpackage.o4a
        public void prepare(o4a.a aVar, long j) {
            aVar.onPrepared(this);
        }

        @Override // defpackage.o4a
        public long readDiscontinuity() {
            return ij1.b;
        }

        @Override // defpackage.o4a, defpackage.bge
        public void reevaluateBuffer(long j) {
        }

        @Override // defpackage.o4a
        public long seekToUs(long j) {
            long jConstrainSeekPosition = constrainSeekPosition(j);
            for (int i = 0; i < this.b.size(); i++) {
                ((d) this.b.get(i)).seekTo(jConstrainSeekPosition);
            }
            return jConstrainSeekPosition;
        }

        @Override // defpackage.o4a
        public long selectTracks(l45[] l45VarArr, boolean[] zArr, y2e[] y2eVarArr, boolean[] zArr2, long j) {
            long jConstrainSeekPosition = constrainSeekPosition(j);
            for (int i = 0; i < l45VarArr.length; i++) {
                y2e y2eVar = y2eVarArr[i];
                if (y2eVar != null && (l45VarArr[i] == null || !zArr[i])) {
                    this.b.remove(y2eVar);
                    y2eVarArr[i] = null;
                }
                if (y2eVarArr[i] == null && l45VarArr[i] != null) {
                    d dVar = new d(this.a);
                    dVar.seekTo(jConstrainSeekPosition);
                    this.b.add(dVar);
                    y2eVarArr[i] = dVar;
                    zArr2[i] = true;
                }
            }
            return jConstrainSeekPosition;
        }
    }

    public static final class d implements y2e {
        public final long a;
        public boolean b;
        public long c;

        public d(long j) {
            this.a = nte.getAudioByteCount(j);
            seekTo(0L);
        }

        @Override // defpackage.y2e
        public boolean isReady() {
            return true;
        }

        @Override // defpackage.y2e
        public void maybeThrowError() {
        }

        @Override // defpackage.y2e
        public int readData(te6 te6Var, ak3 ak3Var, int i) {
            if (!this.b || (i & 2) != 0) {
                te6Var.b = nte.Q;
                this.b = true;
                return -5;
            }
            long j = this.a;
            long j2 = this.c;
            long j3 = j - j2;
            if (j3 == 0) {
                ak3Var.addFlag(4);
                return -4;
            }
            ak3Var.f = nte.getAudioPositionUs(j2);
            ak3Var.addFlag(1);
            int iMin = (int) Math.min(nte.Y.length, j3);
            if ((i & 4) == 0) {
                ak3Var.ensureSpaceForWrite(iMin);
                ak3Var.d.put(nte.Y, 0, iMin);
            }
            if ((i & 1) == 0) {
                this.c += (long) iMin;
            }
            return -4;
        }

        public void seekTo(long j) {
            this.c = x8h.constrainValue(nte.getAudioByteCount(j), 0L, this.a);
        }

        @Override // defpackage.y2e
        public int skipData(long j) {
            long j2 = this.c;
            seekTo(j);
            return (int) ((this.c - j2) / ((long) nte.Y.length));
        }
    }

    static {
        androidx.media3.common.a aVarBuild = new androidx.media3.common.a.b().setSampleMimeType(hfa.P).setChannelCount(2).setSampleRate(44100).setPcmEncoding(2).build();
        Q = aVarBuild;
        X = new h1a.c().setMediaId(H).setUri(Uri.EMPTY).setMimeType(aVarBuild.o).build();
        Y = new byte[x8h.getPcmFrameSize(2, 2) * 1024];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long getAudioByteCount(long j) {
        return ((long) x8h.getPcmFrameSize(2, 2)) * ((j * 44100) / 1000000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long getAudioPositionUs(long j) {
        return ((j / ((long) x8h.getPcmFrameSize(2, 2))) * 1000000) / 44100;
    }

    @Override // defpackage.q8a
    public boolean canUpdateMediaItem(h1a h1aVar) {
        return true;
    }

    @Override // defpackage.q8a
    public o4a createPeriod(q8a.b bVar, gn gnVar, long j) {
        return new c(this.C);
    }

    @Override // defpackage.q8a
    public synchronized h1a getMediaItem() {
        return this.F;
    }

    @Override // defpackage.dq0
    public void l(@l1b zmg zmgVar) {
        m(new v1f(this.C, true, false, false, (Object) null, getMediaItem()));
    }

    @Override // defpackage.q8a
    public void maybeThrowSourceInfoRefreshError() {
    }

    @Override // defpackage.q8a
    public void releasePeriod(o4a o4aVar) {
    }

    @Override // defpackage.dq0
    public void releaseSourceInternal() {
    }

    @Override // defpackage.q8a
    public synchronized void updateMediaItem(h1a h1aVar) {
        this.F = h1aVar;
    }

    public nte(long j) {
        this(j, X);
    }

    private nte(long j, h1a h1aVar) {
        r80.checkArgument(j >= 0);
        this.C = j;
        this.F = h1aVar;
    }
}
