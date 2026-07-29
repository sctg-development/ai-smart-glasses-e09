package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.R;
import defpackage.pre;

/* JADX INFO: loaded from: classes4.dex */
public abstract class sre<C extends pre> extends i20 {
    public static final int N = R.id.coordinator;
    public static final int Q = R.id.touch_outside;

    @l1b
    public FrameLayout C;
    public boolean F;
    public boolean H;
    public boolean L;
    public boolean M;

    @l1b
    public ore<C> f;

    @l1b
    public FrameLayout m;

    public class a extends g6 {
        public a() {
        }

        @Override // defpackage.g6
        public void onInitializeAccessibilityNodeInfo(View view, @kya i7 i7Var) {
            super.onInitializeAccessibilityNodeInfo(view, i7Var);
            if (!sre.this.H) {
                i7Var.setDismissable(false);
            } else {
                i7Var.addAction(1048576);
                i7Var.setDismissable(true);
            }
        }

        @Override // defpackage.g6
        public boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            if (i == 1048576) {
                sre sreVar = sre.this;
                if (sreVar.H) {
                    sreVar.cancel();
                    return true;
                }
            }
            return super.performAccessibilityAction(view, i, bundle);
        }
    }

    public sre(@kya Context context, @qnf int i, @qb0 int i2, @qnf int i3) {
        super(context, getThemeResId(context, i, i2, i3));
        this.H = true;
        this.L = true;
        supportRequestWindowFeature(1);
    }

    private void ensureContainerAndBehavior() {
        if (this.m == null) {
            FrameLayout frameLayout = (FrameLayout) View.inflate(getContext(), g(), null);
            this.m = frameLayout;
            FrameLayout frameLayout2 = (FrameLayout) frameLayout.findViewById(f());
            this.C = frameLayout2;
            ore<C> oreVarE = e(frameLayout2);
            this.f = oreVarE;
            d(oreVarE);
        }
    }

    @kya
    private FrameLayout getContainer() {
        if (this.m == null) {
            ensureContainerAndBehavior();
        }
        return this.m;
    }

    @kya
    private FrameLayout getSheet() {
        if (this.C == null) {
            ensureContainerAndBehavior();
        }
        return this.C;
    }

    private static int getThemeResId(@kya Context context, @qnf int i, @qb0 int i2, @qnf int i3) {
        if (i != 0) {
            return i;
        }
        TypedValue typedValue = new TypedValue();
        return context.getTheme().resolveAttribute(i2, typedValue, true) ? typedValue.resourceId : i3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$wrapInSheet$0(View view) {
        if (this.H && isShowing() && shouldWindowCloseOnTouchOutside()) {
            cancel();
        }
    }

    private boolean shouldWindowCloseOnTouchOutside() {
        if (!this.M) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(new int[]{android.R.attr.windowCloseOnTouchOutside});
            this.L = typedArrayObtainStyledAttributes.getBoolean(0, true);
            typedArrayObtainStyledAttributes.recycle();
            this.M = true;
        }
        return this.L;
    }

    private View wrapInSheet(int i, @l1b View view, @l1b ViewGroup.LayoutParams layoutParams) {
        ensureContainerAndBehavior();
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) getContainer().findViewById(N);
        if (i != 0 && view == null) {
            view = getLayoutInflater().inflate(i, (ViewGroup) coordinatorLayout, false);
        }
        FrameLayout sheet = getSheet();
        sheet.removeAllViews();
        if (layoutParams == null) {
            sheet.addView(view);
        } else {
            sheet.addView(view, layoutParams);
        }
        coordinatorLayout.findViewById(Q).setOnClickListener(new View.OnClickListener() { // from class: rre
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.a.lambda$wrapInSheet$0(view2);
            }
        });
        vfh.setAccessibilityDelegate(getSheet(), new a());
        return this.m;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        ore<C> behavior = getBehavior();
        if (!this.F || behavior.getState() == 5) {
            super.cancel();
        } else {
            behavior.setState(5);
        }
    }

    public abstract void d(ore<C> oreVar);

    @kya
    public abstract ore<C> e(@kya FrameLayout frameLayout);

    @me7
    public abstract int f();

    @zj8
    public abstract int g();

    @kya
    public ore<C> getBehavior() {
        if (this.f == null) {
            ensureContainerAndBehavior();
        }
        return this.f;
    }

    public abstract int h();

    public boolean isDismissWithSheetAnimationEnabled() {
        return this.F;
    }

    @Override // defpackage.i20, defpackage.ak2, android.app.Dialog
    public void onCreate(@l1b Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.setStatusBarColor(0);
            window.addFlags(Integer.MIN_VALUE);
            window.setLayout(-1, -1);
        }
    }

    @Override // defpackage.ak2, android.app.Dialog
    public void onStart() {
        super.onStart();
        ore<C> oreVar = this.f;
        if (oreVar == null || oreVar.getState() != 5) {
            return;
        }
        this.f.setState(h());
    }

    @Override // android.app.Dialog
    public void setCancelable(boolean z) {
        super.setCancelable(z);
        if (this.H != z) {
            this.H = z;
        }
    }

    @Override // android.app.Dialog
    public void setCanceledOnTouchOutside(boolean z) {
        super.setCanceledOnTouchOutside(z);
        if (z && !this.H) {
            this.H = true;
        }
        this.L = z;
        this.M = true;
    }

    @Override // defpackage.i20, defpackage.ak2, android.app.Dialog
    public void setContentView(@zj8 int i) {
        super.setContentView(wrapInSheet(i, null, null));
    }

    public void setDismissWithSheetAnimationEnabled(boolean z) {
        this.F = z;
    }

    @Override // defpackage.i20, defpackage.ak2, android.app.Dialog
    public void setContentView(@l1b View view) {
        super.setContentView(wrapInSheet(0, view, null));
    }

    @Override // defpackage.i20, defpackage.ak2, android.app.Dialog
    public void setContentView(@l1b View view, @l1b ViewGroup.LayoutParams layoutParams) {
        super.setContentView(wrapInSheet(0, view, layoutParams));
    }
}
