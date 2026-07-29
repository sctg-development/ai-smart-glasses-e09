package defpackage;

import java.util.Date;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public class s4e implements p4e {
    public static final int d = 5;
    public static final long e = TimeUnit.SECONDS.toMillis(30);
    public final long[] a = new long[5];
    public final q4e b;
    public final e6e c;

    @jp7
    public s4e(q4e q4eVar, @esa(p02.g.a) e6e e6eVar) {
        this.b = q4eVar;
        this.c = e6eVar;
    }

    private int getOldestCheckTimestampIndex() {
        long j = Long.MAX_VALUE;
        int i = -1;
        for (int i2 = 0; i2 < 5; i2++) {
            long j2 = this.a[i2];
            if (j2 < j) {
                i = i2;
                j = j2;
            }
        }
        return i;
    }

    @Override // defpackage.p4e
    public void verify(boolean z) {
        this.b.verify(z);
        int oldestCheckTimestampIndex = getOldestCheckTimestampIndex();
        long j = this.a[oldestCheckTimestampIndex];
        long jNow = this.c.now(TimeUnit.MILLISECONDS);
        long j2 = jNow - j;
        long j3 = e;
        if (j2 < j3) {
            throw new o31(o31.N, new Date(j + j3));
        }
        this.a[oldestCheckTimestampIndex] = jNow;
    }
}
