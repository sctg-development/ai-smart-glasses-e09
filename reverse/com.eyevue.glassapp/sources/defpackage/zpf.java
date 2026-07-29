package defpackage;

import android.util.SparseArray;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class zpf implements r85 {
    public final r85 a;
    public final xpf.a b;
    public final SparseArray<bqf> c = new SparseArray<>();
    public boolean d;

    public zpf(r85 r85Var, xpf.a aVar) {
        this.a = r85Var;
        this.b = aVar;
    }

    @Override // defpackage.r85
    public void endTracks() {
        this.a.endTracks();
        if (this.d) {
            for (int i = 0; i < this.c.size(); i++) {
                this.c.valueAt(i).shouldSuppressParsingErrors(true);
            }
        }
    }

    public void resetSubtitleParsers() {
        for (int i = 0; i < this.c.size(); i++) {
            this.c.valueAt(i).resetSubtitleParser();
        }
    }

    @Override // defpackage.r85
    public void seekMap(lbe lbeVar) {
        this.a.seekMap(lbeVar);
    }

    @Override // defpackage.r85
    public rgg track(int i, int i2) {
        if (i2 != 3) {
            this.d = true;
            return this.a.track(i, i2);
        }
        bqf bqfVar = this.c.get(i);
        if (bqfVar != null) {
            return bqfVar;
        }
        bqf bqfVar2 = new bqf(this.a.track(i, i2), this.b);
        this.c.put(i, bqfVar2);
        return bqfVar2;
    }
}
