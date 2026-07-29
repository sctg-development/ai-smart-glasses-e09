package defpackage;

import android.util.SparseArray;
import com.blankj.utilcode.util.f;
import java.io.IOException;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class ng1 implements r85, cx1 {

    @Deprecated
    public static final b H = new b();
    public static final jnc L = new jnc();
    public lbe C;
    public androidx.media3.common.a[] F;
    public final p85 a;
    public final int b;
    public final androidx.media3.common.a c;
    public final SparseArray<a> d = new SparseArray<>();
    public boolean e;

    @l1b
    public cx1.b f;
    public long m;

    public static final class a implements rgg {
        public final int d;
        public final int e;

        @l1b
        public final androidx.media3.common.a f;
        public final b74 g = new b74();
        public androidx.media3.common.a h;
        public rgg i;
        public long j;

        public a(int i, int i2, @l1b androidx.media3.common.a aVar) {
            this.d = i;
            this.e = i2;
            this.f = aVar;
        }

        public void bind(@l1b cx1.b bVar, long j) {
            if (bVar == null) {
                this.i = this.g;
                return;
            }
            this.j = j;
            rgg rggVarTrack = bVar.track(this.d, this.e);
            this.i = rggVarTrack;
            androidx.media3.common.a aVar = this.h;
            if (aVar != null) {
                rggVarTrack.format(aVar);
            }
        }

        @Override // defpackage.rgg
        public void format(androidx.media3.common.a aVar) {
            androidx.media3.common.a aVar2 = this.f;
            if (aVar2 != null) {
                aVar = aVar.withManifestFormatInfo(aVar2);
            }
            this.h = aVar;
            ((rgg) x8h.castNonNull(this.i)).format(this.h);
        }

        @Override // defpackage.rgg
        public int sampleData(eg3 eg3Var, int i, boolean z, int i2) throws IOException {
            return ((rgg) x8h.castNonNull(this.i)).sampleData(eg3Var, i, z);
        }

        @Override // defpackage.rgg
        public void sampleMetadata(long j, int i, int i2, int i3, @l1b rgg.a aVar) {
            long j2 = this.j;
            if (j2 != ij1.b && j >= j2) {
                this.i = this.g;
            }
            ((rgg) x8h.castNonNull(this.i)).sampleMetadata(j, i, i2, i3, aVar);
        }

        @Override // defpackage.rgg
        public void sampleData(o0c o0cVar, int i, int i2) {
            ((rgg) x8h.castNonNull(this.i)).sampleData(o0cVar, i);
        }
    }

    public static final class b implements cx1.a {
        public xpf.a a = new ht3();
        public boolean b;
        public int c;

        @Override // cx1.a
        @l1b
        public cx1 createProgressiveMediaExtractor(int i, androidx.media3.common.a aVar, boolean z, List<androidx.media3.common.a> list, @l1b rgg rggVar, uic uicVar) {
            p85 aj6Var;
            String str = aVar.n;
            if (!hfa.isText(str)) {
                if (hfa.isMatroska(str)) {
                    aj6Var = new uq9(this.a, this.b ? 1 : 3);
                } else if (Objects.equals(str, hfa.V0)) {
                    aj6Var = new h78(1);
                } else if (Objects.equals(str, hfa.X0)) {
                    aj6Var = new sjc();
                } else {
                    int i2 = z ? 4 : 0;
                    if (!this.b) {
                        i2 |= 32;
                    }
                    aj6Var = new aj6(this.a, i2 | aj6.codecsToParseWithinGopSampleDependenciesAsFlags(this.c), null, null, list, rggVar);
                }
            } else {
                if (!this.b) {
                    return null;
                }
                aj6Var = new spf(this.a.create(aVar), aVar);
            }
            return new ng1(aj6Var, i, aVar);
        }

        @Override // cx1.a
        public androidx.media3.common.a getOutputTextFormat(androidx.media3.common.a aVar) {
            String str;
            if (!this.b || !this.a.supportsFormat(aVar)) {
                return aVar;
            }
            androidx.media3.common.a.b cueReplacementBehavior = aVar.buildUpon().setSampleMimeType(hfa.T0).setCueReplacementBehavior(this.a.getCueReplacementBehavior(aVar));
            StringBuilder sb = new StringBuilder();
            sb.append(aVar.o);
            if (aVar.k != null) {
                str = f.z + aVar.k;
            } else {
                str = "";
            }
            sb.append(str);
            return cueReplacementBehavior.setCodecs(sb.toString()).setSubsampleOffsetUs(Long.MAX_VALUE).build();
        }

        @Override // cx1.a
        @vn1
        public b experimentalParseSubtitlesDuringExtraction(boolean z) {
            this.b = z;
            return this;
        }

        @Override // cx1.a
        @vn1
        public b experimentalSetCodecsToParseWithinGopSampleDependencies(int i) {
            this.c = i;
            return this;
        }

        @Override // cx1.a
        @vn1
        public b setSubtitleParserFactory(xpf.a aVar) {
            this.a = (xpf.a) r80.checkNotNull(aVar);
            return this;
        }
    }

    public ng1(p85 p85Var, int i, androidx.media3.common.a aVar) {
        this.a = p85Var;
        this.b = i;
        this.c = aVar;
    }

    @Override // defpackage.r85
    public void endTracks() {
        androidx.media3.common.a[] aVarArr = new androidx.media3.common.a[this.d.size()];
        for (int i = 0; i < this.d.size(); i++) {
            aVarArr[i] = (androidx.media3.common.a) r80.checkStateNotNull(this.d.valueAt(i).h);
        }
        this.F = aVarArr;
    }

    @Override // defpackage.cx1
    @l1b
    public ex1 getChunkIndex() {
        lbe lbeVar = this.C;
        if (lbeVar instanceof ex1) {
            return (ex1) lbeVar;
        }
        return null;
    }

    @Override // defpackage.cx1
    @l1b
    public androidx.media3.common.a[] getSampleFormats() {
        return this.F;
    }

    @Override // defpackage.cx1
    public void init(@l1b cx1.b bVar, long j, long j2) {
        this.f = bVar;
        this.m = j2;
        if (!this.e) {
            this.a.init(this);
            if (j != ij1.b) {
                this.a.seek(0L, j);
            }
            this.e = true;
            return;
        }
        p85 p85Var = this.a;
        if (j == ij1.b) {
            j = 0;
        }
        p85Var.seek(0L, j);
        for (int i = 0; i < this.d.size(); i++) {
            this.d.valueAt(i).bind(bVar, j2);
        }
    }

    @Override // defpackage.cx1
    public boolean read(q85 q85Var) throws IOException {
        int i = this.a.read(q85Var, L);
        r80.checkState(i != 1);
        return i == 0;
    }

    @Override // defpackage.cx1
    public void release() {
        this.a.release();
    }

    @Override // defpackage.r85
    public void seekMap(lbe lbeVar) {
        this.C = lbeVar;
    }

    @Override // defpackage.r85
    public rgg track(int i, int i2) {
        a aVar = this.d.get(i);
        if (aVar == null) {
            r80.checkState(this.F == null);
            aVar = new a(i, i2, i2 == this.b ? this.c : null);
            aVar.bind(this.f, this.m);
            this.d.put(i, aVar);
        }
        return aVar;
    }
}
