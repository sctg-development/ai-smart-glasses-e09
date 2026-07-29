package com.google.android.material.bottomsheet;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.R;
import defpackage.do4;
import defpackage.ej9;
import defpackage.g6;
import defpackage.i20;
import defpackage.i7;
import defpackage.kya;
import defpackage.l1b;
import defpackage.pkb;
import defpackage.qnf;
import defpackage.rp9;
import defpackage.rsh;
import defpackage.vfh;
import defpackage.vth;
import defpackage.zj8;

/* JADX INFO: loaded from: classes4.dex */
public class a extends i20 {
    public CoordinatorLayout C;
    public FrameLayout F;
    public boolean H;
    public boolean L;
    public boolean M;
    public boolean N;
    public f Q;
    public boolean X;

    @kya
    public BottomSheetBehavior.f Y;
    public BottomSheetBehavior<FrameLayout> f;
    public FrameLayout m;

    /* JADX INFO: renamed from: com.google.android.material.bottomsheet.a$a, reason: collision with other inner class name */
    public class C0245a implements pkb {
        public C0245a() {
        }

        @Override // defpackage.pkb
        public vth onApplyWindowInsets(View view, vth vthVar) {
            if (a.this.Q != null) {
                a.this.f.removeBottomSheetCallback(a.this.Q);
            }
            if (vthVar != null) {
                a aVar = a.this;
                aVar.Q = new f(aVar.F, vthVar, null);
                a.this.Q.b(a.this.getWindow());
                a.this.f.addBottomSheetCallback(a.this.Q);
            }
            return vthVar;
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            a aVar = a.this;
            if (aVar.L && aVar.isShowing() && a.this.shouldWindowCloseOnTouchOutside()) {
                a.this.cancel();
            }
        }
    }

    public class c extends g6 {
        public c() {
        }

        @Override // defpackage.g6
        public void onInitializeAccessibilityNodeInfo(View view, @kya i7 i7Var) {
            super.onInitializeAccessibilityNodeInfo(view, i7Var);
            if (!a.this.L) {
                i7Var.setDismissable(false);
            } else {
                i7Var.addAction(1048576);
                i7Var.setDismissable(true);
            }
        }

