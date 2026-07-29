package defpackage;

import androidx.media3.exoplayer.k;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class fn2 implements bge {
    public final qk7<a> a;
    public long b;

    public static final class a implements bge {
        public final bge a;
        public final qk7<Integer> b;

        public a(bge bgeVar, List<Integer> list) {
            this.a = bgeVar;
            this.b = qk7.copyOf((Collection) list);
        }

        @Override // defpackage.bge
        public boolean continueLoading(k kVar) {
            return this.a.continueLoading(kVar);
        }

        @Override // defpackage.bge
        public long getBufferedPositionUs() {
            return this.a.getBufferedPositionUs();
        }

        @Override // defpackage.bge
        public long getNextLoadPositionUs() {
            return this.a.getNextLoadPositionUs();
        }

        public qk7<Integer> getTrackTypes() {
            return this.b;
        }

        @Override // defpackage.bge
        public boolean isLoading() {
            return this.a.isLoading();
        }

        @Override // defpackage.bge
        public void reevaluateBuffer(long j) {
            this.a.reevaluateBuffer(j);
        }
    }

    @Deprecated
    public fn2(bge[] bgeVarArr) {
        this(qk7.copyOf(bgeVarArr), Collections.nCopies(bgeVarArr.length, qk7.of(-1)));
    }

    @Override // defpackage.bge
    public boolean continueLoading(k kVar) {
        boolean zContinueLoading;
        boolean z = false;
        do {
            long nextLoadPositionUs = getNextLoadPositionUs();
            if (nextLoadPositionUs == Long.MIN_VALUE) {
                break;
            }
            zContinueLoading = false;
            for (int i = 0; i < this.a.size(); i++) {
                long nextLoadPositionUs2 = this.a.get(i).getNextLoadPositionUs();
                boolean z2 = nextLoadPositionUs2 != Long.MIN_VALUE && nextLoadPositionUs2 <= kVar.a;
                if (nextLoadPositionUs2 == nextLoadPositionUs || z2) {
                    zContinueLoading |= this.a.get(i).continueLoading(kVar);
                }
            }
            z |= zContinueLoading;
        } while (zContinueLoading);
        return z;
    }

    @Override // defpackage.bge
    public long getBufferedPositionUs() {
        long jMin = Long.MAX_VALUE;
        long jMin2 = Long.MAX_VALUE;
        for (int i = 0; i < this.a.size(); i++) {
            a aVar = this.a.get(i);
            long bufferedPositionUs = aVar.getBufferedPositionUs();
            if ((aVar.getTrackTypes().contains(1) || aVar.getTrackTypes().contains(2) || aVar.getTrackTypes().contains(4)) && bufferedPositionUs != Long.MIN_VALUE) {
                jMin = Math.min(jMin, bufferedPositionUs);
            }
            if (bufferedPositionUs != Long.MIN_VALUE) {
                jMin2 = Math.min(jMin2, bufferedPositionUs);
            }
        }
        if (jMin != Long.MAX_VALUE) {
            this.b = jMin;
            return jMin;
        }
        if (jMin2 == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        long j = this.b;
        return j != ij1.b ? j : jMin2;
    }

    @Override // defpackage.bge
    public long getNextLoadPositionUs() {
        long jMin = Long.MAX_VALUE;
        for (int i = 0; i < this.a.size(); i++) {
            long nextLoadPositionUs = this.a.get(i).getNextLoadPositionUs();
            if (nextLoadPositionUs != Long.MIN_VALUE) {
                jMin = Math.min(jMin, nextLoadPositionUs);
            }
        }
        if (jMin == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return jMin;
    }

    @Override // defpackage.bge
    public boolean isLoading() {
        for (int i = 0; i < this.a.size(); i++) {
            if (this.a.get(i).isLoading()) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.bge
    public void reevaluateBuffer(long j) {
        for (int i = 0; i < this.a.size(); i++) {
            this.a.get(i).reevaluateBuffer(j);
        }
    }

    public fn2(List<? extends bge> list, List<List<Integer>> list2) {
        qk7.a aVarBuilder = qk7.builder();
        r80.checkArgument(list.size() == list2.size());
        for (int i = 0; i < list.size(); i++) {
            aVarBuilder.add(new a(list.get(i), list2.get(i)));
        }
        this.a = aVarBuilder.build();
        this.b = ij1.b;
    }
}
