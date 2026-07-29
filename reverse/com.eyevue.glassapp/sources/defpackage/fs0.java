package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class fs0 implements pp0.b, pe8, mj4 {
    public final xa9 e;
    public final rp0 f;
    public final float[] h;
    public final Paint i;
    public final pp0<?, Float> j;
    public final pp0<?, Integer> k;
    public final List<pp0<?, Float>> l;

    @l1b
    public final pp0<?, Float> m;

    @l1b
    public pp0<ColorFilter, ColorFilter> n;

    @l1b
    public pp0<Float, Float> o;
    public float p;

    @l1b
    public ek4 q;
    public final PathMeasure a = new PathMeasure();
    public final Path b = new Path();
    public final Path c = new Path();
    public final RectF d = new RectF();
    public final List<b> g = new ArrayList();

    public static final class b {
        public final List<z1c> a;

        @l1b
        public final isg b;

        private b(@l1b isg isgVar) {
            this.a = new ArrayList();
            this.b = isgVar;
        }
    }

    public fs0(xa9 xa9Var, rp0 rp0Var, Paint.Cap cap, Paint.Join join, float f, ww wwVar, uw uwVar, List<uw> list, uw uwVar2) {
        pg8 pg8Var = new pg8(1);
        this.i = pg8Var;
        this.p = 0.0f;
        this.e = xa9Var;
        this.f = rp0Var;
        pg8Var.setStyle(Paint.Style.STROKE);
        pg8Var.setStrokeCap(cap);
        pg8Var.setStrokeJoin(join);
        pg8Var.setStrokeMiter(f);
        this.k = wwVar.createAnimation();
        this.j = uwVar.createAnimation();
        if (uwVar2 == null) {
            this.m = null;
        } else {
            this.m = uwVar2.createAnimation();
        }
        this.l = new ArrayList(list.size());
        this.h = new float[list.size()];
        for (int i = 0; i < list.size(); i++) {
            this.l.add(list.get(i).createAnimation());
        }
        rp0Var.addAnimation(this.k);
        rp0Var.addAnimation(this.j);
        for (int i2 = 0; i2 < this.l.size(); i2++) {
            rp0Var.addAnimation(this.l.get(i2));
        }
        pp0<?, Float> pp0Var = this.m;
        if (pp0Var != null) {
            rp0Var.addAnimation(pp0Var);
        }
        this.k.addUpdateListener(this);
        this.j.addUpdateListener(this);
        for (int i3 = 0; i3 < list.size(); i3++) {
            this.l.get(i3).addUpdateListener(this);
        }
        pp0<?, Float> pp0Var2 = this.m;
        if (pp0Var2 != null) {
            pp0Var2.addUpdateListener(this);
        }
        if (rp0Var.getBlurEffect() != null) {
            pp0<Float, Float> pp0VarCreateAnimation = rp0Var.getBlurEffect().getBlurriness().createAnimation();
            this.o = pp0VarCreateAnimation;
            pp0VarCreateAnimation.addUpdateListener(this);
            rp0Var.addAnimation(this.o);
        }
        if (rp0Var.getDropShadowEffect() != null) {
            this.q = new ek4(this, rp0Var, rp0Var.getDropShadowEffect());
        }
    }

    private void applyDashPatternIfNeeded(Matrix matrix) {
        ig8.beginSection("StrokeContent#applyDashPattern");
        if (this.l.isEmpty()) {
            ig8.endSection("StrokeContent#applyDashPattern");
            return;
        }
        float scale = h9h.getScale(matrix);
        for (int i = 0; i < this.l.size(); i++) {
            this.h[i] = this.l.get(i).getValue().floatValue();
            if (i % 2 == 0) {
                float[] fArr = this.h;
                if (fArr[i] < 1.0f) {
                    fArr[i] = 1.0f;
                }
            } else {
                float[] fArr2 = this.h;
                if (fArr2[i] < 0.1f) {
                    fArr2[i] = 0.1f;
                }
            }
            float[] fArr3 = this.h;
            fArr3[i] = fArr3[i] * scale;
        }
        pp0<?, Float> pp0Var = this.m;
        this.i.setPathEffect(new DashPathEffect(this.h, pp0Var == null ? 0.0f : scale * pp0Var.getValue().floatValue()));
        ig8.endSection("StrokeContent#applyDashPattern");
    }

    /* JADX WARN: Code duplicated, block: B:32:0x011c  */
    private void applyTrimPath(Canvas canvas, b bVar, Matrix matrix) {
        float f;
        ig8.beginSection("StrokeContent#applyTrimPath");
        if (bVar.b == null) {
            ig8.endSection("StrokeContent#applyTrimPath");
            return;
        }
        this.b.reset();
        for (int size = bVar.a.size() - 1; size >= 0; size--) {
            this.b.addPath(((z1c) bVar.a.get(size)).getPath(), matrix);
        }
        float fFloatValue = bVar.b.getStart().getValue().floatValue() / 100.0f;
        float fFloatValue2 = bVar.b.getEnd().getValue().floatValue() / 100.0f;
        float fFloatValue3 = bVar.b.getOffset().getValue().floatValue() / 360.0f;
        if (fFloatValue < 0.01f && fFloatValue2 > 0.99f) {
            canvas.drawPath(this.b, this.i);
            ig8.endSection("StrokeContent#applyTrimPath");
            return;
        }
        this.a.setPath(this.b, false);
        float length = this.a.getLength();
        while (this.a.nextContour()) {
            length += this.a.getLength();
        }
        float f2 = fFloatValue3 * length;
        float f3 = (fFloatValue * length) + f2;
        float fMin = Math.min((fFloatValue2 * length) + f2, (f3 + length) - 1.0f);
        float f4 = 0.0f;
        for (int size2 = bVar.a.size() - 1; size2 >= 0; size2--) {
            this.c.set(((z1c) bVar.a.get(size2)).getPath());
            this.c.transform(matrix);
            this.a.setPath(this.c, false);
            float length2 = this.a.getLength();
            if (fMin > length) {
                float f5 = fMin - length;
                if (f5 >= f4 + length2 || f4 >= f5) {
                    f = f4 + length2;
                    if (f < f3 && f4 <= fMin) {
                        if (f > fMin || f3 >= f4) {
                            h9h.applyTrimPathIfNeeded(this.c, f3 < f4 ? 0.0f : (f3 - f4) / length2, fMin > f ? 1.0f : (fMin - f4) / length2, 0.0f);
                            canvas.drawPath(this.c, this.i);
                        } else {
                            canvas.drawPath(this.c, this.i);
                        }
                    }
                } else {
                    h9h.applyTrimPathIfNeeded(this.c, f3 > length ? (f3 - length) / length2 : 0.0f, Math.min(f5 / length2, 1.0f), 0.0f);
                    canvas.drawPath(this.c, this.i);
                }
            } else {
                f = f4 + length2;
                if (f < f3) {
                }
            }
            f4 += length2;
        }
        ig8.endSection("StrokeContent#applyTrimPath");
    }

    @Override // defpackage.oe8
    @em1
    public <T> void addValueCallback(T t, @l1b sb9<T> sb9Var) {
        ek4 ek4Var;
        ek4 ek4Var2;
        ek4 ek4Var3;
        ek4 ek4Var4;
        ek4 ek4Var5;
        if (t == kb9.d) {
            this.k.setValueCallback(sb9Var);
            return;
        }
        if (t == kb9.s) {
            this.j.setValueCallback(sb9Var);
            return;
        }
        if (t == kb9.K) {
            pp0<ColorFilter, ColorFilter> pp0Var = this.n;
            if (pp0Var != null) {
                this.f.removeAnimation(pp0Var);
            }
            if (sb9Var == null) {
                this.n = null;
                return;
            }
            hah hahVar = new hah(sb9Var);
            this.n = hahVar;
            hahVar.addUpdateListener(this);
            this.f.addAnimation(this.n);
            return;
        }
        if (t == kb9.j) {
            pp0<Float, Float> pp0Var2 = this.o;
            if (pp0Var2 != null) {
                pp0Var2.setValueCallback(sb9Var);
                return;
            }
            hah hahVar2 = new hah(sb9Var);
            this.o = hahVar2;
            hahVar2.addUpdateListener(this);
            this.f.addAnimation(this.o);
            return;
        }
        if (t == kb9.e && (ek4Var5 = this.q) != null) {
            ek4Var5.setColorCallback(sb9Var);
            return;
        }
        if (t == kb9.G && (ek4Var4 = this.q) != null) {
            ek4Var4.setOpacityCallback(sb9Var);
            return;
        }
        if (t == kb9.H && (ek4Var3 = this.q) != null) {
            ek4Var3.setDirectionCallback(sb9Var);
            return;
        }
        if (t == kb9.I && (ek4Var2 = this.q) != null) {
            ek4Var2.setDistanceCallback(sb9Var);
        } else {
            if (t != kb9.J || (ek4Var = this.q) == null) {
                return;
            }
            ek4Var.setRadiusCallback(sb9Var);
        }
    }

    @Override // defpackage.mj4
    public void draw(Canvas canvas, Matrix matrix, int i) {
        ig8.beginSection("StrokeContent#draw");
        if (h9h.hasZeroScaleAxis(matrix)) {
            ig8.endSection("StrokeContent#draw");
            return;
        }
        this.i.setAlpha(pfa.clamp((int) ((((i / 255.0f) * ((iv7) this.k).getIntValue()) / 100.0f) * 255.0f), 0, 255));
        this.i.setStrokeWidth(((xs5) this.j).getFloatValue() * h9h.getScale(matrix));
        if (this.i.getStrokeWidth() <= 0.0f) {
            ig8.endSection("StrokeContent#draw");
            return;
        }
        applyDashPatternIfNeeded(matrix);
        pp0<ColorFilter, ColorFilter> pp0Var = this.n;
        if (pp0Var != null) {
            this.i.setColorFilter(pp0Var.getValue());
        }
        pp0<Float, Float> pp0Var2 = this.o;
        if (pp0Var2 != null) {
            float fFloatValue = pp0Var2.getValue().floatValue();
            if (fFloatValue == 0.0f) {
                this.i.setMaskFilter(null);
            } else if (fFloatValue != this.p) {
                this.i.setMaskFilter(this.f.getBlurMaskFilter(fFloatValue));
            }
            this.p = fFloatValue;
        }
        ek4 ek4Var = this.q;
        if (ek4Var != null) {
            ek4Var.applyTo(this.i);
        }
        for (int i2 = 0; i2 < this.g.size(); i2++) {
            b bVar = this.g.get(i2);
            if (bVar.b != null) {
                applyTrimPath(canvas, bVar, matrix);
            } else {
                ig8.beginSection("StrokeContent#buildPath");
                this.b.reset();
                for (int size = bVar.a.size() - 1; size >= 0; size--) {
                    this.b.addPath(((z1c) bVar.a.get(size)).getPath(), matrix);
                }
                ig8.endSection("StrokeContent#buildPath");
                ig8.beginSection("StrokeContent#drawPath");
                canvas.drawPath(this.b, this.i);
                ig8.endSection("StrokeContent#drawPath");
            }
        }
        ig8.endSection("StrokeContent#draw");
    }

    @Override // defpackage.mj4
    public void getBounds(RectF rectF, Matrix matrix, boolean z) {
        ig8.beginSection("StrokeContent#getBounds");
        this.b.reset();
        for (int i = 0; i < this.g.size(); i++) {
            b bVar = this.g.get(i);
            for (int i2 = 0; i2 < bVar.a.size(); i2++) {
                this.b.addPath(((z1c) bVar.a.get(i2)).getPath(), matrix);
            }
        }
        this.b.computeBounds(this.d, false);
        float floatValue = ((xs5) this.j).getFloatValue();
        RectF rectF2 = this.d;
        float f = floatValue / 2.0f;
        rectF2.set(rectF2.left - f, rectF2.top - f, rectF2.right + f, rectF2.bottom + f);
        rectF.set(this.d);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
        ig8.endSection("StrokeContent#getBounds");
    }

    @Override // pp0.b
    public void onValueChanged() {
        this.e.invalidateSelf();
    }

    @Override // defpackage.oe8
    public void resolveKeyPath(ne8 ne8Var, int i, List<ne8> list, ne8 ne8Var2) {
        pfa.resolveKeyPath(ne8Var, i, list, ne8Var2, this);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0055  */
    /* JADX WARN: Code duplicated, block: B:23:0x0059 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x005b  */
    /* JADX WARN: Code duplicated, block: B:37:0x0069 A[SYNTHETIC] */
    @Override // defpackage.ev2
    public void setContents(List<ev2> list, List<ev2> list2) {
        isg isgVar = null;
        for (int size = list.size() - 1; size >= 0; size--) {
            ev2 ev2Var = list.get(size);
            if (ev2Var instanceof isg) {
                isg isgVar2 = (isg) ev2Var;
                if (isgVar2.b() == fqe.a.INDIVIDUALLY) {
                    isgVar = isgVar2;
                }
            }
        }
        if (isgVar != null) {
            isgVar.a(this);
        }
        b bVar = null;
        for (int size2 = list2.size() - 1; size2 >= 0; size2--) {
            ev2 ev2Var2 = list2.get(size2);
            if (ev2Var2 instanceof isg) {
                isg isgVar3 = (isg) ev2Var2;
                if (isgVar3.b() == fqe.a.INDIVIDUALLY) {
                    if (bVar != null) {
                        this.g.add(bVar);
                    }
                    bVar = new b(isgVar3);
                    isgVar3.a(this);
                } else if (!(ev2Var2 instanceof z1c)) {
                    if (bVar == null) {
                        bVar = new b(isgVar);
                    }
                    bVar.a.add((z1c) ev2Var2);
                }
            } else if (!(ev2Var2 instanceof z1c)) {
                if (bVar == null) {
                    bVar = new b(isgVar);
                }
                bVar.a.add((z1c) ev2Var2);
            }
        }
        if (bVar != null) {
            this.g.add(bVar);
        }
    }
}
