package defpackage;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class xa9 extends Drawable implements Drawable.Callback, Animatable {
    public static final int A1 = 1;
    public static final int B1 = 2;
    public static final int C1 = -1;
    public final ValueAnimator.AnimatorUpdateListener C;

    @l1b
    public tf7 F;

    @l1b
    public String H;

    @l1b
    public sf7 L;

    @l1b
    public ic6 M;

    @l1b
    public hc6 N;

    @l1b
    public r1g Q;
    public boolean X;
    public boolean Y;
    public boolean Z;
    public s99 a;
    public final rb9 b;
    public boolean c;
    public boolean d;
    public boolean e;
    public d f;

    @l1b
    public pn2 g1;
    public int h1;
    public boolean i1;
    public boolean j1;
    public boolean k1;
    public vhd l1;
    public final ArrayList<c> m;
    public boolean m1;
    public final Matrix n1;
    public Bitmap o1;
    public Canvas p1;
    public Rect q1;
    public RectF r1;
    public Paint s1;
    public Rect t1;
    public Rect u1;
    public RectF v1;
    public RectF w1;
    public Matrix x1;
    public Matrix y1;
    public boolean z1;

    public class a implements ValueAnimator.AnimatorUpdateListener {
        public a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            if (xa9.this.g1 != null) {
                xa9.this.g1.setProgress(xa9.this.b.getAnimatedValueAbsolute());
            }
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    public class b<T> extends sb9<T> {
        public final /* synthetic */ vwe d;

        public b(vwe vweVar) {
            this.d = vweVar;
        }

        @Override // defpackage.sb9
        public T getValue(za9<T> za9Var) {
            return (T) this.d.getValue(za9Var);
        }
    }

    public interface c {
        void run(s99 s99Var);
    }

    public enum d {
        NONE,
        PLAY,
        RESUME
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface e {
    }

    public xa9() {
        rb9 rb9Var = new rb9();
        this.b = rb9Var;
        this.c = true;
        this.d = false;
        this.e = false;
        this.f = d.NONE;
        this.m = new ArrayList<>();
        a aVar = new a();
        this.C = aVar;
        this.Y = false;
        this.Z = true;
        this.h1 = 255;
        this.l1 = vhd.AUTOMATIC;
        this.m1 = false;
        this.n1 = new Matrix();
        this.z1 = false;
        rb9Var.addUpdateListener(aVar);
    }

    private boolean animationsEnabled() {
        return this.c || this.d;
    }

    private void buildCompositionLayer() {
        s99 s99Var = this.a;
        if (s99Var == null) {
            return;
        }
        pn2 pn2Var = new pn2(this, di8.parse(s99Var), s99Var.getLayers(), s99Var);
        this.g1 = pn2Var;
        if (this.j1) {
            pn2Var.setOutlineMasksAndMattes(true);
        }
        this.g1.setClipToCompositionBounds(this.Z);
    }

    private void computeRenderMode() {
        s99 s99Var = this.a;
        if (s99Var == null) {
            return;
        }
        this.m1 = this.l1.useSoftwareRendering(Build.VERSION.SDK_INT, s99Var.hasDashPattern(), s99Var.getMaskAndMatteCount());
    }

    private void convertRect(RectF rectF, Rect rect) {
        rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
    }

    private void drawDirectlyToCanvas(Canvas canvas) {
        pn2 pn2Var = this.g1;
        s99 s99Var = this.a;
        if (pn2Var == null || s99Var == null) {
            return;
        }
        this.n1.reset();
        Rect bounds = getBounds();
        if (!bounds.isEmpty()) {
            this.n1.preScale(bounds.width() / s99Var.getBounds().width(), bounds.height() / s99Var.getBounds().height());
        }
        pn2Var.draw(canvas, this.n1, this.h1);
    }

    private void ensureSoftwareRenderingBitmap(int i, int i2) {
        Bitmap bitmap = this.o1;
        if (bitmap == null || bitmap.getWidth() < i || this.o1.getHeight() < i2) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
            this.o1 = bitmapCreateBitmap;
            this.p1.setBitmap(bitmapCreateBitmap);
            this.z1 = true;
            return;
        }
        if (this.o1.getWidth() > i || this.o1.getHeight() > i2) {
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(this.o1, 0, 0, i, i2);
            this.o1 = bitmapCreateBitmap2;
            this.p1.setBitmap(bitmapCreateBitmap2);
            this.z1 = true;
        }
    }

    private void ensureSoftwareRenderingObjectsInitialized() {
        if (this.p1 != null) {
            return;
        }
        this.p1 = new Canvas();
        this.w1 = new RectF();
        this.x1 = new Matrix();
        this.y1 = new Matrix();
        this.q1 = new Rect();
        this.r1 = new RectF();
        this.s1 = new pg8();
        this.t1 = new Rect();
        this.u1 = new Rect();
        this.v1 = new RectF();
    }

    @l1b
    private Context getContext() {
        Drawable.Callback callback = getCallback();
        if (callback != null && (callback instanceof View)) {
            return ((View) callback).getContext();
        }
        return null;
    }

    private ic6 getFontAssetManager() {
        if (getCallback() == null) {
            return null;
        }
        if (this.M == null) {
            this.M = new ic6(getCallback(), this.N);
        }
        return this.M;
    }

    private tf7 getImageAssetManager() {
        if (getCallback() == null) {
            return null;
        }
        tf7 tf7Var = this.F;
        if (tf7Var != null && !tf7Var.hasSameContext(getContext())) {
            this.F = null;
        }
        if (this.F == null) {
            this.F = new tf7(getCallback(), this.H, this.L, this.a.getImages());
        }
        return this.F;
    }

    private boolean ignoreCanvasClipBounds() {
        Drawable.Callback callback = getCallback();
        if (!(callback instanceof View)) {
            return false;
        }
        ViewParent parent = ((View) callback).getParent();
        if (parent instanceof ViewGroup) {
            return !((ViewGroup) parent).getClipChildren();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addValueCallback$14(ne8 ne8Var, Object obj, sb9 sb9Var, s99 s99Var) {
        addValueCallback(ne8Var, obj, (sb9<Object>) sb9Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$playAnimation$0(s99 s99Var) {
        playAnimation();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$resumeAnimation$1(s99 s99Var) {
        resumeAnimation();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setFrame$12(int i, s99 s99Var) {
        setFrame(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setMaxFrame$4(int i, s99 s99Var) {
        setMaxFrame(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setMaxFrame$7(String str, s99 s99Var) {
        setMaxFrame(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setMaxProgress$5(float f, s99 s99Var) {
        setMaxProgress(f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setMinAndMaxFrame$10(int i, int i2, s99 s99Var) {
        setMinAndMaxFrame(i, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setMinAndMaxFrame$8(String str, s99 s99Var) {
        setMinAndMaxFrame(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setMinAndMaxFrame$9(String str, String str2, boolean z, s99 s99Var) {
        setMinAndMaxFrame(str, str2, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setMinAndMaxProgress$11(float f, float f2, s99 s99Var) {
        setMinAndMaxProgress(f, f2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setMinFrame$2(int i, s99 s99Var) {
        setMinFrame(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setMinFrame$6(String str, s99 s99Var) {
        setMinFrame(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setMinProgress$3(float f, s99 s99Var) {
        setMinProgress(f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setProgress$13(float f, s99 s99Var) {
        setProgress(f);
    }

    private void renderAndDrawAsBitmap(Canvas canvas, pn2 pn2Var) {
        if (this.a == null || pn2Var == null) {
            return;
        }
        ensureSoftwareRenderingObjectsInitialized();
        canvas.getMatrix(this.x1);
        canvas.getClipBounds(this.q1);
        convertRect(this.q1, this.r1);
        this.x1.mapRect(this.r1);
        convertRect(this.r1, this.q1);
        if (this.Z) {
            this.w1.set(0.0f, 0.0f, getIntrinsicWidth(), getIntrinsicHeight());
        } else {
            pn2Var.getBounds(this.w1, null, false);
        }
        this.x1.mapRect(this.w1);
        Rect bounds = getBounds();
        float fWidth = bounds.width() / getIntrinsicWidth();
        float fHeight = bounds.height() / getIntrinsicHeight();
        scaleRect(this.w1, fWidth, fHeight);
        if (!ignoreCanvasClipBounds()) {
            RectF rectF = this.w1;
            Rect rect = this.q1;
            rectF.intersect(rect.left, rect.top, rect.right, rect.bottom);
        }
        int iCeil = (int) Math.ceil(this.w1.width());
        int iCeil2 = (int) Math.ceil(this.w1.height());
        if (iCeil == 0 || iCeil2 == 0) {
            return;
        }
        ensureSoftwareRenderingBitmap(iCeil, iCeil2);
        if (this.z1) {
            this.n1.set(this.x1);
            this.n1.preScale(fWidth, fHeight);
            Matrix matrix = this.n1;
            RectF rectF2 = this.w1;
            matrix.postTranslate(-rectF2.left, -rectF2.top);
            this.o1.eraseColor(0);
            pn2Var.draw(this.p1, this.n1, this.h1);
            this.x1.invert(this.y1);
            this.y1.mapRect(this.v1, this.w1);
            convertRect(this.v1, this.u1);
        }
        this.t1.set(0, 0, iCeil, iCeil2);
        canvas.drawBitmap(this.o1, this.t1, this.u1, this.s1);
    }

    private void scaleRect(RectF rectF, float f, float f2) {
        rectF.set(rectF.left * f, rectF.top * f2, rectF.right * f, rectF.bottom * f2);
    }

    public void addAnimatorListener(Animator.AnimatorListener animatorListener) {
        this.b.addListener(animatorListener);
    }

    @smd(api = 19)
    public void addAnimatorPauseListener(Animator.AnimatorPauseListener animatorPauseListener) {
        this.b.addPauseListener(animatorPauseListener);
    }

    public void addAnimatorUpdateListener(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.b.addUpdateListener(animatorUpdateListener);
    }

    public <T> void addValueCallback(final ne8 ne8Var, final T t, @l1b final sb9<T> sb9Var) {
        pn2 pn2Var = this.g1;
        if (pn2Var == null) {
            this.m.add(new c() { // from class: ma9
                @Override // xa9.c
                public final void run(s99 s99Var) {
                    this.a.lambda$addValueCallback$14(ne8Var, t, sb9Var, s99Var);
                }
            });
            return;
        }
        boolean zIsEmpty = true;
        if (ne8Var == ne8.c) {
            pn2Var.addValueCallback(t, sb9Var);
        } else if (ne8Var.getResolvedElement() != null) {
            ne8Var.getResolvedElement().addValueCallback(t, sb9Var);
        } else {
            List<ne8> listResolveKeyPath = resolveKeyPath(ne8Var);
            for (int i = 0; i < listResolveKeyPath.size(); i++) {
                listResolveKeyPath.get(i).getResolvedElement().addValueCallback(t, sb9Var);
            }
            zIsEmpty = true ^ listResolveKeyPath.isEmpty();
        }
        if (zIsEmpty) {
            invalidateSelf();
            if (t == kb9.E) {
                setProgress(getProgress());
            }
        }
    }

    public void cancelAnimation() {
        this.m.clear();
        this.b.cancel();
        if (isVisible()) {
            return;
        }
        this.f = d.NONE;
    }

    public void clearComposition() {
        if (this.b.isRunning()) {
            this.b.cancel();
            if (!isVisible()) {
                this.f = d.NONE;
            }
        }
        this.a = null;
        this.g1 = null;
        this.F = null;
        this.b.clearComposition();
        invalidateSelf();
    }

    @Deprecated
    public void disableExtraScaleModeInFitXY() {
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@kya Canvas canvas) {
        ig8.beginSection("Drawable#draw");
        if (this.e) {
            try {
                if (this.m1) {
                    renderAndDrawAsBitmap(canvas, this.g1);
                } else {
                    drawDirectlyToCanvas(canvas);
                }
            } catch (Throwable th) {
                v59.error("Lottie crashed in draw!", th);
            }
        } else if (this.m1) {
            renderAndDrawAsBitmap(canvas, this.g1);
        } else {
            drawDirectlyToCanvas(canvas);
        }
        this.z1 = false;
        ig8.endSection("Drawable#draw");
    }

    public boolean enableMergePathsForKitKatAndAbove() {
        return this.X;
    }

    @be9
    public void endAnimation() {
        this.m.clear();
        this.b.endAnimation();
        if (isVisible()) {
            return;
        }
        this.f = d.NONE;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.h1;
    }

    @l1b
    public Bitmap getBitmapForId(String str) {
        tf7 imageAssetManager = getImageAssetManager();
        if (imageAssetManager != null) {
            return imageAssetManager.bitmapForId(str);
        }
        return null;
    }

    public boolean getClipToCompositionBounds() {
        return this.Z;
    }

    public s99 getComposition() {
        return this.a;
    }

    public int getFrame() {
        return (int) this.b.getFrame();
    }

    @l1b
    @Deprecated
    public Bitmap getImageAsset(String str) {
        tf7 imageAssetManager = getImageAssetManager();
        if (imageAssetManager != null) {
            return imageAssetManager.bitmapForId(str);
        }
        s99 s99Var = this.a;
        ab9 ab9Var = s99Var == null ? null : s99Var.getImages().get(str);
        if (ab9Var != null) {
            return ab9Var.getBitmap();
        }
        return null;
    }

    @l1b
    public String getImageAssetsFolder() {
        return this.H;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        s99 s99Var = this.a;
        if (s99Var == null) {
            return -1;
        }
        return s99Var.getBounds().height();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        s99 s99Var = this.a;
        if (s99Var == null) {
            return -1;
        }
        return s99Var.getBounds().width();
    }

    @l1b
    public ab9 getLottieImageAssetForId(String str) {
        s99 s99Var = this.a;
        if (s99Var == null) {
            return null;
        }
        return s99Var.getImages().get(str);
    }

    public boolean getMaintainOriginalImageBounds() {
        return this.Y;
    }

    public float getMaxFrame() {
        return this.b.getMaxFrame();
    }

    public float getMinFrame() {
        return this.b.getMinFrame();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @l1b
    public v6c getPerformanceTracker() {
        s99 s99Var = this.a;
        if (s99Var != null) {
            return s99Var.getPerformanceTracker();
        }
        return null;
    }

    @it5(from = 0.0d, to = 1.0d)
    public float getProgress() {
        return this.b.getAnimatedValueAbsolute();
    }

    public vhd getRenderMode() {
        return this.m1 ? vhd.SOFTWARE : vhd.HARDWARE;
    }

    public int getRepeatCount() {
        return this.b.getRepeatCount();
    }

    @nrf({"WrongConstant"})
    public int getRepeatMode() {
        return this.b.getRepeatMode();
    }

    public float getSpeed() {
        return this.b.getSpeed();
    }

    @l1b
    public r1g getTextDelegate() {
        return this.Q;
    }

    @l1b
    public Typeface getTypeface(String str, String str2) {
        ic6 fontAssetManager = getFontAssetManager();
        if (fontAssetManager != null) {
            return fontAssetManager.getTypeface(str, str2);
        }
        return null;
    }

    public boolean hasMasks() {
        pn2 pn2Var = this.g1;
        return pn2Var != null && pn2Var.hasMasks();
    }

    public boolean hasMatte() {
        pn2 pn2Var = this.g1;
        return pn2Var != null && pn2Var.hasMatte();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(@kya Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.invalidateDrawable(this);
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        if (this.z1) {
            return;
        }
        this.z1 = true;
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    public boolean isAnimating() {
        rb9 rb9Var = this.b;
        if (rb9Var == null) {
            return false;
        }
        return rb9Var.isRunning();
    }

    public boolean isApplyingOpacityToLayersEnabled() {
        return this.k1;
    }

    public boolean isLooping() {
        return this.b.getRepeatCount() == -1;
    }

    public boolean isMergePathsEnabledForKitKatAndAbove() {
        return this.X;
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return isAnimating();
    }

    @Deprecated
    public void loop(boolean z) {
        this.b.setRepeatCount(z ? -1 : 0);
    }

    public void pauseAnimation() {
        this.m.clear();
        this.b.pauseAnimation();
        if (isVisible()) {
            return;
        }
        this.f = d.NONE;
    }

    @be9
    public void playAnimation() {
        if (this.g1 == null) {
            this.m.add(new c() { // from class: sa9
                @Override // xa9.c
                public final void run(s99 s99Var) {
                    this.a.lambda$playAnimation$0(s99Var);
                }
            });
            return;
        }
        computeRenderMode();
        if (animationsEnabled() || getRepeatCount() == 0) {
            if (isVisible()) {
                this.b.playAnimation();
                this.f = d.NONE;
            } else {
                this.f = d.PLAY;
            }
        }
        if (animationsEnabled()) {
            return;
        }
        setFrame((int) (getSpeed() < 0.0f ? getMinFrame() : getMaxFrame()));
        this.b.endAnimation();
        if (isVisible()) {
            return;
        }
        this.f = d.NONE;
    }

    public boolean r() {
        if (isVisible()) {
            return this.b.isRunning();
        }
        d dVar = this.f;
        return dVar == d.PLAY || dVar == d.RESUME;
    }

    public void removeAllAnimatorListeners() {
        this.b.removeAllListeners();
    }

    public void removeAllUpdateListeners() {
        this.b.removeAllUpdateListeners();
        this.b.addUpdateListener(this.C);
    }

    public void removeAnimatorListener(Animator.AnimatorListener animatorListener) {
        this.b.removeListener(animatorListener);
    }

    @smd(api = 19)
    public void removeAnimatorPauseListener(Animator.AnimatorPauseListener animatorPauseListener) {
        this.b.removePauseListener(animatorPauseListener);
    }

    public void removeAnimatorUpdateListener(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.b.removeUpdateListener(animatorUpdateListener);
    }

    public List<ne8> resolveKeyPath(ne8 ne8Var) {
        if (this.g1 == null) {
            v59.warning("Cannot resolve KeyPath. Composition is not set yet.");
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        this.g1.resolveKeyPath(ne8Var, 0, arrayList, new ne8(new String[0]));
        return arrayList;
    }

    @be9
    public void resumeAnimation() {
        if (this.g1 == null) {
            this.m.add(new c() { // from class: oa9
                @Override // xa9.c
                public final void run(s99 s99Var) {
                    this.a.lambda$resumeAnimation$1(s99Var);
                }
            });
            return;
        }
        computeRenderMode();
        if (animationsEnabled() || getRepeatCount() == 0) {
            if (isVisible()) {
                this.b.resumeAnimation();
                this.f = d.NONE;
            } else {
                this.f = d.RESUME;
            }
        }
        if (animationsEnabled()) {
            return;
        }
        setFrame((int) (getSpeed() < 0.0f ? getMinFrame() : getMaxFrame()));
        this.b.endAnimation();
        if (isVisible()) {
            return;
        }
        this.f = d.NONE;
    }

    public void reverseAnimationSpeed() {
        this.b.reverseAnimationSpeed();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(@kya Drawable drawable, @kya Runnable runnable, long j) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.scheduleDrawable(this, runnable, j);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(@nu7(from = 0, to = n5e.d) int i) {
        this.h1 = i;
        invalidateSelf();
    }

    public void setApplyingOpacityToLayersEnabled(boolean z) {
        this.k1 = z;
    }

    public void setClipToCompositionBounds(boolean z) {
        if (z != this.Z) {
            this.Z = z;
            pn2 pn2Var = this.g1;
            if (pn2Var != null) {
                pn2Var.setClipToCompositionBounds(z);
            }
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@l1b ColorFilter colorFilter) {
        v59.warning("Use addColorFilter instead.");
    }

    public boolean setComposition(s99 s99Var) {
        if (this.a == s99Var) {
            return false;
        }
        this.z1 = true;
        clearComposition();
        this.a = s99Var;
        buildCompositionLayer();
        this.b.setComposition(s99Var);
        setProgress(this.b.getAnimatedFraction());
        Iterator it = new ArrayList(this.m).iterator();
        while (it.hasNext()) {
            c cVar = (c) it.next();
            if (cVar != null) {
                cVar.run(s99Var);
            }
            it.remove();
        }
        this.m.clear();
        s99Var.setPerformanceTrackingEnabled(this.i1);
        computeRenderMode();
        Drawable.Callback callback = getCallback();
        if (callback instanceof ImageView) {
            ImageView imageView = (ImageView) callback;
            imageView.setImageDrawable(null);
            imageView.setImageDrawable(this);
        }
        return true;
    }

    public void setFontAssetDelegate(hc6 hc6Var) {
        this.N = hc6Var;
        ic6 ic6Var = this.M;
        if (ic6Var != null) {
            ic6Var.setDelegate(hc6Var);
        }
    }

    public void setFrame(final int i) {
        if (this.a == null) {
            this.m.add(new c() { // from class: va9
                @Override // xa9.c
                public final void run(s99 s99Var) {
                    this.a.lambda$setFrame$12(i, s99Var);
                }
            });
        } else {
            this.b.setFrame(i);
        }
    }

    public void setIgnoreDisabledSystemAnimations(boolean z) {
        this.d = z;
    }

    public void setImageAssetDelegate(sf7 sf7Var) {
        this.L = sf7Var;
        tf7 tf7Var = this.F;
        if (tf7Var != null) {
            tf7Var.setDelegate(sf7Var);
        }
    }

    public void setImagesAssetsFolder(@l1b String str) {
        this.H = str;
    }

    public void setMaintainOriginalImageBounds(boolean z) {
        this.Y = z;
    }

    public void setMaxFrame(final int i) {
        if (this.a == null) {
            this.m.add(new c() { // from class: ka9
                @Override // xa9.c
                public final void run(s99 s99Var) {
                    this.a.lambda$setMaxFrame$4(i, s99Var);
                }
            });
        } else {
            this.b.setMaxFrame(i + 0.99f);
        }
    }

    public void setMaxProgress(@it5(from = 0.0d, to = 1.0d) final float f) {
        s99 s99Var = this.a;
        if (s99Var == null) {
            this.m.add(new c() { // from class: na9
                @Override // xa9.c
                public final void run(s99 s99Var2) {
                    this.a.lambda$setMaxProgress$5(f, s99Var2);
                }
            });
        } else {
            this.b.setMaxFrame(pfa.lerp(s99Var.getStartFrame(), this.a.getEndFrame(), f));
        }
    }

    public void setMinAndMaxFrame(final String str) {
        s99 s99Var = this.a;
        if (s99Var == null) {
            this.m.add(new c() { // from class: ia9
                @Override // xa9.c
                public final void run(s99 s99Var2) {
                    this.a.lambda$setMinAndMaxFrame$8(str, s99Var2);
                }
            });
            return;
        }
        wg9 marker = s99Var.getMarker(str);
        if (marker != null) {
            int i = (int) marker.b;
            setMinAndMaxFrame(i, ((int) marker.c) + i);
        } else {
            throw new IllegalArgumentException("Cannot find marker with name " + str + ".");
        }
    }

    public void setMinAndMaxProgress(@it5(from = 0.0d, to = 1.0d) final float f, @it5(from = 0.0d, to = 1.0d) final float f2) {
        s99 s99Var = this.a;
        if (s99Var == null) {
            this.m.add(new c() { // from class: wa9
                @Override // xa9.c
                public final void run(s99 s99Var2) {
                    this.a.lambda$setMinAndMaxProgress$11(f, f2, s99Var2);
                }
            });
        } else {
            setMinAndMaxFrame((int) pfa.lerp(s99Var.getStartFrame(), this.a.getEndFrame(), f), (int) pfa.lerp(this.a.getStartFrame(), this.a.getEndFrame(), f2));
        }
    }

    public void setMinFrame(final int i) {
        if (this.a == null) {
            this.m.add(new c() { // from class: la9
                @Override // xa9.c
                public final void run(s99 s99Var) {
                    this.a.lambda$setMinFrame$2(i, s99Var);
                }
            });
        } else {
            this.b.setMinFrame(i);
        }
    }

    public void setMinProgress(final float f) {
        s99 s99Var = this.a;
        if (s99Var == null) {
            this.m.add(new c() { // from class: ta9
                @Override // xa9.c
                public final void run(s99 s99Var2) {
                    this.a.lambda$setMinProgress$3(f, s99Var2);
                }
            });
        } else {
            setMinFrame((int) pfa.lerp(s99Var.getStartFrame(), this.a.getEndFrame(), f));
        }
    }

    public void setOutlineMasksAndMattes(boolean z) {
        if (this.j1 == z) {
            return;
        }
        this.j1 = z;
        pn2 pn2Var = this.g1;
        if (pn2Var != null) {
            pn2Var.setOutlineMasksAndMattes(z);
        }
    }

    public void setPerformanceTrackingEnabled(boolean z) {
        this.i1 = z;
        s99 s99Var = this.a;
        if (s99Var != null) {
            s99Var.setPerformanceTrackingEnabled(z);
        }
    }

    public void setProgress(@it5(from = 0.0d, to = 1.0d) final float f) {
        if (this.a == null) {
            this.m.add(new c() { // from class: ua9
                @Override // xa9.c
                public final void run(s99 s99Var) {
                    this.a.lambda$setProgress$13(f, s99Var);
                }
            });
            return;
        }
        ig8.beginSection("Drawable#setProgress");
        this.b.setFrame(this.a.getFrameForProgress(f));
        ig8.endSection("Drawable#setProgress");
    }

    public void setRenderMode(vhd vhdVar) {
        this.l1 = vhdVar;
        computeRenderMode();
    }

    public void setRepeatCount(int i) {
        this.b.setRepeatCount(i);
    }

    public void setRepeatMode(int i) {
        this.b.setRepeatMode(i);
    }

    public void setSafeMode(boolean z) {
        this.e = z;
    }

    public void setSpeed(float f) {
        this.b.setSpeed(f);
    }

    public void setSystemAnimationsAreEnabled(Boolean bool) {
        this.c = bool.booleanValue();
    }

    public void setTextDelegate(r1g r1gVar) {
        this.Q = r1gVar;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        boolean zIsVisible = isVisible();
        boolean visible = super.setVisible(z, z2);
        if (z) {
            d dVar = this.f;
            if (dVar == d.PLAY) {
                playAnimation();
            } else if (dVar == d.RESUME) {
                resumeAnimation();
            }
        } else if (this.b.isRunning()) {
            pauseAnimation();
            this.f = d.RESUME;
        } else if (zIsVisible) {
            this.f = d.NONE;
        }
        return visible;
    }

    @Override // android.graphics.drawable.Animatable
    @be9
    public void start() {
        Drawable.Callback callback = getCallback();
        if ((callback instanceof View) && ((View) callback).isInEditMode()) {
            return;
        }
        playAnimation();
    }

    @Override // android.graphics.drawable.Animatable
    @be9
    public void stop() {
        endAnimation();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(@kya Drawable drawable, @kya Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.unscheduleDrawable(this, runnable);
    }

    @l1b
    public Bitmap updateBitmap(String str, @l1b Bitmap bitmap) {
        tf7 imageAssetManager = getImageAssetManager();
        if (imageAssetManager == null) {
            v59.warning("Cannot update bitmap. Most likely the drawable is not added to a View which prevents Lottie from getting a Context.");
            return null;
        }
        Bitmap bitmapUpdateBitmap = imageAssetManager.updateBitmap(str, bitmap);
        invalidateSelf();
        return bitmapUpdateBitmap;
    }

    public boolean useTextGlyphs() {
        return this.Q == null && this.a.getCharacters().size() > 0;
    }

    public void enableMergePathsForKitKatAndAbove(boolean z) {
        if (this.X == z) {
            return;
        }
        this.X = z;
        if (this.a != null) {
            buildCompositionLayer();
        }
    }

    public void setMaxFrame(final String str) {
        s99 s99Var = this.a;
        if (s99Var == null) {
            this.m.add(new c() { // from class: qa9
                @Override // xa9.c
                public final void run(s99 s99Var2) {
                    this.a.lambda$setMaxFrame$7(str, s99Var2);
                }
            });
            return;
        }
        wg9 marker = s99Var.getMarker(str);
        if (marker != null) {
            setMaxFrame((int) (marker.b + marker.c));
            return;
        }
        throw new IllegalArgumentException("Cannot find marker with name " + str + ".");
    }

    public void setMinFrame(final String str) {
        s99 s99Var = this.a;
        if (s99Var == null) {
            this.m.add(new c() { // from class: ra9
                @Override // xa9.c
                public final void run(s99 s99Var2) {
                    this.a.lambda$setMinFrame$6(str, s99Var2);
                }
            });
            return;
        }
        wg9 marker = s99Var.getMarker(str);
        if (marker != null) {
            setMinFrame((int) marker.b);
            return;
        }
        throw new IllegalArgumentException("Cannot find marker with name " + str + ".");
    }

    private void convertRect(Rect rect, RectF rectF) {
        rectF.set(rect.left, rect.top, rect.right, rect.bottom);
    }

    public void setMinAndMaxFrame(final String str, final String str2, final boolean z) {
        s99 s99Var = this.a;
        if (s99Var == null) {
            this.m.add(new c() { // from class: pa9
                @Override // xa9.c
                public final void run(s99 s99Var2) {
                    this.a.lambda$setMinAndMaxFrame$9(str, str2, z, s99Var2);
                }
            });
            return;
        }
        wg9 marker = s99Var.getMarker(str);
        if (marker == null) {
            throw new IllegalArgumentException("Cannot find marker with name " + str + ".");
        }
        int i = (int) marker.b;
        wg9 marker2 = this.a.getMarker(str2);
        if (marker2 == null) {
            throw new IllegalArgumentException("Cannot find marker with name " + str2 + ".");
        }
        setMinAndMaxFrame(i, (int) (marker2.b + (z ? 1.0f : 0.0f)));
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public void draw(Canvas canvas, Matrix matrix) {
        pn2 pn2Var = this.g1;
        s99 s99Var = this.a;
        if (pn2Var == null || s99Var == null) {
            return;
        }
        if (this.m1) {
            canvas.save();
            canvas.concat(matrix);
            renderAndDrawAsBitmap(canvas, pn2Var);
            canvas.restore();
        } else {
            pn2Var.draw(canvas, matrix, this.h1);
        }
        this.z1 = false;
    }

    public <T> void addValueCallback(ne8 ne8Var, T t, vwe<T> vweVar) {
        addValueCallback(ne8Var, t, new b(vweVar));
    }

    public void setMinAndMaxFrame(final int i, final int i2) {
        if (this.a == null) {
            this.m.add(new c() { // from class: ja9
                @Override // xa9.c
                public final void run(s99 s99Var) {
                    this.a.lambda$setMinAndMaxFrame$10(i, i2, s99Var);
                }
            });
        } else {
            this.b.setMinAndMaxFrames(i, i2 + 0.99f);
        }
    }
}
