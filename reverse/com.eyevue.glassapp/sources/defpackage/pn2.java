package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class pn2 extends rp0 {

    @l1b
    public pp0<Float, Float> H;
    public final List<rp0> I;
    public final RectF J;
    public final RectF K;
    public final Paint L;

    @l1b
    public Boolean M;

    @l1b
    public Boolean N;
    public boolean O;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[yh8.b.values().length];
            a = iArr;
            try {
                iArr[yh8.b.ADD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[yh8.b.INVERT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public pn2(xa9 xa9Var, yh8 yh8Var, List<yh8> list, s99 s99Var) {
        int i;
        rp0 rp0Var;
        super(xa9Var, yh8Var);
        this.I = new ArrayList();
        this.J = new RectF();
        this.K = new RectF();
        this.L = new Paint();
        this.O = true;
        uw uwVarQ = yh8Var.q();
        if (uwVarQ != null) {
            pp0<Float, Float> pp0VarCreateAnimation = uwVarQ.createAnimation();
            this.H = pp0VarCreateAnimation;
            addAnimation(pp0VarCreateAnimation);
            this.H.addUpdateListener(this);
        } else {
            this.H = null;
        }
        q89 q89Var = new q89(s99Var.getLayers().size());
        int size = list.size() - 1;
        rp0 rp0Var2 = null;
        while (true) {
            if (size < 0) {
                break;
            }
            yh8 yh8Var2 = list.get(size);
            rp0 rp0VarB = rp0.b(this, yh8Var2, xa9Var, s99Var);
            if (rp0VarB != null) {
                q89Var.put(rp0VarB.c().getId(), rp0VarB);
                if (rp0Var2 != null) {
                    rp0Var2.g(rp0VarB);
                    rp0Var2 = null;
                } else {
                    this.I.add(0, rp0VarB);
                    int i2 = a.a[yh8Var2.d().ordinal()];
                    if (i2 == 1 || i2 == 2) {
                        rp0Var2 = rp0VarB;
                    }
                }
            }
            size--;
        }
        for (i = 0; i < q89Var.size(); i++) {
            rp0 rp0Var3 = (rp0) q89Var.get(q89Var.keyAt(i));
            if (rp0Var3 != null && (rp0Var = (rp0) q89Var.get(rp0Var3.c().f())) != null) {
                rp0Var3.h(rp0Var);
            }
        }
    }

    @Override // defpackage.rp0, defpackage.oe8
    public <T> void addValueCallback(T t, @l1b sb9<T> sb9Var) {
        super.addValueCallback(t, sb9Var);
        if (t == kb9.E) {
            if (sb9Var == null) {
                pp0<Float, Float> pp0Var = this.H;
                if (pp0Var != null) {
                    pp0Var.setValueCallback(null);
                    return;
                }
                return;
            }
            hah hahVar = new hah(sb9Var);
            this.H = hahVar;
            hahVar.addUpdateListener(this);
            addAnimation(this.H);
        }
    }

    @Override // defpackage.rp0
    public void drawLayer(Canvas canvas, Matrix matrix, int i) {
        ig8.beginSection("CompositionLayer#draw");
        this.K.set(0.0f, 0.0f, this.q.h(), this.q.g());
        matrix.mapRect(this.K);
        boolean z = this.p.isApplyingOpacityToLayersEnabled() && this.I.size() > 1 && i != 255;
        if (z) {
            this.L.setAlpha(i);
            h9h.saveLayerCompat(canvas, this.K, this.L);
        } else {
            canvas.save();
        }
        if (z) {
            i = 255;
        }
        for (int size = this.I.size() - 1; size >= 0; size--) {
            if (((this.O || !"__container".equals(this.q.e())) && !this.K.isEmpty()) ? canvas.clipRect(this.K) : true) {
                this.I.get(size).draw(canvas, matrix, i);
            }
        }
        canvas.restore();
        ig8.endSection("CompositionLayer#draw");
    }

    @Override // defpackage.rp0
    public void f(ne8 ne8Var, int i, List<ne8> list, ne8 ne8Var2) {
        for (int i2 = 0; i2 < this.I.size(); i2++) {
            this.I.get(i2).resolveKeyPath(ne8Var, i, list, ne8Var2);
        }
    }

    @Override // defpackage.rp0, defpackage.mj4
    public void getBounds(RectF rectF, Matrix matrix, boolean z) {
        super.getBounds(rectF, matrix, z);
        for (int size = this.I.size() - 1; size >= 0; size--) {
            this.J.set(0.0f, 0.0f, 0.0f, 0.0f);
            this.I.get(size).getBounds(this.J, this.o, true);
            rectF.union(this.J);
        }
    }

    public boolean hasMasks() {
        if (this.N == null) {
            for (int size = this.I.size() - 1; size >= 0; size--) {
                rp0 rp0Var = this.I.get(size);
                if (rp0Var instanceof xpe) {
                    if (rp0Var.d()) {
                        this.N = Boolean.TRUE;
                        return true;
                    }
                } else if ((rp0Var instanceof pn2) && ((pn2) rp0Var).hasMasks()) {
                    this.N = Boolean.TRUE;
                    return true;
                }
            }
            this.N = Boolean.FALSE;
        }
        return this.N.booleanValue();
    }

    public boolean hasMatte() {
        if (this.M == null) {
            if (e()) {
                this.M = Boolean.TRUE;
                return true;
            }
            for (int size = this.I.size() - 1; size >= 0; size--) {
                if (this.I.get(size).e()) {
                    this.M = Boolean.TRUE;
                    return true;
                }
            }
            this.M = Boolean.FALSE;
        }
        return this.M.booleanValue();
    }

    public void setClipToCompositionBounds(boolean z) {
        this.O = z;
    }

    @Override // defpackage.rp0
    public void setOutlineMasksAndMattes(boolean z) {
        super.setOutlineMasksAndMattes(z);
        Iterator<rp0> it = this.I.iterator();
        while (it.hasNext()) {
            it.next().setOutlineMasksAndMattes(z);
        }
    }

    @Override // defpackage.rp0
    public void setProgress(@it5(from = 0.0d, to = 1.0d) float f) {
        super.setProgress(f);
        if (this.H != null) {
            f = ((this.H.getValue().floatValue() * this.q.a().getFrameRate()) - this.q.a().getStartFrame()) / (this.p.getComposition().getDurationFrames() + 0.01f);
        }
        if (this.H == null) {
            f -= this.q.n();
        }
        if (this.q.r() != 0.0f && !"__container".equals(this.q.e())) {
            f /= this.q.r();
        }
        for (int size = this.I.size() - 1; size >= 0; size--) {
            this.I.get(size).setProgress(f);
        }
    }
}
