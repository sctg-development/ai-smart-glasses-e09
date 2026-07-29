package defpackage;

import com.blankj.utilcode.util.f;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class mrh {
    public static final boolean g = false;
    public static int h;
    public int b;
    public int d;
    public ArrayList<iu2> a = new ArrayList<>();
    public boolean c = false;
    public ArrayList<a> e = null;
    public int f = -1;

    public class a {
        public WeakReference<iu2> a;
        public int b;
        public int c;
        public int d;
        public int e;
        public int f;
        public int g;

        public a(iu2 iu2Var, yt8 yt8Var, int i) {
            this.a = new WeakReference<>(iu2Var);
            this.b = yt8Var.getObjectVariableValue(iu2Var.Q);
            this.c = yt8Var.getObjectVariableValue(iu2Var.R);
            this.d = yt8Var.getObjectVariableValue(iu2Var.S);
            this.e = yt8Var.getObjectVariableValue(iu2Var.T);
            this.f = yt8Var.getObjectVariableValue(iu2Var.U);
            this.g = i;
        }

        public void apply() {
            iu2 iu2Var = this.a.get();
            if (iu2Var != null) {
                iu2Var.setFinalFrame(this.b, this.c, this.d, this.e, this.f, this.g);
            }
        }
    }

    public mrh(int i) {
        int i2 = h;
        h = i2 + 1;
        this.b = i2;
        this.d = i;
    }

    private boolean contains(iu2 iu2Var) {
        return this.a.contains(iu2Var);
    }

    private String getOrientationString() {
        int i = this.d;
        if (i == 0) {
            return "Horizontal";
        }
        if (i == 1) {
            return "Vertical";
        }
        return i == 2 ? "Both" : "Unknown";
    }

    private int measureWrap(int i, iu2 iu2Var) {
        iu2.b dimensionBehaviour = iu2Var.getDimensionBehaviour(i);
        if (dimensionBehaviour == iu2.b.WRAP_CONTENT || dimensionBehaviour == iu2.b.MATCH_PARENT || dimensionBehaviour == iu2.b.FIXED) {
            return i == 0 ? iu2Var.getWidth() : iu2Var.getHeight();
        }
        return -1;
    }

    private int solverMeasure(yt8 yt8Var, ArrayList<iu2> arrayList, int i) {
        int objectVariableValue;
        int objectVariableValue2;
        ju2 ju2Var = (ju2) arrayList.get(0).getParent();
        yt8Var.reset();
        ju2Var.addToSolver(yt8Var, false);
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            arrayList.get(i2).addToSolver(yt8Var, false);
        }
        if (i == 0 && ju2Var.M1 > 0) {
            pr1.applyChainConstraints(ju2Var, yt8Var, arrayList, 0);
        }
        if (i == 1 && ju2Var.N1 > 0) {
            pr1.applyChainConstraints(ju2Var, yt8Var, arrayList, 1);
        }
        try {
            yt8Var.minimize();
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.e = new ArrayList<>();
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            this.e.add(new a(arrayList.get(i3), yt8Var, i));
        }
        if (i == 0) {
            objectVariableValue = yt8Var.getObjectVariableValue(ju2Var.Q);
            objectVariableValue2 = yt8Var.getObjectVariableValue(ju2Var.S);
            yt8Var.reset();
        } else {
            objectVariableValue = yt8Var.getObjectVariableValue(ju2Var.R);
            objectVariableValue2 = yt8Var.getObjectVariableValue(ju2Var.T);
            yt8Var.reset();
        }
        return objectVariableValue2 - objectVariableValue;
    }

    public boolean add(iu2 iu2Var) {
        if (this.a.contains(iu2Var)) {
            return false;
        }
        this.a.add(iu2Var);
        return true;
    }

    public void apply() {
        if (this.e != null && this.c) {
            for (int i = 0; i < this.e.size(); i++) {
                this.e.get(i).apply();
            }
        }
    }

    public void cleanup(ArrayList<mrh> arrayList) {
        int size = this.a.size();
        if (this.f != -1 && size > 0) {
            for (int i = 0; i < arrayList.size(); i++) {
                mrh mrhVar = arrayList.get(i);
                if (this.f == mrhVar.b) {
                    moveTo(this.d, mrhVar);
                }
            }
        }
        if (size == 0) {
            arrayList.remove(this);
        }
    }

    public void clear() {
        this.a.clear();
    }

    public int getId() {
        return this.b;
    }

    public int getOrientation() {
        return this.d;
    }

    public boolean intersectWith(mrh mrhVar) {
        for (int i = 0; i < this.a.size(); i++) {
            if (mrhVar.contains(this.a.get(i))) {
                return true;
            }
        }
        return false;
    }

    public boolean isAuthoritative() {
        return this.c;
    }

    public void moveTo(int i, mrh mrhVar) {
        for (iu2 iu2Var : this.a) {
            mrhVar.add(iu2Var);
            if (i == 0) {
                iu2Var.S0 = mrhVar.getId();
            } else {
                iu2Var.T0 = mrhVar.getId();
            }
        }
        this.f = mrhVar.b;
    }

    public void setAuthoritative(boolean z) {
        this.c = z;
    }

    public void setOrientation(int i) {
        this.d = i;
    }

    public int size() {
        return this.a.size();
    }

    public String toString() {
        String str = getOrientationString() + " [" + this.b + "] <";
        Iterator<iu2> it = this.a.iterator();
        while (it.hasNext()) {
            str = str + f.z + it.next().getDebugName();
        }
        return str + " >";
    }

    public int measureWrap(yt8 yt8Var, int i) {
        if (this.a.size() == 0) {
            return 0;
        }
        return solverMeasure(yt8Var, this.a, i);
    }
}
