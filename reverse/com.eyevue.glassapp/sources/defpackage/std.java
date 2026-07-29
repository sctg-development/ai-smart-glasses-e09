package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes7.dex */
public class std extends e21 {
    public static final int g = 1;
    public static final String h = "jp.wasabeef.glide.transformations.RoundedCornersTransformation.1";
    public final int c;
    public final int d;
    public final int e;
    public final b f;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[b.values().length];
            a = iArr;
            try {
                iArr[b.ALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[b.TOP_LEFT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[b.TOP_RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[b.BOTTOM_LEFT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[b.BOTTOM_RIGHT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[b.TOP.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[b.BOTTOM.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[b.LEFT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[b.RIGHT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[b.OTHER_TOP_LEFT.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[b.OTHER_TOP_RIGHT.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[b.OTHER_BOTTOM_LEFT.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                a[b.OTHER_BOTTOM_RIGHT.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                a[b.DIAGONAL_FROM_TOP_LEFT.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                a[b.DIAGONAL_FROM_TOP_RIGHT.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
        }
    }

    public enum b {
        ALL,
        TOP_LEFT,
        TOP_RIGHT,
        BOTTOM_LEFT,
        BOTTOM_RIGHT,
        TOP,
        BOTTOM,
        LEFT,
        RIGHT,
        OTHER_TOP_LEFT,
        OTHER_TOP_RIGHT,
        OTHER_BOTTOM_LEFT,
        OTHER_BOTTOM_RIGHT,
        DIAGONAL_FROM_TOP_LEFT,
        DIAGONAL_FROM_TOP_RIGHT
    }

    public std(int radius, int margin) {
        this(radius, margin, b.ALL);
    }

    private void drawBottomLeftRoundRect(Canvas canvas, Paint paint, float right, float bottom) {
        int i = this.e;
        int i2 = this.d;
        RectF rectF = new RectF(i, bottom - i2, i + i2, bottom);
        int i3 = this.c;
        canvas.drawRoundRect(rectF, i3, i3, paint);
        int i4 = this.e;
        canvas.drawRect(new RectF(i4, i4, i4 + this.d, bottom - this.c), paint);
        int i5 = this.e;
        canvas.drawRect(new RectF(this.c + i5, i5, right, bottom), paint);
    }

    private void drawBottomRightRoundRect(Canvas canvas, Paint paint, float right, float bottom) {
        int i = this.d;
        RectF rectF = new RectF(right - i, bottom - i, right, bottom);
        int i2 = this.c;
        canvas.drawRoundRect(rectF, i2, i2, paint);
        int i3 = this.e;
        canvas.drawRect(new RectF(i3, i3, right - this.c, bottom), paint);
        int i4 = this.c;
        canvas.drawRect(new RectF(right - i4, this.e, right, bottom - i4), paint);
    }

    private void drawBottomRoundRect(Canvas canvas, Paint paint, float right, float bottom) {
        RectF rectF = new RectF(this.e, bottom - this.d, right, bottom);
        int i = this.c;
        canvas.drawRoundRect(rectF, i, i, paint);
        int i2 = this.e;
        canvas.drawRect(new RectF(i2, i2, right, bottom - this.c), paint);
    }

    private void drawDiagonalFromTopLeftRoundRect(Canvas canvas, Paint paint, float right, float bottom) {
        int i = this.e;
        int i2 = this.d;
        RectF rectF = new RectF(i, i, i + i2, i + i2);
        int i3 = this.c;
        canvas.drawRoundRect(rectF, i3, i3, paint);
        int i4 = this.d;
        RectF rectF2 = new RectF(right - i4, bottom - i4, right, bottom);
        int i5 = this.c;
        canvas.drawRoundRect(rectF2, i5, i5, paint);
        int i6 = this.e;
        int i7 = this.c;
        canvas.drawRect(new RectF(i6, i6 + i7, right - i7, bottom), paint);
        int i8 = this.e;
        int i9 = this.c;
        canvas.drawRect(new RectF(i8 + i9, i8, right, bottom - i9), paint);
    }

    private void drawDiagonalFromTopRightRoundRect(Canvas canvas, Paint paint, float right, float bottom) {
        int i = this.d;
        int i2 = this.e;
        RectF rectF = new RectF(right - i, i2, right, i2 + i);
        int i3 = this.c;
        canvas.drawRoundRect(rectF, i3, i3, paint);
        int i4 = this.e;
        int i5 = this.d;
        RectF rectF2 = new RectF(i4, bottom - i5, i4 + i5, bottom);
        int i6 = this.c;
        canvas.drawRoundRect(rectF2, i6, i6, paint);
        int i7 = this.e;
        int i8 = this.c;
        canvas.drawRect(new RectF(i7, i7, right - i8, bottom - i8), paint);
        int i9 = this.e;
        int i10 = this.c;
        canvas.drawRect(new RectF(i9 + i10, i9 + i10, right, bottom), paint);
    }

    private void drawLeftRoundRect(Canvas canvas, Paint paint, float right, float bottom) {
        int i = this.e;
        RectF rectF = new RectF(i, i, i + this.d, bottom);
        int i2 = this.c;
        canvas.drawRoundRect(rectF, i2, i2, paint);
        int i3 = this.e;
        canvas.drawRect(new RectF(this.c + i3, i3, right, bottom), paint);
    }

    private void drawOtherBottomLeftRoundRect(Canvas canvas, Paint paint, float right, float bottom) {
        int i = this.e;
        RectF rectF = new RectF(i, i, right, i + this.d);
        int i2 = this.c;
        canvas.drawRoundRect(rectF, i2, i2, paint);
        RectF rectF2 = new RectF(right - this.d, this.e, right, bottom);
        int i3 = this.c;
        canvas.drawRoundRect(rectF2, i3, i3, paint);
        int i4 = this.e;
        int i5 = this.c;
        canvas.drawRect(new RectF(i4, i4 + i5, right - i5, bottom), paint);
    }

    private void drawOtherBottomRightRoundRect(Canvas canvas, Paint paint, float right, float bottom) {
        int i = this.e;
        RectF rectF = new RectF(i, i, right, i + this.d);
        int i2 = this.c;
        canvas.drawRoundRect(rectF, i2, i2, paint);
        int i3 = this.e;
        RectF rectF2 = new RectF(i3, i3, i3 + this.d, bottom);
        int i4 = this.c;
        canvas.drawRoundRect(rectF2, i4, i4, paint);
        int i5 = this.e;
        int i6 = this.c;
        canvas.drawRect(new RectF(i5 + i6, i5 + i6, right, bottom), paint);
    }

    private void drawOtherTopLeftRoundRect(Canvas canvas, Paint paint, float right, float bottom) {
        RectF rectF = new RectF(this.e, bottom - this.d, right, bottom);
        int i = this.c;
        canvas.drawRoundRect(rectF, i, i, paint);
        RectF rectF2 = new RectF(right - this.d, this.e, right, bottom);
        int i2 = this.c;
        canvas.drawRoundRect(rectF2, i2, i2, paint);
        int i3 = this.e;
        int i4 = this.c;
        canvas.drawRect(new RectF(i3, i3, right - i4, bottom - i4), paint);
    }

    private void drawOtherTopRightRoundRect(Canvas canvas, Paint paint, float right, float bottom) {
        int i = this.e;
        RectF rectF = new RectF(i, i, i + this.d, bottom);
        int i2 = this.c;
        canvas.drawRoundRect(rectF, i2, i2, paint);
        RectF rectF2 = new RectF(this.e, bottom - this.d, right, bottom);
        int i3 = this.c;
        canvas.drawRoundRect(rectF2, i3, i3, paint);
        int i4 = this.e;
        int i5 = this.c;
        canvas.drawRect(new RectF(i4 + i5, i4, right, bottom - i5), paint);
    }

    private void drawRightRoundRect(Canvas canvas, Paint paint, float right, float bottom) {
        RectF rectF = new RectF(right - this.d, this.e, right, bottom);
        int i = this.c;
        canvas.drawRoundRect(rectF, i, i, paint);
        int i2 = this.e;
        canvas.drawRect(new RectF(i2, i2, right - this.c, bottom), paint);
    }

    private void drawRoundRect(Canvas canvas, Paint paint, float width, float height) {
        int i = this.e;
        float f = width - i;
        float f2 = height - i;
        switch (a.a[this.f.ordinal()]) {
            case 1:
                int i2 = this.e;
                RectF rectF = new RectF(i2, i2, f, f2);
                int i3 = this.c;
                canvas.drawRoundRect(rectF, i3, i3, paint);
                break;
            case 2:
                drawTopLeftRoundRect(canvas, paint, f, f2);
                break;
            case 3:
                drawTopRightRoundRect(canvas, paint, f, f2);
                break;
            case 4:
                drawBottomLeftRoundRect(canvas, paint, f, f2);
                break;
            case 5:
                drawBottomRightRoundRect(canvas, paint, f, f2);
                break;
            case 6:
                drawTopRoundRect(canvas, paint, f, f2);
                break;
            case 7:
                drawBottomRoundRect(canvas, paint, f, f2);
                break;
            case 8:
                drawLeftRoundRect(canvas, paint, f, f2);
                break;
            case 9:
                drawRightRoundRect(canvas, paint, f, f2);
                break;
            case 10:
                drawOtherTopLeftRoundRect(canvas, paint, f, f2);
                break;
            case 11:
                drawOtherTopRightRoundRect(canvas, paint, f, f2);
                break;
            case 12:
                drawOtherBottomLeftRoundRect(canvas, paint, f, f2);
                break;
            case 13:
                drawOtherBottomRightRoundRect(canvas, paint, f, f2);
                break;
            case 14:
                drawDiagonalFromTopLeftRoundRect(canvas, paint, f, f2);
                break;
            case 15:
                drawDiagonalFromTopRightRoundRect(canvas, paint, f, f2);
                break;
            default:
                int i4 = this.e;
                RectF rectF2 = new RectF(i4, i4, f, f2);
                int i5 = this.c;
                canvas.drawRoundRect(rectF2, i5, i5, paint);
                break;
        }
    }

    private void drawTopLeftRoundRect(Canvas canvas, Paint paint, float right, float bottom) {
        int i = this.e;
        int i2 = this.d;
        RectF rectF = new RectF(i, i, i + i2, i + i2);
        int i3 = this.c;
        canvas.drawRoundRect(rectF, i3, i3, paint);
        int i4 = this.e;
        int i5 = this.c;
        canvas.drawRect(new RectF(i4, i4 + i5, i4 + i5, bottom), paint);
        int i6 = this.e;
        canvas.drawRect(new RectF(this.c + i6, i6, right, bottom), paint);
    }

    private void drawTopRightRoundRect(Canvas canvas, Paint paint, float right, float bottom) {
        int i = this.d;
        int i2 = this.e;
        RectF rectF = new RectF(right - i, i2, right, i2 + i);
        int i3 = this.c;
        canvas.drawRoundRect(rectF, i3, i3, paint);
        int i4 = this.e;
        canvas.drawRect(new RectF(i4, i4, right - this.c, bottom), paint);
        int i5 = this.c;
        canvas.drawRect(new RectF(right - i5, this.e + i5, right, bottom), paint);
    }

    private void drawTopRoundRect(Canvas canvas, Paint paint, float right, float bottom) {
        int i = this.e;
        RectF rectF = new RectF(i, i, right, i + this.d);
        int i2 = this.c;
        canvas.drawRoundRect(rectF, i2, i2, paint);
        int i3 = this.e;
        canvas.drawRect(new RectF(i3, i3 + this.c, right, bottom), paint);
    }

    @Override // defpackage.e21
    public Bitmap b(@kya Context context, @kya y11 pool, @kya Bitmap toTransform, int outWidth, int outHeight) {
        int width = toTransform.getWidth();
        int height = toTransform.getHeight();
        Bitmap bitmap = pool.get(width, height, Bitmap.Config.ARGB_8888);
        bitmap.setHasAlpha(true);
        a(toTransform, bitmap);
        Canvas canvas = new Canvas(bitmap);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint.setShader(new BitmapShader(toTransform, tileMode, tileMode));
        drawRoundRect(canvas, paint, width, height);
        return bitmap;
    }

    @Override // defpackage.e21, defpackage.md8
    public boolean equals(Object o) {
        if (o instanceof std) {
            std stdVar = (std) o;
            if (stdVar.c == this.c && stdVar.d == this.d && stdVar.e == this.e && stdVar.f == this.f) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.e21, defpackage.md8
    public int hashCode() {
        return 425235636 + (this.c * 10000) + (this.d * 1000) + (this.e * 100) + (this.f.ordinal() * 10);
    }

    public String toString() {
        return "RoundedTransformation(radius=" + this.c + ", margin=" + this.e + ", diameter=" + this.d + ", cornerType=" + this.f.name() + wja.d;
    }

    @Override // defpackage.e21, defpackage.md8
    public void updateDiskCacheKey(@kya MessageDigest messageDigest) {
        messageDigest.update((h + this.c + this.d + this.e + this.f).getBytes(md8.b));
    }

    public std(int radius, int margin, b cornerType) {
        this.c = radius;
        this.d = radius * 2;
        this.e = margin;
        this.f = cornerType;
    }
}
