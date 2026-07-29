package defpackage;

import android.graphics.Paint;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class gi4 extends CharacterStyle implements UpdateAppearance {
    public static final int b = 8;

    @dza
    public final fi4 a;

    public gi4(@dza fi4 fi4Var) {
        this.a = fi4Var;
    }

    /* JADX INFO: renamed from: toAndroidCap-BeK7IIE, reason: not valid java name */
    private final Paint.Cap m1959toAndroidCapBeK7IIE(int i) {
        smf.a aVar = smf.b;
        if (smf.m4401equalsimpl0(i, aVar.m4405getButtKaPHkGw())) {
            return Paint.Cap.BUTT;
        }
        if (smf.m4401equalsimpl0(i, aVar.m4406getRoundKaPHkGw())) {
            return Paint.Cap.ROUND;
        }
        return smf.m4401equalsimpl0(i, aVar.m4407getSquareKaPHkGw()) ? Paint.Cap.SQUARE : Paint.Cap.BUTT;
    }

    /* JADX INFO: renamed from: toAndroidJoin-Ww9F2mQ, reason: not valid java name */
    private final Paint.Join m1960toAndroidJoinWw9F2mQ(int i) {
        umf.a aVar = umf.b;
        if (umf.m4674equalsimpl0(i, aVar.m4679getMiterLxFBmk8())) {
            return Paint.Join.MITER;
        }
        if (umf.m4674equalsimpl0(i, aVar.m4680getRoundLxFBmk8())) {
            return Paint.Join.ROUND;
        }
        return umf.m4674equalsimpl0(i, aVar.m4678getBevelLxFBmk8()) ? Paint.Join.BEVEL : Paint.Join.MITER;
    }

    @dza
    public final fi4 getDrawStyle() {
        return this.a;
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(@k1b TextPaint textPaint) {
        if (textPaint != null) {
            fi4 fi4Var = this.a;
            if (t08.areEqual(fi4Var, oj5.a)) {
                textPaint.setStyle(Paint.Style.FILL);
                return;
            }
            if (fi4Var instanceof rmf) {
                textPaint.setStyle(Paint.Style.STROKE);
                textPaint.setStrokeWidth(((rmf) this.a).getWidth());
                textPaint.setStrokeMiter(((rmf) this.a).getMiter());
                textPaint.setStrokeJoin(m1960toAndroidJoinWw9F2mQ(((rmf) this.a).m4184getJoinLxFBmk8()));
                textPaint.setStrokeCap(m1959toAndroidCapBeK7IIE(((rmf) this.a).m4183getCapKaPHkGw()));
                b2c pathEffect = ((rmf) this.a).getPathEffect();
                textPaint.setPathEffect(pathEffect != null ? cu.asAndroidPathEffect(pathEffect) : null);
            }
        }
    }
}
