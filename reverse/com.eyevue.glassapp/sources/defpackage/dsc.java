package defpackage;

import androidx.media3.exoplayer.k;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class dsc implements o4a {
    public final o4a a;
    public boolean b;
    public boolean c;

    @l1b
    public o4a.a d;

    @l1b
    public b e;

    public class a implements o4a.a {
        public a() {
        }

        @Override // o4a.a
        public void onPrepared(o4a o4aVar) {
            dsc dscVar = dsc.this;
            dscVar.b = true;
            ((o4a.a) r80.checkNotNull(dscVar.d)).onPrepared(dsc.this);
        }

        @Override // bge.a
        public void onContinueLoadingRequested(o4a o4aVar) {
            ((o4a.a) r80.checkNotNull(dsc.this.d)).onContinueLoadingRequested(dsc.this);
        }
    }

    public static class b {
        public final l45[] a;
        public final boolean[] b;
        public final y2e[] c;
        public final boolean[] d;
        public final long e;

        public b(l45[] l45VarArr, boolean[] zArr, y2e[] y2eVarArr, boolean[] zArr2, long j) {
            this.a = l45VarArr;
            this.b = zArr;
            this.c = y2eVarArr;
            this.d = zArr2;
            this.e = j;
        }
    }

    public dsc(o4a o4aVar) {
        this.a = o4aVar;
    }

    private static boolean isSameAdaptionSet(l45 l45Var, l45 l45Var2) {
        if (!Objects.equals(l45Var.getTrackGroup(), l45Var2.getTrackGroup()) || l45Var.length() != l45Var2.length()) {
            return false;
        }
        for (int i = 0; i < l45Var.length(); i++) {
            if (l45Var.getIndexInTrackGroup(i) != l45Var2.getIndexInTrackGroup(i)) {
                return false;
            }
        }
        return true;
    }

    private static boolean maybeUpdatePreloadTrackSelectionHolderForReselection(l45[] l45VarArr, b bVar) {
        l45[] l45VarArr2 = ((b) r80.checkNotNull(bVar)).a;
        int i = 0;
        boolean z = false;
        while (i < l45VarArr.length) {
            l45 l45Var = l45VarArr[i];
            l45 l45Var2 = l45VarArr2[i];
            if (l45Var != null || l45Var2 != null) {
                bVar.b[i] = false;
                if (l45Var == null) {
                    bVar.a[i] = null;
                } else if (l45Var2 == null || !isSameAdaptionSet(l45Var, l45Var2)) {
                    bVar.a[i] = l45Var;
                } else if (l45Var.getTrackGroup().c == 2 || l45Var.getTrackGroup().c == 1 || l45Var.getSelectedIndexInTrackGroup() == l45Var2.getSelectedIndexInTrackGroup()) {
                    bVar.b[i] = true;
                } else {
                    bVar.a[i] = l45Var;
                }
                z = true;
            }
            i++;
        }
        return z;
    }

    private void prepareInternal(long j) {
        this.c = true;
        this.a.prepare(new a(), j);
    }

    private long selectTracksInternal(l45[] l45VarArr, boolean[] zArr, y2e[] y2eVarArr, boolean[] zArr2, long j) {
        b bVar = this.e;
        if (bVar == null) {
            return this.a.selectTracks(l45VarArr, zArr, y2eVarArr, zArr2, j);
        }
        r80.checkState(y2eVarArr.length == bVar.c.length);
        b bVar2 = this.e;
        if (j == bVar2.e) {
            b bVar3 = (b) r80.checkNotNull(bVar2);
            long jSelectTracks = bVar3.e;
            boolean[] zArr3 = bVar3.d;
            if (maybeUpdatePreloadTrackSelectionHolderForReselection(l45VarArr, bVar3)) {
                zArr3 = new boolean[zArr3.length];
                jSelectTracks = this.a.selectTracks(bVar3.a, bVar3.b, bVar3.c, zArr3, bVar3.e);
                int i = 0;
                while (true) {
                    boolean[] zArr4 = bVar3.b;
                    if (i >= zArr4.length) {
                        break;
                    }
                    if (zArr4[i]) {
                        zArr3[i] = true;
                    }
                    i++;
                }
            }
            y2e[] y2eVarArr2 = bVar3.c;
            System.arraycopy(y2eVarArr2, 0, y2eVarArr, 0, y2eVarArr2.length);
            System.arraycopy(zArr3, 0, zArr2, 0, zArr3.length);
            this.e = null;
            return jSelectTracks;
        }
        int i2 = 0;
        while (true) {
            y2e[] y2eVarArr3 = this.e.c;
            if (i2 >= y2eVarArr3.length) {
                this.e = null;
                return this.a.selectTracks(l45VarArr, zArr, y2eVarArr, zArr2, j);
            }
            y2e y2eVar = y2eVarArr3[i2];
            if (y2eVar != null) {
                y2eVarArr[i2] = y2eVar;
                zArr[i2] = false;
            }
            i2++;
        }
    }

    @Override // defpackage.o4a, defpackage.bge
    public boolean continueLoading(k kVar) {
        return this.a.continueLoading(kVar);
    }

    @Override // defpackage.o4a
    public void discardBuffer(long j, boolean z) {
        this.a.discardBuffer(j, z);
    }

    @Override // defpackage.o4a
    public long getAdjustedSeekPositionUs(long j, mbe mbeVar) {
        return this.a.getAdjustedSeekPositionUs(j, mbeVar);
    }

    @Override // defpackage.o4a, defpackage.bge
    public long getBufferedPositionUs() {
        return this.a.getBufferedPositionUs();
    }

    @Override // defpackage.o4a, defpackage.bge
    public long getNextLoadPositionUs() {
        return this.a.getNextLoadPositionUs();
    }

    @Override // defpackage.o4a
    public pgg getTrackGroups() {
        return this.a.getTrackGroups();
    }

    @Override // defpackage.o4a, defpackage.bge
    public boolean isLoading() {
        return this.a.isLoading();
    }

    @Override // defpackage.o4a
    public void maybeThrowPrepareError() throws IOException {
        this.a.maybeThrowPrepareError();
    }

    public void maybeThrowStreamError() throws IOException {
        r80.checkState(this.b);
        b bVar = this.e;
        if (bVar != null) {
            for (y2e y2eVar : bVar.c) {
                if (y2eVar != null) {
                    y2eVar.maybeThrowError();
                }
            }
        }
    }

    public void preload(o4a.a aVar, long j) {
        this.d = aVar;
        if (this.b) {
            aVar.onPrepared(this);
        }
        if (this.c) {
            return;
        }
        prepareInternal(j);
    }

    @Override // defpackage.o4a
    public void prepare(o4a.a aVar, long j) {
        this.d = aVar;
        if (this.b) {
            aVar.onPrepared(this);
        } else {
            if (this.c) {
                return;
            }
            prepareInternal(j);
        }
    }

    @Override // defpackage.o4a
    public long readDiscontinuity() {
        return this.a.readDiscontinuity();
    }

    @Override // defpackage.o4a, defpackage.bge
    public void reevaluateBuffer(long j) {
        this.a.reevaluateBuffer(j);
    }

    @Override // defpackage.o4a
    public long seekToUs(long j) {
        return this.a.seekToUs(j);
    }

    @Override // defpackage.o4a
    public long selectTracks(l45[] l45VarArr, boolean[] zArr, y2e[] y2eVarArr, boolean[] zArr2, long j) {
        return selectTracksInternal(l45VarArr, zArr, y2eVarArr, zArr2, j);
    }

    public long selectTracksForPreloading(l45[] l45VarArr, long j) {
        y2e[] y2eVarArr = new y2e[l45VarArr.length];
        boolean[] zArr = new boolean[l45VarArr.length];
        boolean[] zArr2 = new boolean[l45VarArr.length];
        long jSelectTracksInternal = selectTracksInternal(l45VarArr, zArr2, y2eVarArr, zArr, j);
        this.e = new b(l45VarArr, zArr2, y2eVarArr, zArr, jSelectTracksInternal);
        return jSelectTracksInternal;
    }
}
