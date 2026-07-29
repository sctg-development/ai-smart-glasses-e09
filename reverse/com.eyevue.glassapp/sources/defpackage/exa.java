package defpackage;

import androidx.media3.common.a;
import androidx.media3.exoplayer.q;
import androidx.media3.exoplayer.s;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public abstract class exa implements q, s {
    public njd a;
    public int b;
    public int c;

    @l1b
    public y2e d;
    public boolean e;

    @l1b
    public final njd a() {
        return this.a;
    }

    public final int b() {
        return this.b;
    }

    public void c() {
    }

    public void d(boolean z) throws p15 {
    }

    @Override // androidx.media3.exoplayer.q
    public final void disable() {
        r80.checkState(this.c == 1);
        this.c = 0;
        this.d = null;
        this.e = false;
        c();
    }

    public void e(long j, boolean z) throws p15 {
    }

    @Override // androidx.media3.exoplayer.q
    public final void enable(njd njdVar, a[] aVarArr, y2e y2eVar, long j, boolean z, boolean z2, long j2, long j3, q8a.b bVar) throws p15 {
        r80.checkState(this.c == 0);
        this.a = njdVar;
        this.c = 1;
        d(z);
        replaceStream(aVarArr, y2eVar, j2, j3, bVar);
        e(j, z);
    }

    public void f(long j) throws p15 {
    }

    public void g() {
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
    public long getReadingPositionUs() {
        return Long.MIN_VALUE;
    }

    @Override // androidx.media3.exoplayer.q
    public final int getState() {
        return this.c;
    }

    @Override // androidx.media3.exoplayer.q
    @l1b
    public final y2e getStream() {
        return this.d;
    }

    @Override // androidx.media3.exoplayer.q, androidx.media3.exoplayer.s
    public final int getTrackType() {
        return -2;
    }

    public void h() throws p15 {
    }

    @Override // androidx.media3.exoplayer.p.b
    public void handleMessage(int i, @l1b Object obj) throws p15 {
    }

    @Override // androidx.media3.exoplayer.q
    public final boolean hasReadStreamToEnd() {
        return true;
    }

    public void i() {
    }

    @Override // androidx.media3.exoplayer.q
    public final void init(int i, uic uicVar, v22 v22Var) {
        this.b = i;
    }

    @Override // androidx.media3.exoplayer.q
    public final boolean isCurrentStreamFinal() {
        return this.e;
    }

    @Override // androidx.media3.exoplayer.q
    public boolean isEnded() {
        return true;
    }

    @Override // androidx.media3.exoplayer.q
    public boolean isReady() {
        return true;
    }

    @Override // androidx.media3.exoplayer.q
    public final void maybeThrowStreamError() throws IOException {
    }

    @Override // androidx.media3.exoplayer.q
    public final void replaceStream(a[] aVarArr, y2e y2eVar, long j, long j2, q8a.b bVar) throws p15 {
        r80.checkState(!this.e);
        this.d = y2eVar;
        f(j2);
    }

    @Override // androidx.media3.exoplayer.q
    public final void reset() {
        r80.checkState(this.c == 0);
        g();
    }

    @Override // androidx.media3.exoplayer.q
    public final void resetPosition(long j) throws p15 {
        this.e = false;
        e(j, false);
    }

    @Override // androidx.media3.exoplayer.q
    public final void setCurrentStreamFinal() {
        this.e = true;
    }

    @Override // androidx.media3.exoplayer.q
    public void setTimeline(gcg gcgVar) {
    }

    @Override // androidx.media3.exoplayer.q
    public final void start() throws p15 {
        r80.checkState(this.c == 1);
        this.c = 2;
        h();
    }

    @Override // androidx.media3.exoplayer.q
    public final void stop() {
        r80.checkState(this.c == 2);
        this.c = 1;
        i();
    }

    @Override // androidx.media3.exoplayer.s
    public int supportsFormat(a aVar) throws p15 {
        return s.create(0);
    }

    @Override // androidx.media3.exoplayer.s
    public int supportsMixedMimeTypeAdaptation() throws p15 {
        return 0;
    }
}
