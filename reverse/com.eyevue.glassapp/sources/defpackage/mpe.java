package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import com.google.android.material.R;

/* JADX INFO: loaded from: classes4.dex */
public class mpe {
    public static final r03 m = new sfd(0.5f);
    public u03 a;
    public u03 b;
    public u03 c;
    public u03 d;
    public r03 e;
    public r03 f;
    public r03 g;
    public r03 h;
    public eo4 i;
    public eo4 j;
    public eo4 k;
    public eo4 l;

    public static final class b {

        @kya
        public u03 a;

        @kya
        public u03 b;

        @kya
        public u03 c;

        @kya
        public u03 d;

        @kya
        public r03 e;

        @kya
        public r03 f;

        @kya
        public r03 g;

        @kya
        public r03 h;

        @kya
        public eo4 i;

        @kya
        public eo4 j;

        @kya
        public eo4 k;

        @kya
        public eo4 l;

        public b() {
            this.a = sp9.b();
            this.b = sp9.b();
            this.c = sp9.b();
            this.d = sp9.b();
            this.e = new s(0.0f);
            this.f = new s(0.0f);
            this.g = new s(0.0f);
            this.h = new s(0.0f);
            this.i = sp9.c();
            this.j = sp9.c();
            this.k = sp9.c();
            this.l = sp9.c();
        }

        private static float compatCornerTreatmentSize(u03 u03Var) {
            if (u03Var instanceof ntd) {
                return ((ntd) u03Var).a;
            }
            if (u03Var instanceof vd3) {
                return ((vd3) u03Var).a;
            }
            return -1.0f;
        }

        @kya
        public mpe build() {
            return new mpe(this);
        }

        @vn1
        @kya
        public b setAllCornerSizes(@kya r03 r03Var) {
            return setTopLeftCornerSize(r03Var).setTopRightCornerSize(r03Var).setBottomRightCornerSize(r03Var).setBottomLeftCornerSize(r03Var);
        }

        @vn1
        @kya
        public b setAllCorners(int i, @a64 float f) {
            return setAllCorners(sp9.a(i)).setAllCornerSizes(f);
        }

        @vn1
        @kya
        public b setAllEdges(@kya eo4 eo4Var) {
            return setLeftEdge(eo4Var).setTopEdge(eo4Var).setRightEdge(eo4Var).setBottomEdge(eo4Var);
        }

        @vn1
        @kya
        public b setBottomEdge(@kya eo4 eo4Var) {
            this.k = eo4Var;
            return this;
        }

        @vn1
        @kya
        public b setBottomLeftCorner(int i, @a64 float f) {
            return setBottomLeftCorner(sp9.a(i)).setBottomLeftCornerSize(f);
        }

        @vn1
        @kya
        public b setBottomLeftCornerSize(@a64 float f) {
            this.h = new s(f);
            return this;
        }

        @vn1
        @kya
        public b setBottomRightCorner(int i, @a64 float f) {
            return setBottomRightCorner(sp9.a(i)).setBottomRightCornerSize(f);
        }

        @vn1
        @kya
        public b setBottomRightCornerSize(@a64 float f) {
            this.g = new s(f);
            return this;
        }

        @vn1
        @kya
        public b setLeftEdge(@kya eo4 eo4Var) {
            this.l = eo4Var;
            return this;
        }

        @vn1
        @kya
        public b setRightEdge(@kya eo4 eo4Var) {
            this.j = eo4Var;
            return this;
        }

        @vn1
        @kya
        public b setTopEdge(@kya eo4 eo4Var) {
            this.i = eo4Var;
            return this;
        }

        @vn1
        @kya
        public b setTopLeftCorner(int i, @a64 float f) {
            return setTopLeftCorner(sp9.a(i)).setTopLeftCornerSize(f);
        }

        @vn1
        @kya
        public b setTopLeftCornerSize(@a64 float f) {
            this.e = new s(f);
            return this;
        }

        @vn1
        @kya
        public b setTopRightCorner(int i, @a64 float f) {
            return setTopRightCorner(sp9.a(i)).setTopRightCornerSize(f);
        }

