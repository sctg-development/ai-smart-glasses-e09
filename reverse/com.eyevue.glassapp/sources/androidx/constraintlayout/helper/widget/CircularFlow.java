package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.R;
import androidx.constraintlayout.widget.VirtualLayout;
import androidx.constraintlayout.widget.d;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class CircularFlow extends VirtualLayout {
    public static final String n1 = "CircularFlow";
    public static int o1;
    public static float p1;
    public ConstraintLayout M;
    public int N;
    public float[] Q;
    public int[] g1;
    public int h1;
    public int i1;
    public String j1;
    public String k1;
    public Float l1;
    public Integer m1;

    public CircularFlow(Context context) {
        super(context);
    }

    private void addAngle(String angleString) {
        float[] fArr;
        if (angleString == null || angleString.length() == 0 || this.c == null || (fArr = this.Q) == null) {
            return;
        }
        if (this.i1 + 1 > fArr.length) {
            this.Q = Arrays.copyOf(fArr, fArr.length + 1);
        }
        this.Q[this.i1] = Integer.parseInt(angleString);
        this.i1++;
    }

    private void addRadius(String radiusString) {
        int[] iArr;
        if (radiusString == null || radiusString.length() == 0 || this.c == null || (iArr = this.g1) == null) {
            return;
        }
        if (this.h1 + 1 > iArr.length) {
            this.g1 = Arrays.copyOf(iArr, iArr.length + 1);
        }
        this.g1[this.h1] = (int) (Integer.parseInt(radiusString) * this.c.getResources().getDisplayMetrics().density);
        this.h1++;
    }

    private void anchorReferences() {
        this.M = (ConstraintLayout) getParent();
        for (int i = 0; i < this.b; i++) {
            View viewById = this.M.getViewById(this.a[i]);
            if (viewById != null) {
                int i2 = o1;
                float f = p1;
                int[] iArr = this.g1;
                if (iArr == null || i >= iArr.length) {
                    Integer num = this.m1;
                    if (num == null || num.intValue() == -1) {
                        Log.e(n1, "Added radius to view with id: " + this.F.get(Integer.valueOf(viewById.getId())));
                    } else {
                        this.h1++;
                        if (this.g1 == null) {
                            this.g1 = new int[1];
                        }
                        int[] radius = getRadius();
                        this.g1 = radius;
                        radius[this.h1 - 1] = i2;
                    }
                } else {
                    i2 = iArr[i];
                }
                float[] fArr = this.Q;
                if (fArr == null || i >= fArr.length) {
                    Float f2 = this.l1;
                    if (f2 == null || f2.floatValue() == -1.0f) {
                        Log.e(n1, "Added angle to view with id: " + this.F.get(Integer.valueOf(viewById.getId())));
                    } else {
                        this.i1++;
                        if (this.Q == null) {
                            this.Q = new float[1];
                        }
                        float[] angles = getAngles();
                        this.Q = angles;
                        angles[this.i1 - 1] = f;
                    }
                } else {
                    f = fArr[i];
                }
                ConstraintLayout.b bVar = (ConstraintLayout.b) viewById.getLayoutParams();
                bVar.r = f;
                bVar.p = this.N;
                bVar.q = i2;
                viewById.setLayoutParams(bVar);
            }
        }
        a();
    }

    private float[] removeAngle(float[] angles, int index) {
        return (angles == null || index < 0 || index >= this.i1) ? angles : removeElementFromArray(angles, index);
    }

    public static int[] removeElementFromArray(int[] array, int index) {
        int[] iArr = new int[array.length - 1];
        int i = 0;
        for (int i2 = 0; i2 < array.length; i2++) {
            if (i2 != index) {
                iArr[i] = array[i2];
                i++;
            }
        }
        return iArr;
    }

    private int[] removeRadius(int[] radius, int index) {
        return (radius == null || index < 0 || index >= this.h1) ? radius : removeElementFromArray(radius, index);
    }

    private void setAngles(String idList) {
        if (idList == null) {
            return;
        }
        int i = 0;
        this.i1 = 0;
        while (true) {
            int iIndexOf = idList.indexOf(44, i);
            if (iIndexOf == -1) {
                addAngle(idList.substring(i).trim());
                return;
            } else {
                addAngle(idList.substring(i, iIndexOf).trim());
                i = iIndexOf + 1;
            }
        }
    }

    private void setRadius(String idList) {
        if (idList == null) {
            return;
        }
        int i = 0;
        this.h1 = 0;
        while (true) {
            int iIndexOf = idList.indexOf(44, i);
            if (iIndexOf == -1) {
                addRadius(idList.substring(i).trim());
                return;
            } else {
                addRadius(idList.substring(i, iIndexOf).trim());
                i = iIndexOf + 1;
            }
        }
    }

    public void addViewToCircularFlow(View view, int radius, float angle) {
        if (containsId(view.getId())) {
            return;
        }
        addView(view);
        this.i1++;
        float[] angles = getAngles();
        this.Q = angles;
        angles[this.i1 - 1] = angle;
        this.h1++;
        int[] radius2 = getRadius();
        this.g1 = radius2;
        radius2[this.h1 - 1] = (int) (radius * this.c.getResources().getDisplayMetrics().density);
        anchorReferences();
    }

    @Override // androidx.constraintlayout.widget.VirtualLayout, androidx.constraintlayout.widget.ConstraintHelper
    public void e(AttributeSet attrs) {
        super.e(attrs);
        if (attrs != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, R.styleable.ConstraintLayout_Layout);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == R.styleable.ConstraintLayout_Layout_circularflow_viewCenter) {
                    this.N = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                } else if (index == R.styleable.ConstraintLayout_Layout_circularflow_angles) {
                    String string = typedArrayObtainStyledAttributes.getString(index);
                    this.j1 = string;
                    setAngles(string);
                } else if (index == R.styleable.ConstraintLayout_Layout_circularflow_radiusInDP) {
                    String string2 = typedArrayObtainStyledAttributes.getString(index);
                    this.k1 = string2;
                    setRadius(string2);
                } else if (index == R.styleable.ConstraintLayout_Layout_circularflow_defaultAngle) {
                    Float fValueOf = Float.valueOf(typedArrayObtainStyledAttributes.getFloat(index, p1));
                    this.l1 = fValueOf;
                    setDefaultAngle(fValueOf.floatValue());
                } else if (index == R.styleable.ConstraintLayout_Layout_circularflow_defaultRadius) {
                    Integer numValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, o1));
                    this.m1 = numValueOf;
                    setDefaultRadius(numValueOf.intValue());
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public float[] getAngles() {
        return Arrays.copyOf(this.Q, this.i1);
    }

    public int[] getRadius() {
        return Arrays.copyOf(this.g1, this.h1);
    }

    public boolean isUpdatable(View view) {
        return containsId(view.getId()) && indexFromId(view.getId()) != -1;
    }

    @Override // androidx.constraintlayout.widget.VirtualLayout, androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        String str = this.j1;
        if (str != null) {
            this.Q = new float[1];
            setAngles(str);
        }
        String str2 = this.k1;
        if (str2 != null) {
            this.g1 = new int[1];
            setRadius(str2);
        }
        Float f = this.l1;
        if (f != null) {
            setDefaultAngle(f.floatValue());
        }
        Integer num = this.m1;
        if (num != null) {
            setDefaultRadius(num.intValue());
        }
        anchorReferences();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public int removeView(View view) {
        int iRemoveView = super.removeView(view);
        if (iRemoveView == -1) {
            return iRemoveView;
        }
        d dVar = new d();
        dVar.clone(this.M);
        dVar.clear(view.getId(), 8);
        dVar.applyTo(this.M);
        float[] fArr = this.Q;
        if (iRemoveView < fArr.length) {
            this.Q = removeAngle(fArr, iRemoveView);
            this.i1--;
        }
        int[] iArr = this.g1;
        if (iRemoveView < iArr.length) {
            this.g1 = removeRadius(iArr, iRemoveView);
            this.h1--;
        }
        anchorReferences();
        return iRemoveView;
    }

    public void setDefaultAngle(float angle) {
        p1 = angle;
    }

    public void setDefaultRadius(int radius) {
        o1 = radius;
    }

    public void updateAngle(View view, float angle) {
        if (!isUpdatable(view)) {
            Log.e(n1, "It was not possible to update angle to view with id: " + view.getId());
            return;
        }
        int iIndexFromId = indexFromId(view.getId());
        if (iIndexFromId > this.Q.length) {
            return;
        }
        float[] angles = getAngles();
        this.Q = angles;
        angles[iIndexFromId] = angle;
        anchorReferences();
    }

    public void updateRadius(View view, int radius) {
        if (!isUpdatable(view)) {
            Log.e(n1, "It was not possible to update radius to view with id: " + view.getId());
            return;
        }
        int iIndexFromId = indexFromId(view.getId());
        if (iIndexFromId > this.g1.length) {
            return;
        }
        int[] radius2 = getRadius();
        this.g1 = radius2;
        radius2[iIndexFromId] = (int) (radius * this.c.getResources().getDisplayMetrics().density);
        anchorReferences();
    }

    public void updateReference(View view, int radius, float angle) {
        if (!isUpdatable(view)) {
            Log.e(n1, "It was not possible to update radius and angle to view with id: " + view.getId());
            return;
        }
        int iIndexFromId = indexFromId(view.getId());
        if (getAngles().length > iIndexFromId) {
            float[] angles = getAngles();
            this.Q = angles;
            angles[iIndexFromId] = angle;
        }
        if (getRadius().length > iIndexFromId) {
            int[] radius2 = getRadius();
            this.g1 = radius2;
            radius2[iIndexFromId] = (int) (radius * this.c.getResources().getDisplayMetrics().density);
        }
        anchorReferences();
    }

    public CircularFlow(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public CircularFlow(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    public static float[] removeElementFromArray(float[] array, int index) {
        float[] fArr = new float[array.length - 1];
        int i = 0;
        for (int i2 = 0; i2 < array.length; i2++) {
            if (i2 != index) {
                fArr[i] = array[i2];
                i++;
            }
        }
        return fArr;
    }
}
