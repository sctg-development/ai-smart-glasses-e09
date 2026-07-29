package defpackage;

import android.app.Activity;
import android.app.SharedElementCallback;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.transition.Transition;
import android.view.View;
import android.view.Window;
import com.google.android.material.R;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
@smd(21)
public class hj9 extends SharedElementCallback {

    @l1b
    public static WeakReference<View> f;

    @l1b
    public Rect d;
    public boolean a = true;
    public boolean b = true;
    public boolean c = false;

    @l1b
    public d e = new e();

    public class a extends rog {
        public final /* synthetic */ Window a;

        public a(Window window) {
            this.a = window;
        }

        @Override // defpackage.rog, android.transition.Transition.TransitionListener
        public void onTransitionEnd(Transition transition) {
            hj9.restoreWindowBackground(this.a);
        }

        @Override // defpackage.rog, android.transition.Transition.TransitionListener
        public void onTransitionStart(Transition transition) {
            hj9.removeWindowBackground(this.a);
        }
    }

    public class b extends rog {
        public final /* synthetic */ Activity a;

        public b(Activity activity) {
            this.a = activity;
        }

        @Override // defpackage.rog, android.transition.Transition.TransitionListener
        public void onTransitionEnd(Transition transition) {
            View view;
            if (hj9.f != null && (view = (View) hj9.f.get()) != null) {
                view.setAlpha(1.0f);
                WeakReference unused = hj9.f = null;
            }
            this.a.finish();
            this.a.overridePendingTransition(0, 0);
        }
    }

    public class c extends rog {
        public final /* synthetic */ Window a;

        public c(Window window) {
            this.a = window;
        }

        @Override // defpackage.rog, android.transition.Transition.TransitionListener
        public void onTransitionStart(Transition transition) {
            hj9.removeWindowBackground(this.a);
        }
    }

    public interface d {
        @l1b
        mpe provideShape(@kya View view);
    }

    public static class e implements d {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // hj9.d
        @l1b
        public mpe provideShape(@kya View view) {
            if (view instanceof hqe) {
                return ((hqe) view).getShapeAppearanceModel();
            }
            return null;
        }
    }

    @l1b
    private static Drawable getWindowBackground(Window window) {
        return window.getDecorView().getBackground();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void removeWindowBackground(Window window) {
        Drawable windowBackground = getWindowBackground(window);
        if (windowBackground == null) {
            return;
        }
        windowBackground.mutate().setColorFilter(w31.createBlendModeColorFilterCompat(0, c41.CLEAR));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void restoreWindowBackground(Window window) {
        Drawable windowBackground = getWindowBackground(window);
        if (windowBackground == null) {
            return;
        }
        windowBackground.mutate().clearColorFilter();
    }

    private void setUpEnterTransform(Window window) {
        Transition sharedElementEnterTransition = window.getSharedElementEnterTransition();
        if (sharedElementEnterTransition instanceof fj9) {
            fj9 fj9Var = (fj9) sharedElementEnterTransition;
            if (!this.c) {
                window.setSharedElementReenterTransition(null);
            }
            if (this.b) {
                updateBackgroundFadeDuration(window, fj9Var);
                fj9Var.addListener(new a(window));
            }
        }
    }

    private void setUpReturnTransform(Activity activity, Window window) {
        Transition sharedElementReturnTransition = window.getSharedElementReturnTransition();
        if (sharedElementReturnTransition instanceof fj9) {
            fj9 fj9Var = (fj9) sharedElementReturnTransition;
            fj9Var.setHoldAtEndEnabled(true);
            fj9Var.addListener(new b(activity));
            if (this.b) {
                updateBackgroundFadeDuration(window, fj9Var);
                fj9Var.addListener(new c(window));
            }
        }
    }

    private static void updateBackgroundFadeDuration(Window window, fj9 fj9Var) {
        if (fj9Var.getDuration() >= 0) {
            window.setTransitionBackgroundFadeDuration(fj9Var.getDuration());
        }
    }

    @l1b
    public d getShapeProvider() {
        return this.e;
    }

    public boolean isSharedElementReenterTransitionEnabled() {
        return this.c;
    }

    public boolean isTransparentWindowBackgroundEnabled() {
        return this.b;
    }

    @Override // android.app.SharedElementCallback
    @l1b
    public Parcelable onCaptureSharedElementSnapshot(@kya View view, @kya Matrix matrix, @kya RectF rectF) {
        f = new WeakReference<>(view);
        return super.onCaptureSharedElementSnapshot(view, matrix, rectF);
    }

    @Override // android.app.SharedElementCallback
    @l1b
    public View onCreateSnapshotView(@kya Context context, @l1b Parcelable parcelable) {
        WeakReference<View> weakReference;
        View view;
        mpe mpeVarProvideShape;
        View viewOnCreateSnapshotView = super.onCreateSnapshotView(context, parcelable);
        if (viewOnCreateSnapshotView != null && (weakReference = f) != null && this.e != null && (view = weakReference.get()) != null && (mpeVarProvideShape = this.e.provideShape(view)) != null) {
            viewOnCreateSnapshotView.setTag(R.id.mtrl_motion_snapshot_view, mpeVarProvideShape);
        }
        return viewOnCreateSnapshotView;
    }

    @Override // android.app.SharedElementCallback
    public void onMapSharedElements(@kya List<String> list, @kya Map<String, View> map) {
        View view;
        Activity activity;
        if (list.isEmpty() || map.isEmpty() || (view = map.get(list.get(0))) == null || (activity = ey2.getActivity(view.getContext())) == null) {
            return;
        }
        Window window = activity.getWindow();
        if (this.a) {
            setUpEnterTransform(window);
        } else {
            setUpReturnTransform(activity, window);
        }
    }

    @Override // android.app.SharedElementCallback
    public void onSharedElementEnd(@kya List<String> list, @kya List<View> list2, @kya List<View> list3) {
        if (!list2.isEmpty() && (list2.get(0).getTag(R.id.mtrl_motion_snapshot_view) instanceof View)) {
            list2.get(0).setTag(R.id.mtrl_motion_snapshot_view, null);
        }
        if (!this.a && !list2.isEmpty()) {
            this.d = zog.j(list2.get(0));
        }
        this.a = false;
    }

    @Override // android.app.SharedElementCallback
    public void onSharedElementStart(@kya List<String> list, @kya List<View> list2, @kya List<View> list3) {
        if (!list2.isEmpty() && !list3.isEmpty()) {
            list2.get(0).setTag(R.id.mtrl_motion_snapshot_view, list3.get(0));
        }
        if (this.a || list2.isEmpty() || this.d == null) {
            return;
        }
        View view = list2.get(0);
        view.measure(View.MeasureSpec.makeMeasureSpec(this.d.width(), 1073741824), View.MeasureSpec.makeMeasureSpec(this.d.height(), 1073741824));
        Rect rect = this.d;
        view.layout(rect.left, rect.top, rect.right, rect.bottom);
    }

    public void setShapeProvider(@l1b d dVar) {
        this.e = dVar;
    }

    public void setSharedElementReenterTransitionEnabled(boolean z) {
        this.c = z;
    }

    public void setTransparentWindowBackgroundEnabled(boolean z) {
        this.b = z;
    }
}
