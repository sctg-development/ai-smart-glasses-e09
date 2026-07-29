package defpackage;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public final class cy1 implements r03 {
    public final float a;

    public cy1(float f) {
        this.a = f;
    }

    @kya
    public static cy1 createFromCornerSize(@kya s sVar) {
        return new cy1(sVar.getCornerSize());
    }

    private static float getMaxCornerSize(@kya RectF rectF) {
        return Math.min(rectF.width() / 2.0f, rectF.height() / 2.0f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof cy1) && this.a == ((cy1) obj).a;
    }

    @Override // defpackage.r03
    public float getCornerSize(@kya RectF rectF) {
        return Math.min(this.a, getMaxCornerSize(rectF));
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.a)});
    }
}
