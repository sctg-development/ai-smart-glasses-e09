package com.google.android.material.button;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.ToggleButton;
import com.google.android.material.R;
import defpackage.g6;
import defpackage.i7;
import defpackage.jjh;
import defpackage.kya;
import defpackage.l1b;
import defpackage.me7;
import defpackage.mkh;
import defpackage.mpe;
import defpackage.r03;
import defpackage.r81;
import defpackage.s;
import defpackage.sg9;
import defpackage.t7g;
import defpackage.vfh;
import defpackage.wp9;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes4.dex */
public class MaterialButtonToggleGroup extends LinearLayout {
    public static final String L = "MButtonToggleGroup";
    public static final int M = R.style.Widget_MaterialComponents_MaterialButtonToggleGroup;
    public boolean C;

    @me7
    public final int F;
    public Set<Integer> H;
    public final List<c> a;
    public final e b;
    public final LinkedHashSet<d> c;
    public final Comparator<MaterialButton> d;
    public Integer[] e;
    public boolean f;
    public boolean m;

    public class a implements Comparator<MaterialButton> {
        public a() {
        }

        @Override // java.util.Comparator
        public int compare(MaterialButton materialButton, MaterialButton materialButton2) {
            int iCompareTo = Boolean.valueOf(materialButton.isChecked()).compareTo(Boolean.valueOf(materialButton2.isChecked()));
            if (iCompareTo != 0) {
                return iCompareTo;
            }
            int iCompareTo2 = Boolean.valueOf(materialButton.isPressed()).compareTo(Boolean.valueOf(materialButton2.isPressed()));
            return iCompareTo2 != 0 ? iCompareTo2 : Integer.valueOf(MaterialButtonToggleGroup.this.indexOfChild(materialButton)).compareTo(Integer.valueOf(MaterialButtonToggleGroup.this.indexOfChild(materialButton2)));
        }
    }

    public class b extends g6 {
        public b() {
        }

        @Override // defpackage.g6
        public void onInitializeAccessibilityNodeInfo(View view, @kya i7 i7Var) {
            super.onInitializeAccessibilityNodeInfo(view, i7Var);
            i7Var.setCollectionItemInfo(i7.g.obtain(0, 1, MaterialButtonToggleGroup.this.getIndexWithinVisibleButtons(view), 1, false, ((MaterialButton) view).isChecked()));
        }
    }

    public static class c {
        public static final r03 e = new s(0.0f);
        public r03 a;
        public r03 b;
        public r03 c;
        public r03 d;

        public c(r03 r03Var, r03 r03Var2, r03 r03Var3, r03 r03Var4) {
            this.a = r03Var;
            this.b = r03Var3;
            this.c = r03Var4;
            this.d = r03Var2;
        }

        public static c bottom(c cVar) {
            r03 r03Var = e;
            return new c(r03Var, cVar.d, r03Var, cVar.c);
        }

        public static c end(c cVar, View view) {
            return jjh.isLayoutRtl(view) ? left(cVar) : right(cVar);
        }

        public static c left(c cVar) {
            r03 r03Var = cVar.a;
            r03 r03Var2 = cVar.d;
            r03 r03Var3 = e;
            return new c(r03Var, r03Var2, r03Var3, r03Var3);
        }

        public static c right(c cVar) {
            r03 r03Var = e;
            return new c(r03Var, r03Var, cVar.b, cVar.c);
        }

        public static c start(c cVar, View view) {
            return jjh.isLayoutRtl(view) ? right(cVar) : left(cVar);
        }

        public static c top(c cVar) {
            r03 r03Var = cVar.a;
            r03 r03Var2 = e;
            return new c(r03Var, r03Var2, cVar.b, r03Var2);
        }
    }

    public interface d {
        void onButtonChecked(MaterialButtonToggleGroup materialButtonToggleGroup, @me7 int i, boolean z);
    }

    public class e implements MaterialButton.c {
        private e() {
        }

        @Override // com.google.android.material.button.MaterialButton.c
        public void onPressedChanged(@kya MaterialButton materialButton, boolean z) {
            MaterialButtonToggleGroup.this.invalidate();
        }

