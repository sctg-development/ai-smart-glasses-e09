package defpackage;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;

/* JADX INFO: loaded from: classes3.dex */
public class qw6 extends fs0 {
    public static final int C = 32;
    public final pp0<PointF, PointF> A;

    @l1b
    public hah B;
    public final String r;
    public final boolean s;
    public final q89<LinearGradient> t;
    public final q89<RadialGradient> u;
    public final RectF v;
    public final sw6 w;
    public final int x;
    public final pp0<iw6, iw6> y;
    public final pp0<PointF, PointF> z;

    public qw6(xa9 xa9Var, rp0 rp0Var, pw6 pw6Var) {
        super(xa9Var, rp0Var, pw6Var.getCapType().toPaintCap(), pw6Var.getJoinType().toPaintJoin(), pw6Var.getMiterLimit(), pw6Var.getOpacity(), pw6Var.getWidth(), pw6Var.getLineDashPattern(), pw6Var.getDashOffset());
        this.t = new q89<>();
        this.u = new q89<>();
        this.v = new RectF();
        this.r = pw6Var.getName();
        this.w = pw6Var.getGradientType();
        this.s = pw6Var.isHidden();
        this.x = (int) (xa9Var.getComposition().getDuration() / 32.0f);
        pp0<iw6, iw6> pp0VarCreateAnimation = pw6Var.getGradientColor().createAnimation();
        this.y = pp0VarCreateAnimation;
        pp0VarCreateAnimation.addUpdateListener(this);
        rp0Var.addAnimation(pp0VarCreateAnimation);
        pp0<PointF, PointF> pp0VarCreateAnimation2 = pw6Var.getStartPoint().createAnimation();
        this.z = pp0VarCreateAnimation2;
        pp0VarCreateAnimation2.addUpdateListener(this);
        rp0Var.addAnimation(pp0VarCreateAnimation2);
        pp0<PointF, PointF> pp0VarCreateAnimation3 = pw6Var.getEndPoint().createAnimation();
        this.A = pp0VarCreateAnimation3;
        pp0VarCreateAnimation3.addUpdateListener(this);
        rp0Var.addAnimation(pp0VarCreateAnimation3);
    }

    private int[] applyDynamicColorsIfNeeded(int[] iArr) {
        hah hahVar = this.B;
        if (hahVar != null) {
            Integer[] numArr = (Integer[]) hahVar.getValue();
            int i = 0;
            if (iArr.length == numArr.length) {
                while (i < iArr.length) {
                    iArr[i] = numArr[i].intValue();
                    i++;
                }
            } else {
                iArr = new int[numArr.length];
                while (i < numArr.length) {
                    iArr[i] = numArr[i].intValue();
                    i++;
                }
            }
        }
        return iArr;
    }

    private int getGradientHash() {
        int iRound = Math.round(this.z.getProgress() * this.x);
        int iRound2 = Math.round(this.A.getProgress() * this.x);
        int iRound3 = Math.round(this.y.getProgress() * this.x);
        int i = iRound != 0 ? 527 * iRound : 17;
        if (iRound2 != 0) {
            i = i * 31 * iRound2;
        }
        return iRound3 != 0 ? i * 31 * iRound3 : i;
    }

    private LinearGradient getLinearGradient() {
        long gradientHash = getGradientHash();
        LinearGradient linearGradient = this.t.get(gradientHash);
        if (linearGradient != null) {
            return linearGradient;
        }
        PointF value = this.z.getValue();
        PointF value2 = this.A.getValue();
        iw6 value3 = this.y.getValue();
        LinearGradient linearGradient2 = new LinearGradient(value.x, value.y, value2.x, value2.y, applyDynamicColorsIfNeeded(value3.getColors()), value3.getPositions(), Shader.TileMode.CLAMP);
        this.t.put(gradientHash, linearGradient2);
        return linearGradient2;
    }

    private RadialGradient getRadialGradient() {
        long gradientHash = getGradientHash();
        RadialGradient radialGradient = this.u.get(gradientHash);
        if (radialGradient != null) {
            return radialGradient;
        }
        PointF value = this.z.getValue();
        PointF value2 = this.A.getValue();
        iw6 value3 = this.y.getValue();
        int[] iArrApplyDynamicColorsIfNeeded = applyDynamicColorsIfNeeded(value3.getColors());
        float[] positions = value3.getPositions();
        float f = value.x;
        float f2 = value.y;
        RadialGradient radialGradient2 = new RadialGradient(f, f2, (float) Math.hypot(value2.x - f, value2.y - f2), iArrApplyDynamicColorsIfNeeded, positions, Shader.TileMode.CLAMP);
        this.u.put(gradientHash, radialGradient2);
        return radialGradient2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.fs0, defpackage.oe8
    public <T> void addValueCallback(T t, @l1b sb9<T> sb9Var) {
        super.addValueCallback(t, sb9Var);
        if (t == kb9.L) {
            hah hahVar = this.B;
            if (hahVar != null) {
                this.f.removeAnimation(hahVar);
            }
            if (sb9Var == null) {
                this.B = null;
                return;
            }
            hah hahVar2 = new hah(sb9Var);
            this.B = hahVar2;
            hahVar2.addUpdateListener(this);
            this.f.addAnimation(this.B);
        }
    }

    @Override // defpackage.fs0, defpackage.mj4
    public void draw(Canvas canvas, Matrix matrix, int i) {
        if (this.s) {
            return;
        }
        getBounds(this.v, matrix, false);
        Shader linearGradient = this.w == sw6.LINEAR ? getLinearGradient() : getRadialGradient();
        linearGradient.setLocalMatrix(matrix);
        this.i.setShader(linearGradient);
        super.draw(canvas, matrix, i);
    }

    @Override // defpackage.ev2
    public String getName() {
        return this.r;
    }
}
