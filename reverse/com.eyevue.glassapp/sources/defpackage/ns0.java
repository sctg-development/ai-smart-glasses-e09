package defpackage;

import android.os.SystemClock;
import androidx.media3.common.a;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public abstract class ns0 implements l45 {
    public final lgg c;
    public final int d;
    public final int[] e;
    public final int f;
    public final a[] g;
    public final long[] h;
    public int i;
    public boolean j;

    public ns0(lgg lggVar, int... iArr) {
        this(lggVar, iArr, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$new$0(a aVar, a aVar2) {
        return aVar2.j - aVar.j;
    }

    public final boolean b() {
        return this.j;
    }

    @Override // defpackage.l45
    public void disable() {
    }

    @Override // defpackage.l45
    public void enable() {
    }

    public boolean equals(@l1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ns0 ns0Var = (ns0) obj;
        return this.c.equals(ns0Var.c) && Arrays.equals(this.e, ns0Var.e);
    }

    @Override // defpackage.l45
    public int evaluateQueueSize(long j, List<? extends lz9> list) {
        return list.size();
    }

    @Override // defpackage.l45
    public boolean excludeTrack(int i, long j) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean zIsTrackExcluded = isTrackExcluded(i, jElapsedRealtime);
        int i2 = 0;
        while (i2 < this.d && !zIsTrackExcluded) {
            zIsTrackExcluded = (i2 == i || isTrackExcluded(i2, jElapsedRealtime)) ? false : true;
            i2++;
        }
        if (!zIsTrackExcluded) {
            return false;
        }
        long[] jArr = this.h;
        jArr[i] = Math.max(jArr[i], x8h.addWithOverflowDefault(jElapsedRealtime, j, Long.MAX_VALUE));
        return true;
    }

    @Override // defpackage.tgg
    public final a getFormat(int i) {
        return this.g[i];
    }

    @Override // defpackage.tgg
    public final int getIndexInTrackGroup(int i) {
        return this.e[i];
    }

    @Override // defpackage.l45
    public final a getSelectedFormat() {
        return this.g[getSelectedIndex()];
    }

    @Override // defpackage.l45
    public final int getSelectedIndexInTrackGroup() {
        return this.e[getSelectedIndex()];
    }

    @Override // defpackage.tgg
    public final lgg getTrackGroup() {
        return this.c;
    }

    @Override // defpackage.tgg
    public final int getType() {
        return this.f;
    }

    public int hashCode() {
        if (this.i == 0) {
            this.i = (System.identityHashCode(this.c) * 31) + Arrays.hashCode(this.e);
        }
        return this.i;
    }

    @Override // defpackage.tgg
    public final int indexOf(a aVar) {
        for (int i = 0; i < this.d; i++) {
            if (this.g[i] == aVar) {
                return i;
            }
        }
        return -1;
    }

    @Override // defpackage.l45
    public boolean isTrackExcluded(int i, long j) {
        return this.h[i] > j;
    }

    @Override // defpackage.tgg
    public final int length() {
        return this.e.length;
    }

    @Override // defpackage.l45
    @em1
    public void onPlayWhenReadyChanged(boolean z) {
        this.j = z;
    }

    @Override // defpackage.l45
    public void onPlaybackSpeed(float f) {
    }

    public ns0(lgg lggVar, int[] iArr, int i) {
        r80.checkState(iArr.length > 0);
        this.f = i;
        this.c = (lgg) r80.checkNotNull(lggVar);
        int length = iArr.length;
        this.d = length;
        this.g = new a[length];
        for (int i2 = 0; i2 < iArr.length; i2++) {
            this.g[i2] = lggVar.getFormat(iArr[i2]);
        }
        Arrays.sort(this.g, new Comparator() { // from class: ms0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ns0.lambda$new$0((a) obj, (a) obj2);
            }
        });
        this.e = new int[this.d];
        int i3 = 0;
        while (true) {
            int i4 = this.d;
            if (i3 >= i4) {
                this.h = new long[i4];
                this.j = false;
                return;
            } else {
                this.e[i3] = lggVar.indexOf(this.g[i3]);
                i3++;
            }
        }
    }

    @Override // defpackage.tgg
    public final int indexOf(int i) {
        for (int i2 = 0; i2 < this.d; i2++) {
            if (this.e[i2] == i) {
                return i2;
            }
        }
        return -1;
    }
}
