package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.constraintlayout.widget.R;
import defpackage.l1b;
import defpackage.li3;
import defpackage.nrf;
import defpackage.ou6;
import defpackage.py6;
import defpackage.smd;
import defpackage.ys5;

/* JADX INFO: loaded from: classes.dex */
public class MotionLabel extends View implements ys5 {
    public static String O1 = "MotionLabel";
    public static final int P1 = 1;
    public static final int Q1 = 2;
    public static final int R1 = 3;
    public Matrix A1;
    public float B1;
    public ViewOutlineProvider C;
    public float C1;
    public float D1;
    public float E1;
    public RectF F;
    public Paint F1;
    public int G1;
    public float H;
    public Rect H1;
    public Paint I1;
    public float J1;
    public float K1;
    public float L;
    public float L1;
    public int M;
    public float M1;
    public int N;
    public float N1;
    public float Q;
    public TextPaint a;
    public Path b;
    public int c;
    public int d;
    public boolean e;
    public float f;
    public String g1;
    public boolean h1;
    public Rect i1;
    public CharSequence j1;
    public int k1;
    public int l1;
    public float m;
    public int m1;
    public int n1;
    public String o1;
    public Layout p1;
    public int q1;
    public int r1;
    public boolean s1;
    public float t1;
    public float u1;
    public float v1;
    public Drawable w1;
    public Matrix x1;
    public Bitmap y1;
    public BitmapShader z1;

