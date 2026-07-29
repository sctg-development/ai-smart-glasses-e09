package defpackage;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class sfd implements r03 {
    public final float a;

    public sfd(@it5(from = 0.0d, to = 1.0d) float f) {
        this.a = f;
    }

    @kya
    @fpd({fpd.a.LIBRARY_GROUP})
    public static sfd createFromCornerSize(@kya RectF rectF, @kya r03 r03Var) {
        return r03Var instanceof sfd ? (sfd) r03Var : new sfd(r03Var.getCornerSize(rectF) / getMaxCornerSize(rectF));
    }

    private static float getMaxCornerSize(@kya RectF rectF) {
        return Math.min(rectF.width(), rectF.height());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof sfd) && this.a == ((sfd) obj).a;
    }

    @Override // defpackage.r03
    public float getCornerSize(@kya RectF rectF) {
        return this.a * getMaxCornerSize(rectF);
    }

    @it5(from = 0.0d, to = 1.0d)
    public float getRelativePercent() {
        return this.a;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.a)});
    }
}
