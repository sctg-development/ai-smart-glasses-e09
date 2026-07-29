package com.google.android.material.circularreveal;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.view.View;
import defpackage.jq9;
import defpackage.kya;
import defpackage.l1b;
import defpackage.m92;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes4.dex */
public class b {
    public static final boolean k = false;
    public static final int l = 0;
    public static final int m = 1;
    public static final int n = 2;
    public static final int o = 2;
    public final a a;

    @kya
    public final View b;

    @kya
    public final Path c;

    @kya
    public final Paint d;

    @kya
    public final Paint e;

    @l1b
    public c.e f;

    @l1b
    public Drawable g;
    public Paint h;
    public boolean i;
    public boolean j;

    public interface a {
        void actualDraw(Canvas canvas);

        boolean actualIsOpaque();
    }

    /* JADX INFO: renamed from: com.google.android.material.circularreveal.b$b, reason: collision with other inner class name */
    @Retention(RetentionPolicy.SOURCE)
    public @interface InterfaceC0249b {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public b(a aVar) {
        this.a = aVar;
        View view = (View) aVar;
        this.b = view;
        view.setWillNotDraw(false);
        this.c = new Path();
        this.d = new Paint(7);
        Paint paint = new Paint(1);
        this.e = paint;
        paint.setColor(0);
    }

    private void drawDebugCircle(@kya Canvas canvas, int i, float f) {
        this.h.setColor(i);
        this.h.setStrokeWidth(f);
        c.e eVar = this.f;
        canvas.drawCircle(eVar.a, eVar.b, eVar.c - (f / 2.0f), this.h);
    }

    private void drawDebugMode(@kya Canvas canvas) {
        this.a.actualDraw(canvas);
        if (shouldDrawScrim()) {
            c.e eVar = this.f;
            canvas.drawCircle(eVar.a, eVar.b, eVar.c, this.e);
        }
        if (shouldDrawCircularReveal()) {
            drawDebugCircle(canvas, -16777216, 10.0f);
            drawDebugCircle(canvas, -65536, 5.0f);
        }
        drawOverlayDrawable(canvas);
    }

    private void drawOverlayDrawable(@kya Canvas canvas) {
        if (shouldDrawOverlayDrawable()) {
            Rect bounds = this.g.getBounds();
            float fWidth = this.f.a - (bounds.width() / 2.0f);
            float fHeight = this.f.b - (bounds.height() / 2.0f);
            canvas.translate(fWidth, fHeight);
            this.g.draw(canvas);
            canvas.translate(-fWidth, -fHeight);
        }
    }

    private float getDistanceToFurthestCorner(@kya c.e eVar) {
        return jq9.distanceToFurthestCorner(eVar.a, eVar.b, 0.0f, 0.0f, this.b.getWidth(), this.b.getHeight());
    }

    private void invalidateRevealInfo() {
        if (o == 1) {
            this.c.rewind();
            c.e eVar = this.f;
            if (eVar != null) {
                this.c.addCircle(eVar.a, eVar.b, eVar.c, Path.Direction.CW);
            }
        }
        this.b.invalidate();
    }

    private boolean shouldDrawCircularReveal() {
        c.e eVar = this.f;
        boolean z = eVar == null || eVar.isInvalid();
        if (o == 0) {
            return !z && this.j;
        }
        return !z;
    }

    private boolean shouldDrawOverlayDrawable() {
        return (this.i || this.g == null || this.f == null) ? false : true;
    }

    private boolean shouldDrawScrim() {
        return (this.i || Color.alpha(this.e.getColor()) == 0) ? false : true;
    }

    public void buildCircularRevealCache() {
        if (o == 0) {
            this.i = true;
            this.j = false;
            this.b.buildDrawingCache();
            Bitmap drawingCache = this.b.getDrawingCache();
            if (drawingCache == null && this.b.getWidth() != 0 && this.b.getHeight() != 0) {
                drawingCache = Bitmap.createBitmap(this.b.getWidth(), this.b.getHeight(), Bitmap.Config.ARGB_8888);
                this.b.draw(new Canvas(drawingCache));
            }
            if (drawingCache != null) {
                Paint paint = this.d;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                paint.setShader(new BitmapShader(drawingCache, tileMode, tileMode));
            }
            this.i = false;
            this.j = true;
        }
    }

    public void destroyCircularRevealCache() {
        if (o == 0) {
            this.j = false;
            this.b.destroyDrawingCache();
            this.d.setShader(null);
            this.b.invalidate();
        }
    }

    public void draw(@kya Canvas canvas) {
        if (shouldDrawCircularReveal()) {
            int i = o;
            if (i == 0) {
                c.e eVar = this.f;
                canvas.drawCircle(eVar.a, eVar.b, eVar.c, this.d);
                if (shouldDrawScrim()) {
                    c.e eVar2 = this.f;
                    canvas.drawCircle(eVar2.a, eVar2.b, eVar2.c, this.e);
                }
            } else if (i == 1) {
                int iSave = canvas.save();
                canvas.clipPath(this.c);
                this.a.actualDraw(canvas);
                if (shouldDrawScrim()) {
                    canvas.drawRect(0.0f, 0.0f, this.b.getWidth(), this.b.getHeight(), this.e);
                }
                canvas.restoreToCount(iSave);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("Unsupported strategy " + i);
                }
                this.a.actualDraw(canvas);
                if (shouldDrawScrim()) {
                    canvas.drawRect(0.0f, 0.0f, this.b.getWidth(), this.b.getHeight(), this.e);
                }
            }
        } else {
            this.a.actualDraw(canvas);
            if (shouldDrawScrim()) {
                canvas.drawRect(0.0f, 0.0f, this.b.getWidth(), this.b.getHeight(), this.e);
            }
        }
        drawOverlayDrawable(canvas);
    }

    @l1b
    public Drawable getCircularRevealOverlayDrawable() {
        return this.g;
    }

    @m92
    public int getCircularRevealScrimColor() {
        return this.e.getColor();
    }

    @l1b
    public c.e getRevealInfo() {
        c.e eVar = this.f;
        if (eVar == null) {
            return null;
        }
        c.e eVar2 = new c.e(eVar);
        if (eVar2.isInvalid()) {
            eVar2.c = getDistanceToFurthestCorner(eVar2);
        }
        return eVar2;
    }

    public boolean isOpaque() {
        return this.a.actualIsOpaque() && !shouldDrawCircularReveal();
    }

    public void setCircularRevealOverlayDrawable(@l1b Drawable drawable) {
        this.g = drawable;
        this.b.invalidate();
    }

    public void setCircularRevealScrimColor(@m92 int i) {
        this.e.setColor(i);
        this.b.invalidate();
    }

    public void setRevealInfo(@l1b c.e eVar) {
        if (eVar == null) {
            this.f = null;
        } else {
            c.e eVar2 = this.f;
            if (eVar2 == null) {
                this.f = new c.e(eVar);
            } else {
                eVar2.set(eVar);
            }
            if (jq9.geq(eVar.c, getDistanceToFurthestCorner(eVar), 1.0E-4f)) {
                this.f.c = Float.MAX_VALUE;
            }
        }
        invalidateRevealInfo();
    }
}
