package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class mv2 implements mj4, z1c, pp0.b, oe8 {
    public final Paint a;
    public final RectF b;
    public final Matrix c;
    public final Path d;
    public final RectF e;
    public final String f;
    public final boolean g;
    public final List<ev2> h;
    public final xa9 i;

    @l1b
    public List<z1c> j;

    @l1b
    public fng k;

    public mv2(xa9 xa9Var, rp0 rp0Var, upe upeVar) {
        this(xa9Var, rp0Var, upeVar.getName(), upeVar.isHidden(), contentsFromModels(xa9Var, rp0Var, upeVar.getItems()), a(upeVar.getItems()));
    }

    @l1b
    public static hx a(List<nw2> list) {
        for (int i = 0; i < list.size(); i++) {
            nw2 nw2Var = list.get(i);
            if (nw2Var instanceof hx) {
                return (hx) nw2Var;
            }
        }
        return null;
    }

    private static List<ev2> contentsFromModels(xa9 xa9Var, rp0 rp0Var, List<nw2> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            ev2 content = list.get(i).toContent(xa9Var, rp0Var);
            if (content != null) {
                arrayList.add(content);
            }
        }
        return arrayList;
    }

    private boolean hasTwoOrMoreDrawableContent() {
        int i = 0;
        for (int i2 = 0; i2 < this.h.size(); i2++) {
            if ((this.h.get(i2) instanceof mj4) && (i = i + 1) >= 2) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.oe8
    public <T> void addValueCallback(T t, @l1b sb9<T> sb9Var) {
        fng fngVar = this.k;
        if (fngVar != null) {
            fngVar.applyValueCallback(t, sb9Var);
        }
    }

    public List<z1c> b() {
        if (this.j == null) {
            this.j = new ArrayList();
            for (int i = 0; i < this.h.size(); i++) {
                ev2 ev2Var = this.h.get(i);
                if (ev2Var instanceof z1c) {
                    this.j.add((z1c) ev2Var);
                }
            }
        }
        return this.j;
    }

    public Matrix c() {
        fng fngVar = this.k;
        if (fngVar != null) {
            return fngVar.getMatrix();
        }
        this.c.reset();
        return this.c;
    }

    @Override // defpackage.mj4
    public void draw(Canvas canvas, Matrix matrix, int i) {
        if (this.g) {
            return;
        }
        this.c.set(matrix);
        fng fngVar = this.k;
        if (fngVar != null) {
            this.c.preConcat(fngVar.getMatrix());
            i = (int) (((((this.k.getOpacity() == null ? 100 : this.k.getOpacity().getValue().intValue()) / 100.0f) * i) / 255.0f) * 255.0f);
        }
        boolean z = this.i.isApplyingOpacityToLayersEnabled() && hasTwoOrMoreDrawableContent() && i != 255;
        if (z) {
            this.b.set(0.0f, 0.0f, 0.0f, 0.0f);
            getBounds(this.b, this.c, true);
            this.a.setAlpha(i);
            h9h.saveLayerCompat(canvas, this.b, this.a);
        }
        if (z) {
            i = 255;
        }
        for (int size = this.h.size() - 1; size >= 0; size--) {
            ev2 ev2Var = this.h.get(size);
            if (ev2Var instanceof mj4) {
                ((mj4) ev2Var).draw(canvas, this.c, i);
            }
        }
        if (z) {
            canvas.restore();
        }
    }

    @Override // defpackage.mj4
    public void getBounds(RectF rectF, Matrix matrix, boolean z) {
        this.c.set(matrix);
        fng fngVar = this.k;
        if (fngVar != null) {
            this.c.preConcat(fngVar.getMatrix());
        }
        this.e.set(0.0f, 0.0f, 0.0f, 0.0f);
        for (int size = this.h.size() - 1; size >= 0; size--) {
            ev2 ev2Var = this.h.get(size);
            if (ev2Var instanceof mj4) {
                ((mj4) ev2Var).getBounds(this.e, this.c, z);
                rectF.union(this.e);
            }
        }
    }

    @Override // defpackage.ev2
    public String getName() {
        return this.f;
    }

    @Override // defpackage.z1c
    public Path getPath() {
        this.c.reset();
        fng fngVar = this.k;
        if (fngVar != null) {
            this.c.set(fngVar.getMatrix());
        }
        this.d.reset();
        if (this.g) {
            return this.d;
        }
        for (int size = this.h.size() - 1; size >= 0; size--) {
            ev2 ev2Var = this.h.get(size);
            if (ev2Var instanceof z1c) {
                this.d.addPath(((z1c) ev2Var).getPath(), this.c);
            }
        }
        return this.d;
    }

    @Override // pp0.b
    public void onValueChanged() {
        this.i.invalidateSelf();
    }

    @Override // defpackage.oe8
    public void resolveKeyPath(ne8 ne8Var, int i, List<ne8> list, ne8 ne8Var2) {
        if (ne8Var.matches(getName(), i) || "__container".equals(getName())) {
            if (!"__container".equals(getName())) {
                ne8Var2 = ne8Var2.addKey(getName());
                if (ne8Var.fullyResolvesTo(getName(), i)) {
                    list.add(ne8Var2.resolve(this));
                }
            }
            if (ne8Var.propagateToChildren(getName(), i)) {
                int iIncrementDepthBy = i + ne8Var.incrementDepthBy(getName(), i);
                for (int i2 = 0; i2 < this.h.size(); i2++) {
                    ev2 ev2Var = this.h.get(i2);
                    if (ev2Var instanceof oe8) {
                        ((oe8) ev2Var).resolveKeyPath(ne8Var, iIncrementDepthBy, list, ne8Var2);
                    }
                }
            }
        }
    }

    @Override // defpackage.ev2
    public void setContents(List<ev2> list, List<ev2> list2) {
        ArrayList arrayList = new ArrayList(list.size() + this.h.size());
        arrayList.addAll(list);
        for (int size = this.h.size() - 1; size >= 0; size--) {
            ev2 ev2Var = this.h.get(size);
            ev2Var.setContents(arrayList, this.h.subList(0, size));
            arrayList.add(ev2Var);
        }
    }

    public mv2(xa9 xa9Var, rp0 rp0Var, String str, boolean z, List<ev2> list, @l1b hx hxVar) {
        this.a = new pg8();
        this.b = new RectF();
        this.c = new Matrix();
        this.d = new Path();
        this.e = new RectF();
        this.f = str;
        this.i = xa9Var;
        this.g = z;
        this.h = list;
        if (hxVar != null) {
            fng fngVarCreateAnimation = hxVar.createAnimation();
            this.k = fngVarCreateAnimation;
            fngVarCreateAnimation.addAnimationsToLayer(rp0Var);
            this.k.addListener(this);
        }
        ArrayList arrayList = new ArrayList();
        for (int size = list.size() - 1; size >= 0; size--) {
            ev2 ev2Var = list.get(size);
            if (ev2Var instanceof sy6) {
                arrayList.add((sy6) ev2Var);
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            ((sy6) arrayList.get(size2)).absorbContent(list.listIterator(list.size()));
        }
    }
}