        public /* synthetic */ e(MaterialButtonToggleGroup materialButtonToggleGroup, a aVar) {
            this();
        }
    }

    public MaterialButtonToggleGroup(@kya Context context) {
        this(context, null);
    }

    private void adjustChildMarginsAndUpdateLayout() {
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        if (firstVisibleChildIndex == -1) {
            return;
        }
        for (int i = firstVisibleChildIndex + 1; i < getChildCount(); i++) {
            MaterialButton childButton = getChildButton(i);
            int iMin = Math.min(childButton.getStrokeWidth(), getChildButton(i - 1).getStrokeWidth());
            LinearLayout.LayoutParams layoutParamsBuildLayoutParams = buildLayoutParams(childButton);
            if (getOrientation() == 0) {
                sg9.setMarginEnd(layoutParamsBuildLayoutParams, 0);
                sg9.setMarginStart(layoutParamsBuildLayoutParams, -iMin);
                layoutParamsBuildLayoutParams.topMargin = 0;
            } else {
                layoutParamsBuildLayoutParams.bottomMargin = 0;
                layoutParamsBuildLayoutParams.topMargin = -iMin;
                sg9.setMarginStart(layoutParamsBuildLayoutParams, 0);
            }
            childButton.setLayoutParams(layoutParamsBuildLayoutParams);
        }
        resetChildMargins(firstVisibleChildIndex);
    }

    @kya
    private LinearLayout.LayoutParams buildLayoutParams(@kya View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        return layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : new LinearLayout.LayoutParams(layoutParams.width, layoutParams.height);
    }

    private void checkInternal(@me7 int i, boolean z) {
        if (i == -1) {
            Log.e(L, "Button ID is not valid: " + i);
            return;
        }
        HashSet hashSet = new HashSet(this.H);
        if (z && !hashSet.contains(Integer.valueOf(i))) {
            if (this.m && !hashSet.isEmpty()) {
                hashSet.clear();
            }
            hashSet.add(Integer.valueOf(i));
        } else {
            if (z || !hashSet.contains(Integer.valueOf(i))) {
                return;
            }
            if (!this.C || hashSet.size() > 1) {
                hashSet.remove(Integer.valueOf(i));
            }
        }
        updateCheckedIds(hashSet);
    }

