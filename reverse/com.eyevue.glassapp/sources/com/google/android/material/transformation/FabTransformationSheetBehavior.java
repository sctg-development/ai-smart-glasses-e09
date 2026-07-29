package com.google.android.material.transformation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.R;
import defpackage.em1;
import defpackage.kya;
import defpackage.l1b;
import defpackage.mnc;
import defpackage.uja;
import defpackage.vfh;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public class FabTransformationSheetBehavior extends FabTransformationBehavior {

    @l1b
    public Map<View, Integer> q;

    public FabTransformationSheetBehavior() {
    }

    private void updateImportantForAccessibility(@kya View view, boolean z) {
        ViewParent parent = view.getParent();
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
            int childCount = coordinatorLayout.getChildCount();
            if (z) {
                this.q = new HashMap(childCount);
            }
            for (int i = 0; i < childCount; i++) {
                View childAt = coordinatorLayout.getChildAt(i);
                boolean z2 = (childAt.getLayoutParams() instanceof CoordinatorLayout.g) && (((CoordinatorLayout.g) childAt.getLayoutParams()).getBehavior() instanceof FabTransformationScrimBehavior);
                if (childAt != view && !z2) {
                    if (z) {
                        this.q.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                        vfh.setImportantForAccessibility(childAt, 4);
                    } else {
                        Map<View, Integer> map = this.q;
                        if (map != null && map.containsKey(childAt)) {
                            vfh.setImportantForAccessibility(childAt, this.q.get(childAt).intValue());
                        }
                    }
                }
            }
            if (z) {
                return;
            }
            this.q = null;
        }
    }

    @Override // com.google.android.material.transformation.ExpandableTransformationBehavior, com.google.android.material.transformation.ExpandableBehavior
    @em1
    public boolean c(@kya View view, @kya View view2, boolean z, boolean z2) {
        updateImportantForAccessibility(view2, z);
        return super.c(view, view2, z, z2);
    }

    @Override // com.google.android.material.transformation.FabTransformationBehavior
    @kya
    public FabTransformationBehavior.e f(Context context, boolean z) {
        int i = z ? R.animator.mtrl_fab_transformation_sheet_expand_spec : R.animator.mtrl_fab_transformation_sheet_collapse_spec;
        FabTransformationBehavior.e eVar = new FabTransformationBehavior.e();
        eVar.a = uja.createFromResource(context, i);
        eVar.b = new mnc(17, 0.0f, 0.0f);
        return eVar;
    }

    public FabTransformationSheetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
