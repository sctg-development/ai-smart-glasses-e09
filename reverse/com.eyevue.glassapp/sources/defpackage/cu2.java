package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class cu2 {
    public static final boolean j = false;
    public static final int k = Integer.MIN_VALUE;
    public int b;
    public boolean c;
    public final iu2 d;
    public final b e;
    public cu2 f;
    public r8f i;
    public HashSet<cu2> a = null;
    public int g = 0;
    public int h = Integer.MIN_VALUE;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[b.values().length];
            a = iArr;
            try {
                iArr[b.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[b.LEFT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[b.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[b.TOP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[b.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[b.BASELINE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[b.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[b.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[b.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public enum b {
        NONE,
        LEFT,
        TOP,
        RIGHT,
        BOTTOM,
        BASELINE,
        CENTER,
        CENTER_X,
        CENTER_Y
    }

    public cu2(iu2 iu2Var, b bVar) {
        this.d = iu2Var;
        this.e = bVar;
    }

    private boolean isConnectionToMe(iu2 iu2Var, HashSet<iu2> hashSet) {
        if (hashSet.contains(iu2Var)) {
            return false;
        }
        hashSet.add(iu2Var);
        if (iu2Var == getOwner()) {
            return true;
        }
        ArrayList<cu2> anchors = iu2Var.getAnchors();
        int size = anchors.size();
        for (int i = 0; i < size; i++) {
            cu2 cu2Var = anchors.get(i);
            if (cu2Var.isSimilarDimensionConnection(this) && cu2Var.isConnected() && isConnectionToMe(cu2Var.getTarget().getOwner(), hashSet)) {
                return true;
            }
        }
        return false;
    }

    public boolean connect(cu2 cu2Var, int i, int i2, boolean z) {
        if (cu2Var == null) {
            reset();
            return true;
        }
        if (!z && !isValidConnection(cu2Var)) {
            return false;
        }
        this.f = cu2Var;
        if (cu2Var.a == null) {
            cu2Var.a = new HashSet<>();
        }
        HashSet<cu2> hashSet = this.f.a;
        if (hashSet != null) {
            hashSet.add(this);
        }
        this.g = i;
        this.h = i2;
        return true;
    }

    public void copyFrom(cu2 cu2Var, HashMap<iu2, iu2> map) {
        HashSet<cu2> hashSet;
        cu2 cu2Var2 = this.f;
        if (cu2Var2 != null && (hashSet = cu2Var2.a) != null) {
            hashSet.remove(this);
        }
        cu2 cu2Var3 = cu2Var.f;
        if (cu2Var3 != null) {
            this.f = map.get(cu2Var.f.d).getAnchor(cu2Var3.getType());
        } else {
            this.f = null;
        }
        cu2 cu2Var4 = this.f;
        if (cu2Var4 != null) {
            if (cu2Var4.a == null) {
                cu2Var4.a = new HashSet<>();
            }
            this.f.a.add(this);
        }
        this.g = cu2Var.g;
        this.h = cu2Var.h;
    }

    public void findDependents(int i, ArrayList<mrh> arrayList, mrh mrhVar) {
        HashSet<cu2> hashSet = this.a;
        if (hashSet != null) {
            Iterator<cu2> it = hashSet.iterator();
            while (it.hasNext()) {
                kz6.findDependents(it.next().d, i, arrayList, mrhVar);
            }
        }
    }

    public HashSet<cu2> getDependents() {
        return this.a;
    }

    public int getFinalValue() {
        if (this.c) {
            return this.b;
        }
        return 0;
    }

    public int getMargin() {
        cu2 cu2Var;
        if (this.d.getVisibility() == 8) {
            return 0;
        }
        return (this.h == Integer.MIN_VALUE || (cu2Var = this.f) == null || cu2Var.d.getVisibility() != 8) ? this.g : this.h;
    }

    public final cu2 getOpposite() {
        switch (a.a[this.e.ordinal()]) {
            case 1:
            case 6:
            case 7:
            case 8:
            case 9:
                return null;
            case 2:
                return this.d.S;
            case 3:
                return this.d.Q;
            case 4:
                return this.d.T;
            case 5:
                return this.d.R;
            default:
                throw new AssertionError(this.e.name());
        }
    }

    public iu2 getOwner() {
        return this.d;
    }

    public r8f getSolverVariable() {
        return this.i;
    }

    public cu2 getTarget() {
        return this.f;
    }

    public b getType() {
        return this.e;
    }

    public boolean hasCenteredDependents() {
        HashSet<cu2> hashSet = this.a;
        if (hashSet == null) {
            return false;
        }
        Iterator<cu2> it = hashSet.iterator();
        while (it.hasNext()) {
            if (it.next().getOpposite().isConnected()) {
                return true;
            }
        }
        return false;
    }

    public boolean hasDependents() {
        HashSet<cu2> hashSet = this.a;
        return hashSet != null && hashSet.size() > 0;
    }

    public boolean hasFinalValue() {
        return this.c;
    }

    public boolean isConnected() {
        return this.f != null;
    }

    public boolean isConnectionAllowed(iu2 iu2Var, cu2 cu2Var) {
        return isConnectionAllowed(iu2Var);
    }

    public boolean isSideAnchor() {
        switch (a.a[this.e.ordinal()]) {
            case 1:
            case 6:
            case 7:
            case 8:
            case 9:
                return false;
            case 2:
            case 3:
            case 4:
            case 5:
                return true;
            default:
                throw new AssertionError(this.e.name());
        }
    }

    public boolean isSimilarDimensionConnection(cu2 cu2Var) {
        b type = cu2Var.getType();
        b bVar = this.e;
        if (type == bVar) {
            return true;
        }
        switch (a.a[bVar.ordinal()]) {
            case 1:
                return type != b.BASELINE;
            case 2:
            case 3:
            case 7:
                return type == b.LEFT || type == b.RIGHT || type == b.CENTER_X;
            case 4:
            case 5:
            case 6:
            case 8:
                return type == b.TOP || type == b.BOTTOM || type == b.CENTER_Y || type == b.BASELINE;
            case 9:
                return false;
            default:
                throw new AssertionError(this.e.name());
        }
    }

    public boolean isValidConnection(cu2 cu2Var) {
        if (cu2Var == null) {
            return false;
        }
        b type = cu2Var.getType();
        b bVar = this.e;
        if (type == bVar) {
            return bVar != b.BASELINE || (cu2Var.getOwner().hasBaseline() && getOwner().hasBaseline());
        }
        switch (a.a[bVar.ordinal()]) {
            case 1:
                return (type == b.BASELINE || type == b.CENTER_X || type == b.CENTER_Y) ? false : true;
            case 2:
            case 3:
                boolean z = type == b.LEFT || type == b.RIGHT;
                if (cu2Var.getOwner() instanceof a17) {
                    return z || type == b.CENTER_X;
                }
                return z;
            case 4:
            case 5:
                boolean z2 = type == b.TOP || type == b.BOTTOM;
                if (cu2Var.getOwner() instanceof a17) {
                    return z2 || type == b.CENTER_Y;
                }
                return z2;
            case 6:
                return (type == b.LEFT || type == b.RIGHT) ? false : true;
            case 7:
            case 8:
            case 9:
                return false;
            default:
                throw new AssertionError(this.e.name());
        }
    }

    public boolean isVerticalAnchor() {
        switch (a.a[this.e.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 7:
                return false;
            case 4:
            case 5:
            case 6:
            case 8:
            case 9:
                return true;
            default:
                throw new AssertionError(this.e.name());
        }
    }

    public void reset() {
        HashSet<cu2> hashSet;
        cu2 cu2Var = this.f;
        if (cu2Var != null && (hashSet = cu2Var.a) != null) {
            hashSet.remove(this);
            if (this.f.a.size() == 0) {
                this.f.a = null;
            }
        }
        this.a = null;
        this.f = null;
        this.g = 0;
        this.h = Integer.MIN_VALUE;
        this.c = false;
        this.b = 0;
    }

    public void resetFinalResolution() {
        this.c = false;
        this.b = 0;
    }

    public void resetSolverVariable(bk1 bk1Var) {
        r8f r8fVar = this.i;
        if (r8fVar == null) {
            this.i = new r8f(r8f.b.UNRESTRICTED, (String) null);
        } else {
            r8fVar.reset();
        }
    }

    public void setFinalValue(int i) {
        this.b = i;
        this.c = true;
    }

    public void setGoneMargin(int i) {
        if (isConnected()) {
            this.h = i;
        }
    }

    public void setMargin(int i) {
        if (isConnected()) {
            this.g = i;
        }
    }

    public String toString() {
        return this.d.getDebugName() + j9h.c + this.e.toString();
    }

    public boolean isConnectionAllowed(iu2 iu2Var) {
        if (isConnectionToMe(iu2Var, new HashSet<>())) {
            return false;
        }
        iu2 parent = getOwner().getParent();
        return parent == iu2Var || iu2Var.getParent() == parent;
    }

    public boolean connect(cu2 cu2Var, int i) {
        return connect(cu2Var, i, Integer.MIN_VALUE, false);
    }
}