        @vn1
        @kya
        public b setTopRightCornerSize(@a64 float f) {
            this.f = new s(f);
            return this;
        }

        @vn1
        @kya
        public b setBottomLeftCornerSize(@kya r03 r03Var) {
            this.h = r03Var;
            return this;
        }

        @vn1
        @kya
        public b setBottomRightCornerSize(@kya r03 r03Var) {
            this.g = r03Var;
            return this;
        }

        @vn1
        @kya
        public b setTopLeftCornerSize(@kya r03 r03Var) {
            this.e = r03Var;
            return this;
        }

        @vn1
        @kya
        public b setTopRightCornerSize(@kya r03 r03Var) {
            this.f = r03Var;
            return this;
        }

        @vn1
        @kya
        public b setAllCorners(@kya u03 u03Var) {
            return setTopLeftCorner(u03Var).setTopRightCorner(u03Var).setBottomRightCorner(u03Var).setBottomLeftCorner(u03Var);
        }

        @vn1
        @kya
        public b setBottomLeftCorner(int i, @kya r03 r03Var) {
            return setBottomLeftCorner(sp9.a(i)).setBottomLeftCornerSize(r03Var);
        }

        @vn1
        @kya
        public b setBottomRightCorner(int i, @kya r03 r03Var) {
            return setBottomRightCorner(sp9.a(i)).setBottomRightCornerSize(r03Var);
        }

        @vn1
        @kya
        public b setTopLeftCorner(int i, @kya r03 r03Var) {
            return setTopLeftCorner(sp9.a(i)).setTopLeftCornerSize(r03Var);
        }

        @vn1
        @kya
        public b setTopRightCorner(int i, @kya r03 r03Var) {
            return setTopRightCorner(sp9.a(i)).setTopRightCornerSize(r03Var);
        }

        @vn1
        @kya
        public b setAllCornerSizes(@a64 float f) {
            return setTopLeftCornerSize(f).setTopRightCornerSize(f).setBottomRightCornerSize(f).setBottomLeftCornerSize(f);
        }

        @vn1
        @kya
        public b setBottomLeftCorner(@kya u03 u03Var) {
            this.d = u03Var;
            float fCompatCornerTreatmentSize = compatCornerTreatmentSize(u03Var);
            if (fCompatCornerTreatmentSize != -1.0f) {
                setBottomLeftCornerSize(fCompatCornerTreatmentSize);
            }
            return this;
        }

        @vn1
        @kya
        public b setBottomRightCorner(@kya u03 u03Var) {
            this.c = u03Var;
            float fCompatCornerTreatmentSize = compatCornerTreatmentSize(u03Var);
            if (fCompatCornerTreatmentSize != -1.0f) {
                setBottomRightCornerSize(fCompatCornerTreatmentSize);
            }
            return this;
        }

        @vn1
        @kya
        public b setTopLeftCorner(@kya u03 u03Var) {
            this.a = u03Var;
            float fCompatCornerTreatmentSize = compatCornerTreatmentSize(u03Var);
            if (fCompatCornerTreatmentSize != -1.0f) {
                setTopLeftCornerSize(fCompatCornerTreatmentSize);
            }
            return this;
        }

        @vn1
        @kya
        public b setTopRightCorner(@kya u03 u03Var) {
            this.b = u03Var;
            float fCompatCornerTreatmentSize = compatCornerTreatmentSize(u03Var);
            if (fCompatCornerTreatmentSize != -1.0f) {
                setTopRightCornerSize(fCompatCornerTreatmentSize);
            }
            return this;
        }

