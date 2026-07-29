package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Log;
import com.google.android.material.R;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.BitSet;

/* JADX INFO: loaded from: classes4.dex */
public class rp9 extends Drawable implements bdg, hqe {
    public static final String m1 = "rp9";
    public static final float n1 = 0.75f;
    public static final float o1 = 0.25f;
    public static final int p1 = 0;
    public static final int q1 = 1;
    public static final int r1 = 2;
    public static final Paint s1;
    public final Path C;
    public final RectF F;
    public final RectF H;
    public final Region L;
    public final Region M;
    public mpe N;
    public final Paint Q;
    public final Paint X;
    public final hpe Y;

    @kya
    public final npe.b Z;
    public d a;
    public final zpe.j[] b;
    public final zpe.j[] c;
    public final BitSet d;
    public boolean e;
    public final Matrix f;
    public final npe g1;

    @l1b
    public PorterDuffColorFilter h1;

    @l1b
    public PorterDuffColorFilter i1;
    public int j1;

    @kya
    public final RectF k1;
    public boolean l1;
    public final Path m;

    public class a implements npe.b {
        public a() {
        }

        @Override // npe.b
        public void onCornerPathCreated(@kya zpe zpeVar, Matrix matrix, int i) {
            rp9.this.d.set(i, zpeVar.a());
            rp9.this.b[i] = zpeVar.b(matrix);
        }

        @Override // npe.b
        public void onEdgePathCreated(@kya zpe zpeVar, Matrix matrix, int i) {
            rp9.this.d.set(i + 4, zpeVar.a());
            rp9.this.c[i] = zpeVar.b(matrix);
        }
    }

    public class b implements mpe.c {
        public final /* synthetic */ float a;

        public b(float f) {
            this.a = f;
        }

