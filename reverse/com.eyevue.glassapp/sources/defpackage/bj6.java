package defpackage;

import androidx.media3.common.a;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public class bj6 {
    public final a a;
    public final long b;

    public bj6(a aVar, long j) {
        r80.checkArgument(aVar.E != null, "format colorInfo must be set");
        r80.checkArgument(aVar.v > 0, "format width must be positive, but is: " + aVar.v);
        r80.checkArgument(aVar.w > 0, "format height must be positive, but is: " + aVar.w);
        this.a = aVar;
        this.b = j;
    }
}