    private void dispatchOnButtonChecked(@me7 int i, boolean z) {
        Iterator<d> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().onButtonChecked(this, i, z);
        }
    }

    private MaterialButton getChildButton(int i) {
        return (MaterialButton) getChildAt(i);
    }

    private int getFirstVisibleChildIndex() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            if (isChildVisible(i)) {
                return i;
            }
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getIndexWithinVisibleButtons(@l1b View view) {
        if (!(view instanceof MaterialButton)) {
            return -1;
        }
        int i = 0;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            if (getChildAt(i2) == view) {
                return i;
            }
            if ((getChildAt(i2) instanceof MaterialButton) && isChildVisible(i2)) {
                i++;
            }
        }
        return -1;
    }

    private int getLastVisibleChildIndex() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            if (isChildVisible(childCount)) {
                return childCount;
            }
        }
        return -1;
    }

    @l1b
    private c getNewCornerData(int i, int i2, int i3) {
        c cVar = this.a.get(i);
        if (i2 == i3) {
            return cVar;
        }
        boolean z = getOrientation() == 0;
        if (i == i2) {
            return z ? c.start(cVar, this) : c.top(cVar);
        }
        if (i == i3) {
            return z ? c.end(cVar, this) : c.bottom(cVar);
        }
        return null;
    }

    private int getVisibleButtonCount() {
        int i = 0;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            if ((getChildAt(i2) instanceof MaterialButton) && isChildVisible(i2)) {
                i++;
            }
        }
        return i;
    }

    private boolean isChildVisible(int i) {
        return getChildAt(i).getVisibility() != 8;
    }

    private void resetChildMargins(int i) {
        if (getChildCount() == 0 || i == -1) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) getChildButton(i).getLayoutParams();
        if (getOrientation() == 1) {
            layoutParams.topMargin = 0;
            layoutParams.bottomMargin = 0;
        } else {
            sg9.setMarginEnd(layoutParams, 0);
            sg9.setMarginStart(layoutParams, 0);
            layoutParams.leftMargin = 0;
            layoutParams.rightMargin = 0;
        }
    }

    private void setCheckedStateForView(@me7 int i, boolean z) {
        View viewFindViewById = findViewById(i);
        if (viewFindViewById instanceof MaterialButton) {
            this.f = true;
            ((MaterialButton) viewFindViewById).setChecked(z);
            this.f = false;
        }
    }

    private void setGeneratedIdIfNeeded(@kya MaterialButton materialButton) {
        if (materialButton.getId() == -1) {
            materialButton.setId(vfh.generateViewId());
        }
    }

    private void setupButtonChild(@kya MaterialButton materialButton) {
        materialButton.setMaxLines(1);
        materialButton.setEllipsize(TextUtils.TruncateAt.END);
        materialButton.setCheckable(true);
        materialButton.setOnPressedChangeListenerInternal(this.b);
        materialButton.setShouldDrawSurfaceColorStroke(true);
    }

    private static void updateBuilderWithCornerData(mpe.b bVar, @l1b c cVar) {
        if (cVar == null) {
            bVar.setAllCornerSizes(0.0f);
        } else {
            bVar.setTopLeftCornerSize(cVar.a).setBottomLeftCornerSize(cVar.d).setTopRightCornerSize(cVar.b).setBottomRightCornerSize(cVar.c);
        }
    }

    private void updateCheckedIds(Set<Integer> set) {
        Set<Integer> set2 = this.H;
        this.H = new HashSet(set);
        for (int i = 0; i < getChildCount(); i++) {
            int id = getChildButton(i).getId();
            setCheckedStateForView(id, set.contains(Integer.valueOf(id)));
            if (set2.contains(Integer.valueOf(id)) != set.contains(Integer.valueOf(id))) {
                dispatchOnButtonChecked(id, set.contains(Integer.valueOf(id)));
            }
        }
        invalidate();
    }

    private void updateChildOrder() {
        TreeMap treeMap = new TreeMap(this.d);
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            treeMap.put(getChildButton(i), Integer.valueOf(i));
        }
        this.e = (Integer[]) treeMap.values().toArray(new Integer[0]);
    }

    private void updateChildrenA11yClassName() {
        for (int i = 0; i < getChildCount(); i++) {
            getChildButton(i).setA11yClassName((this.m ? RadioButton.class : ToggleButton.class).getName());
        }
    }

    public void addOnButtonCheckedListener(@kya d dVar) {
        this.c.add(dVar);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof MaterialButton)) {
            Log.e(L, "Child views must be of type MaterialButton.");
            return;
        }
        super.addView(view, i, layoutParams);
        MaterialButton materialButton = (MaterialButton) view;
        setGeneratedIdIfNeeded(materialButton);
        setupButtonChild(materialButton);
        checkInternal(materialButton.getId(), materialButton.isChecked());
        mpe shapeAppearanceModel = materialButton.getShapeAppearanceModel();
        this.a.add(new c(shapeAppearanceModel.getTopLeftCornerSize(), shapeAppearanceModel.getBottomLeftCornerSize(), shapeAppearanceModel.getTopRightCornerSize(), shapeAppearanceModel.getBottomRightCornerSize()));
        materialButton.setEnabled(isEnabled());
        vfh.setAccessibilityDelegate(materialButton, new b());
    }

    public void b(@kya MaterialButton materialButton, boolean z) {
        if (this.f) {
            return;
        }
        checkInternal(materialButton.getId(), z);
    }

    @mkh
    public void c() {
        int childCount = getChildCount();
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        int lastVisibleChildIndex = getLastVisibleChildIndex();
        for (int i = 0; i < childCount; i++) {
            MaterialButton childButton = getChildButton(i);
            if (childButton.getVisibility() != 8) {
                mpe.b builder = childButton.getShapeAppearanceModel().toBuilder();
                updateBuilderWithCornerData(builder, getNewCornerData(i, firstVisibleChildIndex, lastVisibleChildIndex));
                childButton.setShapeAppearanceModel(builder.build());
            }
        }
    }

    public void check(@me7 int i) {
        checkInternal(i, true);
    }

    public void clearChecked() {
        updateCheckedIds(new HashSet());
    }

    public void clearOnButtonCheckedListeners() {
        this.c.clear();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(@kya Canvas canvas) {
        updateChildOrder();
        super.dispatchDraw(canvas);
    }

    @me7
    public int getCheckedButtonId() {
        if (!this.m || this.H.isEmpty()) {
            return -1;
        }
        return this.H.iterator().next().intValue();
    }

    @kya
    public List<Integer> getCheckedButtonIds() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < getChildCount(); i++) {
            int id = getChildButton(i).getId();
            if (this.H.contains(Integer.valueOf(id))) {
                arrayList.add(Integer.valueOf(id));
            }
        }
        return arrayList;
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i, int i2) {
        Integer[] numArr = this.e;
        if (numArr != null && i2 < numArr.length) {
            return numArr[i2].intValue();
        }
        Log.w(L, "Child order wasn't updated");
        return i2;
    }

    public boolean isSelectionRequired() {
        return this.C;
    }

    public boolean isSingleSelection() {
        return this.m;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        int i = this.F;
        if (i != -1) {
            updateCheckedIds(Collections.singleton(Integer.valueOf(i)));
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(@kya AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        i7.wrap(accessibilityNodeInfo).setCollectionInfo(i7.f.obtain(1, getVisibleButtonCount(), false, isSingleSelection() ? 1 : 2));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i, int i2) {
        c();
        adjustChildMarginsAndUpdateLayout();
        super.onMeasure(i, i2);
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        if (view instanceof MaterialButton) {
            ((MaterialButton) view).setOnPressedChangeListenerInternal(null);
        }
        int iIndexOfChild = indexOfChild(view);
        if (iIndexOfChild >= 0) {
            this.a.remove(iIndexOfChild);
        }
        c();
        adjustChildMarginsAndUpdateLayout();
    }

    public void removeOnButtonCheckedListener(@kya d dVar) {
        this.c.remove(dVar);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        for (int i = 0; i < getChildCount(); i++) {
            getChildButton(i).setEnabled(z);
        }
    }

    public void setSelectionRequired(boolean z) {
        this.C = z;
    }

    public void setSingleSelection(boolean z) {
        if (this.m != z) {
            this.m = z;
            clearChecked();
        }
        updateChildrenA11yClassName();
    }

    public void uncheck(@me7 int i) {
        checkInternal(i, false);
    }

    public MaterialButtonToggleGroup(@kya Context context, @l1b AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.materialButtonToggleGroupStyle);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialButtonToggleGroup(@kya Context context, @l1b AttributeSet attributeSet, int i) {
        int i2 = M;
        super(wp9.wrap(context, attributeSet, i, i2), attributeSet, i);
        this.a = new ArrayList();
        this.b = new e(this, null);
        this.c = new LinkedHashSet<>();
        this.d = new a();
        this.f = false;
        this.H = new HashSet();
        TypedArray typedArrayObtainStyledAttributes = t7g.obtainStyledAttributes(getContext(), attributeSet, R.styleable.MaterialButtonToggleGroup, i, i2, new int[0]);
        setSingleSelection(typedArrayObtainStyledAttributes.getBoolean(R.styleable.MaterialButtonToggleGroup_singleSelection, false));
        this.F = typedArrayObtainStyledAttributes.getResourceId(R.styleable.MaterialButtonToggleGroup_checkedButton, -1);
        this.C = typedArrayObtainStyledAttributes.getBoolean(R.styleable.MaterialButtonToggleGroup_selectionRequired, false);
        setChildrenDrawingOrderEnabled(true);
        setEnabled(typedArrayObtainStyledAttributes.getBoolean(R.styleable.MaterialButtonToggleGroup_android_enabled, true));
        typedArrayObtainStyledAttributes.recycle();
        vfh.setImportantForAccessibility(this, 1);
    }

    public void setSingleSelection(@r81 int i) {
        setSingleSelection(getResources().getBoolean(i));
    }
}
