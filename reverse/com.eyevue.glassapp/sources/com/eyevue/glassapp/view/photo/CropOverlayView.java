package com.eyevue.glassapp.view.photo;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.github.chrisbanes.photoview.PhotoView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import defpackage.ddf;
import defpackage.dza;
import defpackage.gb8;
import defpackage.k1b;
import defpackage.oo3;
import defpackage.qv4;
import defpackage.sv4;
import defpackage.t08;
import defpackage.y6d;

/* JADX INFO: loaded from: classes4.dex */
@ddf(parameters = 0)
public final class CropOverlayView extends View {

    @dza
    public static final a L = new a(null);
    public static final int M = 8;
    public static final float N = 2.0f;
    public static final float Q = 30.0f;
    public static final float g1 = 5.0f;
    public static final float h1 = 20.0f;
    public static final float i1 = 50.0f;
    public static final float j1 = 80.0f;
    public static final float k1 = 30.0f;

    @k1b
    public PhotoView C;

    @k1b
    public RectF F;

    @k1b
    public c H;

    @dza
    public RectF a;

    @dza
    public final Paint b;

    @dza
    public final Paint c;

    @dza
    public final Paint d;
    public float e;
    public float f;

    @dza
    public b m;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        private a() {
        }
    }

    public enum b {
        TOP_LEFT,
        TOP_RIGHT,
        BOTTOM_LEFT,
        BOTTOM_RIGHT,
        TOP,
        BOTTOM,
        LEFT,
        RIGHT,
        INSIDE,
        NONE;

        public static final /* synthetic */ qv4 M = sv4.enumEntries(values());

        @dza
        public static qv4<b> getEntries() {
            return M;
        }
    }

    public interface c {
        void onCropChanged(@dza RectF rectF, @k1b Bitmap bitmap);
    }

    public /* synthetic */ class d {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[b.values().length];
            try {
                iArr[b.TOP_LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[b.TOP_RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[b.BOTTOM_LEFT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[b.BOTTOM_RIGHT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[b.TOP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[b.BOTTOM.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[b.LEFT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[b.RIGHT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[b.INSIDE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            a = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @gb8
    public CropOverlayView(@dza Context context) {
        this(context, null, 0, 6, null);
        t08.checkNotNullParameter(context, "context");
    }

    private final void drawCornerSafe(Canvas canvas, float f, float f2, float f3, float f4) {
        float f5 = f3 > 0.0f ? f : f + f3;
        float f6 = f3 > 0.0f ? f + f3 : f;
        if (f5 >= 0.0f && f6 <= getWidth()) {
            canvas.drawLine(f, f2, f + f3, f2, this.c);
        }
        float f7 = f4 > 0.0f ? f2 : f2 + f4;
        float f8 = f4 > 0.0f ? f2 + f4 : f2;
        if (f7 < 0.0f || f8 > getHeight()) {
            return;
        }
        canvas.drawLine(f, f2, f, f2 + f4, this.c);
    }

    private final void ensureRectInsideImage() {
        RectF rectF = this.F;
        if (rectF == null) {
            return;
        }
        RectF rectF2 = this.a;
        float f = rectF2.left;
        float f2 = rectF.left;
        if (f < f2) {
            rectF2.left = f2;
        }
        float f3 = rectF2.top;
        float f4 = rectF.top;
        if (f3 < f4) {
            rectF2.top = f4;
        }
        float f5 = rectF2.right;
        float f6 = rectF.right;
        if (f5 > f6) {
            rectF2.right = f6;
        }
        float f7 = rectF2.bottom;
        float f8 = rectF.bottom;
        if (f7 > f8) {
            rectF2.bottom = f8;
        }
        if (rectF2.left < 0.0f) {
            rectF2.left = 0.0f;
        }
        if (rectF2.top < 0.0f) {
            rectF2.top = 0.0f;
        }
        if (rectF2.right > getWidth()) {
            this.a.right = getWidth();
        }
        if (this.a.bottom > getHeight()) {
            this.a.bottom = getHeight();
        }
        if (this.a.width() < 80.0f) {
            float fCenterX = this.a.centerX();
            this.a.left = Math.max(0.0f, fCenterX - 40.0f);
            this.a.right = Math.min(getWidth(), fCenterX + 40.0f);
        }
        if (this.a.height() < 80.0f) {
            float fCenterY = this.a.centerY();
            this.a.top = Math.max(0.0f, fCenterY - 40.0f);
            this.a.bottom = Math.min(getHeight(), fCenterY + 40.0f);
        }
    }

    private final b getPressedHandle(float f, float f2) {
        RectF rectF = this.a;
        if (isInExtendedCorner(f, f2, rectF.left, rectF.top)) {
            return b.TOP_LEFT;
        }
        RectF rectF2 = this.a;
        if (isInExtendedCorner(f, f2, rectF2.right, rectF2.top)) {
            return b.TOP_RIGHT;
        }
        RectF rectF3 = this.a;
        if (isInExtendedCorner(f, f2, rectF3.left, rectF3.bottom)) {
            return b.BOTTOM_LEFT;
        }
        RectF rectF4 = this.a;
        if (isInExtendedCorner(f, f2, rectF4.right, rectF4.bottom)) {
            return b.BOTTOM_RIGHT;
        }
        if (isOnTopEdge(f, f2)) {
            return b.TOP;
        }
        if (isOnBottomEdge(f, f2)) {
            return b.BOTTOM;
        }
        if (isOnLeftEdge(f, f2)) {
            return b.LEFT;
        }
        if (isOnRightEdge(f, f2)) {
            return b.RIGHT;
        }
        return this.a.contains(f, f2) ? b.INSIDE : b.NONE;
    }

    private final void handleMove(float f, float f2) {
        float f3 = f - this.e;
        float f4 = f2 - this.f;
        switch (d.a[this.m.ordinal()]) {
            case 1:
                resizeRect(f3, f4, 0.0f, 0.0f);
                break;
            case 2:
                resizeRect(0.0f, f4, f3, 0.0f);
                break;
            case 3:
                resizeRect(f3, 0.0f, 0.0f, f4);
                break;
            case 4:
                resizeRect(0.0f, 0.0f, f3, f4);
                break;
            case 5:
                resizeRect(0.0f, f4, 0.0f, 0.0f);
                break;
            case 6:
                resizeRect(0.0f, 0.0f, 0.0f, f4);
                break;
            case 7:
                resizeRect(f3, 0.0f, 0.0f, 0.0f);
                break;
            case 8:
                resizeRect(0.0f, 0.0f, f3, 0.0f);
                break;
            case 9:
                moveRect(f3, f4);
                break;
        }
    }

    private final boolean isInExtendedCorner(float f, float f2, float f3, float f4) {
        return new RectF(f3 - 50.0f, f4 - 50.0f, f3 + 50.0f, f4 + 50.0f).contains(f, f2);
    }

    private final boolean isOnBottomEdge(float f, float f2) {
        RectF rectF = this.a;
        if (f >= rectF.left && f <= rectF.right) {
            float f3 = rectF.bottom;
            if (f2 >= f3 - 30.0f && f2 <= f3 + 30.0f) {
                return true;
            }
        }
        return false;
    }

    private final boolean isOnLeftEdge(float f, float f2) {
        RectF rectF = this.a;
        if (f2 >= rectF.top && f2 <= rectF.bottom) {
            float f3 = rectF.left;
            if (f >= f3 - 30.0f && f <= f3 + 30.0f) {
                return true;
            }
        }
        return false;
    }

    private final boolean isOnRightEdge(float f, float f2) {
        RectF rectF = this.a;
        if (f2 >= rectF.top && f2 <= rectF.bottom) {
            float f3 = rectF.right;
            if (f >= f3 - 30.0f && f <= f3 + 30.0f) {
                return true;
            }
        }
        return false;
    }

    private final boolean isOnTopEdge(float f, float f2) {
        RectF rectF = this.a;
        if (f >= rectF.left && f <= rectF.right) {
            float f3 = rectF.top;
            if (f2 >= f3 - 30.0f && f2 <= f3 + 30.0f) {
                return true;
            }
        }
        return false;
    }

    private final void moveRect(float f, float f2) {
        RectF rectF = this.a;
        float width = rectF.left + f;
        float height = rectF.top + f2;
        float width2 = rectF.right + f;
        float height2 = rectF.bottom + f2;
        RectF rectF2 = this.F;
        if (rectF2 == null) {
            return;
        }
        float f3 = rectF2.left;
        if (width < f3) {
            width2 += f3 - width;
            width = f3;
        }
        float f4 = rectF2.top;
        if (height < f4) {
            height2 += f4 - height;
            height = f4;
        }
        float f5 = rectF2.right;
        if (width2 > f5) {
            width -= width2 - f5;
            width2 = f5;
        }
        float f6 = rectF2.bottom;
        if (height2 > f6) {
            height -= height2 - f6;
            height2 = f6;
        }
        if (width < 0.0f) {
            width2 += -width;
            width = 0.0f;
        }
        if (height < 0.0f) {
            height2 += -height;
            height = 0.0f;
        }
        if (width2 > getWidth()) {
            width -= width2 - getWidth();
            width2 = getWidth();
        }
        if (height2 > getHeight()) {
            height -= height2 - getHeight();
            height2 = getHeight();
        }
        this.a.set(width, height, width2, height2);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0034  */
    /* JADX WARN: Code duplicated, block: B:18:0x0039  */
    private final void resizeRect(float f, float f2, float f3, float f4) {
        RectF rectF = this.a;
        float f5 = rectF.left + f;
        float f6 = rectF.top + f2;
        float f7 = rectF.right + f3;
        float f8 = rectF.bottom + f4;
        if (f7 - f5 < 80.0f) {
            int i = d.a[this.m.ordinal()];
            if (i == 1) {
                f5 = this.a.left;
            } else if (i == 2) {
                f7 = this.a.right;
            } else if (i == 3) {
                f5 = this.a.left;
            } else if (i == 4) {
                f7 = this.a.right;
            } else if (i == 7) {
                f5 = this.a.left;
            } else if (i == 8) {
                f7 = this.a.right;
            }
        }
        if (f8 - f6 < 80.0f) {
            switch (d.a[this.m.ordinal()]) {
                case 1:
                case 2:
                case 5:
                    f6 = this.a.top;
                    break;
                case 3:
                case 4:
                case 6:
                    f8 = this.a.bottom;
                    break;
            }
        }
        RectF rectF2 = this.F;
        if (rectF2 == null) {
            return;
        }
        this.a.set(y6d.coerceAtLeast(y6d.coerceIn(f5, rectF2.left, this.a.right - 80.0f), 0.0f), y6d.coerceAtLeast(y6d.coerceIn(f6, rectF2.top, this.a.bottom - 80.0f), 0.0f), y6d.coerceAtMost(y6d.coerceIn(f7, this.a.left + 80.0f, rectF2.right), getWidth()), y6d.coerceAtMost(y6d.coerceIn(f8, this.a.top + 80.0f, rectF2.bottom), getHeight()));
    }

    private final void updateCropRectToImageBounds() {
        RectF displayRect;
        PhotoView photoView = this.C;
        if (photoView == null || (displayRect = photoView.getDisplayRect()) == null) {
            return;
        }
        this.F = new RectF(displayRect);
        this.a.set(displayRect);
        ensureRectInsideImage();
        invalidate();
    }

    @dza
    public final RectF getCropRect() {
        return new RectF(this.a);
    }

    @k1b
    public final Bitmap getCroppedBitmap() {
        RectF displayRect;
        PhotoView photoView = this.C;
        if (photoView == null || this.a.isEmpty()) {
            return null;
        }
        try {
            Drawable drawable = photoView.getDrawable();
            if (drawable == null || (displayRect = photoView.getDisplayRect()) == null) {
                return null;
            }
            float intrinsicWidth = drawable.getIntrinsicWidth() / displayRect.width();
            float intrinsicHeight = drawable.getIntrinsicHeight() / displayRect.height();
            RectF rectF = this.a;
            int i = (int) ((rectF.left - displayRect.left) * intrinsicWidth);
            int i2 = (int) ((rectF.top - displayRect.top) * intrinsicHeight);
            int iWidth = (int) (rectF.width() * intrinsicWidth);
            int iHeight = (int) (this.a.height() * intrinsicHeight);
            int iMax = Math.max(0, i);
            int iMax2 = Math.max(0, i2);
            int iMin = Math.min(drawable.getIntrinsicWidth() - iMax, iWidth);
            int iMin2 = Math.min(drawable.getIntrinsicHeight() - iMax2, iHeight);
            if (iMin > 0 && iMin2 > 0) {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
                t08.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
                drawable.draw(canvas);
                return Bitmap.createBitmap(bitmapCreateBitmap, iMax, iMax2, iMin, iMin2);
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override // android.view.View
    public void onDraw(@dza Canvas canvas) {
        t08.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (this.a.isEmpty()) {
            return;
        }
        canvas.save();
        canvas.clipRect(0.0f, 0.0f, getWidth(), getHeight());
        canvas.drawRect(this.a, this.b);
        RectF rectF = this.a;
        drawCornerSafe(canvas, rectF.left, rectF.top, 30.0f, 30.0f);
        RectF rectF2 = this.a;
        drawCornerSafe(canvas, rectF2.right, rectF2.top, -30.0f, 30.0f);
        RectF rectF3 = this.a;
        drawCornerSafe(canvas, rectF3.left, rectF3.bottom, 30.0f, -30.0f);
        RectF rectF4 = this.a;
        drawCornerSafe(canvas, rectF4.right, rectF4.bottom, -30.0f, -30.0f);
        RectF rectF5 = this.a;
        float f = 2;
        float fWidth = rectF5.left + (rectF5.width() / f);
        RectF rectF6 = this.a;
        float fHeight = rectF6.top + (rectF6.height() / f);
        float f2 = fWidth - 20.0f;
        float fMax = Math.max(this.a.left, f2);
        float f3 = fWidth + 20.0f;
        float fMin = Math.min(this.a.right, f3);
        if (fMax < fMin) {
            float f4 = this.a.top;
            canvas.drawLine(fMax, f4, fMin, f4, this.d);
        }
        float fMax2 = Math.max(this.a.left, f2);
        float fMin2 = Math.min(this.a.right, f3);
        if (fMax2 < fMin2) {
            float f5 = this.a.bottom;
            canvas.drawLine(fMax2, f5, fMin2, f5, this.d);
        }
        float f6 = fHeight - 20.0f;
        float fMax3 = Math.max(this.a.top, f6);
        float f7 = fHeight + 20.0f;
        float fMin3 = Math.min(this.a.bottom, f7);
        if (fMax3 < fMin3) {
            float f8 = this.a.left;
            canvas.drawLine(f8, fMax3, f8, fMin3, this.d);
        }
        float fMax4 = Math.max(this.a.top, f6);
        float fMin4 = Math.min(this.a.bottom, f7);
        if (fMax4 < fMin4) {
            float f9 = this.a.right;
            canvas.drawLine(f9, fMax4, f9, fMin4, this.d);
        }
        canvas.restore();
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        updateCropRectToImageBounds();
    }

    @Override // android.view.View
    public boolean onTouchEvent(@dza MotionEvent motionEvent) {
        t08.checkNotNullParameter(motionEvent, "event");
        if (this.C != null && this.F != null) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action != 1) {
                    if (action == 2) {
                        if (this.m == b.NONE) {
                            return false;
                        }
                        handleMove(x, y);
                        this.e = x;
                        this.f = y;
                        invalidate();
                        return true;
                    }
                    if (action != 3) {
                        return false;
                    }
                }
                b bVar = this.m;
                b bVar2 = b.NONE;
                if (bVar == bVar2) {
                    return false;
                }
                c cVar = this.H;
                if (cVar != null) {
                    cVar.onCropChanged(new RectF(this.a), getCroppedBitmap());
                }
                this.m = bVar2;
                getParent().requestDisallowInterceptTouchEvent(false);
                return true;
            }
            b pressedHandle = getPressedHandle(x, y);
            this.m = pressedHandle;
            if (pressedHandle != b.NONE) {
                this.e = x;
                this.f = y;
                getParent().requestDisallowInterceptTouchEvent(true);
                return true;
            }
        }
        return false;
    }

    public final void restoreCropRectToFullSize(@dza PhotoView photoView) {
        t08.checkNotNullParameter(photoView, "photoView");
        RectF displayRect = photoView.getDisplayRect();
        if (displayRect == null) {
            return;
        }
        this.F = new RectF(displayRect);
        this.a.set(displayRect);
        ensureRectInsideImage();
        invalidate();
    }

    public final void setCropRect(@dza RectF rectF) {
        t08.checkNotNullParameter(rectF, "rect");
        this.a.set(rectF);
        ensureRectInsideImage();
        invalidate();
        c cVar = this.H;
        if (cVar != null) {
            cVar.onCropChanged(new RectF(this.a), getCroppedBitmap());
        }
    }

    public final void setOnCropChangeListener(@dza c cVar) {
        t08.checkNotNullParameter(cVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.H = cVar;
    }

    public final void setPhotoView(@dza PhotoView photoView) {
        t08.checkNotNullParameter(photoView, "photoView");
        if (this.C == null) {
            this.C = photoView;
            updateCropRectToImageBounds();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @gb8
    public CropOverlayView(@dza Context context, @k1b AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        t08.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ CropOverlayView(Context context, AttributeSet attributeSet, int i, int i2, oo3 oo3Var) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @gb8
    public CropOverlayView(@dza Context context, @k1b AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        t08.checkNotNullParameter(context, "context");
        this.a = new RectF();
        Paint paint = new Paint();
        paint.setColor(-1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(2.0f);
        paint.setAntiAlias(true);
        this.b = paint;
        Paint paint2 = new Paint();
        paint2.setColor(-1);
        paint2.setStyle(style);
        paint2.setStrokeWidth(5.0f);
        paint2.setAntiAlias(true);
        this.c = paint2;
        Paint paint3 = new Paint();
        paint3.setColor(-1);
        paint3.setStyle(style);
        paint3.setStrokeWidth(5.0f);
        paint3.setAntiAlias(true);
        this.d = paint3;
        this.m = b.NONE;
    }
}
