package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import com.google.android.material.R;

/* JADX INFO: loaded from: classes4.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public class zeg extends rp9 implements z1g.b {

    @qnf
    public static final int K1 = R.style.Widget_MaterialComponents_Tooltip;

    @qb0
    public static final int L1 = R.attr.tooltipStyle;
    public int A1;
    public int B1;
    public int C1;
    public int D1;
    public int E1;
    public float F1;
    public float G1;
    public final float H1;
    public float I1;
    public float J1;

    @l1b
    public CharSequence t1;

    @kya
    public final Context u1;

    @l1b
    public final Paint.FontMetrics v1;

    @kya
    public final z1g w1;

    @kya
    public final View.OnLayoutChangeListener x1;

    @kya
    public final Rect y1;
    public int z1;

    public class a implements View.OnLayoutChangeListener {
        public a() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            zeg.this.updateLocationOnScreen(view);
        }
    }

    private zeg(@kya Context context, AttributeSet attributeSet, @qb0 int i, @qnf int i2) {
        super(context, attributeSet, i, i2);
        this.v1 = new Paint.FontMetrics();
        z1g z1gVar = new z1g(this);
        this.w1 = z1gVar;
        this.x1 = new a();
        this.y1 = new Rect();
        this.F1 = 1.0f;
        this.G1 = 1.0f;
        this.H1 = 0.5f;
        this.I1 = 0.5f;
        this.J1 = 1.0f;
        this.u1 = context;
        z1gVar.getTextPaint().density = context.getResources().getDisplayMetrics().density;
        z1gVar.getTextPaint().setTextAlign(Paint.Align.CENTER);
    }

    private float calculatePointerOffset() {
        int i;
        if (((this.y1.right - getBounds().right) - this.E1) - this.C1 < 0) {
            i = ((this.y1.right - getBounds().right) - this.E1) - this.C1;
        } else {
            if (((this.y1.left - getBounds().left) - this.E1) + this.C1 <= 0) {
                return 0.0f;
            }
            i = ((this.y1.left - getBounds().left) - this.E1) + this.C1;
        }
        return i;
    }

    private float calculateTextCenterFromBaseline() {
        this.w1.getTextPaint().getFontMetrics(this.v1);
        Paint.FontMetrics fontMetrics = this.v1;
        return (fontMetrics.descent + fontMetrics.ascent) / 2.0f;
    }

    private float calculateTextOriginAndAlignment(@kya Rect rect) {
        return rect.centerY() - calculateTextCenterFromBaseline();
    }

    @kya
    public static zeg create(@kya Context context) {
        return createFromAttributes(context, null, L1, K1);
    }

    @kya
    public static zeg createFromAttributes(@kya Context context, @l1b AttributeSet attributeSet, @qb0 int i, @qnf int i2) {
        zeg zegVar = new zeg(context, attributeSet, i, i2);
        zegVar.loadFromAttributes(attributeSet, i, i2);
        return zegVar;
    }

    private eo4 createMarkerEdge() {
        float f = -calculatePointerOffset();
        float fWidth = ((float) (((double) getBounds().width()) - (((double) this.D1) * Math.sqrt(2.0d)))) / 2.0f;
        return new mib(new xg9(this.D1), Math.min(Math.max(f, -fWidth), fWidth));
    }

    private void drawText(@kya Canvas canvas) {
        if (this.t1 == null) {
            return;
        }
        Rect bounds = getBounds();
        int iCalculateTextOriginAndAlignment = (int) calculateTextOriginAndAlignment(bounds);
        if (this.w1.getTextAppearance() != null) {
            this.w1.getTextPaint().drawableState = getState();
            this.w1.updateTextPaintDrawState(this.u1);
            this.w1.getTextPaint().setAlpha((int) (this.J1 * 255.0f));
        }
        CharSequence charSequence = this.t1;
        canvas.drawText(charSequence, 0, charSequence.length(), bounds.centerX(), iCalculateTextOriginAndAlignment, this.w1.getTextPaint());
    }

    private float getTextWidth() {
        CharSequence charSequence = this.t1;
        if (charSequence == null) {
            return 0.0f;
        }
        return this.w1.getTextWidth(charSequence.toString());
    }

    private void loadFromAttributes(@l1b AttributeSet attributeSet, @qb0 int i, @qnf int i2) {
        TypedArray typedArrayObtainStyledAttributes = t7g.obtainStyledAttributes(this.u1, attributeSet, R.styleable.Tooltip, i, i2, new int[0]);
        this.D1 = this.u1.getResources().getDimensionPixelSize(R.dimen.mtrl_tooltip_arrowSize);
        setShapeAppearanceModel(getShapeAppearanceModel().toBuilder().setBottomEdge(createMarkerEdge()).build());
        setText(typedArrayObtainStyledAttributes.getText(R.styleable.Tooltip_android_text));
        g1g textAppearance = qp9.getTextAppearance(this.u1, typedArrayObtainStyledAttributes, R.styleable.Tooltip_android_textAppearance);
        if (textAppearance != null && typedArrayObtainStyledAttributes.hasValue(R.styleable.Tooltip_android_textColor)) {
            textAppearance.setTextColor(qp9.getColorStateList(this.u1, typedArrayObtainStyledAttributes, R.styleable.Tooltip_android_textColor));
        }
        setTextAppearance(textAppearance);
        setFillColor(ColorStateList.valueOf(typedArrayObtainStyledAttributes.getColor(R.styleable.Tooltip_backgroundTint, ej9.layer(za2.setAlphaComponent(ej9.getColor(this.u1, android.R.attr.colorBackground, zeg.class.getCanonicalName()), rb2.k), za2.setAlphaComponent(ej9.getColor(this.u1, R.attr.colorOnBackground, zeg.class.getCanonicalName()), 153)))));
        setStrokeColor(ColorStateList.valueOf(ej9.getColor(this.u1, R.attr.colorSurface, zeg.class.getCanonicalName())));
        this.z1 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.Tooltip_android_padding, 0);
        this.A1 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.Tooltip_android_minWidth, 0);
        this.B1 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.Tooltip_android_minHeight, 0);
        this.C1 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.Tooltip_android_layout_margin, 0);
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateLocationOnScreen(@kya View view) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        this.E1 = iArr[0];
        view.getWindowVisibleDisplayFrame(this.y1);
    }

    public void detachView(@l1b View view) {
        if (view == null) {
            return;
        }
        view.removeOnLayoutChangeListener(this.x1);
    }

    @Override // defpackage.rp9, android.graphics.drawable.Drawable
    public void draw(@kya Canvas canvas) {
        canvas.save();
        float fCalculatePointerOffset = calculatePointerOffset();
        float f = (float) (-((((double) this.D1) * Math.sqrt(2.0d)) - ((double) this.D1)));
        canvas.scale(this.F1, this.G1, getBounds().left + (getBounds().width() * 0.5f), getBounds().top + (getBounds().height() * this.I1));
        canvas.translate(fCalculatePointerOffset, f);
        super.draw(canvas);
        drawText(canvas);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) Math.max(this.w1.getTextPaint().getTextSize(), this.B1);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return (int) Math.max((this.z1 * 2) + getTextWidth(), this.A1);
    }

    public int getLayoutMargin() {
        return this.C1;
    }

    public int getMinHeight() {
        return this.B1;
    }

    public int getMinWidth() {
        return this.A1;
    }

    @l1b
    public CharSequence getText() {
        return this.t1;
    }

    @l1b
    public g1g getTextAppearance() {
        return this.w1.getTextAppearance();
    }

    public int getTextPadding() {
        return this.z1;
    }

    @Override // defpackage.rp9, android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        setShapeAppearanceModel(getShapeAppearanceModel().toBuilder().setBottomEdge(createMarkerEdge()).build());
    }

    @Override // defpackage.rp9, android.graphics.drawable.Drawable, z1g.b
    public boolean onStateChange(int[] iArr) {
        return super.onStateChange(iArr);
    }

    @Override // z1g.b
    public void onTextSizeChange() {
        invalidateSelf();
    }

    public void setLayoutMargin(@v1d int i) {
        this.C1 = i;
        invalidateSelf();
    }

    public void setMinHeight(@v1d int i) {
        this.B1 = i;
        invalidateSelf();
    }

    public void setMinWidth(@v1d int i) {
        this.A1 = i;
        invalidateSelf();
    }

    public void setRelativeToView(@l1b View view) {
        if (view == null) {
            return;
        }
        updateLocationOnScreen(view);
        view.addOnLayoutChangeListener(this.x1);
    }

    public void setRevealFraction(@it5(from = 0.0d, to = 1.0d) float f) {
        this.I1 = 1.2f;
        this.F1 = f;
        this.G1 = f;
        this.J1 = qy.lerp(0.0f, 1.0f, 0.19f, 1.0f, f);
        invalidateSelf();
    }

    public void setText(@l1b CharSequence charSequence) {
        if (TextUtils.equals(this.t1, charSequence)) {
            return;
        }
        this.t1 = charSequence;
        this.w1.setTextWidthDirty(true);
        invalidateSelf();
    }

    public void setTextAppearance(@l1b g1g g1gVar) {
        this.w1.setTextAppearance(g1gVar, this.u1);
    }

    public void setTextAppearanceResource(@qnf int i) {
        setTextAppearance(new g1g(this.u1, i));
    }

    public void setTextPadding(@v1d int i) {
        this.z1 = i;
        invalidateSelf();
    }

    public void setTextResource(@tkf int i) {
        setText(this.u1.getResources().getString(i));
    }

    @kya
    public static zeg createFromAttributes(@kya Context context, @l1b AttributeSet attributeSet) {
        return createFromAttributes(context, attributeSet, L1, K1);
    }
}
