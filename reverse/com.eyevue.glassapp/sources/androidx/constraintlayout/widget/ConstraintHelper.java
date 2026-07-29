package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import defpackage.d77;
import defpackage.g77;
import defpackage.iu2;
import defpackage.ju2;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class ConstraintHelper extends View {
    public View[] C;
    public HashMap<Integer, String> F;
    public int[] a;
    public int b;
    public Context c;
    public d77 d;
    public boolean e;
    public String f;
    public String m;

    public ConstraintHelper(Context context) {
        super(context);
        this.a = new int[32];
        this.e = false;
        this.C = null;
        this.F = new HashMap<>();
        this.c = context;
        e(null);
    }

    private void addID(String idString) {
        if (idString == null || idString.length() == 0 || this.c == null) {
            return;
        }
        String strTrim = idString.trim();
        if (getParent() instanceof ConstraintLayout) {
        }
        int iFindId = findId(strTrim);
        if (iFindId != 0) {
            this.F.put(Integer.valueOf(iFindId), strTrim);
            addRscID(iFindId);
            return;
        }
        Log.w("ConstraintHelper", "Could not find id of \"" + strTrim + "\"");
    }

    private void addRscID(int id) {
        if (id == getId()) {
            return;
        }
        int i = this.b + 1;
        int[] iArr = this.a;
        if (i > iArr.length) {
            this.a = Arrays.copyOf(iArr, iArr.length * 2);
        }
        int[] iArr2 = this.a;
        int i2 = this.b;
        iArr2[i2] = id;
        this.b = i2 + 1;
    }

    private void addTag(String tagString) {
        if (tagString == null || tagString.length() == 0 || this.c == null) {
            return;
        }
        String strTrim = tagString.trim();
        ConstraintLayout constraintLayout = getParent() instanceof ConstraintLayout ? (ConstraintLayout) getParent() : null;
        if (constraintLayout == null) {
            Log.w("ConstraintHelper", "Parent not a ConstraintLayout");
            return;
        }
        int childCount = constraintLayout.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = constraintLayout.getChildAt(i);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            if ((layoutParams instanceof ConstraintLayout.b) && strTrim.equals(((ConstraintLayout.b) layoutParams).c0)) {
                if (childAt.getId() == -1) {
                    Log.w("ConstraintHelper", "to use ConstraintTag view " + childAt.getClass().getSimpleName() + " must have an ID");
                } else {
                    addRscID(childAt.getId());
                }
            }
        }
    }

    private int[] convertReferenceString(View view, String referenceIdString) {
        String[] strArrSplit = referenceIdString.split(",");
        view.getContext();
        int[] iArr = new int[strArrSplit.length];
        int i = 0;
        for (String str : strArrSplit) {
            int iFindId = findId(str.trim());
            if (iFindId != 0) {
                iArr[i] = iFindId;
                i++;
            }
        }
        return i != strArrSplit.length ? Arrays.copyOf(iArr, i) : iArr;
    }

    private int findId(String referenceId) {
        ConstraintLayout constraintLayout = getParent() instanceof ConstraintLayout ? (ConstraintLayout) getParent() : null;
        int iFindId = 0;
        if (isInEditMode() && constraintLayout != null) {
            Object designInformation = constraintLayout.getDesignInformation(0, referenceId);
            if (designInformation instanceof Integer) {
                iFindId = ((Integer) designInformation).intValue();
            }
        }
        if (iFindId == 0 && constraintLayout != null) {
            iFindId = findId(constraintLayout, referenceId);
        }
        if (iFindId == 0) {
            try {
                iFindId = R.id.class.getField(referenceId).getInt(null);
            } catch (Exception unused) {
            }
        }
        return iFindId == 0 ? this.c.getResources().getIdentifier(referenceId, "id", this.c.getPackageName()) : iFindId;
    }

    public void a() {
        ViewParent parent = getParent();
        if (parent == null || !(parent instanceof ConstraintLayout)) {
            return;
        }
        b((ConstraintLayout) parent);
    }

    public void addView(View view) {
        if (view == this) {
            return;
        }
        if (view.getId() == -1) {
            Log.e("ConstraintHelper", "Views added to a ConstraintHelper need to have an id");
        } else {
            if (view.getParent() == null) {
                Log.e("ConstraintHelper", "Views added to a ConstraintHelper need to have a parent");
                return;
            }
            this.f = null;
            addRscID(view.getId());
            requestLayout();
        }
    }

    public void b(ConstraintLayout container) {
        int visibility = getVisibility();
        float elevation = getElevation();
        for (int i = 0; i < this.b; i++) {
            View viewById = container.getViewById(this.a[i]);
            if (viewById != null) {
                viewById.setVisibility(visibility);
                if (elevation > 0.0f) {
                    viewById.setTranslationZ(viewById.getTranslationZ() + elevation);
                }
            }
        }
    }

    public void c(ConstraintLayout container) {
    }

    public boolean containsId(final int id) {
        for (int i : this.a) {
            if (i == id) {
                return true;
            }
        }
        return false;
    }

    public View[] d(ConstraintLayout layout) {
        View[] viewArr = this.C;
        if (viewArr == null || viewArr.length != this.b) {
            this.C = new View[this.b];
        }
        for (int i = 0; i < this.b; i++) {
            this.C[i] = layout.getViewById(this.a[i]);
        }
        return this.C;
    }

    public void e(AttributeSet attrs) {
        if (attrs != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, R.styleable.ConstraintLayout_Layout);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == R.styleable.ConstraintLayout_Layout_constraint_referenced_ids) {
                    String string = typedArrayObtainStyledAttributes.getString(index);
                    this.f = string;
                    setIds(string);
                } else if (index == R.styleable.ConstraintLayout_Layout_constraint_referenced_tags) {
                    String string2 = typedArrayObtainStyledAttributes.getString(index);
                    this.m = string2;
                    setReferenceTags(string2);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public int[] getReferencedIds() {
        return Arrays.copyOf(this.a, this.b);
    }

    public int indexFromId(final int id) {
        int i = -1;
        for (int i2 : this.a) {
            i++;
            if (i2 == id) {
                return i;
            }
        }
        return i;
    }

    public void loadParameters(d.a constraint, g77 child, ConstraintLayout.b layoutParams, SparseArray<iu2> mapIdToWidget) {
        d.b bVar = constraint.e;
        int[] iArr = bVar.k0;
        if (iArr != null) {
            setReferencedIds(iArr);
        } else {
            String str = bVar.l0;
            if (str != null) {
                if (str.length() > 0) {
                    d.b bVar2 = constraint.e;
                    bVar2.k0 = convertReferenceString(this, bVar2.l0);
                } else {
                    constraint.e.k0 = null;
                }
            }
        }
        if (child == null) {
            return;
        }
        child.removeAllIds();
        if (constraint.e.k0 == null) {
            return;
        }
        int i = 0;
        while (true) {
            int[] iArr2 = constraint.e.k0;
            if (i >= iArr2.length) {
                return;
            }
            iu2 iu2Var = mapIdToWidget.get(iArr2[i]);
            if (iu2Var != null) {
                child.add(iu2Var);
            }
            i++;
        }
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        String str = this.f;
        if (str != null) {
            setIds(str);
        }
        String str2 = this.m;
        if (str2 != null) {
            setReferenceTags(str2);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (this.e) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public int removeView(View view) {
        int i;
        int id = view.getId();
        int i2 = -1;
        if (id == -1) {
            return -1;
        }
        this.f = null;
        for (int i3 = 0; i3 < this.b; i3++) {
            if (this.a[i3] == id) {
                int i4 = i3;
                while (true) {
                    i = this.b;
                    if (i4 >= i - 1) {
                        break;
                    }
                    int[] iArr = this.a;
                    int i5 = i4 + 1;
                    iArr[i4] = iArr[i5];
                    i4 = i5;
                }
                this.a[i - 1] = 0;
                this.b = i - 1;
                i2 = i3;
                break;
            }
        }
        requestLayout();
        return i2;
    }

    public void resolveRtl(iu2 widget, boolean isRtl) {
    }

    public void setIds(String idList) {
        this.f = idList;
        if (idList == null) {
            return;
        }
        int i = 0;
        this.b = 0;
        while (true) {
            int iIndexOf = idList.indexOf(44, i);
            if (iIndexOf == -1) {
                addID(idList.substring(i));
                return;
            } else {
                addID(idList.substring(i, iIndexOf));
                i = iIndexOf + 1;
            }
        }
    }

    public void setReferenceTags(String tagList) {
        this.m = tagList;
        if (tagList == null) {
            return;
        }
        int i = 0;
        this.b = 0;
        while (true) {
            int iIndexOf = tagList.indexOf(44, i);
            if (iIndexOf == -1) {
                addTag(tagList.substring(i));
                return;
            } else {
                addTag(tagList.substring(i, iIndexOf));
                i = iIndexOf + 1;
            }
        }
    }

    public void setReferencedIds(int[] ids) {
        this.f = null;
        this.b = 0;
        for (int i : ids) {
            addRscID(i);
        }
    }

    @Override // android.view.View
    public void setTag(int key, Object tag) {
        super.setTag(key, tag);
        if (tag == null && this.f == null) {
            addRscID(key);
        }
    }

    public void updatePostConstraints(ConstraintLayout container) {
    }

    public void updatePostLayout(ConstraintLayout container) {
    }

    public void updatePostMeasure(ConstraintLayout container) {
    }

    public void updatePreDraw(ConstraintLayout container) {
    }

    public void updatePreLayout(ConstraintLayout container) {
        String str;
        int iFindId;
        if (isInEditMode()) {
            setIds(this.f);
        }
        d77 d77Var = this.d;
        if (d77Var == null) {
            return;
        }
        d77Var.removeAllIds();
        for (int i = 0; i < this.b; i++) {
            int i2 = this.a[i];
            View viewById = container.getViewById(i2);
            if (viewById == null && (iFindId = findId(container, (str = this.F.get(Integer.valueOf(i2))))) != 0) {
                this.a[i] = iFindId;
                this.F.put(Integer.valueOf(iFindId), str);
                viewById = container.getViewById(iFindId);
            }
            if (viewById != null) {
                this.d.add(container.getViewWidget(viewById));
            }
        }
        this.d.updateConstraints(container.c);
    }

    public void validateParams() {
        if (this.d == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof ConstraintLayout.b) {
            ((ConstraintLayout.b) layoutParams).v0 = (iu2) this.d;
        }
    }

    public ConstraintHelper(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.a = new int[32];
        this.e = false;
        this.C = null;
        this.F = new HashMap<>();
        this.c = context;
        e(attrs);
    }

    private int findId(ConstraintLayout container, String idString) {
        Resources resources;
        String resourceEntryName;
        if (idString == null || container == null || (resources = this.c.getResources()) == null) {
            return 0;
        }
        int childCount = container.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = container.getChildAt(i);
            if (childAt.getId() != -1) {
                try {
                    resourceEntryName = resources.getResourceEntryName(childAt.getId());
                } catch (Resources.NotFoundException unused) {
                    resourceEntryName = null;
                }
                if (idString.equals(resourceEntryName)) {
                    return childAt.getId();
                }
            }
        }
        return 0;
    }

    public ConstraintHelper(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.a = new int[32];
        this.e = false;
        this.C = null;
        this.F = new HashMap<>();
        this.c = context;
        e(attrs);
    }

    public void updatePreLayout(ju2 container, d77 helper, SparseArray<iu2> map) {
        helper.removeAllIds();
        for (int i = 0; i < this.b; i++) {
            helper.add(map.get(this.a[i]));
        }
    }
}
