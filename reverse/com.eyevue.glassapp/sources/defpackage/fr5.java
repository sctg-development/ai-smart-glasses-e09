package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class fr5 extends ns0 {
    public final int k;

    @l1b
    public final Object l;

    public fr5(lgg lggVar, int i) {
        this(lggVar, i, 0);
    }

    @Override // defpackage.l45
    public int getSelectedIndex() {
        return 0;
    }

    @Override // defpackage.l45
    @l1b
    public Object getSelectionData() {
        return this.l;
    }

    @Override // defpackage.l45
    public int getSelectionReason() {
        return this.k;
    }

    @Override // defpackage.l45
    public void updateSelectedTrack(long j, long j2, long j3, List<? extends lz9> list, mz9[] mz9VarArr) {
    }

    public fr5(lgg lggVar, int i, int i2) {
        this(lggVar, i, i2, 0, null);
    }

    public fr5(lgg lggVar, int i, int i2, int i3, @l1b Object obj) {
        super(lggVar, new int[]{i}, i2);
        this.k = i3;
        this.l = obj;
    }
}
