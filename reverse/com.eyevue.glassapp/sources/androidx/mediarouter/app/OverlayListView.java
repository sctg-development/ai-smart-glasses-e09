package androidx.mediarouter.app;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.util.AttributeSet;
import android.view.animation.Interpolator;
import android.widget.ListView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class OverlayListView extends ListView {
    public final List<a> a;

    public static class a {
        public BitmapDrawable a;
        public Rect c;
        public Interpolator d;
        public long e;
        public Rect f;
        public int g;
        public long j;
        public boolean k;
        public boolean l;
        public InterfaceC0157a m;
        public float b = 1.0f;
        public float h = 1.0f;
        public float i = 1.0f;

        /* JADX INFO: renamed from: androidx.mediarouter.app.OverlayListView$a$a, reason: collision with other inner class name */
        public interface InterfaceC0157a {
            void onAnimationEnd();
        }

        public a(BitmapDrawable bitmapDrawable, Rect rect) {
            this.a = bitmapDrawable;
            this.f = rect;
            this.c = new Rect(rect);
            BitmapDrawable bitmapDrawable2 = this.a;
            if (bitmapDrawable2 != null) {
                bitmapDrawable2.setAlpha((int) (this.b * 255.0f));
                this.a.setBounds(this.c);
            }
        }

        public BitmapDrawable getBitmapDrawable() {
            return this.a;
        }

        public boolean isAnimationStarted() {
            return this.k;
        }

        public a setAlphaAnimation(float f, float f2) {
            this.h = f;
            this.i = f2;
            return this;
        }

        public a setAnimationEndListener(InterfaceC0157a interfaceC0157a) {
            this.m = interfaceC0157a;
            return this;
        }

        public a setDuration(long j) {
            this.e = j;
            return this;
        }

        public a setInterpolator(Interpolator interpolator) {
            this.d = interpolator;
            return this;
        }

        public a setTranslateYAnimation(int i) {
            this.g = i;
            return this;
        }

        public void startAnimation(long j) {
            this.j = j;
            this.k = true;
        }

        public void stopAnimation() {
            this.k = true;
            this.l = true;
            InterfaceC0157a interfaceC0157a = this.m;
            if (interfaceC0157a != null) {
                interfaceC0157a.onAnimationEnd();
            }
        }

        public boolean update(long j) {
            if (this.l) {
                return false;
            }
            float fMax = this.k ? Math.max(0.0f, Math.min(1.0f, (j - this.j) / this.e)) : 0.0f;
            Interpolator interpolator = this.d;
            float interpolation = interpolator == null ? fMax : interpolator.getInterpolation(fMax);
            int i = (int) (this.g * interpolation);
            Rect rect = this.c;
            Rect rect2 = this.f;
            rect.top = rect2.top + i;
            rect.bottom = rect2.bottom + i;
            float f = this.h;
            float f2 = f + ((this.i - f) * interpolation);
            this.b = f2;
            BitmapDrawable bitmapDrawable = this.a;
            if (bitmapDrawable != null && rect != null) {
                bitmapDrawable.setAlpha((int) (f2 * 255.0f));
                this.a.setBounds(this.c);
            }
            if (this.k && fMax >= 1.0f) {
                this.l = true;
                InterfaceC0157a interfaceC0157a = this.m;
                if (interfaceC0157a != null) {
                    interfaceC0157a.onAnimationEnd();
                }
            }
            return !this.l;
        }
    }

    public OverlayListView(Context context) {
        super(context);
        this.a = new ArrayList();
    }

    public void addOverlayObject(a aVar) {
        this.a.add(aVar);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.a.size() > 0) {
            Iterator<a> it = this.a.iterator();
            while (it.hasNext()) {
                a next = it.next();
                BitmapDrawable bitmapDrawable = next.getBitmapDrawable();
                if (bitmapDrawable != null) {
                    bitmapDrawable.draw(canvas);
                }
                if (!next.update(getDrawingTime())) {
                    it.remove();
                }
            }
        }
    }

    public void startAnimationAll() {
        for (a aVar : this.a) {
            if (!aVar.isAnimationStarted()) {
                aVar.startAnimation(getDrawingTime());
            }
        }
    }

    public void stopAnimationAll() {
        Iterator<a> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().stopAnimation();
        }
    }

    public OverlayListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new ArrayList();
    }

    public OverlayListView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = new ArrayList();
    }
}
