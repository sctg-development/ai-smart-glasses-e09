package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import com.bumptech.glide.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public abstract class ajh<T extends View, Z> extends gs0<Z> {
    public static int C = R.id.glide_custom_view_target_tag;
    public static final String f = "ViewTarget";
    public static boolean m;
    public final T a;
    public final b b;

    @l1b
    public View.OnAttachStateChangeListener c;
    public boolean d;
    public boolean e;

    public class a implements View.OnAttachStateChangeListener {
        public a() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            ajh.this.b();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ajh.this.a();
        }
    }

    @mkh
    public static final class b {
        public static final int e = 0;

        @l1b
        @mkh
        public static Integer f;
        public final View a;
        public final List<e4f> b = new ArrayList();
        public boolean c;

        @l1b
        public a d;

        public static final class a implements ViewTreeObserver.OnPreDrawListener {
            public final WeakReference<b> a;

            public a(@kya b bVar) {
                this.a = new WeakReference<>(bVar);
            }

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                if (Log.isLoggable(ajh.f, 2)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("OnGlobalLayoutListener called attachStateListener=");
                    sb.append(this);
                }
                b bVar = this.a.get();
                if (bVar == null) {
                    return true;
                }
                bVar.a();
                return true;
            }
        }

        public b(@kya View view) {
            this.a = view;
        }

        private static int getMaxDisplayLength(@kya Context context) {
            if (f == null) {
                Display defaultDisplay = ((WindowManager) zpc.checkNotNull((WindowManager) context.getSystemService("window"))).getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                f = Integer.valueOf(Math.max(point.x, point.y));
            }
            return f.intValue();
        }

        private int getTargetDimen(int i, int i2, int i3) {
            int i4 = i2 - i3;
            if (i4 > 0) {
                return i4;
            }
            if (this.c && this.a.isLayoutRequested()) {
                return 0;
            }
            int i5 = i - i3;
            if (i5 > 0) {
                return i5;
            }
            if (this.a.isLayoutRequested() || i2 != -2) {
                return 0;
            }
            if (Log.isLoggable(ajh.f, 4)) {
                Log.i(ajh.f, "Glide treats LayoutParams.WRAP_CONTENT as a request for an image the size of this device's screen dimensions. If you want to load the original image and are ok with the corresponding memory cost and OOMs (depending on the input size), use override(Target.SIZE_ORIGINAL). Otherwise, use LayoutParams.MATCH_PARENT, set layout_width and layout_height to fixed dimension, or use .override() with fixed dimensions.");
            }
            return getMaxDisplayLength(this.a.getContext());
        }

        private int getTargetHeight() {
            int paddingTop = this.a.getPaddingTop() + this.a.getPaddingBottom();
            ViewGroup.LayoutParams layoutParams = this.a.getLayoutParams();
            return getTargetDimen(this.a.getHeight(), layoutParams != null ? layoutParams.height : 0, paddingTop);
        }

        private int getTargetWidth() {
            int paddingLeft = this.a.getPaddingLeft() + this.a.getPaddingRight();
            ViewGroup.LayoutParams layoutParams = this.a.getLayoutParams();
            return getTargetDimen(this.a.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingLeft);
        }

        private boolean isDimensionValid(int i) {
            return i > 0 || i == Integer.MIN_VALUE;
        }

        private boolean isViewStateAndSizeValid(int i, int i2) {
            return isDimensionValid(i) && isDimensionValid(i2);
        }

        private void notifyCbs(int i, int i2) {
            Iterator it = new ArrayList(this.b).iterator();
            while (it.hasNext()) {
                ((e4f) it.next()).onSizeReady(i, i2);
            }
        }

        public void a() {
            if (this.b.isEmpty()) {
                return;
            }
            int targetWidth = getTargetWidth();
            int targetHeight = getTargetHeight();
            if (isViewStateAndSizeValid(targetWidth, targetHeight)) {
                notifyCbs(targetWidth, targetHeight);
                b();
            }
        }

        public void b() {
            ViewTreeObserver viewTreeObserver = this.a.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this.d);
            }
            this.d = null;
            this.b.clear();
        }

        public void c(@kya e4f e4fVar) {
            int targetWidth = getTargetWidth();
            int targetHeight = getTargetHeight();
            if (isViewStateAndSizeValid(targetWidth, targetHeight)) {
                e4fVar.onSizeReady(targetWidth, targetHeight);
                return;
            }
            if (!this.b.contains(e4fVar)) {
                this.b.add(e4fVar);
            }
            if (this.d == null) {
                ViewTreeObserver viewTreeObserver = this.a.getViewTreeObserver();
                a aVar = new a(this);
                this.d = aVar;
                viewTreeObserver.addOnPreDrawListener(aVar);
            }
        }

        public void d(@kya e4f e4fVar) {
            this.b.remove(e4fVar);
        }
    }

    public ajh(@kya T t) {
        this.a = (T) zpc.checkNotNull(t);
        this.b = new b(t);
    }

    @l1b
    private Object getTag() {
        return this.a.getTag(C);
    }

    private void maybeAddAttachStateListener() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.c;
        if (onAttachStateChangeListener == null || this.e) {
            return;
        }
        this.a.addOnAttachStateChangeListener(onAttachStateChangeListener);
        this.e = true;
    }

    private void maybeRemoveAttachStateListener() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.c;
        if (onAttachStateChangeListener == null || !this.e) {
            return;
        }
        this.a.removeOnAttachStateChangeListener(onAttachStateChangeListener);
        this.e = false;
    }

    private void setTag(@l1b Object obj) {
        m = true;
        this.a.setTag(C, obj);
    }

    @Deprecated
    public static void setTagId(int i) {
        if (m) {
            throw new IllegalArgumentException("You cannot set the tag id more than once or change the tag id after the first request has been made");
        }
        C = i;
    }

    public void a() {
        jld request = getRequest();
        if (request != null) {
            this.d = true;
            request.clear();
            this.d = false;
        }
    }

    public void b() {
        jld request = getRequest();
        if (request == null || !request.isCleared()) {
            return;
        }
        request.begin();
    }

    @kya
    public final ajh<T, Z> clearOnDetach() {
        if (this.c != null) {
            return this;
        }
        this.c = new a();
        maybeAddAttachStateListener();
        return this;
    }

    @Override // defpackage.gs0, defpackage.kxf
    @l1b
    public jld getRequest() {
        Object tag = getTag();
        if (tag == null) {
            return null;
        }
        if (tag instanceof jld) {
            return (jld) tag;
        }
        throw new IllegalArgumentException("You must not call setTag() on a view Glide is targeting");
    }

    @Override // defpackage.kxf
    @em1
    public void getSize(@kya e4f e4fVar) {
        this.b.c(e4fVar);
    }

    @kya
    public T getView() {
        return this.a;
    }

    @Override // defpackage.gs0, defpackage.kxf
    @em1
    public void onLoadCleared(@l1b Drawable drawable) {
        super.onLoadCleared(drawable);
        this.b.b();
        if (this.d) {
            return;
        }
        maybeRemoveAttachStateListener();
    }

    @Override // defpackage.gs0, defpackage.kxf
    @em1
    public void onLoadStarted(@l1b Drawable drawable) {
        super.onLoadStarted(drawable);
        maybeAddAttachStateListener();
    }

    @Override // defpackage.kxf
    @em1
    public void removeCallback(@kya e4f e4fVar) {
        this.b.d(e4fVar);
    }

    @Override // defpackage.gs0, defpackage.kxf
    public void setRequest(@l1b jld jldVar) {
        setTag(jldVar);
    }

    public String toString() {
        return "Target for: " + this.a;
    }

    @kya
    public final ajh<T, Z> waitForLayout() {
        this.b.c = true;
        return this;
    }

    @Deprecated
    public ajh(@kya T t, boolean z) {
        this(t);
        if (z) {
            waitForLayout();
        }
    }
}
