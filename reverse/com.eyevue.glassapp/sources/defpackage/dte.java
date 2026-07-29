package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.google.android.material.R;
import com.google.android.material.sidesheet.SideSheetBehavior;

/* JADX INFO: loaded from: classes4.dex */
public class dte extends sre<cte> {
    public static final int X = R.attr.sideSheetDialogTheme;
    public static final int Y = R.style.Theme_Material3_Light_SideSheetDialog;

    public class a extends cte {
        public a() {
        }

        @Override // defpackage.cte, defpackage.pre
        public void onSlide(@kya View view, float f) {
        }

        @Override // defpackage.cte, defpackage.pre
        public void onStateChanged(@kya View view, int i) {
            if (i == 5) {
                dte.this.cancel();
            }
        }
    }

    public dte(@kya Context context) {
        this(context, 0);
    }

    @Override // defpackage.sre, android.app.Dialog, android.content.DialogInterface
    public /* bridge */ /* synthetic */ void cancel() {
        super.cancel();
    }

    @Override // defpackage.sre
    public void d(ore<cte> oreVar) {
        oreVar.addCallback(new a());
    }

    @Override // defpackage.sre
    @kya
    public ore<cte> e(@kya FrameLayout frameLayout) {
        return SideSheetBehavior.from(frameLayout);
    }

    @Override // defpackage.sre
    @me7
    public int f() {
        return R.id.m3_side_sheet;
    }

    @Override // defpackage.sre
    @zj8
    public int g() {
        return R.layout.m3_side_sheet_dialog;
    }

    @Override // defpackage.sre
    public int h() {
        return 3;
    }

    @Override // defpackage.sre
    public /* bridge */ /* synthetic */ boolean isDismissWithSheetAnimationEnabled() {
        return super.isDismissWithSheetAnimationEnabled();
    }

    @Override // defpackage.sre, android.app.Dialog
    public /* bridge */ /* synthetic */ void setCancelable(boolean z) {
        super.setCancelable(z);
    }

    @Override // defpackage.sre, android.app.Dialog
    public /* bridge */ /* synthetic */ void setCanceledOnTouchOutside(boolean z) {
        super.setCanceledOnTouchOutside(z);
    }

    @Override // defpackage.sre, defpackage.i20, defpackage.ak2, android.app.Dialog
    public /* bridge */ /* synthetic */ void setContentView(@zj8 int i) {
        super.setContentView(i);
    }

    @Override // defpackage.sre
    public /* bridge */ /* synthetic */ void setDismissWithSheetAnimationEnabled(boolean z) {
        super.setDismissWithSheetAnimationEnabled(z);
    }

    public dte(@kya Context context, @qnf int i) {
        super(context, i, X, Y);
    }

    @Override // defpackage.sre
    @kya
    public SideSheetBehavior<? extends View> getBehavior() {
        ore behavior = super.getBehavior();
        if (behavior instanceof SideSheetBehavior) {
            return (SideSheetBehavior) behavior;
        }
        throw new IllegalStateException("The view is not associated with SideSheetBehavior");
    }

    @Override // defpackage.sre, defpackage.i20, defpackage.ak2, android.app.Dialog
    public /* bridge */ /* synthetic */ void setContentView(@l1b View view) {
        super.setContentView(view);
    }

    @Override // defpackage.sre, defpackage.i20, defpackage.ak2, android.app.Dialog
    public /* bridge */ /* synthetic */ void setContentView(@l1b View view, @l1b ViewGroup.LayoutParams layoutParams) {
        super.setContentView(view, layoutParams);
    }
}