        @Override // defpackage.g6
        public boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            if (i == 1048576) {
                a aVar = a.this;
                if (aVar.L) {
                    aVar.cancel();
                    return true;
                }
            }
            return super.performAccessibilityAction(view, i, bundle);
        }
    }

    public class d implements View.OnTouchListener {
        public d() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return true;
        }
    }

    public class e extends BottomSheetBehavior.f {
        public e() {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.f
        public void onSlide(@kya View view, float f) {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.f
        public void onStateChanged(@kya View view, int i) {
            if (i == 5) {
                a.this.cancel();
            }
        }
    }

    public static class f extends BottomSheetBehavior.f {

        @l1b
        public final Boolean a;

        @kya
        public final vth b;

        @l1b
        public Window c;
        public boolean d;

        public /* synthetic */ f(View view, vth vthVar, C0245a c0245a) {
            this(view, vthVar);
        }

        private void setPaddingForPosition(View view) {
            if (view.getTop() < this.b.getSystemWindowInsetTop()) {
                Window window = this.c;
                if (window != null) {
                    Boolean bool = this.a;
                    do4.setLightStatusBar(window, bool == null ? this.d : bool.booleanValue());
                }
                view.setPadding(view.getPaddingLeft(), this.b.getSystemWindowInsetTop() - view.getTop(), view.getPaddingRight(), view.getPaddingBottom());
                return;
            }
            if (view.getTop() != 0) {
                Window window2 = this.c;
                if (window2 != null) {
                    do4.setLightStatusBar(window2, this.d);
                }
                view.setPadding(view.getPaddingLeft(), 0, view.getPaddingRight(), view.getPaddingBottom());
            }
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.f
        public void a(@kya View view) {
            setPaddingForPosition(view);
        }

        public void b(@l1b Window window) {
            if (this.c == window) {
                return;
            }
            this.c = window;
            if (window != null) {
                this.d = rsh.getInsetsController(window, window.getDecorView()).isAppearanceLightStatusBars();
            }
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.f
        public void onSlide(@kya View view, float f) {
            setPaddingForPosition(view);
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.f
        public void onStateChanged(@kya View view, int i) {
            setPaddingForPosition(view);
        }

        private f(@kya View view, @kya vth vthVar) {
            this.b = vthVar;
            rp9 rp9VarV = BottomSheetBehavior.from(view).v();
            ColorStateList fillColor = rp9VarV != null ? rp9VarV.getFillColor() : vfh.getBackgroundTintList(view);
            if (fillColor != null) {
                this.a = Boolean.valueOf(ej9.isColorLight(fillColor.getDefaultColor()));
            } else if (view.getBackground() instanceof ColorDrawable) {
                this.a = Boolean.valueOf(ej9.isColorLight(((ColorDrawable) view.getBackground()).getColor()));
            } else {
                this.a = null;
            }
        }
    }

    public a(@kya Context context) {
        this(context, 0);
        this.X = getContext().getTheme().obtainStyledAttributes(new int[]{R.attr.enableEdgeToEdge}).getBoolean(0, false);
    }

    private FrameLayout ensureContainerAndBehavior() {
        if (this.m == null) {
            FrameLayout frameLayout = (FrameLayout) View.inflate(getContext(), R.layout.design_bottom_sheet_dialog, null);
            this.m = frameLayout;
            this.C = (CoordinatorLayout) frameLayout.findViewById(R.id.coordinator);
            FrameLayout frameLayout2 = (FrameLayout) this.m.findViewById(R.id.design_bottom_sheet);
            this.F = frameLayout2;
            BottomSheetBehavior<FrameLayout> bottomSheetBehaviorFrom = BottomSheetBehavior.from(frameLayout2);
            this.f = bottomSheetBehaviorFrom;
            bottomSheetBehaviorFrom.addBottomSheetCallback(this.Y);
            this.f.setHideable(this.L);
        }
        return this.m;
    }

    private static int getThemeResId(@kya Context context, int i) {
        if (i != 0) {
            return i;
        }
        TypedValue typedValue = new TypedValue();
        return context.getTheme().resolveAttribute(R.attr.bottomSheetDialogTheme, typedValue, true) ? typedValue.resourceId : R.style.Theme_Design_Light_BottomSheetDialog;
    }

    @Deprecated
    public static void setLightStatusBar(@kya View view, boolean z) {
        int systemUiVisibility = view.getSystemUiVisibility();
        view.setSystemUiVisibility(z ? systemUiVisibility | 8192 : systemUiVisibility & (-8193));
    }

    private View wrapInBottomSheet(int i, @l1b View view, @l1b ViewGroup.LayoutParams layoutParams) {
        ensureContainerAndBehavior();
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) this.m.findViewById(R.id.coordinator);
        if (i != 0 && view == null) {
            view = getLayoutInflater().inflate(i, (ViewGroup) coordinatorLayout, false);
        }
        if (this.X) {
            vfh.setOnApplyWindowInsetsListener(this.F, new C0245a());
        }
        this.F.removeAllViews();
        if (layoutParams == null) {
            this.F.addView(view);
        } else {
            this.F.addView(view, layoutParams);
        }
        coordinatorLayout.findViewById(R.id.touch_outside).setOnClickListener(new b());
        vfh.setAccessibilityDelegate(this.F, new c());
        this.F.setOnTouchListener(new d());
        return this.m;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        BottomSheetBehavior<FrameLayout> behavior = getBehavior();
        if (!this.H || behavior.getState() == 5) {
            super.cancel();
        } else {
            behavior.setState(5);
        }
    }

    public void g() {
        this.f.removeBottomSheetCallback(this.Y);
    }

    @kya
    public BottomSheetBehavior<FrameLayout> getBehavior() {
        if (this.f == null) {
            ensureContainerAndBehavior();
        }
        return this.f;
    }

    public boolean getDismissWithAnimation() {
        return this.H;
    }

    public boolean getEdgeToEdgeEnabled() {
        return this.X;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Window window = getWindow();
        if (window != null) {
            boolean z = this.X && Color.alpha(window.getNavigationBarColor()) < 255;
            FrameLayout frameLayout = this.m;
            if (frameLayout != null) {
                frameLayout.setFitsSystemWindows(!z);
            }
            CoordinatorLayout coordinatorLayout = this.C;
            if (coordinatorLayout != null) {
                coordinatorLayout.setFitsSystemWindows(!z);
            }
            rsh.setDecorFitsSystemWindows(window, !z);
            f fVar = this.Q;
            if (fVar != null) {
                fVar.b(window);
            }
        }
    }

    @Override // defpackage.i20, defpackage.ak2, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.setStatusBarColor(0);
            window.addFlags(Integer.MIN_VALUE);
            window.setLayout(-1, -1);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        f fVar = this.Q;
        if (fVar != null) {
            fVar.b(null);
        }
    }

    @Override // defpackage.ak2, android.app.Dialog
    public void onStart() {
        super.onStart();
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.f;
        if (bottomSheetBehavior == null || bottomSheetBehavior.getState() != 5) {
            return;
        }
        this.f.setState(4);
    }

    @Override // android.app.Dialog
    public void setCancelable(boolean z) {
        super.setCancelable(z);
        if (this.L != z) {
            this.L = z;
            BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.f;
            if (bottomSheetBehavior != null) {
                bottomSheetBehavior.setHideable(z);
            }
        }
    }

    @Override // android.app.Dialog
    public void setCanceledOnTouchOutside(boolean z) {
        super.setCanceledOnTouchOutside(z);
        if (z && !this.L) {
            this.L = true;
        }
        this.M = z;
        this.N = true;
    }

    @Override // defpackage.i20, defpackage.ak2, android.app.Dialog
    public void setContentView(@zj8 int i) {
        super.setContentView(wrapInBottomSheet(i, null, null));
    }

    public void setDismissWithAnimation(boolean z) {
        this.H = z;
    }

    public boolean shouldWindowCloseOnTouchOutside() {
        if (!this.N) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(new int[]{android.R.attr.windowCloseOnTouchOutside});
            this.M = typedArrayObtainStyledAttributes.getBoolean(0, true);
            typedArrayObtainStyledAttributes.recycle();
            this.N = true;
        }
        return this.M;
    }

    @Override // defpackage.i20, defpackage.ak2, android.app.Dialog
    public void setContentView(View view) {
        super.setContentView(wrapInBottomSheet(0, view, null));
    }

    @Override // defpackage.i20, defpackage.ak2, android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        super.setContentView(wrapInBottomSheet(0, view, layoutParams));
    }

    public a(@kya Context context, @qnf int i) {
        super(context, getThemeResId(context, i));
        this.L = true;
        this.M = true;
        this.Y = new e();
        supportRequestWindowFeature(1);
        this.X = getContext().getTheme().obtainStyledAttributes(new int[]{R.attr.enableEdgeToEdge}).getBoolean(0, false);
    }

    public a(@kya Context context, boolean z, DialogInterface.OnCancelListener onCancelListener) {
        super(context, z, onCancelListener);
        this.L = true;
        this.M = true;
        this.Y = new e();
        supportRequestWindowFeature(1);
        this.L = z;
        this.X = getContext().getTheme().obtainStyledAttributes(new int[]{R.attr.enableEdgeToEdge}).getBoolean(0, false);
    }
}
