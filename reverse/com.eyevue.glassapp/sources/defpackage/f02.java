package defpackage;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.SystemClock;
import android.util.Log;
import android.util.StateSet;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import com.blankj.utilcode.util.n;

/* JADX INFO: loaded from: classes3.dex */
public class f02 {
    public static final int a = -1;
    public static final float b = -0.06f;
    public static final int c = -2;
    public static final int d = -3;
    public static final float e = 0.8f;
    public static final int f = 4;
    public static final float g = 0.9f;
    public static final int h = 5;
    public static final float i = 0.9f;
    public static final long j = 1000;
    public static final long k = 2000;
    public static long l;
    public static int m;

    public static class a extends e {
        public final /* synthetic */ View.OnClickListener e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z, long j, View.OnClickListener onClickListener) {
            super(z, j);
            this.e = onClickListener;
        }

        @Override // f02.e
        public void onDebouncingClick(View view) {
            this.e.onClick(view);
        }
    }

    public static class b implements Runnable {
        public final /* synthetic */ View a;
        public final /* synthetic */ int b;
        public final /* synthetic */ int c;
        public final /* synthetic */ int d;
        public final /* synthetic */ int e;
        public final /* synthetic */ View f;

        public b(View view, int i, int i2, int i3, int i4, View view2) {
            this.a = view;
            this.b = i;
            this.c = i2;
            this.d = i3;
            this.e = i4;
            this.f = view2;
        }

        @Override // java.lang.Runnable
        public void run() {
            Rect rect = new Rect();
            this.a.getHitRect(rect);
            rect.top -= this.b;
            rect.bottom += this.c;
            rect.left -= this.d;
            rect.right += this.e;
            this.f.setTouchDelegate(new TouchDelegate(rect, this.a));
        }
    }

    public interface c {
        public static final c a = new a();

        public static class a implements c {
            @Override // f02.c
            public void dismiss() {
                n.Z0();
            }

            @Override // f02.c
            public void show(CharSequence charSequence, long j) {
                n.a1(charSequence);
            }
        }

        void dismiss();

        void show(CharSequence charSequence, long j);
    }

    public static class d extends jpe.b {
        public BitmapDrawable b;
        public Paint c;

        public d(Drawable drawable) {
            super(drawable);
            this.b = null;
            this.c = null;
            if (drawable instanceof ColorDrawable) {
                Paint paint = new Paint(5);
                this.c = paint;
                paint.setColor(((ColorDrawable) drawable).getColor());
            }
        }

        @Override // jpe.b, android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            if (this.b == null) {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(getBounds().width(), getBounds().height(), Bitmap.Config.ARGB_8888);
                Canvas canvas2 = new Canvas(bitmapCreateBitmap);
                if (this.c != null) {
                    canvas2.drawRect(getBounds(), this.c);
                } else {
                    super.draw(canvas2);
                }
                BitmapDrawable bitmapDrawable = new BitmapDrawable(Resources.getSystem(), bitmapCreateBitmap);
                this.b = bitmapDrawable;
                bitmapDrawable.setBounds(getBounds());
            }
            this.b.draw(canvas);
        }

        @Override // jpe.b, android.graphics.drawable.Drawable
        public void setAlpha(int i) {
            super.setAlpha(i);
        }

        @Override // jpe.b, android.graphics.drawable.Drawable
        public void setColorFilter(ColorFilter colorFilter) {
            super.setColorFilter(colorFilter);
        }
    }

    public static abstract class e implements View.OnClickListener {
        public static boolean c = true;
        public static final Runnable d = new a();
        public long a;
        public boolean b;

        public static class a implements Runnable {
            @Override // java.lang.Runnable
            public void run() {
                boolean unused = e.c = true;
            }
        }

        public e() {
            this(true, 1000L);
        }

        private static boolean isValid(@kya View view, long j) {
            if (view != null) {
                return n.D0(view, j);
            }
            throw new NullPointerException("Argument 'view' of type View (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (!this.b) {
                if (isValid(view, this.a)) {
                    onDebouncingClick(view);
                }
            } else if (c) {
                c = false;
                view.postDelayed(d, this.a);
                onDebouncingClick(view);
            }
        }

        public abstract void onDebouncingClick(View view);

        public e(boolean z) {
            this(z, 1000L);
        }

        public e(long j) {
            this(true, j);
        }

        public e(boolean z, long j) {
            this.b = z;
            this.a = j;
        }
    }

    public static abstract class f implements View.OnClickListener {
        public static final long e = 666;
        public final int a;
        public final long b;
        public long c;
        public int d;

        public f(int i) {
            this(i, 666L);
        }

        public abstract void onBeforeTriggerClick(View view, int i);

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.a <= 1) {
                onTriggerClick(view);
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.c < this.b) {
                int i = this.d + 1;
                this.d = i;
                int i2 = this.a;
                if (i == i2) {
                    onTriggerClick(view);
                } else if (i < i2) {
                    onBeforeTriggerClick(view, i);
                } else {
                    this.d = 1;
                    onBeforeTriggerClick(view, 1);
                }
            } else {
                this.d = 1;
                onBeforeTriggerClick(view, 1);
            }
            this.c = jCurrentTimeMillis;
        }

        public abstract void onTriggerClick(View view);

        public f(int i, long j) {
            this.a = i;
            this.b = j;
        }
    }

    public static class g implements View.OnTouchListener {

        public static class a {
            public static final g a = new g(null);

            private a() {
            }
        }

        public /* synthetic */ g(a aVar) {
            this();
        }

        public static g getInstance() {
            return a.a;
        }

        private void processAlpha(View view, boolean z) {
            Object tag = view.getTag(z ? -2 : -3);
            if (tag instanceof Float) {
                view.setAlpha(((Float) tag).floatValue());
            }
        }

        private void processScale(View view, boolean z) {
            Object tag = view.getTag(-1);
            if (tag instanceof Float) {
                float fFloatValue = z ? 1.0f + ((Float) tag).floatValue() : 1.0f;
                view.animate().scaleX(fFloatValue).scaleY(fFloatValue).setDuration(200L).start();
            }
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            int action = motionEvent.getAction();
            if (action == 0) {
                processScale(view, true);
                processAlpha(view, true);
            } else if (action == 1 || action == 3) {
                processScale(view, false);
                processAlpha(view, false);
            }
            return false;
        }

        private g() {
        }
    }

    private f02() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    private static void applyDebouncing(View[] viewArr, boolean z, @nu7(from = 0) long j2, View.OnClickListener onClickListener) {
        if (viewArr == null || viewArr.length == 0 || onClickListener == null) {
            return;
        }
        for (View view : viewArr) {
            if (view != null) {
                view.setOnClickListener(new a(z, j2, onClickListener));
            }
        }
    }

    public static void applyGlobalDebouncing(View view, View.OnClickListener onClickListener) {
        applyGlobalDebouncing(new View[]{view}, onClickListener);
    }

    public static void applyPressedBgAlpha(View view) {
        applyPressedBgAlpha(view, 0.9f);
    }

    public static void applyPressedBgDark(View view) {
        applyPressedBgDark(view, 0.9f);
    }

    private static void applyPressedBgStyle(View view, int i2, float f2) {
        if (view == null) {
            return;
        }
        Drawable background = view.getBackground();
        int i3 = -i2;
        Object tag = view.getTag(i3);
        if (tag instanceof Drawable) {
            vfh.setBackground(view, (Drawable) tag);
            return;
        }
        Drawable drawableCreateStyleDrawable = createStyleDrawable(background, i2, f2);
        vfh.setBackground(view, drawableCreateStyleDrawable);
        view.setTag(i3, drawableCreateStyleDrawable);
    }

    public static void applyPressedViewAlpha(View... viewArr) {
        applyPressedViewAlpha(viewArr, (float[]) null);
    }

    public static void applyPressedViewScale(View... viewArr) {
        applyPressedViewScale(viewArr, (float[]) null);
    }

    public static void applySingleDebouncing(View view, View.OnClickListener onClickListener) {
        applySingleDebouncing(new View[]{view}, onClickListener);
    }

    public static void back2HomeFriendly(CharSequence charSequence) {
        back2HomeFriendly(charSequence, 2000L, c.a);
    }

    private static Drawable createAlphaDrawable(Drawable drawable, float f2) {
        d dVar = new d(drawable);
        dVar.setAlpha((int) (f2 * 255.0f));
        return dVar;
    }

    private static Drawable createDarkDrawable(Drawable drawable, float f2) {
        d dVar = new d(drawable);
        dVar.setColorFilter(getDarkColorFilter(f2));
        return dVar;
    }

    private static Drawable createStyleDrawable(Drawable drawable, int i2, float f2) {
        if (drawable == null) {
            drawable = new ColorDrawable(0);
        }
        if (drawable.getConstantState() == null) {
            return drawable;
        }
        Drawable drawableMutate = drawable.getConstantState().newDrawable().mutate();
        if (i2 == 4) {
            drawableMutate = createAlphaDrawable(drawableMutate, f2);
        } else if (i2 == 5) {
            drawableMutate = createDarkDrawable(drawableMutate, f2);
        }
        Drawable drawableCreateAlphaDrawable = createAlphaDrawable(drawable.getConstantState().newDrawable().mutate(), 0.5f);
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{16842919}, drawableMutate);
        stateListDrawable.addState(new int[]{-16842910}, drawableCreateAlphaDrawable);
        stateListDrawable.addState(StateSet.WILD_CARD, drawable);
        return stateListDrawable;
    }

    public static void expandClickArea(@kya View view, int i2) {
        if (view == null) {
            throw new NullPointerException("Argument 'view' of type View (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
        expandClickArea(view, i2, i2, i2, i2);
    }

    private static ColorMatrixColorFilter getDarkColorFilter(float f2) {
        return new ColorMatrixColorFilter(new ColorMatrix(new float[]{f2, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f2, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, f2, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 2.0f, 0.0f}));
    }

    public static void applyGlobalDebouncing(View view, @nu7(from = 0) long j2, View.OnClickListener onClickListener) {
        applyGlobalDebouncing(new View[]{view}, j2, onClickListener);
    }

    public static void applyPressedBgAlpha(View view, float f2) {
        applyPressedBgStyle(view, 4, f2);
    }

    public static void applyPressedBgDark(View view, float f2) {
        applyPressedBgStyle(view, 5, f2);
    }

    public static void applyPressedViewAlpha(View[] viewArr, float[] fArr) {
        if (viewArr == null || viewArr.length == 0) {
            return;
        }
        for (int i2 = 0; i2 < viewArr.length; i2++) {
            if (fArr == null || i2 >= fArr.length) {
                applyPressedViewAlpha(viewArr[i2], 0.8f);
            } else {
                applyPressedViewAlpha(viewArr[i2], fArr[i2]);
            }
        }
    }

    public static void applyPressedViewScale(View[] viewArr, float[] fArr) {
        if (viewArr == null || viewArr.length == 0) {
            return;
        }
        for (int i2 = 0; i2 < viewArr.length; i2++) {
            if (fArr == null || i2 >= fArr.length) {
                applyPressedViewScale(viewArr[i2], -0.06f);
            } else {
                applyPressedViewScale(viewArr[i2], fArr[i2]);
            }
        }
    }

    public static void applySingleDebouncing(View view, @nu7(from = 0) long j2, View.OnClickListener onClickListener) {
        applySingleDebouncing(new View[]{view}, j2, onClickListener);
    }

    public static void back2HomeFriendly(@kya CharSequence charSequence, long j2, @kya c cVar) {
        if (charSequence == null) {
            throw new NullPointerException("Argument 'tip' of type CharSequence (#0 out of 3, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
        if (cVar == null) {
            throw new NullPointerException("Argument 'listener' of type Back2HomeFriendlyListener (#2 out of 3, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (Math.abs(jElapsedRealtime - l) >= j2) {
            m = 1;
            cVar.show(charSequence, j2);
            l = jElapsedRealtime;
            return;
        }
        int i2 = m + 1;
        m = i2;
        if (i2 == 2) {
            n.W0();
            cVar.dismiss();
            l = 0L;
        }
    }

    public static void applyGlobalDebouncing(View[] viewArr, View.OnClickListener onClickListener) {
        applyGlobalDebouncing(viewArr, 1000L, onClickListener);
    }

    public static void applySingleDebouncing(View[] viewArr, View.OnClickListener onClickListener) {
        applySingleDebouncing(viewArr, 1000L, onClickListener);
    }

    public static void expandClickArea(@kya View view, int i2, int i3, int i4, int i5) {
        if (view != null) {
            View view2 = (View) view.getParent();
            if (view2 == null) {
                Log.e("ClickUtils", "expandClickArea must have parent view.");
                return;
            } else {
                view2.post(new b(view, i2, i5, i3, i4, view2));
                return;
            }
        }
        throw new NullPointerException("Argument 'view' of type View (#0 out of 5, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public static void applyGlobalDebouncing(View[] viewArr, @nu7(from = 0) long j2, View.OnClickListener onClickListener) {
        applyDebouncing(viewArr, true, j2, onClickListener);
    }

    public static void applySingleDebouncing(View[] viewArr, @nu7(from = 0) long j2, View.OnClickListener onClickListener) {
        applyDebouncing(viewArr, false, j2, onClickListener);
    }

    public static void applyPressedViewAlpha(View view, float f2) {
        if (view == null) {
            return;
        }
        view.setTag(-2, Float.valueOf(f2));
        view.setTag(-3, Float.valueOf(view.getAlpha()));
        view.setClickable(true);
        view.setOnTouchListener(g.getInstance());
    }

    public static void applyPressedViewScale(View view, float f2) {
        if (view == null) {
            return;
        }
        view.setTag(-1, Float.valueOf(f2));
        view.setClickable(true);
        view.setOnTouchListener(g.getInstance());
    }
}