        public b(@kya mpe mpeVar) {
            this.a = sp9.b();
            this.b = sp9.b();
            this.c = sp9.b();
            this.d = sp9.b();
            this.e = new s(0.0f);
            this.f = new s(0.0f);
            this.g = new s(0.0f);
            this.h = new s(0.0f);
            this.i = sp9.c();
            this.j = sp9.c();
            this.k = sp9.c();
            this.l = sp9.c();
            this.a = mpeVar.a;
            this.b = mpeVar.b;
            this.c = mpeVar.c;
            this.d = mpeVar.d;
            this.e = mpeVar.e;
            this.f = mpeVar.f;
            this.g = mpeVar.g;
            this.h = mpeVar.h;
            this.i = mpeVar.i;
            this.j = mpeVar.j;
            this.k = mpeVar.k;
            this.l = mpeVar.l;
        }
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public interface c {
        @kya
        r03 apply(@kya r03 r03Var);
    }

    @kya
    public static b builder() {
        return new b();
    }

    @kya
    private static r03 getCornerSize(TypedArray typedArray, int i, @kya r03 r03Var) {
        TypedValue typedValuePeekValue = typedArray.peekValue(i);
        if (typedValuePeekValue == null) {
            return r03Var;
        }
        int i2 = typedValuePeekValue.type;
        if (i2 == 5) {
            return new s(TypedValue.complexToDimensionPixelSize(typedValuePeekValue.data, typedArray.getResources().getDisplayMetrics()));
        }
        return i2 == 6 ? new sfd(typedValuePeekValue.getFraction(1.0f, 1.0f)) : r03Var;
    }

    @kya
    public eo4 getBottomEdge() {
        return this.k;
    }

    @kya
    public u03 getBottomLeftCorner() {
        return this.d;
    }

    @kya
    public r03 getBottomLeftCornerSize() {
        return this.h;
    }

    @kya
    public u03 getBottomRightCorner() {
        return this.c;
    }

    @kya
    public r03 getBottomRightCornerSize() {
        return this.g;
    }

    @kya
    public eo4 getLeftEdge() {
        return this.l;
    }

    @kya
    public eo4 getRightEdge() {
        return this.j;
    }

    @kya
    public eo4 getTopEdge() {
        return this.i;
    }

    @kya
    public u03 getTopLeftCorner() {
        return this.a;
    }

    @kya
    public r03 getTopLeftCornerSize() {
        return this.e;
    }

    @kya
    public u03 getTopRightCorner() {
        return this.b;
    }

    @kya
    public r03 getTopRightCornerSize() {
        return this.f;
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public boolean isRoundRect(@kya RectF rectF) {
        boolean z = this.l.getClass().equals(eo4.class) && this.j.getClass().equals(eo4.class) && this.i.getClass().equals(eo4.class) && this.k.getClass().equals(eo4.class);
        float cornerSize = this.e.getCornerSize(rectF);
        return z && ((this.f.getCornerSize(rectF) > cornerSize ? 1 : (this.f.getCornerSize(rectF) == cornerSize ? 0 : -1)) == 0 && (this.h.getCornerSize(rectF) > cornerSize ? 1 : (this.h.getCornerSize(rectF) == cornerSize ? 0 : -1)) == 0 && (this.g.getCornerSize(rectF) > cornerSize ? 1 : (this.g.getCornerSize(rectF) == cornerSize ? 0 : -1)) == 0) && ((this.b instanceof ntd) && (this.a instanceof ntd) && (this.c instanceof ntd) && (this.d instanceof ntd));
    }

    @kya
    public b toBuilder() {
        return new b(this);
    }

    @kya
    public mpe withCornerSize(float f) {
        return toBuilder().setAllCornerSizes(f).build();
    }

    @kya
    @fpd({fpd.a.LIBRARY_GROUP})
    public mpe withTransformedCornerSizes(@kya c cVar) {
        return toBuilder().setTopLeftCornerSize(cVar.apply(getTopLeftCornerSize())).setTopRightCornerSize(cVar.apply(getTopRightCornerSize())).setBottomLeftCornerSize(cVar.apply(getBottomLeftCornerSize())).setBottomRightCornerSize(cVar.apply(getBottomRightCornerSize())).build();
    }

    private mpe(@kya b bVar) {
        this.a = bVar.a;
        this.b = bVar.b;
        this.c = bVar.c;
        this.d = bVar.d;
        this.e = bVar.e;
        this.f = bVar.f;
        this.g = bVar.g;
        this.h = bVar.h;
        this.i = bVar.i;
        this.j = bVar.j;
        this.k = bVar.k;
        this.l = bVar.l;
    }

    @kya
    public static b builder(@kya Context context, AttributeSet attributeSet, @qb0 int i, @qnf int i2) {
        return builder(context, attributeSet, i, i2, 0);
    }

    @kya
    public mpe withCornerSize(@kya r03 r03Var) {
        return toBuilder().setAllCornerSizes(r03Var).build();
    }

    @kya
    public static b builder(@kya Context context, AttributeSet attributeSet, @qb0 int i, @qnf int i2, int i3) {
        return builder(context, attributeSet, i, i2, new s(i3));
    }

    @kya
    public static b builder(@kya Context context, AttributeSet attributeSet, @qb0 int i, @qnf int i2, @kya r03 r03Var) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.MaterialShape, i, i2);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.MaterialShape_shapeAppearance, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(R.styleable.MaterialShape_shapeAppearanceOverlay, 0);
        typedArrayObtainStyledAttributes.recycle();
        return builder(context, resourceId, resourceId2, r03Var);
    }

