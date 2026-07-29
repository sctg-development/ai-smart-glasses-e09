package defpackage;

import android.os.Build;
import androidx.compose.foundation.MagnifierElement;
import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
public final class nd9 {

    @dza
    public static final cfe<dm6<kib>> a = new cfe<>("MagnifierPositionInRoot", null, 2, null);

    public static final boolean equalsIncludingNaN(float f, float f2) {
        return (Float.isNaN(f) && Float.isNaN(f2)) || f == f2;
    }

    @dza
    public static final cfe<dm6<kib>> getMagnifierPositionInRoot() {
        return a;
    }

    @ow1(api = 28)
    public static final boolean isPlatformMagnifierSupported(int i) {
        return i >= 28;
    }

    public static /* synthetic */ boolean isPlatformMagnifierSupported$default(int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = Build.VERSION.SDK_INT;
        }
        return isPlatformMagnifierSupported(i);
    }

    @dza
    /* JADX INFO: renamed from: magnifier-UpNRX3w, reason: not valid java name */
    public static final e m3398magnifierUpNRX3w(@dza e eVar, @dza gm6<? super cz3, kib> gm6Var, @k1b gm6<? super cz3, kib> gm6Var2, @k1b gm6<? super dg4, u1h> gm6Var3, float f, long j, float f2, float f3, boolean z) {
        return m3401magnifierjPUL71Q$default(eVar, gm6Var, gm6Var2, gm6Var3, f, false, j, f2, f3, z, null, 512, null);
    }

    @dza
    /* JADX INFO: renamed from: magnifier-jPUL71Q, reason: not valid java name */
    public static final e m3400magnifierjPUL71Q(@dza e eVar, @dza gm6<? super cz3, kib> gm6Var, @k1b gm6<? super cz3, kib> gm6Var2, @k1b gm6<? super dg4, u1h> gm6Var3, float f, boolean z, long j, float f2, float f3, boolean z2, @k1b hgc hgcVar) {
        if (isPlatformMagnifierSupported$default(0, 1, null)) {
            return eVar.then(new MagnifierElement(gm6Var, gm6Var2, gm6Var3, f, z, j, f2, f3, z2, hgcVar == null ? hgc.a.getForCurrentPlatform() : hgcVar, null));
        }
        return eVar;
    }

    /* JADX INFO: renamed from: magnifier-jPUL71Q$default, reason: not valid java name */
    public static /* synthetic */ e m3401magnifierjPUL71Q$default(e eVar, gm6 gm6Var, gm6 gm6Var2, gm6 gm6Var3, float f, boolean z, long j, float f2, float f3, boolean z2, hgc hgcVar, int i, Object obj) {
        return m3400magnifierjPUL71Q(eVar, gm6Var, (i & 2) != 0 ? null : gm6Var2, (i & 4) != 0 ? null : gm6Var3, (i & 8) != 0 ? Float.NaN : f, (i & 16) != 0 ? false : z, (i & 32) != 0 ? dg4.b.m1342getUnspecifiedMYxV2XQ() : j, (i & 64) != 0 ? yf4.b.m5446getUnspecifiedD9Ej5fM() : f2, (i & 128) != 0 ? yf4.b.m5446getUnspecifiedD9Ej5fM() : f3, (i & 256) != 0 ? true : z2, (i & 512) == 0 ? hgcVar : null);
    }
}
