package defpackage;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public final class oh implements r03 {
    public final r03 a;
    public final float b;

    public oh(float f, @kya r03 r03Var) {
        while (r03Var instanceof oh) {
            r03Var = ((oh) r03Var).a;
            f += ((oh) r03Var).b;
        }
        this.a = r03Var;
        this.b = f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oh)) {
            return false;
        }
        oh ohVar = (oh) obj;
        return this.a.equals(ohVar.a) && this.b == ohVar.b;
    }

    @Override // defpackage.r03
    public float getCornerSize(@kya RectF rectF) {
        return Math.max(0.0f, this.a.getCornerSize(rectF) + this.b);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Float.valueOf(this.b)});
    }
}