    public class a extends ViewOutlineProvider {
        public a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            int width = MotionLabel.this.getWidth();
            int height = MotionLabel.this.getHeight();
            outline.setRoundRect(0, 0, width, height, (Math.min(width, height) * MotionLabel.this.f) / 2.0f);
        }
    }

    public class b extends ViewOutlineProvider {
        public b() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setRoundRect(0, 0, MotionLabel.this.getWidth(), MotionLabel.this.getHeight(), MotionLabel.this.m);
        }
    }

    public MotionLabel(Context context) {
        super(context);
        this.a = new TextPaint();
        this.b = new Path();
        this.c = 65535;
        this.d = 65535;
        this.e = false;
        this.f = 0.0f;
        this.m = Float.NaN;
        this.H = 48.0f;
        this.L = Float.NaN;
        this.Q = 0.0f;
        this.g1 = "Hello World";
        this.h1 = true;
        this.i1 = new Rect();
        this.k1 = 1;
        this.l1 = 1;
        this.m1 = 1;
        this.n1 = 1;
        this.q1 = 8388659;
        this.r1 = 0;
        this.s1 = false;
        this.B1 = Float.NaN;
        this.C1 = Float.NaN;
        this.D1 = 0.0f;
        this.E1 = 0.0f;
        this.F1 = new Paint();
        this.G1 = 0;
        this.K1 = Float.NaN;
        this.L1 = Float.NaN;
        this.M1 = Float.NaN;
        this.N1 = Float.NaN;
        init(context, null);
    }

    private void adjustTexture(float l, float t, float r, float b2) {
        if (this.A1 == null) {
            return;
        }
        this.u1 = r - l;
        this.v1 = b2 - t;
        updateShaderMatrix();
    }

    private float getHorizontalOffset() {
        float f = Float.isNaN(this.L) ? 1.0f : this.H / this.L;
        TextPaint textPaint = this.a;
        String str = this.g1;
        return (((((Float.isNaN(this.u1) ? getMeasuredWidth() : this.u1) - getPaddingLeft()) - getPaddingRight()) - (f * textPaint.measureText(str, 0, str.length()))) * (this.D1 + 1.0f)) / 2.0f;
    }

    private float getVerticalOffset() {
        float f = Float.isNaN(this.L) ? 1.0f : this.H / this.L;
        Paint.FontMetrics fontMetrics = this.a.getFontMetrics();
        float measuredHeight = ((Float.isNaN(this.v1) ? getMeasuredHeight() : this.v1) - getPaddingTop()) - getPaddingBottom();
        float f2 = fontMetrics.descent;
        float f3 = fontMetrics.ascent;
        return (((measuredHeight - ((f2 - f3) * f)) * (1.0f - this.E1)) / 2.0f) - (f * f3);
    }

    private void init(Context context, AttributeSet attrs) {
        setUpTheme(context, attrs);
        if (attrs != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, R.styleable.MotionLabel);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == R.styleable.MotionLabel_android_text) {
                    setText(typedArrayObtainStyledAttributes.getText(index));
                } else if (index == R.styleable.MotionLabel_android_fontFamily) {
                    this.o1 = typedArrayObtainStyledAttributes.getString(index);
                } else if (index == R.styleable.MotionLabel_scaleFromTextSize) {
                    this.L = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, (int) this.L);
                } else if (index == R.styleable.MotionLabel_android_textSize) {
                    this.H = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, (int) this.H);
                } else if (index == R.styleable.MotionLabel_android_textStyle) {
                    this.M = typedArrayObtainStyledAttributes.getInt(index, this.M);
                } else if (index == R.styleable.MotionLabel_android_typeface) {
                    this.N = typedArrayObtainStyledAttributes.getInt(index, this.N);
                } else if (index == R.styleable.MotionLabel_android_textColor) {
                    this.c = typedArrayObtainStyledAttributes.getColor(index, this.c);
                } else if (index == R.styleable.MotionLabel_borderRound) {
                    float dimension = typedArrayObtainStyledAttributes.getDimension(index, this.m);
                    this.m = dimension;
                    setRound(dimension);
                } else if (index == R.styleable.MotionLabel_borderRoundPercent) {
                    float f = typedArrayObtainStyledAttributes.getFloat(index, this.f);
                    this.f = f;
                    setRoundPercent(f);
                } else if (index == R.styleable.MotionLabel_android_gravity) {
                    setGravity(typedArrayObtainStyledAttributes.getInt(index, -1));
                } else if (index == R.styleable.MotionLabel_android_autoSizeTextType) {
                    this.r1 = typedArrayObtainStyledAttributes.getInt(index, 0);
                } else if (index == R.styleable.MotionLabel_textOutlineColor) {
                    this.d = typedArrayObtainStyledAttributes.getInt(index, this.d);
                    this.e = true;
                } else if (index == R.styleable.MotionLabel_textOutlineThickness) {
                    this.Q = typedArrayObtainStyledAttributes.getDimension(index, this.Q);
                    this.e = true;
                } else if (index == R.styleable.MotionLabel_textBackground) {
                    this.w1 = typedArrayObtainStyledAttributes.getDrawable(index);
                    this.e = true;
                } else if (index == R.styleable.MotionLabel_textBackgroundPanX) {
                    this.K1 = typedArrayObtainStyledAttributes.getFloat(index, this.K1);
                } else if (index == R.styleable.MotionLabel_textBackgroundPanY) {
                    this.L1 = typedArrayObtainStyledAttributes.getFloat(index, this.L1);
                } else if (index == R.styleable.MotionLabel_textPanX) {
                    this.D1 = typedArrayObtainStyledAttributes.getFloat(index, this.D1);
                } else if (index == R.styleable.MotionLabel_textPanY) {
                    this.E1 = typedArrayObtainStyledAttributes.getFloat(index, this.E1);
                } else if (index == R.styleable.MotionLabel_textBackgroundRotate) {
                    this.N1 = typedArrayObtainStyledAttributes.getFloat(index, this.N1);
                } else if (index == R.styleable.MotionLabel_textBackgroundZoom) {
                    this.M1 = typedArrayObtainStyledAttributes.getFloat(index, this.M1);
                } else if (index == R.styleable.MotionLabel_textureHeight) {
                    this.B1 = typedArrayObtainStyledAttributes.getDimension(index, this.B1);
                } else if (index == R.styleable.MotionLabel_textureWidth) {
                    this.C1 = typedArrayObtainStyledAttributes.getDimension(index, this.C1);
                } else if (index == R.styleable.MotionLabel_textureEffect) {
                    this.G1 = typedArrayObtainStyledAttributes.getInt(index, this.G1);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        setupTexture();
        e();
    }

    private void setTypefaceFromAttrs(String familyName, int typefaceIndex, int styleIndex) {
        Typeface typefaceCreate;
        if (familyName != null) {
            typefaceCreate = Typeface.create(familyName, styleIndex);
            if (typefaceCreate != null) {
                setTypeface(typefaceCreate);
                return;
            }
        } else {
            typefaceCreate = null;
        }
        if (typefaceIndex == 1) {
            typefaceCreate = Typeface.SANS_SERIF;
        } else if (typefaceIndex == 2) {
            typefaceCreate = Typeface.SERIF;
        } else if (typefaceIndex == 3) {
            typefaceCreate = Typeface.MONOSPACE;
        }
        if (styleIndex <= 0) {
            this.a.setFakeBoldText(false);
            this.a.setTextSkewX(0.0f);
            setTypeface(typefaceCreate);
        } else {
            Typeface typefaceDefaultFromStyle = typefaceCreate == null ? Typeface.defaultFromStyle(styleIndex) : Typeface.create(typefaceCreate, styleIndex);
            setTypeface(typefaceDefaultFromStyle);
            int i = (~(typefaceDefaultFromStyle != null ? typefaceDefaultFromStyle.getStyle() : 0)) & styleIndex;
            this.a.setFakeBoldText((i & 1) != 0);
            this.a.setTextSkewX((i & 2) != 0 ? -0.25f : 0.0f);
        }
    }

    private void setUpTheme(Context context, @l1b AttributeSet attrs) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(androidx.appcompat.R.attr.colorPrimary, typedValue, true);
        TextPaint textPaint = this.a;
        int i = typedValue.data;
        this.c = i;
        textPaint.setColor(i);
    }

    private void setupTexture() {
        if (this.w1 != null) {
            this.A1 = new Matrix();
            int intrinsicWidth = this.w1.getIntrinsicWidth();
            int intrinsicHeight = this.w1.getIntrinsicHeight();
            if (intrinsicWidth <= 0 && (intrinsicWidth = getWidth()) == 0) {
                intrinsicWidth = Float.isNaN(this.C1) ? 128 : (int) this.C1;
            }
            if (intrinsicHeight <= 0 && (intrinsicHeight = getHeight()) == 0) {
                intrinsicHeight = Float.isNaN(this.B1) ? 128 : (int) this.B1;
            }
            if (this.G1 != 0) {
                intrinsicWidth /= 2;
                intrinsicHeight /= 2;
            }
            this.y1 = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(this.y1);
            this.w1.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
            this.w1.setFilterBitmap(true);
            this.w1.draw(canvas);
            if (this.G1 != 0) {
                this.y1 = c(this.y1, 4);
            }
            Bitmap bitmap = this.y1;
            Shader.TileMode tileMode = Shader.TileMode.REPEAT;
            this.z1 = new BitmapShader(bitmap, tileMode, tileMode);
        }
    }

    private void updateShaderMatrix() {
        float f = Float.isNaN(this.K1) ? 0.0f : this.K1;
        float f2 = Float.isNaN(this.L1) ? 0.0f : this.L1;
        float f3 = Float.isNaN(this.M1) ? 1.0f : this.M1;
        float f4 = Float.isNaN(this.N1) ? 0.0f : this.N1;
        this.A1.reset();
        float width = this.y1.getWidth();
        float height = this.y1.getHeight();
        float f5 = Float.isNaN(this.C1) ? this.u1 : this.C1;
        float f6 = Float.isNaN(this.B1) ? this.v1 : this.B1;
        float f7 = f3 * (width * f6 < height * f5 ? f5 / width : f6 / height);
        this.A1.postScale(f7, f7);
        float f8 = width * f7;
        float f9 = f5 - f8;
        float f10 = f7 * height;
        float f11 = f6 - f10;
        if (!Float.isNaN(this.B1)) {
            f11 = this.B1 / 2.0f;
        }
        if (!Float.isNaN(this.C1)) {
            f9 = this.C1 / 2.0f;
        }
        this.A1.postTranslate((((f * f9) + f5) - f8) * 0.5f, (((f2 * f11) + f6) - f10) * 0.5f);
        this.A1.postRotate(f4, f5 / 2.0f, f6 / 2.0f);
        this.z1.setLocalMatrix(this.A1);
    }

    public Bitmap c(Bitmap bitmapOriginal, int factor) {
        System.nanoTime();
        int width = bitmapOriginal.getWidth() / 2;
        int height = bitmapOriginal.getHeight() / 2;
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapOriginal, width, height, true);
        for (int i = 0; i < factor && width >= 32 && height >= 32; i++) {
            width /= 2;
            height /= 2;
            bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapCreateScaledBitmap, width, height, true);
        }
        return bitmapCreateScaledBitmap;
    }

    public void d(float scale) {
        if (this.e || scale != 1.0f) {
            this.b.reset();
            String str = this.g1;
            int length = str.length();
            this.a.getTextBounds(str, 0, length, this.i1);
            this.a.getTextPath(str, 0, length, 0.0f, 0.0f, this.b);
            if (scale != 1.0f) {
                StringBuilder sb = new StringBuilder();
                sb.append(li3.getLoc());
                sb.append(" scale ");
                sb.append(scale);
                Matrix matrix = new Matrix();
                matrix.postScale(scale, scale);
                this.b.transform(matrix);
            }
            Rect rect = this.i1;
            rect.right--;
            rect.left++;
            rect.bottom++;
            rect.top--;
            RectF rectF = new RectF();
            rectF.bottom = getHeight();
            rectF.right = getWidth();
            this.h1 = false;
        }
    }

    public void e() {
        this.k1 = getPaddingLeft();
        this.l1 = getPaddingRight();
        this.m1 = getPaddingTop();
        this.n1 = getPaddingBottom();
        setTypefaceFromAttrs(this.o1, this.N, this.M);
        this.a.setColor(this.c);
        this.a.setStrokeWidth(this.Q);
        this.a.setStyle(Paint.Style.FILL_AND_STROKE);
        this.a.setFlags(128);
        setTextSize(this.H);
        this.a.setAntiAlias(true);
    }

    public float getRound() {
        return this.m;
    }

    public float getRoundPercent() {
        return this.f;
    }

    public float getScaleFromTextSize() {
        return this.L;
    }

    public float getTextBackgroundPanX() {
        return this.K1;
    }

    public float getTextBackgroundPanY() {
        return this.L1;
    }

    public float getTextBackgroundRotate() {
        return this.N1;
    }

    public float getTextBackgroundZoom() {
        return this.M1;
    }

    public int getTextOutlineColor() {
        return this.d;
    }

    public float getTextPanX() {
        return this.D1;
    }

    public float getTextPanY() {
        return this.E1;
    }

    public float getTextureHeight() {
        return this.B1;
    }

    public float getTextureWidth() {
        return this.C1;
    }

    public Typeface getTypeface() {
        return this.a.getTypeface();
    }

    @Override // android.view.View
    public void layout(int l, int t, int r, int b2) {
        super.layout(l, t, r, b2);
        boolean zIsNaN = Float.isNaN(this.L);
        float f = zIsNaN ? 1.0f : this.H / this.L;
        this.u1 = r - l;
        this.v1 = b2 - t;
        if (this.s1) {
            if (this.H1 == null) {
                this.I1 = new Paint();
                this.H1 = new Rect();
                this.I1.set(this.a);
                this.J1 = this.I1.getTextSize();
            }
            Paint paint = this.I1;
            String str = this.g1;
            paint.getTextBounds(str, 0, str.length(), this.H1);
            int iWidth = this.H1.width();
            int iHeight = (int) (this.H1.height() * 1.3f);
            float f2 = (this.u1 - this.l1) - this.k1;
            float f3 = (this.v1 - this.n1) - this.m1;
            if (zIsNaN) {
                float f4 = iWidth;
                float f5 = iHeight;
                if (f4 * f3 > f5 * f2) {
                    this.a.setTextSize((this.J1 * f2) / f4);
                } else {
                    this.a.setTextSize((this.J1 * f3) / f5);
                }
            } else {
                float f6 = iWidth;
                float f7 = iHeight;
                f = f6 * f3 > f7 * f2 ? f2 / f6 : f3 / f7;
            }
        }
        if (this.e || !zIsNaN) {
            adjustTexture(l, t, r, b2);
            d(f);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        float f = Float.isNaN(this.L) ? 1.0f : this.H / this.L;
        super.onDraw(canvas);
        if (!this.e && f == 1.0f) {
            canvas.drawText(this.g1, this.t1 + this.k1 + getHorizontalOffset(), this.m1 + getVerticalOffset(), this.a);
            return;
        }
        if (this.h1) {
            d(f);
        }
        if (this.x1 == null) {
            this.x1 = new Matrix();
        }
        if (!this.e) {
            float horizontalOffset = this.k1 + getHorizontalOffset();
            float verticalOffset = this.m1 + getVerticalOffset();
            this.x1.reset();
            this.x1.preTranslate(horizontalOffset, verticalOffset);
            this.b.transform(this.x1);
            this.a.setColor(this.c);
            this.a.setStyle(Paint.Style.FILL_AND_STROKE);
            this.a.setStrokeWidth(this.Q);
            canvas.drawPath(this.b, this.a);
            this.x1.reset();
            this.x1.preTranslate(-horizontalOffset, -verticalOffset);
            this.b.transform(this.x1);
            return;
        }
        this.F1.set(this.a);
        this.x1.reset();
        float horizontalOffset2 = this.k1 + getHorizontalOffset();
        float verticalOffset2 = this.m1 + getVerticalOffset();
        this.x1.postTranslate(horizontalOffset2, verticalOffset2);
        this.x1.preScale(f, f);
        this.b.transform(this.x1);
        if (this.z1 != null) {
            this.a.setFilterBitmap(true);
            this.a.setShader(this.z1);
        } else {
            this.a.setColor(this.c);
        }
        this.a.setStyle(Paint.Style.FILL);
        this.a.setStrokeWidth(this.Q);
        canvas.drawPath(this.b, this.a);
        if (this.z1 != null) {
            this.a.setShader(null);
        }
        this.a.setColor(this.d);
        this.a.setStyle(Paint.Style.STROKE);
        this.a.setStrokeWidth(this.Q);
        canvas.drawPath(this.b, this.a);
        this.x1.reset();
        this.x1.postTranslate(-horizontalOffset2, -verticalOffset2);
        this.b.transform(this.x1);
        this.a.set(this.F1);
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int mode = View.MeasureSpec.getMode(widthMeasureSpec);
        int mode2 = View.MeasureSpec.getMode(heightMeasureSpec);
        int size = View.MeasureSpec.getSize(widthMeasureSpec);
        int size2 = View.MeasureSpec.getSize(heightMeasureSpec);
        this.s1 = false;
        this.k1 = getPaddingLeft();
        this.l1 = getPaddingRight();
        this.m1 = getPaddingTop();
        this.n1 = getPaddingBottom();
        if (mode != 1073741824 || mode2 != 1073741824) {
            TextPaint textPaint = this.a;
            String str = this.g1;
            textPaint.getTextBounds(str, 0, str.length(), this.i1);
            if (mode != 1073741824) {
                size = (int) (this.i1.width() + 0.99999f);
            }
            size += this.k1 + this.l1;
            if (mode2 != 1073741824) {
                int fontMetricsInt = (int) (this.a.getFontMetricsInt(null) + 0.99999f);
                if (mode2 == Integer.MIN_VALUE) {
                    fontMetricsInt = Math.min(size2, fontMetricsInt);
                }
                size2 = this.m1 + this.n1 + fontMetricsInt;
            }
        } else if (this.r1 != 0) {
            this.s1 = true;
        }
        setMeasuredDimension(size, size2);
    }

    @nrf({"RtlHardcoded"})
    public void setGravity(int gravity) {
        if ((gravity & py6.d) == 0) {
            gravity |= 8388611;
        }
        if ((gravity & 112) == 0) {
            gravity |= 48;
        }
        if (gravity != this.q1) {
            invalidate();
        }
        this.q1 = gravity;
        int i = gravity & 112;
        if (i == 48) {
            this.E1 = -1.0f;
        } else if (i != 80) {
            this.E1 = 0.0f;
        } else {
            this.E1 = 1.0f;
        }
        int i2 = gravity & py6.d;
        if (i2 != 3) {
            if (i2 != 5) {
                if (i2 != 8388611) {
                    if (i2 != 8388613) {
                        this.D1 = 0.0f;
                        return;
                    }
                }
            }
            this.D1 = 1.0f;
            return;
        }
        this.D1 = -1.0f;
    }

    @smd(21)
    public void setRound(float round) {
        if (Float.isNaN(round)) {
            this.m = round;
            float f = this.f;
            this.f = -1.0f;
            setRoundPercent(f);
            return;
        }
        boolean z = this.m != round;
        this.m = round;
        if (round != 0.0f) {
            if (this.b == null) {
                this.b = new Path();
            }
            if (this.F == null) {
                this.F = new RectF();
            }
            if (this.C == null) {
                b bVar = new b();
                this.C = bVar;
                setOutlineProvider(bVar);
            }
            setClipToOutline(true);
            this.F.set(0.0f, 0.0f, getWidth(), getHeight());
            this.b.reset();
            Path path = this.b;
            RectF rectF = this.F;
            float f2 = this.m;
            path.addRoundRect(rectF, f2, f2, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z) {
            invalidateOutline();
        }
    }

    @smd(21)
    public void setRoundPercent(float round) {
        boolean z = this.f != round;
        this.f = round;
        if (round != 0.0f) {
            if (this.b == null) {
                this.b = new Path();
            }
            if (this.F == null) {
                this.F = new RectF();
            }
            if (this.C == null) {
                a aVar = new a();
                this.C = aVar;
                setOutlineProvider(aVar);
            }
            setClipToOutline(true);
            int width = getWidth();
            int height = getHeight();
            float fMin = (Math.min(width, height) * this.f) / 2.0f;
            this.F.set(0.0f, 0.0f, width, height);
            this.b.reset();
            this.b.addRoundRect(this.F, fMin, fMin, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z) {
            invalidateOutline();
        }
    }

    public void setScaleFromTextSize(float size) {
        this.L = size;
    }

    public void setText(CharSequence text) {
        this.g1 = text.toString();
        invalidate();
    }

    public void setTextBackgroundPanX(float pan) {
        this.K1 = pan;
        updateShaderMatrix();
        invalidate();
    }

    public void setTextBackgroundPanY(float pan) {
        this.L1 = pan;
        updateShaderMatrix();
        invalidate();
    }

    public void setTextBackgroundRotate(float rotation) {
        this.N1 = rotation;
        updateShaderMatrix();
        invalidate();
    }

    public void setTextBackgroundZoom(float zoom) {
        this.M1 = zoom;
        updateShaderMatrix();
        invalidate();
    }

    public void setTextFillColor(int color) {
        this.c = color;
        invalidate();
    }

    public void setTextOutlineColor(int color) {
        this.d = color;
        this.e = true;
        invalidate();
    }

    public void setTextOutlineThickness(float width) {
        this.Q = width;
        this.e = true;
        if (Float.isNaN(width)) {
            this.Q = 1.0f;
            this.e = false;
        }
        invalidate();
    }

    public void setTextPanX(float textPanX) {
        this.D1 = textPanX;
        invalidate();
    }

    public void setTextPanY(float textPanY) {
        this.E1 = textPanY;
        invalidate();
    }

    public void setTextSize(float size) {
        this.H = size;
        StringBuilder sb = new StringBuilder();
        sb.append(li3.getLoc());
        sb.append(ou6.a.d);
        sb.append(size);
        sb.append(" / ");
        sb.append(this.L);
        TextPaint textPaint = this.a;
        if (!Float.isNaN(this.L)) {
            size = this.L;
        }
        textPaint.setTextSize(size);
        d(Float.isNaN(this.L) ? 1.0f : this.H / this.L);
        requestLayout();
        invalidate();
    }

    public void setTextureHeight(float mTextureHeight) {
        this.B1 = mTextureHeight;
        updateShaderMatrix();
        invalidate();
    }

    public void setTextureWidth(float mTextureWidth) {
        this.C1 = mTextureWidth;
        updateShaderMatrix();
        invalidate();
    }

    public void setTypeface(Typeface tf) {
        if (this.a.getTypeface() != tf) {
            this.a.setTypeface(tf);
            if (this.p1 != null) {
                this.p1 = null;
                requestLayout();
                invalidate();
            }
        }
    }

    @Override // defpackage.ys5
    public void layout(float l, float t, float r, float b2) {
        int i = (int) (l + 0.5f);
        this.t1 = l - i;
        int i2 = (int) (r + 0.5f);
        int i3 = i2 - i;
        int i4 = (int) (b2 + 0.5f);
        int i5 = (int) (0.5f + t);
        int i6 = i4 - i5;
        float f = r - l;
        this.u1 = f;
        float f2 = b2 - t;
        this.v1 = f2;
        adjustTexture(l, t, r, b2);
        if (getMeasuredHeight() == i6 && getMeasuredWidth() == i3) {
            super.layout(i, i5, i2, i4);
        } else {
            measure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), View.MeasureSpec.makeMeasureSpec(i6, 1073741824));
            super.layout(i, i5, i2, i4);
        }
        if (this.s1) {
            if (this.H1 == null) {
                this.I1 = new Paint();
                this.H1 = new Rect();
                this.I1.set(this.a);
                this.J1 = this.I1.getTextSize();
            }
            this.u1 = f;
            this.v1 = f2;
            Paint paint = this.I1;
            String str = this.g1;
            paint.getTextBounds(str, 0, str.length(), this.H1);
            int iWidth = this.H1.width();
            float fHeight = this.H1.height() * 1.3f;
            float f3 = (f - this.l1) - this.k1;
            float f4 = (f2 - this.n1) - this.m1;
            float f5 = iWidth;
            if (f5 * f4 > fHeight * f3) {
                this.a.setTextSize((this.J1 * f3) / f5);
            } else {
                this.a.setTextSize((this.J1 * f4) / fHeight);
            }
            if (this.e || !Float.isNaN(this.L)) {
                d(Float.isNaN(this.L) ? 1.0f : this.H / this.L);
            }
        }
    }

    public MotionLabel(Context context, @l1b AttributeSet attrs) {
        super(context, attrs);
        this.a = new TextPaint();
        this.b = new Path();
        this.c = 65535;
        this.d = 65535;
        this.e = false;
        this.f = 0.0f;
        this.m = Float.NaN;
        this.H = 48.0f;
        this.L = Float.NaN;
        this.Q = 0.0f;
        this.g1 = "Hello World";
        this.h1 = true;
        this.i1 = new Rect();
        this.k1 = 1;
        this.l1 = 1;
        this.m1 = 1;
        this.n1 = 1;
        this.q1 = 8388659;
        this.r1 = 0;
        this.s1 = false;
        this.B1 = Float.NaN;
        this.C1 = Float.NaN;
        this.D1 = 0.0f;
        this.E1 = 0.0f;
        this.F1 = new Paint();
        this.G1 = 0;
        this.K1 = Float.NaN;
        this.L1 = Float.NaN;
        this.M1 = Float.NaN;
        this.N1 = Float.NaN;
        init(context, attrs);
    }

    public MotionLabel(Context context, @l1b AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.a = new TextPaint();
        this.b = new Path();
        this.c = 65535;
        this.d = 65535;
        this.e = false;
        this.f = 0.0f;
        this.m = Float.NaN;
        this.H = 48.0f;
        this.L = Float.NaN;
        this.Q = 0.0f;
        this.g1 = "Hello World";
        this.h1 = true;
        this.i1 = new Rect();
        this.k1 = 1;
        this.l1 = 1;
        this.m1 = 1;
        this.n1 = 1;
        this.q1 = 8388659;
        this.r1 = 0;
        this.s1 = false;
        this.B1 = Float.NaN;
        this.C1 = Float.NaN;
        this.D1 = 0.0f;
        this.E1 = 0.0f;
        this.F1 = new Paint();
        this.G1 = 0;
        this.K1 = Float.NaN;
        this.L1 = Float.NaN;
        this.M1 = Float.NaN;
        this.N1 = Float.NaN;
        init(context, attrs);
    }
}
