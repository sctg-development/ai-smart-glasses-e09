package defpackage;

import android.content.Context;
import android.os.Build;
import android.widget.EdgeEffect;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class sn4 {

    @dza
    public static final sn4 a = new sn4();
    public static final int b = 0;

    private sn4() {
    }

    @dza
    public final EdgeEffect create(@dza Context context) {
        return Build.VERSION.SDK_INT >= 31 ? q00.a.create(context, null) : new kv6(context);
    }

    public final float getDistanceCompat(@dza EdgeEffect edgeEffect) {
        if (Build.VERSION.SDK_INT >= 31) {
            return q00.a.getDistance(edgeEffect);
        }
        return 0.0f;
    }

    public final void onAbsorbCompat(@dza EdgeEffect edgeEffect, int i) {
        if (Build.VERSION.SDK_INT >= 31) {
            edgeEffect.onAbsorb(i);
        } else if (edgeEffect.isFinished()) {
            edgeEffect.onAbsorb(i);
        }
    }

    public final float onPullDistanceCompat(@dza EdgeEffect edgeEffect, float f, float f2) {
        if (Build.VERSION.SDK_INT >= 31) {
            return q00.a.onPullDistance(edgeEffect, f, f2);
        }
        edgeEffect.onPull(f, f2);
        return f;
    }

    public final void onReleaseWithOppositeDelta(@dza EdgeEffect edgeEffect, float f) {
        if (edgeEffect instanceof kv6) {
            ((kv6) edgeEffect).releaseWithOppositeDelta(f);
        } else {
            edgeEffect.onRelease();
        }
    }
}
