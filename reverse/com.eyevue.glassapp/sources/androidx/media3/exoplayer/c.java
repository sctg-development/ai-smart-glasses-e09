package androidx.media3.exoplayer;

import defpackage.ak3;
import defpackage.f4h;
import defpackage.gcg;
import defpackage.k07;
import defpackage.l1b;
import defpackage.njd;
import defpackage.nz9;
import defpackage.p15;
import defpackage.q8a;
import defpackage.r80;
import defpackage.te6;
import defpackage.uic;
import defpackage.v22;
import defpackage.y2e;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public abstract class c implements q, s {
    public int C;

    @l1b
    public y2e F;

    @l1b
    public androidx.media3.common.a[] H;
    public long L;
    public long M;
    public boolean Q;
    public boolean X;

    @l1b
    public q8a.b Z;
    public final int b;

    @l1b
    public njd d;
    public int e;
    public uic f;

    @k07("lock")
    @l1b
    public s.f g1;
    public v22 m;
    public final Object a = new Object();
    public final te6 c = new te6();
    public long N = Long.MIN_VALUE;
    public gcg Y = gcg.a;

    public c(int i) {
        this.b = i;
    }

    public final p15 a(Throwable th, @l1b androidx.media3.common.a aVar, int i) {
        return b(th, aVar, false, i);
    }

    public final p15 b(Throwable th, @l1b androidx.media3.common.a aVar, boolean z, int i) {
        int formatSupport;
        if (aVar == null || this.X) {
            formatSupport = 4;
        } else {
            this.X = true;
            try {
                formatSupport = s.getFormatSupport(supportsFormat(aVar));
                this.X = false;
            } catch (p15 unused) {
                this.X = false;
                formatSupport = 4;
            } catch (Throwable th2) {
                this.X = false;
                throw th2;
            }
        }
        return p15.createForRenderer(th, getName(), f(), aVar, formatSupport, this.Z, z, i);
    }

    public final v22 c() {
        return (v22) r80.checkNotNull(this.m);
    }

    @Override // androidx.media3.exoplayer.s
    public final void clearListener() {
        synchronized (this.a) {
            this.g1 = null;
        }
    }

    public final njd d() {
        return (njd) r80.checkNotNull(this.d);
    }

    @Override // androidx.media3.exoplayer.q
    public final void disable() {
        r80.checkState(this.C == 1);
        this.c.clear();
        this.C = 0;
        this.F = null;
        this.H = null;
        this.Q = false;
        n();
        this.Z = null;
    }

    public final te6 e() {
        this.c.clear();
        return this.c;
    }

    @Override // androidx.media3.exoplayer.q
    public final void enable(njd njdVar, androidx.media3.common.a[] aVarArr, y2e y2eVar, long j, boolean z, boolean z2, long j2, long j3, q8a.b bVar) throws p15 {
        r80.checkState(this.C == 0);
        this.d = njdVar;
        this.Z = bVar;
        this.C = 1;
        o(z, z2);
        replaceStream(aVarArr, y2eVar, j2, j3, bVar);
        resetPosition(j2, z);
    }

    public final int f() {
        return this.e;
    }

    public final long g() {
        return this.M;
    }

    @Override // androidx.media3.exoplayer.q
    public final s getCapabilities() {
        return this;
    }

    @Override // androidx.media3.exoplayer.q
    @l1b
    public nz9 getMediaClock() {
        return null;
    }

    @Override // androidx.media3.exoplayer.q
    public final long getReadingPositionUs() {
        return this.N;
    }

    @Override // androidx.media3.exoplayer.q
    public final int getState() {
        return this.C;
    }

    @Override // androidx.media3.exoplayer.q
    @l1b
    public final y2e getStream() {
        return this.F;
    }

    @Override // androidx.media3.exoplayer.q, androidx.media3.exoplayer.s
    public final int getTrackType() {
        return this.b;
    }

    @l1b
    public final q8a.b h() {
        return this.Z;
    }

    @Override // androidx.media3.exoplayer.p.b
    public void handleMessage(int i, @l1b Object obj) throws p15 {
    }

    @Override // androidx.media3.exoplayer.q
    public final boolean hasReadStreamToEnd() {
        return this.N == Long.MIN_VALUE;
    }

    public final uic i() {
        return (uic) r80.checkNotNull(this.f);
    }

    @Override // androidx.media3.exoplayer.q
    public final void init(int i, uic uicVar, v22 v22Var) {
        this.e = i;
        this.f = uicVar;
        this.m = v22Var;
        p();
    }

    @Override // androidx.media3.exoplayer.q
    public final boolean isCurrentStreamFinal() {
        return this.Q;
    }

    public final androidx.media3.common.a[] j() {
        return (androidx.media3.common.a[]) r80.checkNotNull(this.H);
    }

    public final long k() {
        return this.L;
    }

    public final gcg l() {
        return this.Y;
    }

    public final boolean m() {
        return hasReadStreamToEnd() ? this.Q : ((y2e) r80.checkNotNull(this.F)).isReady();
    }

    @Override // androidx.media3.exoplayer.q
    public final void maybeThrowStreamError() throws IOException {
        ((y2e) r80.checkNotNull(this.F)).maybeThrowError();
    }

    public void n() {
    }

    public void o(boolean z, boolean z2) throws p15 {
    }

    public void p() {
    }

    public void q(long j, boolean z) throws p15 {
    }

    public void r() {
    }

    @Override // androidx.media3.exoplayer.q
    public final void release() {
        r80.checkState(this.C == 0);
        r();
    }

    @Override // androidx.media3.exoplayer.q
    public final void replaceStream(androidx.media3.common.a[] aVarArr, y2e y2eVar, long j, long j2, q8a.b bVar) throws p15 {
        r80.checkState(!this.Q);
        this.F = y2eVar;
        this.Z = bVar;
        if (this.N == Long.MIN_VALUE) {
            this.N = j;
        }
        this.H = aVarArr;
        this.L = j2;
        w(aVarArr, j, j2, bVar);
    }

    @Override // androidx.media3.exoplayer.q
    public final void reset() {
        r80.checkState(this.C == 0);
        this.c.clear();
        t();
    }

    @Override // androidx.media3.exoplayer.q
    public final void resetPosition(long j) throws p15 {
        resetPosition(j, false);
    }

    public final void s() {
        s.f fVar;
        synchronized (this.a) {
            fVar = this.g1;
        }
        if (fVar != null) {
            fVar.onRendererCapabilitiesChanged(this);
        }
    }

    @Override // androidx.media3.exoplayer.q
    public final void setCurrentStreamFinal() {
        this.Q = true;
    }

    @Override // androidx.media3.exoplayer.s
    public final void setListener(s.f fVar) {
        synchronized (this.a) {
            this.g1 = fVar;
        }
    }

    @Override // androidx.media3.exoplayer.q
    public final void setTimeline(gcg gcgVar) {
        if (Objects.equals(this.Y, gcgVar)) {
            return;
        }
        this.Y = gcgVar;
        x(gcgVar);
    }

    @Override // androidx.media3.exoplayer.q
    public final void start() throws p15 {
        r80.checkState(this.C == 1);
        this.C = 2;
        u();
    }

    @Override // androidx.media3.exoplayer.q
    public final void stop() {
        r80.checkState(this.C == 2);
        this.C = 1;
        v();
    }

    @Override // androidx.media3.exoplayer.s
    public int supportsMixedMimeTypeAdaptation() throws p15 {
        return 0;
    }

    public void t() {
    }

    public void u() throws p15 {
    }

    public void v() {
    }

    public void w(androidx.media3.common.a[] aVarArr, long j, long j2, q8a.b bVar) throws p15 {
    }

    public void x(gcg gcgVar) {
    }

    public final int y(te6 te6Var, ak3 ak3Var, int i) {
        int data = ((y2e) r80.checkNotNull(this.F)).readData(te6Var, ak3Var, i);
        if (data == -4) {
            if (ak3Var.isEndOfStream()) {
                this.N = Long.MIN_VALUE;
                return this.Q ? -4 : -3;
            }
            long j = ak3Var.f + this.L;
            ak3Var.f = j;
            this.N = Math.max(this.N, j);
        } else if (data == -5) {
            androidx.media3.common.a aVar = (androidx.media3.common.a) r80.checkNotNull(te6Var.b);
            if (aVar.t != Long.MAX_VALUE) {
                te6Var.b = aVar.buildUpon().setSubsampleOffsetUs(aVar.t + this.L).build();
            }
        }
        return data;
    }

    public int z(long j) {
        return ((y2e) r80.checkNotNull(this.F)).skipData(j - this.L);
    }

    private void resetPosition(long j, boolean z) throws p15 {
        this.Q = false;
        this.M = j;
        this.N = j;
        q(j, z);
    }
}
