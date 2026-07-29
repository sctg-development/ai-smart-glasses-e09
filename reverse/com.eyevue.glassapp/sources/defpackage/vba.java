package defpackage;

import androidx.media3.exoplayer.k;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class vba implements o4a, o4a.a {

    @l1b
    public pgg C;
    public bge H;
    public final o4a[] a;
    public final boolean[] b;
    public final gn2 d;

    @l1b
    public o4a.a m;
    public final ArrayList<o4a> e = new ArrayList<>();
    public final HashMap<lgg, lgg> f = new HashMap<>();
    public final IdentityHashMap<y2e, Integer> c = new IdentityHashMap<>();
    public o4a[] F = new o4a[0];

    public static final class a extends bi6 {
        public final lgg d;

        public a(l45 l45Var, lgg lggVar) {
            super(l45Var);
            this.d = lggVar;
        }

        @Override // defpackage.bi6
        public boolean equals(@l1b Object obj) {
            if (super.equals(obj) && (obj instanceof a)) {
                return this.d.equals(((a) obj).d);
            }
            return false;
        }

        @Override // defpackage.bi6, defpackage.tgg
        public androidx.media3.common.a getFormat(int i) {
            return this.d.getFormat(getWrappedInstance().getIndexInTrackGroup(i));
        }

        @Override // defpackage.bi6, defpackage.l45
        public androidx.media3.common.a getSelectedFormat() {
            return this.d.getFormat(getWrappedInstance().getSelectedIndexInTrackGroup());
        }

        @Override // defpackage.bi6, defpackage.tgg
        public lgg getTrackGroup() {
            return this.d;
        }

        @Override // defpackage.bi6
        public int hashCode() {
            return (super.hashCode() * 31) + this.d.hashCode();
        }

        @Override // defpackage.bi6, defpackage.tgg
        public int indexOf(androidx.media3.common.a aVar) {
            return getWrappedInstance().indexOf(this.d.indexOf(aVar));
        }
    }

    public vba(gn2 gn2Var, long[] jArr, o4a... o4aVarArr) {
        this.d = gn2Var;
        this.a = o4aVarArr;
        this.H = gn2Var.empty();
        this.b = new boolean[o4aVarArr.length];
        for (int i = 0; i < o4aVarArr.length; i++) {
            long j = jArr[i];
            if (j != 0) {
                this.b[i] = true;
                this.a[i] = new ebg(o4aVarArr[i], j);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List lambda$selectTracks$0(o4a o4aVar) {
        return o4aVar.getTrackGroups().getTrackTypes();
    }

    @Override // defpackage.o4a, defpackage.bge
    public boolean continueLoading(k kVar) {
        if (this.e.isEmpty()) {
            return this.H.continueLoading(kVar);
        }
        int size = this.e.size();
        for (int i = 0; i < size; i++) {
            this.e.get(i).continueLoading(kVar);
        }
        return false;
    }

    @Override // defpackage.o4a
    public void discardBuffer(long j, boolean z) {
        for (o4a o4aVar : this.F) {
            o4aVar.discardBuffer(j, z);
        }
    }

    @Override // defpackage.o4a
    public long getAdjustedSeekPositionUs(long j, mbe mbeVar) {
        o4a[] o4aVarArr = this.F;
        return (o4aVarArr.length > 0 ? o4aVarArr[0] : this.a[0]).getAdjustedSeekPositionUs(j, mbeVar);
    }

    @Override // defpackage.o4a, defpackage.bge
    public long getBufferedPositionUs() {
        return this.H.getBufferedPositionUs();
    }

    public o4a getChildPeriod(int i) {
        return this.b[i] ? ((ebg) this.a[i]).getWrappedMediaPeriod() : this.a[i];
    }

    @Override // defpackage.o4a, defpackage.bge
    public long getNextLoadPositionUs() {
        return this.H.getNextLoadPositionUs();
    }

    @Override // defpackage.o4a
    public pgg getTrackGroups() {
        return (pgg) r80.checkNotNull(this.C);
    }

    @Override // defpackage.o4a, defpackage.bge
    public boolean isLoading() {
        return this.H.isLoading();
    }

    @Override // defpackage.o4a
    public void maybeThrowPrepareError() throws IOException {
        for (o4a o4aVar : this.a) {
            o4aVar.maybeThrowPrepareError();
        }
    }

    @Override // o4a.a
    public void onPrepared(o4a o4aVar) {
        this.e.remove(o4aVar);
        if (!this.e.isEmpty()) {
            return;
        }
        int i = 0;
        for (o4a o4aVar2 : this.a) {
            i += o4aVar2.getTrackGroups().a;
        }
        lgg[] lggVarArr = new lgg[i];
        int i2 = 0;
        int i3 = 0;
        while (true) {
            o4a[] o4aVarArr = this.a;
            if (i2 >= o4aVarArr.length) {
                this.C = new pgg(lggVarArr);
                ((o4a.a) r80.checkNotNull(this.m)).onPrepared(this);
                return;
            }
            pgg trackGroups = o4aVarArr[i2].getTrackGroups();
            int i4 = trackGroups.a;
            int i5 = 0;
            while (i5 < i4) {
                lgg lggVar = trackGroups.get(i5);
                androidx.media3.common.a[] aVarArr = new androidx.media3.common.a[lggVar.a];
                for (int i6 = 0; i6 < lggVar.a; i6++) {
                    androidx.media3.common.a format = lggVar.getFormat(i6);
                    androidx.media3.common.a.b bVarBuildUpon = format.buildUpon();
                    StringBuilder sb = new StringBuilder();
                    sb.append(i2);
                    sb.append(j9h.c);
                    String str = format.a;
                    if (str == null) {
                        str = "";
                    }
                    sb.append(str);
                    aVarArr[i6] = bVarBuildUpon.setId(sb.toString()).build();
                }
                lgg lggVar2 = new lgg(i2 + j9h.c + lggVar.b, aVarArr);
                this.f.put(lggVar2, lggVar);
                lggVarArr[i3] = lggVar2;
                i5++;
                i3++;
            }
            i2++;
        }
    }

    @Override // defpackage.o4a
    public void prepare(o4a.a aVar, long j) {
        this.m = aVar;
        Collections.addAll(this.e, this.a);
        for (o4a o4aVar : this.a) {
            o4aVar.prepare(this, j);
        }
    }

    @Override // defpackage.o4a
    public long readDiscontinuity() {
        long j = -9223372036854775807L;
        for (o4a o4aVar : this.F) {
            long discontinuity = o4aVar.readDiscontinuity();
            if (discontinuity == ij1.b) {
                if (j != ij1.b && o4aVar.seekToUs(j) != j) {
                    throw new IllegalStateException("Unexpected child seekToUs result.");
                }
            } else if (j == ij1.b) {
                for (o4a o4aVar2 : this.F) {
                    if (o4aVar2 == o4aVar) {
                        break;
                    }
                    if (o4aVar2.seekToUs(discontinuity) != discontinuity) {
                        throw new IllegalStateException("Unexpected child seekToUs result.");
                    }
                }
                j = discontinuity;
            } else if (discontinuity != j) {
                throw new IllegalStateException("Conflicting discontinuities.");
            }
        }
        return j;
    }

    @Override // defpackage.o4a, defpackage.bge
    public void reevaluateBuffer(long j) {
        this.H.reevaluateBuffer(j);
    }

    @Override // defpackage.o4a
    public long seekToUs(long j) {
        long jSeekToUs = this.F[0].seekToUs(j);
        int i = 1;
        while (true) {
            o4a[] o4aVarArr = this.F;
            if (i >= o4aVarArr.length) {
                return jSeekToUs;
            }
            if (o4aVarArr[i].seekToUs(jSeekToUs) != jSeekToUs) {
                throw new IllegalStateException("Unexpected child seekToUs result.");
            }
            i++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.o4a
    public long selectTracks(l45[] l45VarArr, boolean[] zArr, y2e[] y2eVarArr, boolean[] zArr2, long j) {
        Integer num;
        int[] iArr = new int[l45VarArr.length];
        int[] iArr2 = new int[l45VarArr.length];
        int i = 0;
        int i2 = 0;
        while (true) {
            num = null;
            if (i2 >= l45VarArr.length) {
                break;
            }
            y2e y2eVar = y2eVarArr[i2];
            num = y2eVar != null ? this.c.get(y2eVar) : null;
            iArr[i2] = num == null ? -1 : num.intValue();
            l45 l45Var = l45VarArr[i2];
            if (l45Var != null) {
                String str = l45Var.getTrackGroup().b;
                iArr2[i2] = Integer.parseInt(str.substring(0, str.indexOf(j9h.c)));
            } else {
                iArr2[i2] = -1;
            }
            i2++;
        }
        this.c.clear();
        int length = l45VarArr.length;
        y2e[] y2eVarArr2 = new y2e[length];
        y2e[] y2eVarArr3 = new y2e[l45VarArr.length];
        Object[] objArr = new l45[l45VarArr.length];
        ArrayList arrayList = new ArrayList(this.a.length);
        long j2 = j;
        int i3 = 0;
        while (i3 < this.a.length) {
            for (int i4 = i; i4 < l45VarArr.length; i4++) {
                y2eVarArr3[i4] = iArr[i4] == i3 ? y2eVarArr[i4] : num;
                if (iArr2[i4] == i3) {
                    l45 l45Var2 = (l45) r80.checkNotNull(l45VarArr[i4]);
                    objArr[i4] = new a(l45Var2, (lgg) r80.checkNotNull(this.f.get(l45Var2.getTrackGroup())));
                } else {
                    objArr[i4] = num;
                }
            }
            int i5 = i3;
            ArrayList arrayList2 = arrayList;
            Object[] objArr2 = objArr;
            long jSelectTracks = this.a[i3].selectTracks(objArr, zArr, y2eVarArr3, zArr2, j2);
            if (i5 == 0) {
                j2 = jSelectTracks;
            } else if (jSelectTracks != j2) {
                throw new IllegalStateException("Children enabled at different positions.");
            }
            boolean z = false;
            for (int i6 = 0; i6 < l45VarArr.length; i6++) {
                if (iArr2[i6] == i5) {
                    y2e y2eVar2 = (y2e) r80.checkNotNull(y2eVarArr3[i6]);
                    y2eVarArr2[i6] = y2eVarArr3[i6];
                    this.c.put(y2eVar2, Integer.valueOf(i5));
                    z = true;
                } else if (iArr[i6] == i5) {
                    r80.checkState(y2eVarArr3[i6] == 0);
                }
            }
            if (z) {
                arrayList2.add(this.a[i5]);
            }
            i3 = i5 + 1;
            arrayList = arrayList2;
            objArr = objArr2;
            i = 0;
            num = null;
        }
        int i7 = i;
        ArrayList arrayList3 = arrayList;
        System.arraycopy(y2eVarArr2, i7, y2eVarArr, i7, length);
        this.F = (o4a[]) arrayList3.toArray(new o4a[i7]);
        this.H = this.d.create(arrayList3, dy8.transform(arrayList3, new bn6() { // from class: uba
            @Override // defpackage.bn6
            public final Object apply(Object obj) {
                return vba.lambda$selectTracks$0((o4a) obj);
            }
        }));
        return j2;
    }

    @Override // bge.a
    public void onContinueLoadingRequested(o4a o4aVar) {
        ((o4a.a) r80.checkNotNull(this.m)).onContinueLoadingRequested(this);
    }
}
