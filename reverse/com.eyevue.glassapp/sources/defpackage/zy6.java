package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nVector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Vector.kt\nandroidx/compose/ui/graphics/vector/GroupComponent\n+ 2 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n+ 3 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,651:1\n696#2:652\n702#2:653\n272#3,8:654\n280#3:663\n282#3,4:670\n1#4:662\n33#5,6:664\n33#5,6:674\n*S KotlinDebug\n*F\n+ 1 Vector.kt\nandroidx/compose/ui/graphics/vector/GroupComponent\n*L\n410#1:652\n411#1:653\n609#1:654,8\n609#1:663\n609#1:670,4\n616#1:664,6\n626#1:674,6\n*E\n"})
public final class zy6 extends y9h {
    public static final int u = 8;

    @k1b
    public float[] c;

    @dza
    public final List<y9h> d;
    public boolean e;
    public long f;

    @dza
    public List<? extends r2c> g;
    public boolean h;

    @k1b
    public w1c i;

    @k1b
    public gm6<? super y9h, u1h> j;

    @dza
    public final gm6<y9h, u1h> k;

    @dza
    public String l;
    public float m;
    public float n;
    public float o;
    public float p;
    public float q;
    public float r;
    public float s;
    public boolean t;

    public static final class a extends ah8 implements gm6<y9h, u1h> {
        public a() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(y9h y9hVar) {
            invoke2(y9hVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza y9h y9hVar) {
            zy6.this.markTintForVNode(y9hVar);
            gm6<y9h, u1h> invalidateListener$ui_release = zy6.this.getInvalidateListener$ui_release();
            if (invalidateListener$ui_release != null) {
                invalidateListener$ui_release.invoke(y9hVar);
            }
        }
    }

    public zy6() {
        super(null);
        this.d = new ArrayList();
        this.e = true;
        this.f = e92.b.m1620getUnspecified0d7_KjU();
        this.g = nbh.getEmptyPath();
        this.h = true;
        this.k = new a();
        this.l = "";
        this.p = 1.0f;
        this.q = 1.0f;
        this.t = true;
    }

    private final boolean getWillClipPath() {
        return !this.g.isEmpty();
    }

    private final void markNotTintable() {
        this.e = false;
        this.f = e92.b.m1620getUnspecified0d7_KjU();
    }

    private final void markTintForBrush(qc1 qc1Var) {
        if (this.e && qc1Var != null) {
            if (qc1Var instanceof p8f) {
                m6355markTintForColor8_81llA(((p8f) qc1Var).m3828getValue0d7_KjU());
            } else {
                markNotTintable();
            }
        }
    }