    @kya
    public static b builder(Context context, @qnf int i, @qnf int i2) {
        return builder(context, i, i2, 0);
    }

    @kya
    private static b builder(Context context, @qnf int i, @qnf int i2, int i3) {
        return builder(context, i, i2, new s(i3));
    }

    @kya
    private static b builder(Context context, @qnf int i, @qnf int i2, @kya r03 r03Var) {
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i);
        if (i2 != 0) {
            contextThemeWrapper = new ContextThemeWrapper(contextThemeWrapper, i2);
        }
        TypedArray typedArrayObtainStyledAttributes = contextThemeWrapper.obtainStyledAttributes(R.styleable.ShapeAppearance);
        try {
            int i3 = typedArrayObtainStyledAttributes.getInt(R.styleable.ShapeAppearance_cornerFamily, 0);
            int i4 = typedArrayObtainStyledAttributes.getInt(R.styleable.ShapeAppearance_cornerFamilyTopLeft, i3);
            int i5 = typedArrayObtainStyledAttributes.getInt(R.styleable.ShapeAppearance_cornerFamilyTopRight, i3);
            int i6 = typedArrayObtainStyledAttributes.getInt(R.styleable.ShapeAppearance_cornerFamilyBottomRight, i3);
            int i7 = typedArrayObtainStyledAttributes.getInt(R.styleable.ShapeAppearance_cornerFamilyBottomLeft, i3);
            r03 cornerSize = getCornerSize(typedArrayObtainStyledAttributes, R.styleable.ShapeAppearance_cornerSize, r03Var);
            r03 cornerSize2 = getCornerSize(typedArrayObtainStyledAttributes, R.styleable.ShapeAppearance_cornerSizeTopLeft, cornerSize);
            r03 cornerSize3 = getCornerSize(typedArrayObtainStyledAttributes, R.styleable.ShapeAppearance_cornerSizeTopRight, cornerSize);
            r03 cornerSize4 = getCornerSize(typedArrayObtainStyledAttributes, R.styleable.ShapeAppearance_cornerSizeBottomRight, cornerSize);
            return new b().setTopLeftCorner(i4, cornerSize2).setTopRightCorner(i5, cornerSize3).setBottomRightCorner(i6, cornerSize4).setBottomLeftCorner(i7, getCornerSize(typedArrayObtainStyledAttributes, R.styleable.ShapeAppearance_cornerSizeBottomLeft, cornerSize));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public mpe() {
        this.a = sp9.b();
        this.b = sp9.b();
        this.c = sp9.b();
        this.d = sp9.b();
        this.e = new s(0.0f);
        this.f = new s(0.0f);
        this.g = new s(0.0f);
        this.h = new s(0.0f);
        this.i = sp9.c();
        this.j = sp9.c();
        this.k = sp9.c();
        this.l = sp9.c();
    }
}
