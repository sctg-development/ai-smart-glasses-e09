package defpackage;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class jr1 implements npf {
    public final List<d93> a;

    public jr1(List<d93> list) {
        this.a = list;
    }

    @Override // defpackage.npf
    public List<d93> getCues(long j) {
        return j >= 0 ? this.a : Collections.emptyList();
    }

    @Override // defpackage.npf
    public long getEventTime(int i) {
        r80.checkArgument(i == 0);
        return 0L;
    }

    @Override // defpackage.npf
    public int getEventTimeCount() {
        return 1;
    }

    @Override // defpackage.npf
    public int getNextEventTimeIndex(long j) {
        return j < 0 ? 0 : -1;
    }
}
