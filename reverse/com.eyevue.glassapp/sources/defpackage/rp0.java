package defpackage;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.os.Build;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class rp0 implements mj4, pp0.b, oe8 {
    public static final int D = 2;
    public static final int E = 16;
    public static final int F = 1;
    public static final int G = 19;

    @l1b
    public Paint A;
    public float B;

    @l1b
    public BlurMaskFilter C;
    public final Path a = new Path();
    public final Matrix b = new Matrix();
    public final Matrix c = new Matrix();
    public final Paint d = new pg8(1);
    public final Paint e;
    public final Paint f;
    public final Paint g;
    public final Paint h;
    public final RectF i;
    public final RectF j;
    public final RectF k;
    public final RectF l;
    public final RectF m;
    public final String n;
    public final Matrix o;
    public final xa9 p;
    public final yh8 q;

    @l1b
    public ai9 r;

    @l1b
    public xs5 s;

    @l1b
    public rp0 t;

    @l1b
    public rp0 u;
    public List<rp0> v;
    public final List<pp0<?, ?>> w;
    public final fng x;
    public boolean y;
    public boolean z;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[wh9.a.values().length];
            b = iArr;
            try {
                iArr[wh9.a.MASK_MODE_NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[wh9.a.MASK_MODE_SUBTRACT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[wh9.a.MASK_MODE_INTERSECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                b[wh9.a.MASK_MODE_ADD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[yh8.a.values().length];
            a = iArr2;
            try {
                iArr2[yh8.a.SHAPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[yh8.a.PRE_COMP.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[yh8.a.SOLID.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[yh8.a.IMAGE.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[yh8.a.NULL.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[yh8.a.TEXT.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[yh8.a.UNKNOWN.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    public rp0(xa9 xa9Var, yh8 yh8Var) {
        PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
        this.e = new pg8(1, mode);
        PorterDuff.Mode mode2 = PorterDuff.Mode.DST_OUT;
        this.f = new pg8(1, mode2);
        pg8 pg8Var = new pg8(1);
        this.g = pg8Var;
        this.h = new pg8(PorterDuff.Mode.CLEAR);
        this.i = new RectF();
        this.j = new RectF();
        this.k = new RectF();
        this.l = new RectF();
        this.m = new RectF();
        this.o = new Matrix();
        this.w = new ArrayList();
        this.y = true;
        this.B = 0.0f;
        this.p = xa9Var;
        this.q = yh8Var;
        this.n = yh8Var.e() + "#draw";
        if (yh8Var.d() == yh8.b.INVERT) {
            pg8Var.setXfermode(new PorterDuffXfermode(mode2));
        } else {
            pg8Var.setXfermode(new PorterDuffXfermode(mode));
        }
        fng fngVarCreateAnimation = yh8Var.s().createAnimation();
        this.x = fngVarCreateAnimation;
        fngVarCreateAnimation.addListener(this);
        if (yh8Var.c() != null && !yh8Var.c().isEmpty()) {
            ai9 ai9Var = new ai9(yh8Var.c());
            this.r = ai9Var;
            Iterator<pp0<qpe, Path>> it = ai9Var.getMaskAnimations().iterator();
            while (it.hasNext()) {
                it.next().addUpdateListener(this);
            }
            for (pp0<Integer, Integer> pp0Var : this.r.getOpacityAnimations()) {
                addAnimation(pp0Var);
                pp0Var.addUpdateListener(this);
            }
        }
        setupInOutAnimations();
    }

    private void applyAddMask(Canvas canvas, Matrix matrix, pp0<qpe, Path> pp0Var, pp0<Integer, Integer> pp0Var2) {
        this.a.set(pp0Var.getValue());
        this.a.transform(matrix);
        this.d.setAlpha((int) (pp0Var2.getValue().intValue() * 2.55f));
        canvas.drawPath(this.a, this.d);
    }

    private void applyIntersectMask(Canvas canvas, Matrix matrix, pp0<qpe, Path> pp0Var, pp0<Integer, Integer> pp0Var2) {
        h9h.saveLayerCompat(canvas, this.i, this.e);
        this.a.set(pp0Var.getValue());
        this.a.transform(matrix);
        this.d.setAlpha((int) (pp0Var2.getValue().intValue() * 2.55f));
        canvas.drawPath(this.a, this.d);
        canvas.restore();
    }

    private void applyInvertedAddMask(Canvas canvas, Matrix matrix, pp0<qpe, Path> pp0Var, pp0<Integer, Integer> pp0Var2) {
        h9h.saveLayerCompat(canvas, this.i, this.d);
        canvas.drawRect(this.i, this.d);
        this.a.set(pp0Var.getValue());
        this.a.transform(matrix);
        this.d.setAlpha((int) (pp0Var2.getValue().intValue() * 2.55f));
        canvas.drawPath(this.a, this.f);
        canvas.restore();
    }

    private void applyInvertedIntersectMask(Canvas canvas, Matrix matrix, pp0<qpe, Path> pp0Var, pp0<Integer, Integer> pp0Var2) {
        h9h.saveLayerCompat(canvas, this.i, this.e);
        canvas.drawRect(this.i, this.d);
        this.f.setAlpha((int) (pp0Var2.getValue().intValue() * 2.55f));
        this.a.set(pp0Var.getValue());
        this.a.transform(matrix);
        canvas.drawPath(this.a, this.f);
        canvas.restore();
    }

    private void applyInvertedSubtractMask(Canvas canvas, Matrix matrix, pp0<qpe, Path> pp0Var, pp0<Integer, Integer> pp0Var2) {
        h9h.saveLayerCompat(canvas, this.i, this.f);
        canvas.drawRect(this.i, this.d);
        this.f.setAlpha((int) (pp0Var2.getValue().intValue() * 2.55f));
        this.a.set(pp0Var.getValue());
        this.a.transform(matrix);
        canvas.drawPath(this.a, this.f);
        canvas.restore();
    }

    private void applyMasks(Canvas canvas, Matrix matrix) {
        ig8.beginSection("Layer#saveLayer");
        h9h.saveLayerCompat(canvas, this.i, this.e, 19);
        if (Build.VERSION.SDK_INT < 28) {
            clearCanvas(canvas);
        }
        ig8.endSection("Layer#saveLayer");
        for (int i = 0; i < this.r.getMasks().size(); i++) {
            wh9 wh9Var = this.r.getMasks().get(i);
            pp0<qpe, Path> pp0Var = this.r.getMaskAnimations().get(i);
            pp0<Integer, Integer> pp0Var2 = this.r.getOpacityAnimations().get(i);
            int i2 = a.b[wh9Var.getMaskMode().ordinal()];
            if (i2 != 1) {
                if (i2 == 2) {
                    if (i == 0) {
                        this.d.setColor(-16777216);
                        this.d.setAlpha(255);
                        canvas.drawRect(this.i, this.d);
                    }
                    if (wh9Var.isInverted()) {
                        applyInvertedSubtractMask(canvas, matrix, pp0Var, pp0Var2);
                    } else {
                        applySubtractMask(canvas, matrix, pp0Var);
                    }
                } else if (i2 != 3) {
                    if (i2 == 4) {
                        if (wh9Var.isInverted()) {
                            applyInvertedAddMask(canvas, matrix, pp0Var, pp0Var2);
                        } else {
                            applyAddMask(canvas, matrix, pp0Var, pp0Var2);
                        }
                    }
                } else if (wh9Var.isInverted()) {
                    applyInvertedIntersectMask(canvas, matrix, pp0Var, pp0Var2);
                } else {
                    applyIntersectMask(canvas, matrix, pp0Var, pp0Var2);
                }
            } else if (areAllMasksNone()) {
                this.d.setAlpha(255);
                canvas.drawRect(this.i, this.d);
            }
        }
        ig8.beginSection("Layer#restoreLayer");
        canvas.restore();
        ig8.endSection("Layer#restoreLayer");
    }

    private void applySubtractMask(Canvas canvas, Matrix matrix, pp0<qpe, Path> pp0Var) {
        this.a.set(pp0Var.getValue());
        this.a.transform(matrix);
        canvas.drawPath(this.a, this.f);
    }

    private boolean areAllMasksNone() {
        if (this.r.getMaskAnimations().isEmpty()) {
            return false;
        }
        for (int i = 0; i < this.r.getMasks().size(); i++) {
            if (this.r.getMasks().get(i).getMaskMode() != wh9.a.MASK_MODE_NONE) {
                return false;
            }
        }
        return true;
    }

    @l1b
    public static rp0 b(pn2 pn2Var, yh8 yh8Var, xa9 xa9Var, s99 s99Var) {
        switch (a.a[yh8Var.getLayerType().ordinal()]) {
            case 1:
                return new xpe(xa9Var, yh8Var, pn2Var);
            case 2:
                return new pn2(xa9Var, yh8Var, s99Var.getPrecomps(yh8Var.i()), s99Var);
            case 3:
                return new q8f(xa9Var, yh8Var);
            case 4:
                return new pi7(xa9Var, yh8Var);
            case 5:
                return new c1b(xa9Var, yh8Var);
            case 6:
                return new x4g(xa9Var, yh8Var);
            default:
                v59.warning("Unknown layer type " + yh8Var.getLayerType());
                return null;
        }
    }

    private void buildParentLayerListIfNeeded() {
        if (this.v != null) {
            return;
        }
        if (this.u == null) {
            this.v = Collections.emptyList();
            return;
        }
        this.v = new ArrayList();
        for (rp0 rp0Var = this.u; rp0Var != null; rp0Var = rp0Var.u) {
            this.v.add(rp0Var);
        }
    }

    private void clearCanvas(Canvas canvas) {
        ig8.beginSection("Layer#clearLayer");
        RectF rectF = this.i;
        canvas.drawRect(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f, this.h);
        ig8.endSection("Layer#clearLayer");
    }

    private void intersectBoundsWithMask(RectF rectF, Matrix matrix) {
        this.k.set(0.0f, 0.0f, 0.0f, 0.0f);
        if (d()) {
            int size = this.r.getMasks().size();
            for (int i = 0; i < size; i++) {
                wh9 wh9Var = this.r.getMasks().get(i);
                Path value = this.r.getMaskAnimations().get(i).getValue();
                if (value != null) {
                    this.a.set(value);
                    this.a.transform(matrix);
                    int i2 = a.b[wh9Var.getMaskMode().ordinal()];
                    if (i2 == 1 || i2 == 2) {
                        return;
                    }
                    if ((i2 == 3 || i2 == 4) && wh9Var.isInverted()) {
                        return;
                    }
                    this.a.computeBounds(this.m, false);
                    if (i == 0) {
                        this.k.set(this.m);
                    } else {
                        RectF rectF2 = this.k;
                        rectF2.set(Math.min(rectF2.left, this.m.left), Math.min(this.k.top, this.m.top), Math.max(this.k.right, this.m.right), Math.max(this.k.bottom, this.m.bottom));
                    }
                }
            }
            if (rectF.intersect(this.k)) {
                return;
            }
            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
    }

    private void intersectBoundsWithMatte(RectF rectF, Matrix matrix) {
        if (e() && this.q.d() != yh8.b.INVERT) {
            this.l.set(0.0f, 0.0f, 0.0f, 0.0f);
            this.t.getBounds(this.l, matrix, true);
            if (rectF.intersect(this.l)) {
                return;
            }
            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
    }

    private void invalidateSelf() {
        this.p.invalidateSelf();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setupInOutAnimations$0() {
        setVisible(this.s.getFloatValue() == 1.0f);
    }

    private void recordRenderTime(float f) {
        this.p.getComposition().getPerformanceTracker().recordRenderTime(this.q.e(), f);
    }

    private void setVisible(boolean z) {
        if (z != this.y) {
            this.y = z;
            invalidateSelf();
        }
    }

    private void setupInOutAnimations() {
        if (this.q.b().isEmpty()) {
            setVisible(true);
            return;
        }
        xs5 xs5Var = new xs5(this.q.b());
        this.s = xs5Var;
        xs5Var.setIsDiscrete();
        this.s.addUpdateListener(new pp0.b() { // from class: qp0
            @Override // pp0.b
            public final void onValueChanged() {
                this.a.lambda$setupInOutAnimations$0();
            }
        });
        setVisible(this.s.getValue().floatValue() == 1.0f);
        addAnimation(this.s);
    }

    public void addAnimation(@l1b pp0<?, ?> pp0Var) {
        if (pp0Var == null) {
            return;
        }
        this.w.add(pp0Var);
    }

    @em1
    public <T> void addValueCallback(T t, @l1b sb9<T> sb9Var) {
        this.x.applyValueCallback(t, sb9Var);
    }

    public yh8 c() {
        return this.q;
    }

    public boolean d() {
        ai9 ai9Var = this.r;
        return (ai9Var == null || ai9Var.getMaskAnimations().isEmpty()) ? false : true;
    }

    @Override // defpackage.mj4
    public void draw(Canvas canvas, Matrix matrix, int i) {
        Paint paint;
        ig8.beginSection(this.n);
        if (!this.y || this.q.isHidden()) {
            ig8.endSection(this.n);
            return;
        }
        buildParentLayerListIfNeeded();
        ig8.beginSection("Layer#parentMatrix");
        this.b.reset();
        this.b.set(matrix);
        for (int size = this.v.size() - 1; size >= 0; size--) {
            this.b.preConcat(this.v.get(size).x.getMatrix());
        }
        ig8.endSection("Layer#parentMatrix");
        int iIntValue = (int) ((((i / 255.0f) * (this.x.getOpacity() == null ? 100 : this.x.getOpacity().getValue().intValue())) / 100.0f) * 255.0f);
        if (!e() && !d()) {
            this.b.preConcat(this.x.getMatrix());
            ig8.beginSection("Layer#drawLayer");
            drawLayer(canvas, this.b, iIntValue);
            ig8.endSection("Layer#drawLayer");
            recordRenderTime(ig8.endSection(this.n));
            return;
        }
        ig8.beginSection("Layer#computeBounds");
        getBounds(this.i, this.b, false);
        intersectBoundsWithMatte(this.i, matrix);
        this.b.preConcat(this.x.getMatrix());
        intersectBoundsWithMask(this.i, this.b);
        this.j.set(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight());
        canvas.getMatrix(this.c);
        if (!this.c.isIdentity()) {
            Matrix matrix2 = this.c;
            matrix2.invert(matrix2);
            this.c.mapRect(this.j);
        }
        if (!this.i.intersect(this.j)) {
            this.i.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
        ig8.endSection("Layer#computeBounds");
        if (this.i.width() >= 1.0f && this.i.height() >= 1.0f) {
            ig8.beginSection("Layer#saveLayer");
            this.d.setAlpha(255);
            h9h.saveLayerCompat(canvas, this.i, this.d);
            ig8.endSection("Layer#saveLayer");
            clearCanvas(canvas);
            ig8.beginSection("Layer#drawLayer");
            drawLayer(canvas, this.b, iIntValue);
            ig8.endSection("Layer#drawLayer");
            if (d()) {
                applyMasks(canvas, this.b);
            }
            if (e()) {
                ig8.beginSection("Layer#drawMatte");
                ig8.beginSection("Layer#saveLayer");
                h9h.saveLayerCompat(canvas, this.i, this.g, 19);
                ig8.endSection("Layer#saveLayer");
                clearCanvas(canvas);
                this.t.draw(canvas, matrix, iIntValue);
                ig8.beginSection("Layer#restoreLayer");
                canvas.restore();
                ig8.endSection("Layer#restoreLayer");
                ig8.endSection("Layer#drawMatte");
            }
            ig8.beginSection("Layer#restoreLayer");
            canvas.restore();
            ig8.endSection("Layer#restoreLayer");
        }
        if (this.z && (paint = this.A) != null) {
            paint.setStyle(Paint.Style.STROKE);
            this.A.setColor(-251901);
            this.A.setStrokeWidth(4.0f);
            canvas.drawRect(this.i, this.A);
            this.A.setStyle(Paint.Style.FILL);
            this.A.setColor(1357638635);
            canvas.drawRect(this.i, this.A);
        }
        recordRenderTime(ig8.endSection(this.n));
    }

    public abstract void drawLayer(Canvas canvas, Matrix matrix, int i);

    public boolean e() {
        return this.t != null;
    }

    public void f(ne8 ne8Var, int i, List<ne8> list, ne8 ne8Var2) {
    }

    public void g(@l1b rp0 rp0Var) {
        this.t = rp0Var;
    }

    @l1b
    public d81 getBlurEffect() {
        return this.q.getBlurEffect();
    }

    public BlurMaskFilter getBlurMaskFilter(float f) {
        if (this.B == f) {
            return this.C;
        }
        BlurMaskFilter blurMaskFilter = new BlurMaskFilter(f / 2.0f, BlurMaskFilter.Blur.NORMAL);
        this.C = blurMaskFilter;
        this.B = f;
        return blurMaskFilter;
    }

    @Override // defpackage.mj4
    @em1
    public void getBounds(RectF rectF, Matrix matrix, boolean z) {
        this.i.set(0.0f, 0.0f, 0.0f, 0.0f);
        buildParentLayerListIfNeeded();
        this.o.set(matrix);
        if (z) {
            List<rp0> list = this.v;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.o.preConcat(this.v.get(size).x.getMatrix());
                }
            } else {
                rp0 rp0Var = this.u;
                if (rp0Var != null) {
                    this.o.preConcat(rp0Var.x.getMatrix());
                }
            }
        }
        this.o.preConcat(this.x.getMatrix());
    }

    @l1b
    public ck4 getDropShadowEffect() {
        return this.q.getDropShadowEffect();
    }

    @Override // defpackage.ev2
    public String getName() {
        return this.q.e();
    }

    public void h(@l1b rp0 rp0Var) {
        this.u = rp0Var;
    }

    @Override // pp0.b
    public void onValueChanged() {
        invalidateSelf();
    }

    public void removeAnimation(pp0<?, ?> pp0Var) {
        this.w.remove(pp0Var);
    }

    @Override // defpackage.oe8
    public void resolveKeyPath(ne8 ne8Var, int i, List<ne8> list, ne8 ne8Var2) {
        rp0 rp0Var = this.t;
        if (rp0Var != null) {
            ne8 ne8VarAddKey = ne8Var2.addKey(rp0Var.getName());
            if (ne8Var.fullyResolvesTo(this.t.getName(), i)) {
                list.add(ne8VarAddKey.resolve(this.t));
            }
            if (ne8Var.propagateToChildren(getName(), i)) {
                this.t.f(ne8Var, ne8Var.incrementDepthBy(this.t.getName(), i) + i, list, ne8VarAddKey);
            }
        }
        if (ne8Var.matches(getName(), i)) {
            if (!"__container".equals(getName())) {
                ne8Var2 = ne8Var2.addKey(getName());
                if (ne8Var.fullyResolvesTo(getName(), i)) {
                    list.add(ne8Var2.resolve(this));
                }
            }
            if (ne8Var.propagateToChildren(getName(), i)) {
                f(ne8Var, i + ne8Var.incrementDepthBy(getName(), i), list, ne8Var2);
            }
        }
    }

    @Override // defpackage.ev2
    public void setContents(List<ev2> list, List<ev2> list2) {
    }

    public void setOutlineMasksAndMattes(boolean z) {
        if (z && this.A == null) {
            this.A = new pg8();
        }
        this.z = z;
    }

    public void setProgress(@it5(from = 0.0d, to = 1.0d) float f) {
        this.x.setProgress(f);
        if (this.r != null) {
            for (int i = 0; i < this.r.getMaskAnimations().size(); i++) {
                this.r.getMaskAnimations().get(i).setProgress(f);
            }
        }
        xs5 xs5Var = this.s;
        if (xs5Var != null) {
            xs5Var.setProgress(f);
        }
        rp0 rp0Var = this.t;
        if (rp0Var != null) {
            rp0Var.setProgress(f);
        }
        for (int i2 = 0; i2 < this.w.size(); i2++) {
            this.w.get(i2).setProgress(f);
        }
    }
}
