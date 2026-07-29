package defpackage;

import android.app.Activity;
import android.content.ClipData;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContentInfo;
import android.view.Display;
import android.view.KeyEvent;
import android.view.OnReceiveContentListener;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeProvider;
import android.view.autofill.AutofillId;
import android.view.contentcapture.ContentCaptureSession;
import androidx.core.R;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes3.dex */
@nrf({"PrivateConstructorForUtilityClass"})
public class vfh {

    @Deprecated
    public static final int A = 16777216;
    public static final int B = 0;
    public static final int C = 1;
    public static final int D = 2;
    public static final int E = 0;
    public static final int F = 1;
    public static final int G = 1;
    public static final int H = 2;
    public static final int I = 4;
    public static final int J = 8;
    public static final int K = 16;
    public static final int L = 32;
    public static Method M = null;
    public static Method N = null;
    public static boolean O = false;
    public static WeakHashMap<View, String> P = null;
    public static WeakHashMap<View, lih> Q = null;
    public static Method R = null;
    public static Field S = null;
    public static boolean T = false;
    public static ThreadLocal<Rect> U = null;
    public static final int[] V = {R.id.accessibility_custom_action_0, R.id.accessibility_custom_action_1, R.id.accessibility_custom_action_2, R.id.accessibility_custom_action_3, R.id.accessibility_custom_action_4, R.id.accessibility_custom_action_5, R.id.accessibility_custom_action_6, R.id.accessibility_custom_action_7, R.id.accessibility_custom_action_8, R.id.accessibility_custom_action_9, R.id.accessibility_custom_action_10, R.id.accessibility_custom_action_11, R.id.accessibility_custom_action_12, R.id.accessibility_custom_action_13, R.id.accessibility_custom_action_14, R.id.accessibility_custom_action_15, R.id.accessibility_custom_action_16, R.id.accessibility_custom_action_17, R.id.accessibility_custom_action_18, R.id.accessibility_custom_action_19, R.id.accessibility_custom_action_20, R.id.accessibility_custom_action_21, R.id.accessibility_custom_action_22, R.id.accessibility_custom_action_23, R.id.accessibility_custom_action_24, R.id.accessibility_custom_action_25, R.id.accessibility_custom_action_26, R.id.accessibility_custom_action_27, R.id.accessibility_custom_action_28, R.id.accessibility_custom_action_29, R.id.accessibility_custom_action_30, R.id.accessibility_custom_action_31};
    public static final mnb W = new mnb() { // from class: ufh
        @Override // defpackage.mnb
        public final rv2 onReceiveContent(rv2 rv2Var) {
            return vfh.lambda$static$0(rv2Var);
        }
    };
    public static final e X = new e();
    public static final String a = "ViewCompat";

    @Deprecated
    public static final int b = 0;

    @Deprecated
    public static final int c = 1;

    @Deprecated
    public static final int d = 2;
    public static final int e = 0;
    public static final int f = 1;
    public static final int g = 2;
    public static final int h = 4;
    public static final int i = 8;

    @Deprecated
    public static final int j = 0;

    @Deprecated
    public static final int k = 1;

    @Deprecated
    public static final int l = 2;

    @Deprecated
    public static final int m = 4;
    public static final int n = 0;
    public static final int o = 1;
    public static final int p = 2;

    @Deprecated
    public static final int q = 0;

    @Deprecated
    public static final int r = 1;

    @Deprecated
    public static final int s = 2;

    @Deprecated
    public static final int t = 0;

    @Deprecated
    public static final int u = 1;

    @Deprecated
    public static final int v = 2;

    @Deprecated
    public static final int w = 3;

    @Deprecated
    public static final int x = 16777215;

    @Deprecated
    public static final int y = -16777216;

    @Deprecated
    public static final int z = 16;

    public class a extends f<Boolean> {
        public a(int i, Class cls, int i2) {
            super(i, cls, i2);
        }

        @Override // vfh.f
        @smd(28)
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public Boolean b(@kya View view) {
            return Boolean.valueOf(l.d(view));
        }

        @Override // vfh.f
        @smd(28)
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public void c(@kya View view, Boolean bool) {
            l.i(view, bool.booleanValue());
        }

        @Override // vfh.f
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public boolean f(Boolean bool, Boolean bool2) {
            return !a(bool, bool2);
        }
    }

    public class b extends f<CharSequence> {
        public b(int i, Class cls, int i2, int i3) {
            super(i, cls, i2, i3);
        }

        @Override // vfh.f
        @smd(28)
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public CharSequence b(View view) {
            return l.b(view);
        }

        @Override // vfh.f
        @smd(28)
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public void c(View view, CharSequence charSequence) {
            l.h(view, charSequence);
        }

        @Override // vfh.f
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public boolean f(CharSequence charSequence, CharSequence charSequence2) {
            return !TextUtils.equals(charSequence, charSequence2);
        }
    }

    public class c extends f<CharSequence> {
        public c(int i, Class cls, int i2, int i3) {
            super(i, cls, i2, i3);
        }

        @Override // vfh.f
        @smd(30)
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public CharSequence b(View view) {
            return n.b(view);
        }

        @Override // vfh.f
        @smd(30)
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public void c(View view, CharSequence charSequence) {
            n.e(view, charSequence);
        }

        @Override // vfh.f
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public boolean f(CharSequence charSequence, CharSequence charSequence2) {
            return !TextUtils.equals(charSequence, charSequence2);
        }
    }

    public class d extends f<Boolean> {
        public d(int i, Class cls, int i2) {
            super(i, cls, i2);
        }

        @Override // vfh.f
        @smd(28)
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public Boolean b(View view) {
            return Boolean.valueOf(l.c(view));
        }

        @Override // vfh.f
        @smd(28)
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public void c(View view, Boolean bool) {
            l.g(view, bool.booleanValue());
        }

        @Override // vfh.f
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public boolean f(Boolean bool, Boolean bool2) {
            return !a(bool, bool2);
        }
    }

    public static class e implements ViewTreeObserver.OnGlobalLayoutListener, View.OnAttachStateChangeListener {
        public final WeakHashMap<View, Boolean> a = new WeakHashMap<>();

        private void checkPaneVisibility(Map.Entry<View, Boolean> entry) {
            View key = entry.getKey();
            boolean zBooleanValue = entry.getValue().booleanValue();
            boolean z = key.isShown() && key.getWindowVisibility() == 0;
            if (zBooleanValue != z) {
                vfh.e(key, z ? 16 : 32);
                entry.setValue(Boolean.valueOf(z));
            }
        }

        private void registerForLayoutCallback(View view) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(this);
        }

        private void unregisterForLayoutCallback(View view) {
            view.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }

        public void a(View view) {
            this.a.put(view, Boolean.valueOf(view.isShown() && view.getWindowVisibility() == 0));
            view.addOnAttachStateChangeListener(this);
            if (view.isAttachedToWindow()) {
                registerForLayoutCallback(view);
            }
        }