    /* JADX INFO: renamed from: markTintForColor-8_81llA, reason: not valid java name */
    private final void m6355markTintForColor8_81llA(long j) {
        if (this.e && j != 16) {
            long j2 = this.f;
            if (j2 == 16) {
                this.f = j;
            } else {
                if (nbh.m3385rgbEqualOWjLjI(j2, j)) {
                    return;
                }
                markNotTintable();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void markTintForVNode(y9h y9hVar) {
        if (y9hVar instanceof y1c) {
            y1c y1cVar = (y1c) y9hVar;
            markTintForBrush(y1cVar.getFill());
            markTintForBrush(y1cVar.getStroke());
        } else if (y9hVar instanceof zy6) {
            zy6 zy6Var = (zy6) y9hVar;
            if (zy6Var.e && this.e) {
                m6355markTintForColor8_81llA(zy6Var.f);
            } else {
                markNotTintable();
            }
        }
    }

    private final void updateClipPath() {
        if (getWillClipPath()) {
            w1c w1cVarPath = this.i;
            if (w1cVarPath == null) {
                w1cVarPath = hu.Path();
                this.i = w1cVarPath;
            }
            z2c.toPath(this.g, w1cVarPath);
        }
    }

    private final void updateMatrix() {
        float[] fArrM3439constructorimpl$default = this.c;
        if (fArrM3439constructorimpl$default == null) {
            fArrM3439constructorimpl$default = nq9.m3439constructorimpl$default(null, 1, null);
            this.c = fArrM3439constructorimpl$default;
        } else {
            nq9.m3448resetimpl(fArrM3439constructorimpl$default);
        }
        nq9.m3459translateimpl$default(fArrM3439constructorimpl$default, this.n + this.r, this.o + this.s, 0.0f, 4, null);
        nq9.m3451rotateZimpl(fArrM3439constructorimpl$default, this.m);
        nq9.m3452scaleimpl(fArrM3439constructorimpl$default, this.p, this.q, 1.0f);
        nq9.m3459translateimpl$default(fArrM3439constructorimpl$default, -this.n, -this.o, 0.0f, 4, null);
    }

    @Override // defpackage.y9h
    public void draw(@dza wh4 wh4Var) {
        if (this.t) {
            updateMatrix();
            this.t = false;
        }
        if (this.h) {
            updateClipPath();
            this.h = false;
        }
        ph4 drawContext = wh4Var.getDrawContext();
        long jMo3854getSizeNHjbRc = drawContext.mo3854getSizeNHjbRc();
        drawContext.getCanvas().save();
        try {
            hi4 transform = drawContext.getTransform();
            float[] fArr = this.c;
            if (fArr != null) {
                transform.mo2194transform58bKbWc(nq9.m3437boximpl(fArr).m3460unboximpl());
            }
            w1c w1cVar = this.i;
            if (getWillClipPath() && w1cVar != null) {
                hi4.m2184clipPathmtrdDE$default(transform, w1cVar, 0, 2, null);
            }
            List<y9h> list = this.d;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                list.get(i).draw(wh4Var);
            }
        } finally {
            drawContext.getCanvas().restore();
            drawContext.mo3855setSizeuvyYCjk(jMo3854getSizeNHjbRc);
        }
    }

    @dza
    public final List<r2c> getClipPathData() {
        return this.g;
    }

    @Override // defpackage.y9h
    @k1b
    public gm6<y9h, u1h> getInvalidateListener$ui_release() {
        return this.j;
    }

    @dza
    public final String getName() {
        return this.l;
    }

    public final int getNumChildren() {
        return this.d.size();
    }

    public final float getPivotX() {
        return this.n;
    }

    public final float getPivotY() {
        return this.o;
    }

    public final float getRotation() {
        return this.m;
    }

    public final float getScaleX() {
        return this.p;
    }

    public final float getScaleY() {
        return this.q;
    }

    /* JADX INFO: renamed from: getTintColor-0d7_KjU, reason: not valid java name */
    public final long m6356getTintColor0d7_KjU() {
        return this.f;
    }

    public final float getTranslationX() {
        return this.r;
    }

    public final float getTranslationY() {
        return this.s;
    }

    public final void insertAt(int i, @dza y9h y9hVar) {
        if (i < getNumChildren()) {
            this.d.set(i, y9hVar);
        } else {
            this.d.add(y9hVar);
        }
        markTintForVNode(y9hVar);
        y9hVar.setInvalidateListener$ui_release(this.k);
        invalidate();
    }

    public final boolean isTintable() {
        return this.e;
    }

    public final void move(int i, int i2, int i3) {
        int i4 = 0;
        if (i > i2) {
            while (i4 < i3) {
                y9h y9hVar = this.d.get(i);
                this.d.remove(i);
                this.d.add(i2, y9hVar);
                i2++;
                i4++;
            }
        } else {
            while (i4 < i3) {
                y9h y9hVar2 = this.d.get(i);
                this.d.remove(i);
                this.d.add(i2 - 1, y9hVar2);
                i4++;
            }
        }
        invalidate();
    }

    public final void remove(int i, int i2) {
        for (int i3 = 0; i3 < i2; i3++) {
            if (i < this.d.size()) {
                this.d.get(i).setInvalidateListener$ui_release(null);
                this.d.remove(i);
            }
        }
        invalidate();
    }

    public final void setClipPathData(@dza List<? extends r2c> list) {
        this.g = list;
        this.h = true;
        invalidate();
    }

    @Override // defpackage.y9h
    public void setInvalidateListener$ui_release(@k1b gm6<? super y9h, u1h> gm6Var) {
        this.j = gm6Var;
    }

    public final void setName(@dza String str) {
        this.l = str;
        invalidate();
    }

    public final void setPivotX(float f) {
        this.n = f;
        this.t = true;
        invalidate();
    }

    public final void setPivotY(float f) {
        this.o = f;
        this.t = true;
        invalidate();
    }

    public final void setRotation(float f) {
        this.m = f;
        this.t = true;
        invalidate();
    }

    public final void setScaleX(float f) {
        this.p = f;
        this.t = true;
        invalidate();
    }

    public final void setScaleY(float f) {
        this.q = f;
        this.t = true;
        invalidate();
    }

    public final void setTranslationX(float f) {
        this.r = f;
        this.t = true;
        invalidate();
    }

    public final void setTranslationY(float f) {
        this.s = f;
        this.t = true;
        invalidate();
    }

    @dza
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("VGroup: ");
        sb.append(this.l);
        List<y9h> list = this.d;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            y9h y9hVar = list.get(i);
            sb.append("\t");
            sb.append(y9hVar.toString());
            sb.append("\n");
        }
        return sb.toString();
    }
}