        @Override // mpe.c
        @kya
        public r03 apply(@kya r03 r03Var) {
            return r03Var instanceof sfd ? r03Var : new oh(this.a, r03Var);
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface c {
    }

    static {
        Paint paint = new Paint(1);
        s1 = paint;
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    public rp9() {
        this(new mpe());
    }

    @l1b
    private PorterDuffColorFilter calculatePaintColorTintFilter(@kya Paint paint, boolean z) {
        if (!z) {
            return null;
        }
        int color = paint.getColor();
        int iF = f(color);
        this.j1 = iF;
        if (iF != color) {
            return new PorterDuffColorFilter(iF, PorterDuff.Mode.SRC_IN);
        }
        return null;
    }

    private void calculatePath(@kya RectF rectF, @kya Path path) {
        e(rectF, path);
        if (this.a.j != 1.0f) {
            this.f.reset();
            Matrix matrix = this.f;
            float f = this.a.j;
            matrix.setScale(f, f, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(this.f);
        }
        path.computeBounds(this.k1, true);
    }

    private void calculateStrokePath() {
        mpe mpeVarWithTransformedCornerSizes = getShapeAppearanceModel().withTransformedCornerSizes(new b(-getStrokeInsetLength()));
        this.N = mpeVarWithTransformedCornerSizes;
        this.g1.calculatePath(mpeVarWithTransformedCornerSizes, this.a.k, getBoundsInsetByStroke(), this.C);
    }

    @kya
    private PorterDuffColorFilter calculateTintColorTintFilter(@kya ColorStateList colorStateList, @kya PorterDuff.Mode mode, boolean z) {
        int colorForState = colorStateList.getColorForState(getState(), 0);
        if (z) {
            colorForState = f(colorForState);
        }
        this.j1 = colorForState;
        return new PorterDuffColorFilter(colorForState, mode);
    }

    @kya
    private PorterDuffColorFilter calculateTintFilter(@l1b ColorStateList colorStateList, @l1b PorterDuff.Mode mode, @kya Paint paint, boolean z) {
        return (colorStateList == null || mode == null) ? calculatePaintColorTintFilter(paint, z) : calculateTintColorTintFilter(colorStateList, mode, z);
    }

    @kya
    public static rp9 createWithElevationOverlay(Context context) {
        return createWithElevationOverlay(context, 0.0f);
    }

    private void drawCompatShadow(@kya Canvas canvas) {
        if (this.d.cardinality() > 0) {
            Log.w(m1, "Compatibility shadow requested but can't be drawn for all operations in this shape.");
        }
        if (this.a.s != 0) {
            canvas.drawPath(this.m, this.Y.getShadowPaint());
        }
        for (int i = 0; i < 4; i++) {
            this.b[i].draw(this.Y, this.a.r, canvas);
            this.c[i].draw(this.Y, this.a.r, canvas);
        }
        if (this.l1) {
            int shadowOffsetX = getShadowOffsetX();
            int shadowOffsetY = getShadowOffsetY();
            canvas.translate(-shadowOffsetX, -shadowOffsetY);
            canvas.drawPath(this.m, s1);
            canvas.translate(shadowOffsetX, shadowOffsetY);
        }
    }

    private void drawFillShape(@kya Canvas canvas) {
        drawShape(canvas, this.Q, this.m, this.a.a, i());
    }

    private void drawShape(@kya Canvas canvas, @kya Paint paint, @kya Path path, @kya mpe mpeVar, @kya RectF rectF) {
        if (!mpeVar.isRoundRect(rectF)) {
            canvas.drawPath(path, paint);
        } else {
            float cornerSize = mpeVar.getTopRightCornerSize().getCornerSize(rectF) * this.a.k;
            canvas.drawRoundRect(rectF, cornerSize, cornerSize, paint);
        }
    }

    @kya
    private RectF getBoundsInsetByStroke() {
        this.H.set(i());
        float strokeInsetLength = getStrokeInsetLength();
        this.H.inset(strokeInsetLength, strokeInsetLength);
        return this.H;
    }

    private float getStrokeInsetLength() {
        if (hasStroke()) {
            return this.X.getStrokeWidth() / 2.0f;
        }
        return 0.0f;
    }

    private boolean hasCompatShadow() {
        d dVar = this.a;
        int i = dVar.q;
        return i != 1 && dVar.r > 0 && (i == 2 || requiresCompatShadow());
    }

    private boolean hasFill() {
        Paint.Style style = this.a.v;
        return style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.FILL;
    }

    private boolean hasStroke() {
        Paint.Style style = this.a.v;
        return (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.STROKE) && this.X.getStrokeWidth() > 0.0f;
    }

    private void invalidateSelfIgnoreShape() {
        super.invalidateSelf();
    }

    private void maybeDrawCompatShadow(@kya Canvas canvas) {
        if (hasCompatShadow()) {
            canvas.save();
            prepareCanvasForShadow(canvas);
            if (!this.l1) {
                drawCompatShadow(canvas);
                canvas.restore();
                return;
            }
            int iWidth = (int) (this.k1.width() - getBounds().width());
            int iHeight = (int) (this.k1.height() - getBounds().height());
            if (iWidth < 0 || iHeight < 0) {
                throw new IllegalStateException("Invalid shadow bounds. Check that the treatments result in a valid path.");
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((int) this.k1.width()) + (this.a.r * 2) + iWidth, ((int) this.k1.height()) + (this.a.r * 2) + iHeight, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(bitmapCreateBitmap);
            float f = (getBounds().left - this.a.r) - iWidth;
            float f2 = (getBounds().top - this.a.r) - iHeight;
            canvas2.translate(-f, -f2);
            drawCompatShadow(canvas2);
            canvas.drawBitmap(bitmapCreateBitmap, f, f2, (Paint) null);
            bitmapCreateBitmap.recycle();
            canvas.restore();
        }
    }

    private static int modulateAlpha(int i, int i2) {
        return (i * (i2 + (i2 >>> 7))) >>> 8;
    }

    private void prepareCanvasForShadow(@kya Canvas canvas) {
        canvas.translate(getShadowOffsetX(), getShadowOffsetY());
    }

    private boolean updateColorsForState(int[] iArr) {
        boolean z;
        int color;
        int colorForState;
        int color2;
        int colorForState2;
        if (this.a.d == null || color2 == (colorForState2 = this.a.d.getColorForState(iArr, (color2 = this.Q.getColor())))) {
            z = false;
        } else {
            this.Q.setColor(colorForState2);
            z = true;
        }
        if (this.a.e == null || color == (colorForState = this.a.e.getColorForState(iArr, (color = this.X.getColor())))) {
            return z;
        }
        this.X.setColor(colorForState);
        return true;
    }

    private boolean updateTintFilter() {
        PorterDuffColorFilter porterDuffColorFilter = this.h1;
        PorterDuffColorFilter porterDuffColorFilter2 = this.i1;
        d dVar = this.a;
        this.h1 = calculateTintFilter(dVar.g, dVar.h, this.Q, true);
        d dVar2 = this.a;
        this.i1 = calculateTintFilter(dVar2.f, dVar2.h, this.X, false);
        d dVar3 = this.a;
        if (dVar3.u) {
            this.Y.setShadowColor(dVar3.g.getColorForState(getState(), 0));
        }
        return (w3b.equals(porterDuffColorFilter, this.h1) && w3b.equals(porterDuffColorFilter2, this.i1)) ? false : true;
    }

    private void updateZ() {
        float z = getZ();
        this.a.r = (int) Math.ceil(0.75f * z);
        this.a.s = (int) Math.ceil(z * 0.25f);
        updateTintFilter();
        invalidateSelfIgnoreShape();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@kya Canvas canvas) {
        this.Q.setColorFilter(this.h1);
        int alpha = this.Q.getAlpha();
        this.Q.setAlpha(modulateAlpha(alpha, this.a.m));
        this.X.setColorFilter(this.i1);
        this.X.setStrokeWidth(this.a.l);
        int alpha2 = this.X.getAlpha();
        this.X.setAlpha(modulateAlpha(alpha2, this.a.m));
        if (this.e) {
            calculateStrokePath();
            calculatePath(i(), this.m);
            this.e = false;
        }
        maybeDrawCompatShadow(canvas);
        if (hasFill()) {
            drawFillShape(canvas);
        }
        if (hasStroke()) {
            h(canvas);
        }
        this.Q.setAlpha(alpha);
        this.X.setAlpha(alpha2);
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public final void e(@kya RectF rectF, @kya Path path) {
        npe npeVar = this.g1;
        d dVar = this.a;
        npeVar.calculatePath(dVar.a, dVar.k, rectF, this.Z, path);
    }

    @m92
    @fpd({fpd.a.LIBRARY_GROUP})
    public int f(@m92 int i) {
        float z = getZ() + getParentAbsoluteElevation();
        yp4 yp4Var = this.a.b;
        return yp4Var != null ? yp4Var.compositeOverlayIfNeeded(i, z) : i;
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public void g(@kya Canvas canvas, @kya Paint paint, @kya Path path, @kya RectF rectF) {
        drawShape(canvas, paint, path, this.a.a, rectF);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.a.m;
    }

    public float getBottomLeftCornerResolvedSize() {
        return this.a.a.getBottomLeftCornerSize().getCornerSize(i());
    }

    public float getBottomRightCornerResolvedSize() {
        return this.a.a.getBottomRightCornerSize().getCornerSize(i());
    }

    @Override // android.graphics.drawable.Drawable
    @l1b
    public Drawable.ConstantState getConstantState() {
        return this.a;
    }

    public float getElevation() {
        return this.a.o;
    }

    @l1b
    public ColorStateList getFillColor() {
        return this.a.d;
    }

    public float getInterpolation() {
        return this.a.k;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    @pxf(21)
    public void getOutline(@kya Outline outline) {
        if (this.a.q == 2) {
            return;
        }
        if (isRoundRect()) {
            outline.setRoundRect(getBounds(), getTopLeftCornerResolvedSize() * this.a.k);
        } else {
            calculatePath(i(), this.m);
            fj4.setOutlineToPath(outline, this.m);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(@kya Rect rect) {
        Rect rect2 = this.a.i;
        if (rect2 == null) {
            return super.getPadding(rect);
        }
        rect.set(rect2);
        return true;
    }

    public Paint.Style getPaintStyle() {
        return this.a.v;
    }

    public float getParentAbsoluteElevation() {
        return this.a.n;
    }

    @Deprecated
    public void getPathForSize(int i, int i2, @kya Path path) {
        e(new RectF(0.0f, 0.0f, i, i2), path);
    }

    @m92
    public int getResolvedTintColor() {
        return this.j1;
    }

    public float getScale() {
        return this.a.j;
    }

    public int getShadowCompatRotation() {
        return this.a.t;
    }

    public int getShadowCompatibilityMode() {
        return this.a.q;
    }

    @Deprecated
    public int getShadowElevation() {
        return (int) getElevation();
    }

    public int getShadowOffsetX() {
        d dVar = this.a;
        return (int) (((double) dVar.s) * Math.sin(Math.toRadians(dVar.t)));
    }

    public int getShadowOffsetY() {
        d dVar = this.a;
        return (int) (((double) dVar.s) * Math.cos(Math.toRadians(dVar.t)));
    }

    public int getShadowRadius() {
        return this.a.r;
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public int getShadowVerticalOffset() {
        return this.a.s;
    }

    @Override // defpackage.hqe
    @kya
    public mpe getShapeAppearanceModel() {
        return this.a.a;
    }

    @l1b
    @Deprecated
    public bqe getShapedViewModel() {
        mpe shapeAppearanceModel = getShapeAppearanceModel();
        if (shapeAppearanceModel instanceof bqe) {
            return (bqe) shapeAppearanceModel;
        }
        return null;
    }

    @l1b
    public ColorStateList getStrokeColor() {
        return this.a.e;
    }

    @l1b
    public ColorStateList getStrokeTintList() {
        return this.a.f;
    }

    public float getStrokeWidth() {
        return this.a.l;
    }

    @l1b
    public ColorStateList getTintList() {
        return this.a.g;
    }

    public float getTopLeftCornerResolvedSize() {
        return this.a.a.getTopLeftCornerSize().getCornerSize(i());
    }

    public float getTopRightCornerResolvedSize() {
        return this.a.a.getTopRightCornerSize().getCornerSize(i());
    }

    public float getTranslationZ() {
        return this.a.p;
    }

    @Override // android.graphics.drawable.Drawable
    public Region getTransparentRegion() {
        this.L.set(getBounds());
        calculatePath(i(), this.m);
        this.M.setPath(this.m, this.L);
        this.L.op(this.M, Region.Op.DIFFERENCE);
        return this.L;
    }

    public float getZ() {
        return getElevation() + getTranslationZ();
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public void h(@kya Canvas canvas) {
        drawShape(canvas, this.X, this.C, this.N, getBoundsInsetByStroke());
    }

    @kya
    public RectF i() {
        this.F.set(getBounds());
        return this.F;
    }

    public void initializeElevationOverlay(Context context) {
        this.a.b = new yp4(context);
        updateZ();
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        this.e = true;
        super.invalidateSelf();
    }

    public boolean isElevationOverlayEnabled() {
        yp4 yp4Var = this.a.b;
        return yp4Var != null && yp4Var.isThemeElevationOverlayEnabled();
    }

    public boolean isElevationOverlayInitialized() {
        return this.a.b != null;
    }

    public boolean isPointInTransparentRegion(int i, int i2) {
        return getTransparentRegion().contains(i, i2);
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public boolean isRoundRect() {
        return this.a.a.isRoundRect(i());
    }

    @Deprecated
    public boolean isShadowEnabled() {
        int i = this.a.q;
        return i == 0 || i == 2;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        ColorStateList colorStateList3;
        ColorStateList colorStateList4;
        return super.isStateful() || ((colorStateList = this.a.g) != null && colorStateList.isStateful()) || (((colorStateList2 = this.a.f) != null && colorStateList2.isStateful()) || (((colorStateList3 = this.a.e) != null && colorStateList3.isStateful()) || ((colorStateList4 = this.a.d) != null && colorStateList4.isStateful())));
    }

    @Override // android.graphics.drawable.Drawable
    @kya
    public Drawable mutate() {
        this.a = new d(this.a);
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        this.e = true;
        super.onBoundsChange(rect);
    }

    @Override // android.graphics.drawable.Drawable, z1g.b
    public boolean onStateChange(int[] iArr) {
        boolean z = updateColorsForState(iArr) || updateTintFilter();
        if (z) {
            invalidateSelf();
        }
        return z;
    }

    public boolean requiresCompatShadow() {
        return (isRoundRect() || this.m.isConvex() || Build.VERSION.SDK_INT >= 29) ? false : true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(@nu7(from = 0, to = n5e.d) int i) {
        d dVar = this.a;
        if (dVar.m != i) {
            dVar.m = i;
            invalidateSelfIgnoreShape();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@l1b ColorFilter colorFilter) {
        this.a.c = colorFilter;
        invalidateSelfIgnoreShape();
    }

    public void setCornerSize(float f) {
        setShapeAppearanceModel(this.a.a.withCornerSize(f));
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public void setEdgeIntersectionCheckEnable(boolean z) {
        this.g1.a(z);
    }

    public void setElevation(float f) {
        d dVar = this.a;
        if (dVar.o != f) {
            dVar.o = f;
            updateZ();
        }
    }

    public void setFillColor(@l1b ColorStateList colorStateList) {
        d dVar = this.a;
        if (dVar.d != colorStateList) {
            dVar.d = colorStateList;
            onStateChange(getState());
        }
    }

    public void setInterpolation(float f) {
        d dVar = this.a;
        if (dVar.k != f) {
            dVar.k = f;
            this.e = true;
            invalidateSelf();
        }
    }

    public void setPadding(int i, int i2, int i3, int i4) {
        d dVar = this.a;
        if (dVar.i == null) {
            dVar.i = new Rect();
        }
        this.a.i.set(i, i2, i3, i4);
        invalidateSelf();
    }

    public void setPaintStyle(Paint.Style style) {
        this.a.v = style;
        invalidateSelfIgnoreShape();
    }

    public void setParentAbsoluteElevation(float f) {
        d dVar = this.a;
        if (dVar.n != f) {
            dVar.n = f;
            updateZ();
        }
    }

    public void setScale(float f) {
        d dVar = this.a;
        if (dVar.j != f) {
            dVar.j = f;
            invalidateSelf();
        }
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public void setShadowBitmapDrawingEnable(boolean z) {
        this.l1 = z;
    }

    public void setShadowColor(int i) {
        this.Y.setShadowColor(i);
        this.a.u = false;
        invalidateSelfIgnoreShape();
    }

    public void setShadowCompatRotation(int i) {
        d dVar = this.a;
        if (dVar.t != i) {
            dVar.t = i;
            invalidateSelfIgnoreShape();
        }
    }

    public void setShadowCompatibilityMode(int i) {
        d dVar = this.a;
        if (dVar.q != i) {
            dVar.q = i;
            invalidateSelfIgnoreShape();
        }
    }

    @Deprecated
    public void setShadowElevation(int i) {
        setElevation(i);
    }

    @Deprecated
    public void setShadowEnabled(boolean z) {
        setShadowCompatibilityMode(!z ? 1 : 0);
    }

    @Deprecated
    public void setShadowRadius(int i) {
        this.a.r = i;
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public void setShadowVerticalOffset(int i) {
        d dVar = this.a;
        if (dVar.s != i) {
            dVar.s = i;
            invalidateSelfIgnoreShape();
        }
    }

    @Override // defpackage.hqe
    public void setShapeAppearanceModel(@kya mpe mpeVar) {
        this.a.a = mpeVar;
        invalidateSelf();
    }

    @Deprecated
    public void setShapedViewModel(@kya bqe bqeVar) {
        setShapeAppearanceModel(bqeVar);
    }

    public void setStroke(float f, @m92 int i) {
        setStrokeWidth(f);
        setStrokeColor(ColorStateList.valueOf(i));
    }

    public void setStrokeColor(@l1b ColorStateList colorStateList) {
        d dVar = this.a;
        if (dVar.e != colorStateList) {
            dVar.e = colorStateList;
            onStateChange(getState());
        }
    }

    public void setStrokeTint(ColorStateList colorStateList) {
        this.a.f = colorStateList;
        updateTintFilter();
        invalidateSelfIgnoreShape();
    }

    public void setStrokeWidth(float f) {
        this.a.l = f;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable, defpackage.bdg
    public void setTint(@m92 int i) {
        setTintList(ColorStateList.valueOf(i));
    }

    @Override // android.graphics.drawable.Drawable, defpackage.bdg
    public void setTintList(@l1b ColorStateList colorStateList) {
        this.a.g = colorStateList;
        updateTintFilter();
        invalidateSelfIgnoreShape();
    }

    @Override // android.graphics.drawable.Drawable, defpackage.bdg
    public void setTintMode(@l1b PorterDuff.Mode mode) {
        d dVar = this.a;
        if (dVar.h != mode) {
            dVar.h = mode;
            updateTintFilter();
            invalidateSelfIgnoreShape();
        }
    }

    public void setTranslationZ(float f) {
        d dVar = this.a;
        if (dVar.p != f) {
            dVar.p = f;
            updateZ();
        }
    }

    public void setUseTintColorForShadow(boolean z) {
        d dVar = this.a;
        if (dVar.u != z) {
            dVar.u = z;
            invalidateSelf();
        }
    }

    public void setZ(float f) {
        setTranslationZ(f - getElevation());
    }

    public rp9(@kya Context context, @l1b AttributeSet attributeSet, @qb0 int i, @qnf int i2) {
        this(mpe.builder(context, attributeSet, i, i2).build());
    }

    @kya
    public static rp9 createWithElevationOverlay(Context context, float f) {
        int color = ej9.getColor(context, R.attr.colorSurface, rp9.class.getSimpleName());
        rp9 rp9Var = new rp9();
        rp9Var.initializeElevationOverlay(context);
        rp9Var.setFillColor(ColorStateList.valueOf(color));
        rp9Var.setElevation(f);
        return rp9Var;
    }

    public void setCornerSize(@kya r03 r03Var) {
        setShapeAppearanceModel(this.a.a.withCornerSize(r03Var));
    }

    @Deprecated
    public rp9(@kya bqe bqeVar) {
        this((mpe) bqeVar);
    }

    public void setStroke(float f, @l1b ColorStateList colorStateList) {
        setStrokeWidth(f);
        setStrokeColor(colorStateList);
    }

    public rp9(@kya mpe mpeVar) {
        this(new d(mpeVar, null));
    }

    public void setStrokeTint(@m92 int i) {
        setStrokeTint(ColorStateList.valueOf(i));
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public rp9(@kya d dVar) {
        npe npeVar;
        this.b = new zpe.j[4];
        this.c = new zpe.j[4];
        this.d = new BitSet(8);
        this.f = new Matrix();
        this.m = new Path();
        this.C = new Path();
        this.F = new RectF();
        this.H = new RectF();
        this.L = new Region();
        this.M = new Region();
        Paint paint = new Paint(1);
        this.Q = paint;
        Paint paint2 = new Paint(1);
        this.X = paint2;
        this.Y = new hpe();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            npeVar = npe.getInstance();
        } else {
            npeVar = new npe();
        }
        this.g1 = npeVar;
        this.k1 = new RectF();
        this.l1 = true;
        this.a = dVar;
        paint2.setStyle(Paint.Style.STROKE);
        paint.setStyle(Paint.Style.FILL);
        updateTintFilter();
        updateColorsForState(getState());
        this.Z = new a();
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public static class d extends Drawable.ConstantState {

        @kya
        public mpe a;

        @l1b
        public yp4 b;

        @l1b
        public ColorFilter c;

        @l1b
        public ColorStateList d;

        @l1b
        public ColorStateList e;

        @l1b
        public ColorStateList f;

        @l1b
        public ColorStateList g;

        @l1b
        public PorterDuff.Mode h;

        @l1b
        public Rect i;
        public float j;
        public float k;
        public float l;
        public int m;
        public float n;
        public float o;
        public float p;
        public int q;
        public int r;
        public int s;
        public int t;
        public boolean u;
        public Paint.Style v;

        public d(@kya mpe mpeVar, @l1b yp4 yp4Var) {
            this.d = null;
            this.e = null;
            this.f = null;
            this.g = null;
            this.h = PorterDuff.Mode.SRC_IN;
            this.i = null;
            this.j = 1.0f;
            this.k = 1.0f;
            this.m = 255;
            this.n = 0.0f;
            this.o = 0.0f;
            this.p = 0.0f;
            this.q = 0;
            this.r = 0;
            this.s = 0;
            this.t = 0;
            this.u = false;
            this.v = Paint.Style.FILL_AND_STROKE;
            this.a = mpeVar;
            this.b = yp4Var;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @kya
        public Drawable newDrawable() {
            rp9 rp9Var = new rp9(this);
            rp9Var.e = true;
            return rp9Var;
        }

        public d(@kya d dVar) {
            this.d = null;
            this.e = null;
            this.f = null;
            this.g = null;
            this.h = PorterDuff.Mode.SRC_IN;
            this.i = null;
            this.j = 1.0f;
            this.k = 1.0f;
            this.m = 255;
            this.n = 0.0f;
            this.o = 0.0f;
            this.p = 0.0f;
            this.q = 0;
            this.r = 0;
            this.s = 0;
            this.t = 0;
            this.u = false;
            this.v = Paint.Style.FILL_AND_STROKE;
            this.a = dVar.a;
            this.b = dVar.b;
            this.l = dVar.l;
            this.c = dVar.c;
            this.d = dVar.d;
            this.e = dVar.e;
            this.h = dVar.h;
            this.g = dVar.g;
            this.m = dVar.m;
            this.j = dVar.j;
            this.s = dVar.s;
            this.q = dVar.q;
            this.u = dVar.u;
            this.k = dVar.k;
            this.n = dVar.n;
            this.o = dVar.o;
            this.p = dVar.p;
            this.r = dVar.r;
            this.t = dVar.t;
            this.f = dVar.f;
            this.v = dVar.v;
            if (dVar.i != null) {
                this.i = new Rect(dVar.i);
            }
        }
    }
}
