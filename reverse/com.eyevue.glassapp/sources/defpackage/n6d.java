package defpackage;

import android.os.SystemClock;
import java.util.List;
import java.util.Random;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class n6d extends ns0 {
    public final Random k;
    public int l;

    public n6d(lgg lggVar, int[] iArr, int i, Random random) {
        super(lggVar, iArr, i);
        this.k = random;
        this.l = random.nextInt(this.d);
    }

    @Override // defpackage.l45
    public int getSelectedIndex() {
        return this.l;
    }

    @Override // defpackage.l45
    @l1b
    public Object getSelectionData() {
        return null;
    }

    @Override // defpackage.l45
    public int getSelectionReason() {
        return 3;
    }

    @Override // defpackage.l45
    public void updateSelectedTrack(long j, long j2, long j3, List<? extends lz9> list, mz9[] mz9VarArr) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int i = 0;
        for (int i2 = 0; i2 < this.d; i2++) {
            if (!isTrackExcluded(i2, jElapsedRealtime)) {
                i++;
            }
        }
        this.l = this.k.nextInt(i);
        if (i != this.d) {
            int i3 = 0;
            for (int i4 = 0; i4 < this.d; i4++) {
                if (!isTrackExcluded(i4, jElapsedRealtime)) {
                    int i5 = i3 + 1;
                    if (this.l == i3) {
                        this.l = i4;
                        return;
                    }
                    i3 = i5;
                }
            }
        }
    }

    public static final class a implements l45.b {
        public final Random a;

        public a() {
            this.a = new Random();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ l45 lambda$createTrackSelections$0(l45.a aVar) {
            return new n6d(aVar.a, aVar.b, aVar.c, this.a);
        }

        @Override // l45.b
        public l45[] createTrackSelections(l45.a[] aVarArr, xn0 xn0Var, q8a.b bVar, gcg gcgVar) {
            return bhg.createTrackSelectionsForDefinitions(aVarArr, new bhg.a() { // from class: m6d
                @Override // bhg.a
                public final l45 createAdaptiveTrackSelection(l45.a aVar) {
                    return this.a.lambda$createTrackSelections$0(aVar);
                }
            });
        }

        public a(int i) {
            this.a = new Random(i);
        }
    }
}