        public void b(View view) {
            this.a.remove(view);
            view.removeOnAttachStateChangeListener(this);
            unregisterForLayoutCallback(view);
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (Build.VERSION.SDK_INT < 28) {
                Iterator<Map.Entry<View, Boolean>> it = this.a.entrySet().iterator();
                while (it.hasNext()) {
                    checkPaneVisibility(it.next());
                }
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            registerForLayoutCallback(view);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    public static abstract class f<T> {
        public final int a;
        public final Class<T> b;
        public final int c;
        public final int d;

        public f(int i, Class<T> cls, int i2) {
            this(i, cls, 0, i2);
        }

        private boolean frameworkAvailable() {
            return Build.VERSION.SDK_INT >= this.c;
        }

        public boolean a(Boolean bool, Boolean bool2) {
            return (bool != null && bool.booleanValue()) == (bool2 != null && bool2.booleanValue());
        }

        public abstract T b(View view);

        public abstract void c(View view, T t);

        public T d(View view) {
            if (frameworkAvailable()) {
                return b(view);
            }
            T t = (T) view.getTag(this.a);
            if (this.b.isInstance(t)) {
                return t;
            }
            return null;
        }

        public void e(View view, T t) {
            if (frameworkAvailable()) {
                c(view, t);
            } else if (f(d(view), t)) {
                vfh.d(view);
                view.setTag(this.a, t);
                vfh.e(view, this.d);
            }
        }

        public boolean f(T t, T t2) {
            return !t2.equals(t);
        }

        public f(int i, Class<T> cls, int i2, int i3) {
            this.a = i;
            this.b = cls;
            this.d = i2;
            this.c = i3;
        }
    }

    @smd(20)
    public static class g {
        private g() {
        }

        @la4
        public static WindowInsets a(View view, WindowInsets windowInsets) {
            return view.dispatchApplyWindowInsets(windowInsets);
        }

        @la4
        public static WindowInsets b(View view, WindowInsets windowInsets) {
            return view.onApplyWindowInsets(windowInsets);
        }

        @la4
        public static void c(View view) {
            view.requestApplyInsets();
        }
    }

    @smd(21)
    public static class h {

        public class a implements View.OnApplyWindowInsetsListener {
            public vth a = null;
            public final /* synthetic */ View b;
            public final /* synthetic */ pkb c;

            public a(View view, pkb pkbVar) {
                this.b = view;
                this.c = pkbVar;
            }

            @Override // android.view.View.OnApplyWindowInsetsListener
            public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                vth windowInsetsCompat = vth.toWindowInsetsCompat(windowInsets, view);
                int i = Build.VERSION.SDK_INT;
                if (i < 30) {
                    h.a(windowInsets, this.b);
                    if (windowInsetsCompat.equals(this.a)) {
                        return this.c.onApplyWindowInsets(view, windowInsetsCompat).toWindowInsets();
                    }
                }
                this.a = windowInsetsCompat;
                vth vthVarOnApplyWindowInsets = this.c.onApplyWindowInsets(view, windowInsetsCompat);
                if (i >= 30) {
                    return vthVarOnApplyWindowInsets.toWindowInsets();
                }
                vfh.requestApplyInsets(view);
                return vthVarOnApplyWindowInsets.toWindowInsets();
            }
        }

        private h() {
        }

        @la4
        public static void a(@kya WindowInsets windowInsets, @kya View view) {
            View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = (View.OnApplyWindowInsetsListener) view.getTag(R.id.tag_window_insets_animation_callback);
            if (onApplyWindowInsetsListener != null) {
                onApplyWindowInsetsListener.onApplyWindowInsets(view, windowInsets);
            }
        }

        @la4
        public static vth b(@kya View view, @kya vth vthVar, @kya Rect rect) {
            WindowInsets windowInsets = vthVar.toWindowInsets();
            if (windowInsets != null) {
                return vth.toWindowInsetsCompat(view.computeSystemWindowInsets(windowInsets, rect), view);
            }
            rect.setEmpty();
            return vthVar;
        }

        @la4
        public static boolean c(@kya View view, float f, float f2, boolean z) {
            return view.dispatchNestedFling(f, f2, z);
        }

        @la4
        public static boolean d(@kya View view, float f, float f2) {
            return view.dispatchNestedPreFling(f, f2);
        }

        @la4
        public static boolean e(View view, int i, int i2, int[] iArr, int[] iArr2) {
            return view.dispatchNestedPreScroll(i, i2, iArr, iArr2);
        }

        @la4
        public static boolean f(View view, int i, int i2, int i3, int i4, int[] iArr) {
            return view.dispatchNestedScroll(i, i2, i3, i4, iArr);
        }

        @la4
        public static ColorStateList g(View view) {
            return view.getBackgroundTintList();
        }

        @la4
        @l1b
        public static vth getRootWindowInsets(@kya View view) {
            return vth.a.getRootWindowInsets(view);
        }

        @la4
        public static PorterDuff.Mode h(View view) {
            return view.getBackgroundTintMode();
        }

        @la4
        public static float i(View view) {
            return view.getElevation();
        }

        @la4
        public static String j(View view) {
            return view.getTransitionName();
        }

        @la4
        public static float k(View view) {
            return view.getTranslationZ();
        }

        @la4
        public static float l(@kya View view) {
            return view.getZ();
        }

        @la4
        public static boolean m(View view) {
            return view.hasNestedScrollingParent();
        }

        @la4
        public static boolean n(View view) {
            return view.isImportantForAccessibility();
        }

        @la4
        public static boolean o(View view) {
            return view.isNestedScrollingEnabled();
        }

        @la4
        public static void p(View view, ColorStateList colorStateList) {
            view.setBackgroundTintList(colorStateList);
        }

        @la4
        public static void q(View view, PorterDuff.Mode mode) {
            view.setBackgroundTintMode(mode);
        }

        @la4
        public static void r(View view, float f) {
            view.setElevation(f);
        }

        @la4
        public static void s(View view, boolean z) {
            view.setNestedScrollingEnabled(z);
        }

        @la4
        public static void t(@kya View view, @l1b pkb pkbVar) {
            if (Build.VERSION.SDK_INT < 30) {
                view.setTag(R.id.tag_on_apply_window_listener, pkbVar);
            }
            if (pkbVar == null) {
                view.setOnApplyWindowInsetsListener((View.OnApplyWindowInsetsListener) view.getTag(R.id.tag_window_insets_animation_callback));
            } else {
                view.setOnApplyWindowInsetsListener(new a(view, pkbVar));
            }
        }

        @la4
        public static void u(View view, String str) {
            view.setTransitionName(str);
        }

        @la4
        public static void v(View view, float f) {
            view.setTranslationZ(f);
        }

        @la4
        public static void w(@kya View view, float f) {
            view.setZ(f);
        }

        @la4
        public static boolean x(View view, int i) {
            return view.startNestedScroll(i);
        }

        @la4
        public static void y(View view) {
            view.stopNestedScroll();
        }
    }

    @smd(23)
    public static class i {
        private i() {
        }

        @la4
        public static int a(@kya View view) {
            return view.getScrollIndicators();
        }

        @la4
        public static void b(@kya View view, int i) {
            view.setScrollIndicators(i);
        }

        @la4
        public static void c(@kya View view, int i, int i2) {
            view.setScrollIndicators(i, i2);
        }

        @l1b
        public static vth getRootWindowInsets(@kya View view) {
            WindowInsets rootWindowInsets = view.getRootWindowInsets();
            if (rootWindowInsets == null) {
                return null;
            }
            vth windowInsetsCompat = vth.toWindowInsetsCompat(rootWindowInsets);
            windowInsetsCompat.e(windowInsetsCompat);
            windowInsetsCompat.a(view.getRootView());
            return windowInsetsCompat;
        }
    }

    @smd(24)
    public static class j {
        private j() {
        }

        @la4
        public static void a(@kya View view) {
            view.cancelDragAndDrop();
        }

        @la4
        public static void b(View view) {
            view.dispatchFinishTemporaryDetach();
        }

        @la4
        public static void c(View view) {
            view.dispatchStartTemporaryDetach();
        }

        @la4
        public static void d(@kya View view, PointerIcon pointerIcon) {
            view.setPointerIcon(pointerIcon);
        }

        @la4
        public static boolean e(@kya View view, @l1b ClipData clipData, @kya View.DragShadowBuilder dragShadowBuilder, @l1b Object obj, int i) {
            return view.startDragAndDrop(clipData, dragShadowBuilder, obj, i);
        }

        @la4
        public static void f(@kya View view, @kya View.DragShadowBuilder dragShadowBuilder) {
            view.updateDragShadow(dragShadowBuilder);
        }
    }

    @smd(26)
    public static class k {
        private k() {
        }

        @la4
        public static void a(@kya View view, Collection<View> collection, int i) {
            view.addKeyboardNavigationClusters(collection, i);
        }

        @la4
        public static int b(View view) {
            return view.getImportantForAutofill();
        }

        @la4
        public static int c(@kya View view) {
            return view.getNextClusterForwardId();
        }

        @la4
        public static boolean d(@kya View view) {
            return view.hasExplicitFocusable();
        }

        @la4
        public static boolean e(@kya View view) {
            return view.isFocusedByDefault();
        }

        @la4
        public static boolean f(View view) {
            return view.isImportantForAutofill();
        }

        @la4
        public static boolean g(@kya View view) {
            return view.isKeyboardNavigationCluster();
        }

        @la4
        public static AutofillId getAutofillId(View view) {
            return view.getAutofillId();
        }

        @la4
        public static View h(@kya View view, View view2, int i) {
            return view.keyboardNavigationClusterSearch(view2, i);
        }

        @la4
        public static boolean i(@kya View view) {
            return view.restoreDefaultFocus();
        }

        @la4
        public static void j(@kya View view, String... strArr) {
            view.setAutofillHints(strArr);
        }

        @la4
        public static void k(@kya View view, boolean z) {
            view.setFocusedByDefault(z);
        }

        @la4
        public static void l(View view, int i) {
            view.setImportantForAutofill(i);
        }

        @la4
        public static void m(@kya View view, boolean z) {
            view.setKeyboardNavigationCluster(z);
        }

        @la4
        public static void n(View view, int i) {
            view.setNextClusterForwardId(i);
        }

        @la4
        public static void o(@kya View view, CharSequence charSequence) {
            view.setTooltipText(charSequence);
        }
    }

    @smd(28)
    public static class l {
        private l() {
        }

        @la4
        public static void a(@kya View view, @kya final u uVar) {
            rte rteVar = (rte) view.getTag(R.id.tag_unhandled_key_listeners);
            if (rteVar == null) {
                rteVar = new rte();
                view.setTag(R.id.tag_unhandled_key_listeners, rteVar);
            }
            Objects.requireNonNull(uVar);
            View.OnUnhandledKeyEventListener onUnhandledKeyEventListener = new View.OnUnhandledKeyEventListener() { // from class: wfh
                @Override // android.view.View.OnUnhandledKeyEventListener
                public final boolean onUnhandledKeyEvent(View view2, KeyEvent keyEvent) {
                    return uVar.onUnhandledKeyEvent(view2, keyEvent);
                }
            };
            rteVar.put(uVar, onUnhandledKeyEventListener);
            view.addOnUnhandledKeyEventListener(onUnhandledKeyEventListener);
        }

        @la4
        public static CharSequence b(View view) {
            return view.getAccessibilityPaneTitle();
        }

        @la4
        public static boolean c(View view) {
            return view.isAccessibilityHeading();
        }

        @la4
        public static boolean d(View view) {
            return view.isScreenReaderFocusable();
        }

        @la4
        public static void e(@kya View view, @kya u uVar) {
            View.OnUnhandledKeyEventListener onUnhandledKeyEventListener;
            rte rteVar = (rte) view.getTag(R.id.tag_unhandled_key_listeners);
            if (rteVar == null || (onUnhandledKeyEventListener = (View.OnUnhandledKeyEventListener) rteVar.get(uVar)) == null) {
                return;
            }
            view.removeOnUnhandledKeyEventListener(onUnhandledKeyEventListener);
        }

        @la4
        public static <T> T f(View view, int i) {
            return (T) view.requireViewById(i);
        }

        @la4
        public static void g(View view, boolean z) {
            view.setAccessibilityHeading(z);
        }

        @la4
        public static void h(View view, CharSequence charSequence) {
            view.setAccessibilityPaneTitle(charSequence);
        }

        @la4
        public static void i(View view, boolean z) {
            view.setScreenReaderFocusable(z);
        }

        @la4
        public static void setAutofillId(View view, tk0 tk0Var) {
            view.setAutofillId(tk0Var == null ? null : tk0Var.toAutofillId());
        }
    }

    @smd(29)
    public static class m {
        private m() {
        }

        @la4
        public static View.AccessibilityDelegate a(View view) {
            return view.getAccessibilityDelegate();
        }

        @la4
        public static ContentCaptureSession b(View view) {
            return view.getContentCaptureSession();
        }

        @la4
        public static List<Rect> c(View view) {
            return view.getSystemGestureExclusionRects();
        }

        @la4
        public static void d(@kya View view, @kya Context context, @kya int[] iArr, @l1b AttributeSet attributeSet, @kya TypedArray typedArray, int i, int i2) {
            view.saveAttributeDataForStyleable(context, iArr, attributeSet, typedArray, i, i2);
        }

        @la4
        public static void e(View view, iv2 iv2Var) {
            view.setContentCaptureSession(iv2Var == null ? null : iv2Var.toContentCaptureSession());
        }

        @la4
        public static void f(View view, List<Rect> list) {
            view.setSystemGestureExclusionRects(list);
        }
    }

    @smd(30)
    public static class n {
        private n() {
        }

        @la4
        public static int a(View view) {
            return view.getImportantForContentCapture();
        }

        @la4
        public static CharSequence b(View view) {
            return view.getStateDescription();
        }

        @la4
        public static boolean c(View view) {
            return view.isImportantForContentCapture();
        }

        @la4
        public static void d(View view, int i) {
            view.setImportantForContentCapture(i);
        }

        @la4
        public static void e(View view, CharSequence charSequence) {
            view.setStateDescription(charSequence);
        }

        @l1b
        public static avh getWindowInsetsController(@kya View view) {
            WindowInsetsController windowInsetsController = view.getWindowInsetsController();
            if (windowInsetsController != null) {
                return avh.toWindowInsetsControllerCompat(windowInsetsController);
            }
            return null;
        }
    }

    @smd(31)
    public static final class o {
        private o() {
        }

        @la4
        @l1b
        public static String[] getReceiveContentMimeTypes(@kya View view) {
            return view.getReceiveContentMimeTypes();
        }

        @la4
        @l1b
        public static rv2 performReceiveContent(@kya View view, @kya rv2 rv2Var) {
            ContentInfo contentInfo = rv2Var.toContentInfo();
            ContentInfo contentInfoPerformReceiveContent = view.performReceiveContent(contentInfo);
            if (contentInfoPerformReceiveContent == null) {
                return null;
            }
            return contentInfoPerformReceiveContent == contentInfo ? rv2Var : rv2.toContentInfoCompat(contentInfoPerformReceiveContent);
        }

        @la4
        public static void setOnReceiveContentListener(@kya View view, @l1b String[] strArr, @l1b lnb lnbVar) {
            if (lnbVar == null) {
                view.setOnReceiveContentListener(strArr, null);
            } else {
                view.setOnReceiveContentListener(strArr, new t(lnbVar));
            }
        }
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface p {
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface q {
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface r {
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface s {
    }

    @smd(31)
    public static final class t implements OnReceiveContentListener {

        @kya
        public final lnb a;

        public t(@kya lnb lnbVar) {
            this.a = lnbVar;
        }

        @l1b
        public ContentInfo onReceiveContent(@kya View view, @kya ContentInfo contentInfo) {
            rv2 contentInfoCompat = rv2.toContentInfoCompat(contentInfo);
            rv2 rv2VarOnReceiveContent = this.a.onReceiveContent(view, contentInfoCompat);
            if (rv2VarOnReceiveContent == null) {
                return null;
            }
            return rv2VarOnReceiveContent == contentInfoCompat ? contentInfo : rv2VarOnReceiveContent.toContentInfo();
        }
    }

    public interface u {
        boolean onUnhandledKeyEvent(@kya View view, @kya KeyEvent keyEvent);
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface v {
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface w {
    }

    public static class x {
        public static final ArrayList<WeakReference<View>> d = new ArrayList<>();

        @l1b
        public WeakHashMap<View, Boolean> a = null;
        public SparseArray<WeakReference<View>> b = null;
        public WeakReference<KeyEvent> c = null;

        public static x a(View view) {
            x xVar = (x) view.getTag(R.id.tag_unhandled_key_event_manager);
            if (xVar != null) {
                return xVar;
            }
            x xVar2 = new x();
            view.setTag(R.id.tag_unhandled_key_event_manager, xVar2);
            return xVar2;
        }

        public static void d(View view) {
            ArrayList<WeakReference<View>> arrayList = d;
            synchronized (arrayList) {
                try {
                    Iterator<WeakReference<View>> it = arrayList.iterator();
                    while (it.hasNext()) {
                        if (it.next().get() == view) {
                            return;
                        }
                    }
                    d.add(new WeakReference<>(view));
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @l1b
        private View dispatchInOrder(View view, KeyEvent keyEvent) {
            WeakHashMap<View, Boolean> weakHashMap = this.a;
            if (weakHashMap != null && weakHashMap.containsKey(view)) {
                if (view instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view;
                    for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                        View viewDispatchInOrder = dispatchInOrder(viewGroup.getChildAt(childCount), keyEvent);
                        if (viewDispatchInOrder != null) {
                            return viewDispatchInOrder;
                        }
                    }
                }
                if (onUnhandledKeyEvent(view, keyEvent)) {
                    return view;
                }
            }
            return null;
        }

        public static void e(View view) {
            synchronized (d) {
                int i = 0;
                while (true) {
                    try {
                        ArrayList<WeakReference<View>> arrayList = d;
                        if (i >= arrayList.size()) {
                            return;
                        }
                        if (arrayList.get(i).get() == view) {
                            arrayList.remove(i);
                            return;
                        }
                        i++;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }

        private SparseArray<WeakReference<View>> getCapturedKeys() {
            if (this.b == null) {
                this.b = new SparseArray<>();
            }
            return this.b;
        }

        private boolean onUnhandledKeyEvent(@kya View view, @kya KeyEvent keyEvent) {
            ArrayList arrayList = (ArrayList) view.getTag(R.id.tag_unhandled_key_listeners);
            if (arrayList == null) {
                return false;
            }
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                if (((u) arrayList.get(size)).onUnhandledKeyEvent(view, keyEvent)) {
                    return true;
                }
            }
            return false;
        }

        private void recalcViewsWithUnhandled() {
            WeakHashMap<View, Boolean> weakHashMap = this.a;
            if (weakHashMap != null) {
                weakHashMap.clear();
            }
            ArrayList<WeakReference<View>> arrayList = d;
            if (arrayList.isEmpty()) {
                return;
            }
            synchronized (arrayList) {
                try {
                    if (this.a == null) {
                        this.a = new WeakHashMap<>();
                    }
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        ArrayList<WeakReference<View>> arrayList2 = d;
                        View view = arrayList2.get(size).get();
                        if (view == null) {
                            arrayList2.remove(size);
                        } else {
                            this.a.put(view, Boolean.TRUE);
                            for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
                                this.a.put((View) parent, Boolean.TRUE);
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public boolean b(View view, KeyEvent keyEvent) {
            if (keyEvent.getAction() == 0) {
                recalcViewsWithUnhandled();
            }
            View viewDispatchInOrder = dispatchInOrder(view, keyEvent);
            if (keyEvent.getAction() == 0) {
                int keyCode = keyEvent.getKeyCode();
                if (viewDispatchInOrder != null && !KeyEvent.isModifierKey(keyCode)) {
                    getCapturedKeys().put(keyCode, new WeakReference<>(viewDispatchInOrder));
                }
            }
            return viewDispatchInOrder != null;
        }

        public boolean c(KeyEvent keyEvent) {
            WeakReference<View> weakReferenceValueAt;
            int iIndexOfKey;
            WeakReference<KeyEvent> weakReference = this.c;
            if (weakReference != null && weakReference.get() == keyEvent) {
                return false;
            }
            this.c = new WeakReference<>(keyEvent);
            SparseArray<WeakReference<View>> capturedKeys = getCapturedKeys();
            if (keyEvent.getAction() != 1 || (iIndexOfKey = capturedKeys.indexOfKey(keyEvent.getKeyCode())) < 0) {
                weakReferenceValueAt = null;
            } else {
                weakReferenceValueAt = capturedKeys.valueAt(iIndexOfKey);
                capturedKeys.removeAt(iIndexOfKey);
            }
            if (weakReferenceValueAt == null) {
                weakReferenceValueAt = capturedKeys.get(keyEvent.getKeyCode());
            }
            if (weakReferenceValueAt == null) {
                return false;
            }
            View view = weakReferenceValueAt.get();
            if (view != null && view.isAttachedToWindow()) {
                onUnhandledKeyEvent(view, keyEvent);
            }
            return true;
        }
    }

    @Deprecated
    public vfh() {
    }

    private static f<Boolean> accessibilityHeadingProperty() {
        return new d(R.id.tag_accessibility_heading, Boolean.class, 28);
    }

    public static int addAccessibilityAction(@kya View view, @kya CharSequence charSequence, @kya q7 q7Var) {
        int availableActionIdFromResources = getAvailableActionIdFromResources(view, charSequence);
        if (availableActionIdFromResources != -1) {
            addAccessibilityAction(view, new i7.a(availableActionIdFromResources, charSequence, q7Var));
        }
        return availableActionIdFromResources;
    }

    public static void addKeyboardNavigationClusters(@kya View view, @kya Collection<View> collection, int i2) {
        k.a(view, collection, i2);
    }

    public static void addOnUnhandledKeyEventListener(@kya View view, @kya u uVar) {
        if (Build.VERSION.SDK_INT >= 28) {
            l.a(view, uVar);
            return;
        }
        ArrayList arrayList = (ArrayList) view.getTag(R.id.tag_unhandled_key_listeners);
        if (arrayList == null) {
            arrayList = new ArrayList();
            view.setTag(R.id.tag_unhandled_key_listeners, arrayList);
        }
        arrayList.add(uVar);
        if (arrayList.size() == 1) {
            x.d(view);
        }
    }

    @kya
    @Deprecated
    public static lih animate(@kya View view) {
        if (Q == null) {
            Q = new WeakHashMap<>();
        }
        lih lihVar = Q.get(view);
        if (lihVar != null) {
            return lihVar;
        }
        lih lihVar2 = new lih(view);
        Q.put(view, lihVar2);
        return lihVar2;
    }

    @xzg
    public static boolean b(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        return x.a(view).b(view, keyEvent);
    }

    private static void bindTempDetach() {
        try {
            M = View.class.getDeclaredMethod("dispatchStartTemporaryDetach", null);
            N = View.class.getDeclaredMethod("dispatchFinishTemporaryDetach", null);
        } catch (NoSuchMethodException e2) {
            Log.e(a, "Couldn't find method", e2);
        }
        O = true;
    }

    @xzg
    public static boolean c(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        return x.a(view).c(keyEvent);
    }

    @Deprecated
    public static boolean canScrollHorizontally(View view, int i2) {
        return view.canScrollHorizontally(i2);
    }

    @Deprecated
    public static boolean canScrollVertically(View view, int i2) {
        return view.canScrollVertically(i2);
    }

    public static void cancelDragAndDrop(@kya View view) {
        j.a(view);
    }

    @Deprecated
    public static int combineMeasuredStates(int i2, int i3) {
        return View.combineMeasuredStates(i2, i3);
    }

    private static void compatOffsetLeftAndRight(View view, int i2) {
        view.offsetLeftAndRight(i2);
        if (view.getVisibility() == 0) {
            tickleInvalidationFlag(view);
            Object parent = view.getParent();
            if (parent instanceof View) {
                tickleInvalidationFlag((View) parent);
            }
        }
    }

    private static void compatOffsetTopAndBottom(View view, int i2) {
        view.offsetTopAndBottom(i2);
        if (view.getVisibility() == 0) {
            tickleInvalidationFlag(view);
            Object parent = view.getParent();
            if (parent instanceof View) {
                tickleInvalidationFlag((View) parent);
            }
        }
    }

    @kya
    public static vth computeSystemWindowInsets(@kya View view, @kya vth vthVar, @kya Rect rect) {
        return h.b(view, vthVar, rect);
    }

    public static void d(@kya View view) {
        g6 accessibilityDelegate = getAccessibilityDelegate(view);
        if (accessibilityDelegate == null) {
            accessibilityDelegate = new g6();
        }
        setAccessibilityDelegate(view, accessibilityDelegate);
    }

    @kya
    public static vth dispatchApplyWindowInsets(@kya View view, @kya vth vthVar) {
        WindowInsets windowInsets = vthVar.toWindowInsets();
        if (windowInsets != null) {
            WindowInsets windowInsetsA = g.a(view, windowInsets);
            if (!windowInsetsA.equals(windowInsets)) {
                return vth.toWindowInsetsCompat(windowInsetsA, view);
            }
        }
        return vthVar;
    }

    public static void dispatchFinishTemporaryDetach(@kya View view) {
        j.b(view);
    }

    public static boolean dispatchNestedFling(@kya View view, float f2, float f3, boolean z2) {
        return h.c(view, f2, f3, z2);
    }

    public static boolean dispatchNestedPreFling(@kya View view, float f2, float f3) {
        return h.d(view, f2, f3);
    }

    public static boolean dispatchNestedPreScroll(@kya View view, int i2, int i3, @l1b int[] iArr, @l1b int[] iArr2) {
        return h.e(view, i2, i3, iArr, iArr2);
    }

    public static boolean dispatchNestedScroll(@kya View view, int i2, int i3, int i4, int i5, @l1b int[] iArr) {
        return h.f(view, i2, i3, i4, i5, iArr);
    }

    public static void dispatchStartTemporaryDetach(@kya View view) {
        j.c(view);
    }

    public static void e(View view, int i2) {
        AccessibilityManager accessibilityManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled()) {
            boolean z2 = getAccessibilityPaneTitle(view) != null && view.isShown() && view.getWindowVisibility() == 0;
            if (view.getAccessibilityLiveRegion() != 0 || z2) {
                AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                accessibilityEventObtain.setEventType(z2 ? 32 : 2048);
                accessibilityEventObtain.setContentChangeTypes(i2);
                if (z2) {
                    accessibilityEventObtain.getText().add(getAccessibilityPaneTitle(view));
                    setImportantForAccessibilityIfNeeded(view);
                }
                view.sendAccessibilityEventUnchecked(accessibilityEventObtain);
                return;
            }
            if (i2 == 32) {
                AccessibilityEvent accessibilityEventObtain2 = AccessibilityEvent.obtain();
                view.onInitializeAccessibilityEvent(accessibilityEventObtain2);
                accessibilityEventObtain2.setEventType(32);
                accessibilityEventObtain2.setContentChangeTypes(i2);
                accessibilityEventObtain2.setSource(view);
                view.onPopulateAccessibilityEvent(accessibilityEventObtain2);
                accessibilityEventObtain2.getText().add(getAccessibilityPaneTitle(view));
                accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain2);
                return;
            }
            if (view.getParent() != null) {
                try {
                    view.getParent().notifySubtreeAccessibilityStateChanged(view, view, i2);
                } catch (AbstractMethodError e2) {
                    Log.e(a, view.getParent().getClass().getSimpleName() + " does not fully implement ViewParent", e2);
                }
            }
        }
    }

    public static void enableAccessibleClickableSpanSupport(@kya View view) {
        d(view);
    }

    @Deprecated
    public static int generateViewId() {
        return View.generateViewId();
    }

    @l1b
    public static g6 getAccessibilityDelegate(@kya View view) {
        View.AccessibilityDelegate accessibilityDelegateInternal = getAccessibilityDelegateInternal(view);
        if (accessibilityDelegateInternal == null) {
            return null;
        }
        return accessibilityDelegateInternal instanceof g6.a ? ((g6.a) accessibilityDelegateInternal).a : new g6(accessibilityDelegateInternal);
    }

    @l1b
    private static View.AccessibilityDelegate getAccessibilityDelegateInternal(@kya View view) {
        return Build.VERSION.SDK_INT >= 29 ? m.a(view) : getAccessibilityDelegateThroughReflection(view);
    }

    @l1b
    private static View.AccessibilityDelegate getAccessibilityDelegateThroughReflection(@kya View view) {
        if (T) {
            return null;
        }
        if (S == null) {
            try {
                Field declaredField = View.class.getDeclaredField("mAccessibilityDelegate");
                S = declaredField;
                declaredField.setAccessible(true);
            } catch (Throwable unused) {
                T = true;
                return null;
            }
        }
        try {
            Object obj = S.get(view);
            if (obj instanceof View.AccessibilityDelegate) {
                return (View.AccessibilityDelegate) obj;
            }
            return null;
        } catch (Throwable unused2) {
            T = true;
            return null;
        }
    }

    @Deprecated
    public static int getAccessibilityLiveRegion(@kya View view) {
        return view.getAccessibilityLiveRegion();
    }

    @l1b
    public static n7 getAccessibilityNodeProvider(@kya View view) {
        AccessibilityNodeProvider accessibilityNodeProvider = view.getAccessibilityNodeProvider();
        if (accessibilityNodeProvider != null) {
            return new n7(accessibilityNodeProvider);
        }
        return null;
    }

    @xzg
    @l1b
    public static CharSequence getAccessibilityPaneTitle(@kya View view) {
        return paneTitleProperty().d(view);
    }

    private static List<i7.a> getActionList(View view) {
        ArrayList arrayList = (ArrayList) view.getTag(R.id.tag_accessibility_actions);
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        view.setTag(R.id.tag_accessibility_actions, arrayList2);
        return arrayList2;
    }

    @Deprecated
    public static float getAlpha(View view) {
        return view.getAlpha();
    }

    @l1b
    public static tk0 getAutofillId(@kya View view) {
        return tk0.toAutofillIdCompat(k.getAutofillId(view));
    }

    private static int getAvailableActionIdFromResources(View view, @kya CharSequence charSequence) {
        List<i7.a> actionList = getActionList(view);
        for (int i2 = 0; i2 < actionList.size(); i2++) {
            if (TextUtils.equals(charSequence, actionList.get(i2).getLabel())) {
                return actionList.get(i2).getId();
            }
        }
        int i3 = -1;
        int i4 = 0;
        while (true) {
            int[] iArr = V;
            if (i4 >= iArr.length || i3 != -1) {
                break;
            }
            int i5 = iArr[i4];
            boolean z2 = true;
            for (int i6 = 0; i6 < actionList.size(); i6++) {
                z2 &= actionList.get(i6).getId() != i5;
            }
            if (z2) {
                i3 = i5;
            }
            i4++;
        }
        return i3;
    }

    @l1b
    public static ColorStateList getBackgroundTintList(@kya View view) {
        return h.g(view);
    }

    @l1b
    public static PorterDuff.Mode getBackgroundTintMode(@kya View view) {
        return h.h(view);
    }

    @l1b
    @Deprecated
    public static Rect getClipBounds(@kya View view) {
        return view.getClipBounds();
    }

    @l1b
    public static iv2 getContentCaptureSession(@kya View view) {
        ContentCaptureSession contentCaptureSessionB;
        if (Build.VERSION.SDK_INT < 29 || (contentCaptureSessionB = m.b(view)) == null) {
            return null;
        }
        return iv2.toContentCaptureSessionCompat(contentCaptureSessionB, view);
    }

    @l1b
    @Deprecated
    public static Display getDisplay(@kya View view) {
        return view.getDisplay();
    }

    public static float getElevation(@kya View view) {
        return h.i(view);
    }

    private static Rect getEmptyTempRect() {
        if (U == null) {
            U = new ThreadLocal<>();
        }
        Rect rect = U.get();
        if (rect == null) {
            rect = new Rect();
            U.set(rect);
        }
        rect.setEmpty();
        return rect;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static mnb getFallback(@kya View view) {
        return view instanceof mnb ? (mnb) view : W;
    }

    @Deprecated
    public static boolean getFitsSystemWindows(@kya View view) {
        return view.getFitsSystemWindows();
    }

    @Deprecated
    public static int getImportantForAccessibility(@kya View view) {
        return view.getImportantForAccessibility();
    }

    @nrf({"InlinedApi"})
    public static int getImportantForAutofill(@kya View view) {
        return k.b(view);
    }

    public static int getImportantForContentCapture(@kya View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            return n.a(view);
        }
        return 0;
    }

    @Deprecated
    public static int getLabelFor(@kya View view) {
        return view.getLabelFor();
    }

    @Deprecated
    public static int getLayerType(View view) {
        return view.getLayerType();
    }

    @Deprecated
    public static int getLayoutDirection(@kya View view) {
        return view.getLayoutDirection();
    }

    @l1b
    @Deprecated
    public static Matrix getMatrix(View view) {
        return view.getMatrix();
    }

    @Deprecated
    public static int getMeasuredHeightAndState(View view) {
        return view.getMeasuredHeightAndState();
    }

    @Deprecated
    public static int getMeasuredState(View view) {
        return view.getMeasuredState();
    }

    @Deprecated
    public static int getMeasuredWidthAndState(View view) {
        return view.getMeasuredWidthAndState();
    }

    @Deprecated
    public static int getMinimumHeight(@kya View view) {
        return view.getMinimumHeight();
    }

    @Deprecated
    public static int getMinimumWidth(@kya View view) {
        return view.getMinimumWidth();
    }

    public static int getNextClusterForwardId(@kya View view) {
        return k.c(view);
    }

    @l1b
    public static String[] getOnReceiveContentMimeTypes(@kya View view) {
        return Build.VERSION.SDK_INT >= 31 ? o.getReceiveContentMimeTypes(view) : (String[]) view.getTag(R.id.tag_on_receive_content_mime_types);
    }

    @Deprecated
    public static int getOverScrollMode(View view) {
        return view.getOverScrollMode();
    }

    @Deprecated
    @v1d
    public static int getPaddingEnd(@kya View view) {
        return view.getPaddingEnd();
    }

    @Deprecated
    @v1d
    public static int getPaddingStart(@kya View view) {
        return view.getPaddingStart();
    }

    @l1b
    @Deprecated
    public static ViewParent getParentForAccessibility(@kya View view) {
        return view.getParentForAccessibility();
    }

    @Deprecated
    public static float getPivotX(View view) {
        return view.getPivotX();
    }

    @Deprecated
    public static float getPivotY(View view) {
        return view.getPivotY();
    }

    @l1b
    public static vth getRootWindowInsets(@kya View view) {
        return i.getRootWindowInsets(view);
    }

    @Deprecated
    public static float getRotation(View view) {
        return view.getRotation();
    }

    @Deprecated
    public static float getRotationX(View view) {
        return view.getRotationX();
    }

    @Deprecated
    public static float getRotationY(View view) {
        return view.getRotationY();
    }

    @Deprecated
    public static float getScaleX(View view) {
        return view.getScaleX();
    }

    @Deprecated
    public static float getScaleY(View view) {
        return view.getScaleY();
    }

    public static int getScrollIndicators(@kya View view) {
        return i.a(view);
    }

    @xzg
    @l1b
    public static CharSequence getStateDescription(@kya View view) {
        return stateDescriptionProperty().d(view);
    }

    @kya
    public static List<Rect> getSystemGestureExclusionRects(@kya View view) {
        return Build.VERSION.SDK_INT >= 29 ? m.c(view) : Collections.emptyList();
    }

    @l1b
    public static String getTransitionName(@kya View view) {
        return h.j(view);
    }

    @Deprecated
    public static float getTranslationX(View view) {
        return view.getTranslationX();
    }

    @Deprecated
    public static float getTranslationY(View view) {
        return view.getTranslationY();
    }

    public static float getTranslationZ(@kya View view) {
        return h.k(view);
    }

    @l1b
    @Deprecated
    public static avh getWindowInsetsController(@kya View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            return n.getWindowInsetsController(view);
        }
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                Window window = ((Activity) context).getWindow();
                if (window != null) {
                    return rsh.getInsetsController(window, view);
                }
                return null;
            }
        }
        return null;
    }

    @Deprecated
    public static int getWindowSystemUiVisibility(@kya View view) {
        return view.getWindowSystemUiVisibility();
    }

    @Deprecated
    public static float getX(View view) {
        return view.getX();
    }

    @Deprecated
    public static float getY(View view) {
        return view.getY();
    }

    public static float getZ(@kya View view) {
        return h.l(view);
    }

    public static boolean hasAccessibilityDelegate(@kya View view) {
        return getAccessibilityDelegateInternal(view) != null;
    }

    public static boolean hasExplicitFocusable(@kya View view) {
        return k.d(view);
    }

    public static boolean hasNestedScrollingParent(@kya View view) {
        return h.m(view);
    }

    @Deprecated
    public static boolean hasOnClickListeners(@kya View view) {
        return view.hasOnClickListeners();
    }

    @Deprecated
    public static boolean hasOverlappingRendering(@kya View view) {
        return view.hasOverlappingRendering();
    }

    @Deprecated
    public static boolean hasTransientState(@kya View view) {
        return view.hasTransientState();
    }

    @xzg
    public static boolean isAccessibilityHeading(@kya View view) {
        Boolean boolD = accessibilityHeadingProperty().d(view);
        return boolD != null && boolD.booleanValue();
    }

    @Deprecated
    public static boolean isAttachedToWindow(@kya View view) {
        return view.isAttachedToWindow();
    }

    public static boolean isFocusedByDefault(@kya View view) {
        return k.e(view);
    }

    public static boolean isImportantForAccessibility(@kya View view) {
        return h.n(view);
    }

    public static boolean isImportantForAutofill(@kya View view) {
        return k.f(view);
    }

    public static boolean isImportantForContentCapture(@kya View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            return n.c(view);
        }
        return false;
    }

    @Deprecated
    public static boolean isInLayout(@kya View view) {
        return view.isInLayout();
    }

    public static boolean isKeyboardNavigationCluster(@kya View view) {
        return k.g(view);
    }

    @Deprecated
    public static boolean isLaidOut(@kya View view) {
        return view.isLaidOut();
    }

    @Deprecated
    public static boolean isLayoutDirectionResolved(@kya View view) {
        return view.isLayoutDirectionResolved();
    }

    public static boolean isNestedScrollingEnabled(@kya View view) {
        return h.o(view);
    }

    @Deprecated
    public static boolean isOpaque(View view) {
        return view.isOpaque();
    }

    @Deprecated
    public static boolean isPaddingRelative(@kya View view) {
        return view.isPaddingRelative();
    }

    @xzg
    public static boolean isScreenReaderFocusable(@kya View view) {
        Boolean boolD = screenReaderFocusableProperty().d(view);
        return boolD != null && boolD.booleanValue();
    }

    @Deprecated
    public static void jumpDrawablesToCurrentState(View view) {
        view.jumpDrawablesToCurrentState();
    }

    @l1b
    public static View keyboardNavigationClusterSearch(@kya View view, @l1b View view2, int i2) {
        return k.h(view, view2, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ rv2 lambda$static$0(rv2 rv2Var) {
        return rv2Var;
    }

    public static void offsetLeftAndRight(@kya View view, int i2) {
        view.offsetLeftAndRight(i2);
    }

    public static void offsetTopAndBottom(@kya View view, int i2) {
        view.offsetTopAndBottom(i2);
    }

    @kya
    public static vth onApplyWindowInsets(@kya View view, @kya vth vthVar) {
        WindowInsets windowInsets = vthVar.toWindowInsets();
        if (windowInsets != null) {
            WindowInsets windowInsetsB = g.b(view, windowInsets);
            if (!windowInsetsB.equals(windowInsets)) {
                return vth.toWindowInsetsCompat(windowInsetsB, view);
            }
        }
        return vthVar;
    }

    @Deprecated
    public static void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        view.onInitializeAccessibilityEvent(accessibilityEvent);
    }

    @Deprecated
    public static void onInitializeAccessibilityNodeInfo(@kya View view, @kya i7 i7Var) {
        view.onInitializeAccessibilityNodeInfo(i7Var.unwrap());
    }

    @Deprecated
    public static void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        view.onPopulateAccessibilityEvent(accessibilityEvent);
    }

    private static f<CharSequence> paneTitleProperty() {
        return new b(R.id.tag_accessibility_pane_title, CharSequence.class, 8, 28);
    }

    @Deprecated
    public static boolean performAccessibilityAction(@kya View view, int i2, @l1b Bundle bundle) {
        return view.performAccessibilityAction(i2, bundle);
    }

    public static boolean performHapticFeedback(@kya View view, int i2) {
        int iA = e47.a(i2);
        if (iA == -1) {
            return false;
        }
        return view.performHapticFeedback(iA);
    }

    @l1b
    public static rv2 performReceiveContent(@kya View view, @kya rv2 rv2Var) {
        if (Log.isLoggable(a, 3)) {
            StringBuilder sb = new StringBuilder();
            sb.append("performReceiveContent: ");
            sb.append(rv2Var);
            sb.append(", view=");
            sb.append(view.getClass().getSimpleName());
            sb.append("[");
            sb.append(view.getId());
            sb.append("]");
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return o.performReceiveContent(view, rv2Var);
        }
        lnb lnbVar = (lnb) view.getTag(R.id.tag_on_receive_content_listener);
        if (lnbVar == null) {
            return getFallback(view).onReceiveContent(rv2Var);
        }
        rv2 rv2VarOnReceiveContent = lnbVar.onReceiveContent(view, rv2Var);
        if (rv2VarOnReceiveContent == null) {
            return null;
        }
        return getFallback(view).onReceiveContent(rv2VarOnReceiveContent);
    }

    @Deprecated
    public static void postInvalidateOnAnimation(@kya View view) {
        view.postInvalidateOnAnimation();
    }

    @Deprecated
    public static void postOnAnimation(@kya View view, @kya Runnable runnable) {
        view.postOnAnimation(runnable);
    }

    @Deprecated
    @nrf({"LambdaLast"})
    public static void postOnAnimationDelayed(@kya View view, @kya Runnable runnable, long j2) {
        view.postOnAnimationDelayed(runnable, j2);
    }

    public static void removeAccessibilityAction(@kya View view, int i2) {
        removeActionWithId(i2, view);
        e(view, 0);
    }

    private static void removeActionWithId(int i2, View view) {
        List<i7.a> actionList = getActionList(view);
        for (int i3 = 0; i3 < actionList.size(); i3++) {
            if (actionList.get(i3).getId() == i2) {
                actionList.remove(i3);
                return;
            }
        }
    }

    public static void removeOnUnhandledKeyEventListener(@kya View view, @kya u uVar) {
        if (Build.VERSION.SDK_INT >= 28) {
            l.e(view, uVar);
            return;
        }
        ArrayList arrayList = (ArrayList) view.getTag(R.id.tag_unhandled_key_listeners);
        if (arrayList != null) {
            arrayList.remove(uVar);
            if (arrayList.size() == 0) {
                x.e(view);
            }
        }
    }

    public static void replaceAccessibilityAction(@kya View view, @kya i7.a aVar, @l1b CharSequence charSequence, @l1b q7 q7Var) {
        if (q7Var == null && charSequence == null) {
            removeAccessibilityAction(view, aVar.getId());
        } else {
            addAccessibilityAction(view, aVar.createReplacementAction(charSequence, q7Var));
        }
    }

    public static void requestApplyInsets(@kya View view) {
        g.c(view);
    }

    @kya
    public static <T extends View> T requireViewById(@kya View view, @me7 int i2) {
        if (Build.VERSION.SDK_INT >= 28) {
            return (T) l.f(view, i2);
        }
        T t2 = (T) view.findViewById(i2);
        if (t2 != null) {
            return t2;
        }
        throw new IllegalArgumentException("ID does not reference a View inside this View");
    }

    @Deprecated
    public static int resolveSizeAndState(int i2, int i3, int i4) {
        return View.resolveSizeAndState(i2, i3, i4);
    }

    public static boolean restoreDefaultFocus(@kya View view) {
        return k.i(view);
    }

    public static void saveAttributeDataForStyleable(@kya View view, @kya @nrf({"ContextFirst"}) Context context, @kya int[] iArr, @l1b AttributeSet attributeSet, @kya TypedArray typedArray, int i2, int i3) {
        if (Build.VERSION.SDK_INT >= 29) {
            m.d(view, context, iArr, attributeSet, typedArray, i2, i3);
        }
    }

    private static f<Boolean> screenReaderFocusableProperty() {
        return new a(R.id.tag_screen_reader_focusable, Boolean.class, 28);
    }

    public static void setAccessibilityDelegate(@kya View view, @l1b g6 g6Var) {
        if (g6Var == null && (getAccessibilityDelegateInternal(view) instanceof g6.a)) {
            g6Var = new g6();
        }
        setImportantForAccessibilityIfNeeded(view);
        view.setAccessibilityDelegate(g6Var == null ? null : g6Var.getBridge());
    }

    @xzg
    public static void setAccessibilityHeading(@kya View view, boolean z2) {
        accessibilityHeadingProperty().e(view, Boolean.valueOf(z2));
    }

    @Deprecated
    public static void setAccessibilityLiveRegion(@kya View view, int i2) {
        view.setAccessibilityLiveRegion(i2);
    }

    @xzg
    public static void setAccessibilityPaneTitle(@kya View view, @l1b CharSequence charSequence) {
        paneTitleProperty().e(view, charSequence);
        if (charSequence != null) {
            X.a(view);
        } else {
            X.b(view);
        }
    }

    @Deprecated
    public static void setActivated(View view, boolean z2) {
        view.setActivated(z2);
    }

    @Deprecated
    public static void setAlpha(View view, @it5(from = 0.0d, to = 1.0d) float f2) {
        view.setAlpha(f2);
    }

    public static void setAutofillHints(@kya View view, @l1b String... strArr) {
        k.j(view, strArr);
    }

    public static void setAutofillId(@kya View view, @l1b tk0 tk0Var) {
        if (Build.VERSION.SDK_INT >= 28) {
            l.setAutofillId(view, tk0Var);
        }
    }

    @Deprecated
    public static void setBackground(@kya View view, @l1b Drawable drawable) {
        view.setBackground(drawable);
    }

    public static void setBackgroundTintList(@kya View view, @l1b ColorStateList colorStateList) {
        h.p(view, colorStateList);
    }

    public static void setBackgroundTintMode(@kya View view, @l1b PorterDuff.Mode mode) {
        h.q(view, mode);
    }

    @Deprecated
    @nrf({"BanUncheckedReflection"})
    public static void setChildrenDrawingOrderEnabled(ViewGroup viewGroup, boolean z2) {
        if (R == null) {
            try {
                R = ViewGroup.class.getDeclaredMethod("setChildrenDrawingOrderEnabled", Boolean.TYPE);
            } catch (NoSuchMethodException e2) {
                Log.e(a, "Unable to find childrenDrawingOrderEnabled", e2);
            }
            R.setAccessible(true);
        }
        try {
            R.invoke(viewGroup, Boolean.valueOf(z2));
        } catch (IllegalAccessException e3) {
            Log.e(a, "Unable to invoke childrenDrawingOrderEnabled", e3);
        } catch (IllegalArgumentException e4) {
            Log.e(a, "Unable to invoke childrenDrawingOrderEnabled", e4);
        } catch (InvocationTargetException e5) {
            Log.e(a, "Unable to invoke childrenDrawingOrderEnabled", e5);
        }
    }

    @Deprecated
    public static void setClipBounds(@kya View view, @l1b Rect rect) {
        view.setClipBounds(rect);
    }

    public static void setContentCaptureSession(@kya View view, @l1b iv2 iv2Var) {
        if (Build.VERSION.SDK_INT >= 29) {
            m.e(view, iv2Var);
        }
    }

    public static void setElevation(@kya View view, float f2) {
        h.r(view, f2);
    }

    @Deprecated
    public static void setFitsSystemWindows(View view, boolean z2) {
        view.setFitsSystemWindows(z2);
    }

    public static void setFocusedByDefault(@kya View view, boolean z2) {
        k.k(view, z2);
    }

    @Deprecated
    public static void setHasTransientState(@kya View view, boolean z2) {
        view.setHasTransientState(z2);
    }

    @xzg
    @Deprecated
    public static void setImportantForAccessibility(@kya View view, int i2) {
        view.setImportantForAccessibility(i2);
    }

    private static void setImportantForAccessibilityIfNeeded(View view) {
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
        }
    }

    public static void setImportantForAutofill(@kya View view, int i2) {
        k.l(view, i2);
    }

    public static void setImportantForContentCapture(@kya View view, int i2) {
        if (Build.VERSION.SDK_INT >= 30) {
            n.d(view, i2);
        }
    }

    public static void setKeyboardNavigationCluster(@kya View view, boolean z2) {
        k.m(view, z2);
    }

    @Deprecated
    public static void setLabelFor(@kya View view, @me7 int i2) {
        view.setLabelFor(i2);
    }

    @Deprecated
    public static void setLayerPaint(@kya View view, @l1b Paint paint) {
        view.setLayerPaint(paint);
    }

    @Deprecated
    public static void setLayerType(View view, int i2, Paint paint) {
        view.setLayerType(i2, paint);
    }

    @Deprecated
    public static void setLayoutDirection(@kya View view, int i2) {
        view.setLayoutDirection(i2);
    }

    public static void setNestedScrollingEnabled(@kya View view, boolean z2) {
        h.s(view, z2);
    }

    public static void setNextClusterForwardId(@kya View view, int i2) {
        k.n(view, i2);
    }

    public static void setOnApplyWindowInsetsListener(@kya View view, @l1b pkb pkbVar) {
        h.t(view, pkbVar);
    }

    public static void setOnReceiveContentListener(@kya View view, @l1b String[] strArr, @l1b lnb lnbVar) {
        if (Build.VERSION.SDK_INT >= 31) {
            o.setOnReceiveContentListener(view, strArr, lnbVar);
            return;
        }
        if (strArr == null || strArr.length == 0) {
            strArr = null;
        }
        boolean z2 = false;
        if (lnbVar != null) {
            fqc.checkArgument(strArr != null, "When the listener is set, MIME types must also be set");
        }
        if (strArr != null) {
            for (String str : strArr) {
                if (str.startsWith("*")) {
                    z2 = true;
                    break;
                }
            }
            fqc.checkArgument(!z2, "A MIME type set here must not start with *: " + Arrays.toString(strArr));
        }
        view.setTag(R.id.tag_on_receive_content_mime_types, strArr);
        view.setTag(R.id.tag_on_receive_content_listener, lnbVar);
    }

    @Deprecated
    public static void setOverScrollMode(View view, int i2) {
        view.setOverScrollMode(i2);
    }

    @Deprecated
    public static void setPaddingRelative(@kya View view, @v1d int i2, @v1d int i3, @v1d int i4, @v1d int i5) {
        view.setPaddingRelative(i2, i3, i4, i5);
    }

    @Deprecated
    public static void setPivotX(View view, float f2) {
        view.setPivotX(f2);
    }

    @Deprecated
    public static void setPivotY(View view, float f2) {
        view.setPivotY(f2);
    }

    public static void setPointerIcon(@kya View view, @l1b ikc ikcVar) {
        j.d(view, (PointerIcon) (ikcVar != null ? ikcVar.getPointerIcon() : null));
    }

    @Deprecated
    public static void setRotation(View view, float f2) {
        view.setRotation(f2);
    }

    @Deprecated
    public static void setRotationX(View view, float f2) {
        view.setRotationX(f2);
    }

    @Deprecated
    public static void setRotationY(View view, float f2) {
        view.setRotationY(f2);
    }

    @Deprecated
    public static void setSaveFromParentEnabled(View view, boolean z2) {
        view.setSaveFromParentEnabled(z2);
    }

    @Deprecated
    public static void setScaleX(View view, float f2) {
        view.setScaleX(f2);
    }

    @Deprecated
    public static void setScaleY(View view, float f2) {
        view.setScaleY(f2);
    }

    @xzg
    public static void setScreenReaderFocusable(@kya View view, boolean z2) {
        screenReaderFocusableProperty().e(view, Boolean.valueOf(z2));
    }

    public static void setScrollIndicators(@kya View view, int i2) {
        i.b(view, i2);
    }

    @xzg
    public static void setStateDescription(@kya View view, @l1b CharSequence charSequence) {
        stateDescriptionProperty().e(view, charSequence);
    }

    public static void setSystemGestureExclusionRects(@kya View view, @kya List<Rect> list) {
        if (Build.VERSION.SDK_INT >= 29) {
            m.f(view, list);
        }
    }

    public static void setTooltipText(@kya View view, @l1b CharSequence charSequence) {
        k.o(view, charSequence);
    }

    public static void setTransitionName(@kya View view, @l1b String str) {
        h.u(view, str);
    }

    @Deprecated
    public static void setTranslationX(View view, float f2) {
        view.setTranslationX(f2);
    }

    @Deprecated
    public static void setTranslationY(View view, float f2) {
        view.setTranslationY(f2);
    }

    public static void setTranslationZ(@kya View view, float f2) {
        h.v(view, f2);
    }

    public static void setWindowInsetsAnimationCallback(@kya View view, @l1b ath.b bVar) {
        ath.a(view, bVar);
    }

    @Deprecated
    public static void setX(View view, float f2) {
        view.setX(f2);
    }

    @Deprecated
    public static void setY(View view, float f2) {
        view.setY(f2);
    }

    public static void setZ(@kya View view, float f2) {
        h.w(view, f2);
    }

    public static boolean startDragAndDrop(@kya View view, @l1b ClipData clipData, @kya View.DragShadowBuilder dragShadowBuilder, @l1b Object obj, int i2) {
        return j.e(view, clipData, dragShadowBuilder, obj, i2);
    }

    public static boolean startNestedScroll(@kya View view, int i2) {
        return h.x(view, i2);
    }

    private static f<CharSequence> stateDescriptionProperty() {
        return new c(R.id.tag_state_description, CharSequence.class, 64, 30);
    }

    public static void stopNestedScroll(@kya View view) {
        h.y(view);
    }

    private static void tickleInvalidationFlag(View view) {
        float translationY = view.getTranslationY();
        view.setTranslationY(1.0f + translationY);
        view.setTranslationY(translationY);
    }

    public static void updateDragShadow(@kya View view, @kya View.DragShadowBuilder dragShadowBuilder) {
        j.f(view, dragShadowBuilder);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean dispatchNestedPreScroll(@kya View view, int i2, int i3, @l1b int[] iArr, @l1b int[] iArr2, int i4) {
        if (view instanceof wta) {
            return ((wta) view).dispatchNestedPreScroll(i2, i3, iArr, iArr2, i4);
        }
        if (i4 == 0) {
            return dispatchNestedPreScroll(view, i2, i3, iArr, iArr2);
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void dispatchNestedScroll(@kya View view, int i2, int i3, int i4, int i5, @l1b int[] iArr, int i6, @kya int[] iArr2) {
        if (view instanceof xta) {
            ((xta) view).dispatchNestedScroll(i2, i3, i4, i5, iArr, i6, iArr2);
        } else {
            dispatchNestedScroll(view, i2, i3, i4, i5, iArr, i6);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean hasNestedScrollingParent(@kya View view, int i2) {
        if (view instanceof wta) {
            ((wta) view).hasNestedScrollingParent(i2);
            return false;
        }
        if (i2 == 0) {
            return hasNestedScrollingParent(view);
        }
        return false;
    }

    @Deprecated
    public static void postInvalidateOnAnimation(@kya View view, int i2, int i3, int i4, int i5) {
        view.postInvalidateOnAnimation(i2, i3, i4, i5);
    }

    public static void setScrollIndicators(@kya View view, int i2, int i3) {
        i.c(view, i2, i3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean startNestedScroll(@kya View view, int i2, int i3) {
        if (view instanceof wta) {
            return ((wta) view).startNestedScroll(i2, i3);
        }
        if (i3 == 0) {
            return startNestedScroll(view, i2);
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void stopNestedScroll(@kya View view, int i2) {
        if (view instanceof wta) {
            ((wta) view).stopNestedScroll(i2);
        } else if (i2 == 0) {
            stopNestedScroll(view);
        }
    }

    public static boolean performHapticFeedback(@kya View view, int i2, int i3) {
        int iA = e47.a(i2);
        if (iA == -1) {
            return false;
        }
        return view.performHapticFeedback(iA, i3);
    }

    private static void addAccessibilityAction(@kya View view, @kya i7.a aVar) {
        d(view);
        removeActionWithId(aVar.getId(), view);
        getActionList(view).add(aVar);
        e(view, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean dispatchNestedScroll(@kya View view, int i2, int i3, int i4, int i5, @l1b int[] iArr, int i6) {
        if (view instanceof wta) {
            return ((wta) view).dispatchNestedScroll(i2, i3, i4, i5, iArr, i6);
        }
        if (i6 == 0) {
            return dispatchNestedScroll(view, i2, i3, i4, i5, iArr);
        }
        return false;
    }
}
