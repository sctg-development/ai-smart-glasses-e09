package androidx.media3.exoplayer;

import defpackage.dhg;
import defpackage.ehg;
import defpackage.gcg;
import defpackage.gn;
import defpackage.ij1;
import defpackage.js4;
import defpackage.l1b;
import defpackage.l45;
import defpackage.o4a;
import defpackage.p15;
import defpackage.p4a;
import defpackage.pgg;
import defpackage.q49;
import defpackage.q8a;
import defpackage.r22;
import defpackage.r80;
import defpackage.y2e;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class l {
    public static final String r = "MediaPeriodHolder";
    public final o4a a;
    public final Object b;
    public final y2e[] c;
    public final long d;
    public boolean e;
    public boolean f;
    public boolean g;
    public p4a h;
    public boolean i;
    public final boolean[] j;
    public final s[] k;
    public final dhg l;
    public final n m;

    @l1b
    public l n;
    public pgg o;
    public ehg p;
    public long q;

    public interface a {
        l create(p4a p4aVar, long j);
    }

    public l(s[] sVarArr, long j, dhg dhgVar, gn gnVar, n nVar, p4a p4aVar, ehg ehgVar, long j2) {
        this.k = sVarArr;
        this.q = j;
        this.l = dhgVar;
        this.m = nVar;
        q8a.b bVar = p4aVar.a;
        this.b = bVar.a;
        this.h = p4aVar;
        this.d = j2;
        this.o = pgg.e;
        this.p = ehgVar;
        this.c = new y2e[sVarArr.length];
        this.j = new boolean[sVarArr.length];
        this.a = createMediaPeriod(bVar, nVar, gnVar, p4aVar.b, p4aVar.d, p4aVar.f);
    }

    private void associateNoSampleRenderersWithEmptySampleStream(y2e[] y2eVarArr) {
        int i = 0;
        while (true) {
            s[] sVarArr = this.k;
            if (i >= sVarArr.length) {
                return;
            }
            if (sVarArr[i].getTrackType() == -2 && this.p.isRendererEnabled(i)) {
                y2eVarArr[i] = new js4();
            }
            i++;
        }
    }

    private static o4a createMediaPeriod(q8a.b bVar, n nVar, gn gnVar, long j, long j2, boolean z) {
        o4a o4aVarCreatePeriod = nVar.createPeriod(bVar, gnVar, j);
        return j2 != ij1.b ? new r22(o4aVarCreatePeriod, !z, 0L, j2) : o4aVarCreatePeriod;
    }

    private void disableTrackSelectionsInResult() {
        if (!isLoadingMediaPeriod()) {
            return;
        }
        int i = 0;
        while (true) {
            ehg ehgVar = this.p;
            if (i >= ehgVar.a) {
                return;
            }
            boolean zIsRendererEnabled = ehgVar.isRendererEnabled(i);
            l45 l45Var = this.p.c[i];
            if (zIsRendererEnabled && l45Var != null) {
                l45Var.disable();
            }
            i++;
        }
    }

    private void disassociateNoSampleRenderersWithEmptySampleStream(y2e[] y2eVarArr) {
        int i = 0;
        while (true) {
            s[] sVarArr = this.k;
            if (i >= sVarArr.length) {
                return;
            }
            if (sVarArr[i].getTrackType() == -2) {
                y2eVarArr[i] = null;
            }
            i++;
        }
    }

    private void enableTrackSelectionsInResult() {
        if (!isLoadingMediaPeriod()) {
            return;
        }
        int i = 0;
        while (true) {
            ehg ehgVar = this.p;
            if (i >= ehgVar.a) {
                return;
            }
            boolean zIsRendererEnabled = ehgVar.isRendererEnabled(i);
            l45 l45Var = this.p.c[i];
            if (zIsRendererEnabled && l45Var != null) {
                l45Var.enable();
            }
            i++;
        }
    }

    private boolean isLoadingMediaPeriod() {
        return this.n == null;
    }

    private static void releaseMediaPeriod(n nVar, o4a o4aVar) {
        try {
            if (o4aVar instanceof r22) {
                nVar.releasePeriod(((r22) o4aVar).a);
            } else {
                nVar.releasePeriod(o4aVar);
            }
        } catch (RuntimeException e) {
            q49.e(r, "Period release failed.", e);
        }
    }

    public long applyTrackSelection(ehg ehgVar, long j, boolean z) {
        return applyTrackSelection(ehgVar, j, z, new boolean[this.k.length]);
    }

    public boolean canBeUsedForMediaPeriodInfo(p4a p4aVar) {
        if (m.b(this.h.e, p4aVar.e)) {
            p4a p4aVar2 = this.h;
            if (p4aVar2.b == p4aVar.b && p4aVar2.a.equals(p4aVar.a)) {
                return true;
            }
        }
        return false;
    }

    public void continueLoading(k kVar) {
        r80.checkState(isLoadingMediaPeriod());
        this.a.continueLoading(kVar);
    }

    public long getBufferedPositionUs() {
        if (!this.f) {
            return this.h.b;
        }
        long bufferedPositionUs = this.g ? this.a.getBufferedPositionUs() : Long.MIN_VALUE;
        return bufferedPositionUs == Long.MIN_VALUE ? this.h.e : bufferedPositionUs;
    }

    @l1b
    public l getNext() {
        return this.n;
    }

    public long getNextLoadPositionUs() {
        if (this.f) {
            return this.a.getNextLoadPositionUs();
        }
        return 0L;
    }

    public long getRendererOffset() {
        return this.q;
    }

    public long getStartPositionRendererTime() {
        return this.h.b + this.q;
    }

    public pgg getTrackGroups() {
        return this.o;
    }

    public ehg getTrackSelectorResult() {
        return this.p;
    }

    public void handlePrepared(float f, gcg gcgVar, boolean z) throws p15 {
        this.f = true;
        this.o = this.a.getTrackGroups();
        ehg ehgVarSelectTracks = selectTracks(f, gcgVar, z);
        p4a p4aVar = this.h;
        long jMax = p4aVar.b;
        long j = p4aVar.e;
        if (j != ij1.b && jMax >= j) {
            jMax = Math.max(0L, j - 1);
        }
        long jApplyTrackSelection = applyTrackSelection(ehgVarSelectTracks, jMax, false);
        long j2 = this.q;
        p4a p4aVar2 = this.h;
        this.q = j2 + (p4aVar2.b - jApplyTrackSelection);
        this.h = p4aVar2.copyWithStartPositionUs(jApplyTrackSelection);
    }

    public boolean hasLoadingError() {
        try {
            if (this.f) {
                for (y2e y2eVar : this.c) {
                    if (y2eVar != null) {
                        y2eVar.maybeThrowError();
                    }
                }
            } else {
                this.a.maybeThrowPrepareError();
            }
            return false;
        } catch (IOException unused) {
            return true;
        }
    }

    public boolean isFullyBuffered() {
        return this.f && (!this.g || this.a.getBufferedPositionUs() == Long.MIN_VALUE);
    }

    public boolean isFullyPreloaded() {
        return this.f && (isFullyBuffered() || getBufferedPositionUs() - this.h.b >= this.d);
    }

    public void prepare(o4a.a aVar, long j) {
        this.e = true;
        this.a.prepare(aVar, j);
    }

    public void reevaluateBuffer(long j) {
        r80.checkState(isLoadingMediaPeriod());
        if (this.f) {
            this.a.reevaluateBuffer(toPeriodTime(j));
        }
    }

    public void release() {
        disableTrackSelectionsInResult();
        releaseMediaPeriod(this.m, this.a);
    }

    public ehg selectTracks(float f, gcg gcgVar, boolean z) throws p15 {
        ehg ehgVarSelectTracks = this.l.selectTracks(this.k, getTrackGroups(), this.h.a, gcgVar);
        for (int i = 0; i < ehgVarSelectTracks.a; i++) {
            boolean z2 = true;
            if (ehgVarSelectTracks.isRendererEnabled(i)) {
                if (ehgVarSelectTracks.c[i] == null && this.k[i].getTrackType() != -2) {
                    z2 = false;
                }
                r80.checkState(z2);
            } else {
                r80.checkState(ehgVarSelectTracks.c[i] == null);
            }
        }
        for (l45 l45Var : ehgVarSelectTracks.c) {
            if (l45Var != null) {
                l45Var.onPlaybackSpeed(f);
                l45Var.onPlayWhenReadyChanged(z);
            }
        }
        return ehgVarSelectTracks;
    }

    public void setNext(@l1b l lVar) {
        if (lVar == this.n) {
            return;
        }
        disableTrackSelectionsInResult();
        this.n = lVar;
        enableTrackSelectionsInResult();
    }

    public void setRendererOffset(long j) {
        this.q = j;
    }

    public long toPeriodTime(long j) {
        return j - getRendererOffset();
    }

    public long toRendererTime(long j) {
        return j + getRendererOffset();
    }

    public void updateClipping() {
        o4a o4aVar = this.a;
        if (o4aVar instanceof r22) {
            long j = this.h.d;
            if (j == ij1.b) {
                j = Long.MIN_VALUE;
            }
            ((r22) o4aVar).updateClipping(0L, j);
        }
    }

    public long applyTrackSelection(ehg ehgVar, long j, boolean z, boolean[] zArr) {
        int i = 0;
        while (true) {
            boolean z2 = true;
            if (i >= ehgVar.a) {
                break;
            }
            boolean[] zArr2 = this.j;
            if (z || !ehgVar.isEquivalent(this.p, i)) {
                z2 = false;
            }
            zArr2[i] = z2;
            i++;
        }
        disassociateNoSampleRenderersWithEmptySampleStream(this.c);
        disableTrackSelectionsInResult();
        this.p = ehgVar;
        enableTrackSelectionsInResult();
        long jSelectTracks = this.a.selectTracks(ehgVar.c, this.j, this.c, zArr, j);
        associateNoSampleRenderersWithEmptySampleStream(this.c);
        this.g = false;
        int i2 = 0;
        while (true) {
            y2e[] y2eVarArr = this.c;
            if (i2 >= y2eVarArr.length) {
                return jSelectTracks;
            }
            if (y2eVarArr[i2] != null) {
                r80.checkState(ehgVar.isRendererEnabled(i2));
                if (this.k[i2].getTrackType() != -2) {
                    this.g = true;
                }
            } else {
                r80.checkState(ehgVar.c[i2] == null);
            }
            i2++;
        }
    }
}
