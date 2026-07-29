package defpackage;

import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public class m93 {
    public final qk7<d93> a;
    public final long b;
    public final long c;
    public final long d;

    public m93(List<d93> list, long j, long j2) {
        this.a = qk7.copyOf((Collection) list);
        this.b = j;
        this.c = j2;
        long j3 = ij1.b;
        if (j != ij1.b && j2 != ij1.b) {
            j3 = j + j2;
        }
        this.d = j3;
    }
}
