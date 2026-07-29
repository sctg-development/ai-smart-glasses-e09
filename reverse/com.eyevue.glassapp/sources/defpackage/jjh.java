package defpackage;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.inputmethod.InputMethodManager;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public class jjh {

    @smd(16)
    public static final int a = 768;

    public class a implements Runnable {
        public final /* synthetic */ View a;

        public a(View view) {
            this.a = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            ((InputMethodManager) this.a.getContext().getSystemService("input_method")).showSoftInput(this.a, 1);
        }
    }

    public class b implements e {
        public final /* synthetic */ boolean a;
        public final /* synthetic */ boolean b;
        public final /* synthetic */ boolean c;
        public final /* synthetic */ e d;

        public b(boolean z, boolean z2, boolean z3, e eVar) {
            this.a = z;
            this.b = z2;
            this.c = z3;
            this.d = eVar;
        }

        @Override // jjh.e
        @kya
        public vth onApplyWindowInsets(View view, @kya vth vthVar, @kya f fVar) {
            if (this.a) {
                fVar.d += vthVar.getSystemWindowInsetBottom();
            }
            boolean zIsLayoutRtl = jjh.isLayoutRtl(view);
            if (this.b) {
                if (zIsLayoutRtl) {
                    fVar.c += vthVar.getSystemWindowInsetLeft();
                } else {
                    fVar.a += vthVar.getSystemWindowInsetLeft();
                }
            }
            if (this.c) {
                if (zIsLayoutRtl) {
                    fVar.a += vthVar.getSystemWindowInsetRight();
                } else {
                    fVar.c += vthVar.getSystemWindowInsetRight();
                }
            }
            fVar.applyToView(view);
            e eVar = this.d;
            return eVar != null ? eVar.onApplyWindowInsets(view, vthVar, fVar) : vthVar;
        }
    }

    public class c implements pkb {
        public final /* synthetic */ e a;
        public final /* synthetic */ f b;

        public c(e eVar, f fVar) {
            this.a = eVar;
            this.b = fVar;
        }

        @Override // defpackage.pkb
        public vth onApplyWindowInsets(View view, vth vthVar) {
            return this.a.onApplyWindowInsets(view, vthVar, new f(this.b));
        }
    }

    public class d implements View.OnAttachStateChangeListener {
        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(@kya View view) {
            view.removeOnAttachStateChangeListener(this);
            vfh.requestApplyInsets(view);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    public interface e {
        vth onApplyWindowInsets(View view, vth vthVar, f fVar);
    }

    private jjh() {
    }

    public static void addOnGlobalLayoutListener(@l1b View view, @kya ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
        if (view != null) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(onGlobalLayoutListener);
        }
    }

    @kya
    public static Rect calculateRectFromBounds(@kya View view) {
        return calculateRectFromBounds(view, 0);
    }

    public static void doOnApplyWindowInsets(@kya View view, @l1b AttributeSet attributeSet, int i, int i2) {
        doOnApplyWindowInsets(view, attributeSet, i, i2, null);
    }

    public static float dpToPx(@kya Context context, @a64(unit = 0) int i) {
        return TypedValue.applyDimension(1, i, context.getResources().getDisplayMetrics());
    }

    @l1b
    public static Integer getBackgroundColor(@kya View view) {
        if (view.getBackground() instanceof ColorDrawable) {
            return Integer.valueOf(((ColorDrawable) view.getBackground()).getColor());
        }
        return null;
    }

    @kya
    public static List<View> getChildren(@l1b View view) {
        ArrayList arrayList = new ArrayList();
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                arrayList.add(viewGroup.getChildAt(i));
            }
        }
        return arrayList;
    }

    @l1b
    public static ViewGroup getContentView(@l1b View view) {
        if (view == null) {
            return null;
        }
        View rootView = view.getRootView();
        ViewGroup viewGroup = (ViewGroup) rootView.findViewById(R.id.content);
        if (viewGroup != null) {
            return viewGroup;
        }
        if (rootView == view || !(rootView instanceof ViewGroup)) {
            return null;
        }
        return (ViewGroup) rootView;
    }

    @l1b
    public static dih getContentViewOverlay(@kya View view) {
        return getOverlay(getContentView(view));
    }

    @l1b
    private static InputMethodManager getInputMethodManager(@kya View view) {
        return (InputMethodManager) gx2.getSystemService(view.getContext(), InputMethodManager.class);
    }

    @l1b
    public static dih getOverlay(@l1b View view) {
        if (view == null) {
            return null;
        }
        return new bih(view);
    }

    public static float getParentAbsoluteElevation(@kya View view) {
        float elevation = 0.0f;
        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
            elevation += vfh.getElevation((View) parent);
        }
        return elevation;
    }

    public static void hideKeyboard(@kya View view) {
        hideKeyboard(view, true);
    }

    public static boolean isLayoutRtl(View view) {
        return vfh.getLayoutDirection(view) == 1;
    }

    public static PorterDuff.Mode parseTintMode(int i, PorterDuff.Mode mode) {
        if (i == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }

    public static void removeOnGlobalLayoutListener(@l1b View view, @kya ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
        if (view != null) {
            removeOnGlobalLayoutListener(view.getViewTreeObserver(), onGlobalLayoutListener);
        }
    }

    public static void requestApplyInsetsWhenAttached(@kya View view) {
        if (vfh.isAttachedToWindow(view)) {
            vfh.requestApplyInsets(view);
        } else {
            view.addOnAttachStateChangeListener(new d());
        }
    }

    public static void requestFocusAndShowKeyboard(@kya View view) {
        view.requestFocus();
        view.post(new a(view));
    }

    public static void setBoundsFromRect(@kya View view, @kya Rect rect) {
        view.setLeft(rect.left);
        view.setTop(rect.top);
        view.setRight(rect.right);
        view.setBottom(rect.bottom);
    }

    public static void showKeyboard(@kya View view) {
        showKeyboard(view, true);
    }

    @kya
    public static Rect calculateRectFromBounds(@kya View view, int i) {
        return new Rect(view.getLeft(), view.getTop() + i, view.getRight(), view.getBottom() + i);
    }

    public static void doOnApplyWindowInsets(@kya View view, @l1b AttributeSet attributeSet, int i, int i2, @l1b e eVar) {
        TypedArray typedArrayObtainStyledAttributes = view.getContext().obtainStyledAttributes(attributeSet, com.google.android.material.R.styleable.Insets, i, i2);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(com.google.android.material.R.styleable.Insets_paddingBottomSystemWindowInsets, false);
        boolean z2 = typedArrayObtainStyledAttributes.getBoolean(com.google.android.material.R.styleable.Insets_paddingLeftSystemWindowInsets, false);
        boolean z3 = typedArrayObtainStyledAttributes.getBoolean(com.google.android.material.R.styleable.Insets_paddingRightSystemWindowInsets, false);
        typedArrayObtainStyledAttributes.recycle();
        doOnApplyWindowInsets(view, new b(z, z2, z3, eVar));
    }

    public static void hideKeyboard(@kya View view, boolean z) {
        avh windowInsetsController;
        if (z && (windowInsetsController = vfh.getWindowInsetsController(view)) != null) {
            windowInsetsController.hide(vth.m.ime());
            return;
        }
        InputMethodManager inputMethodManager = getInputMethodManager(view);
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    public static void removeOnGlobalLayoutListener(@kya ViewTreeObserver viewTreeObserver, @kya ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
        viewTreeObserver.removeOnGlobalLayoutListener(onGlobalLayoutListener);
    }

    public static void showKeyboard(@kya View view, boolean z) {
        avh windowInsetsController;
        if (!z || (windowInsetsController = vfh.getWindowInsetsController(view)) == null) {
            getInputMethodManager(view).showSoftInput(view, 1);
        } else {
            windowInsetsController.show(vth.m.ime());
        }
    }

    public static class f {
        public int a;
        public int b;
        public int c;
        public int d;

        public f(int i, int i2, int i3, int i4) {
            this.a = i;
            this.b = i2;
            this.c = i3;
            this.d = i4;
        }

        public void applyToView(View view) {
            vfh.setPaddingRelative(view, this.a, this.b, this.c, this.d);
        }

        public f(@kya f fVar) {
            this.a = fVar.a;
            this.b = fVar.b;
            this.c = fVar.c;
            this.d = fVar.d;
        }
    }

    public static void doOnApplyWindowInsets(@kya View view, @kya e eVar) {
        vfh.setOnApplyWindowInsetsListener(view, new c(eVar, new f(vfh.getPaddingStart(view), view.getPaddingTop(), vfh.getPaddingEnd(view), view.getPaddingBottom())));
        requestApplyInsetsWhenAttached(view);
    }
}
