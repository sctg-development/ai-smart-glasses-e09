package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class krh extends iu2 {
    public ArrayList<iu2> A1;

    public krh() {
        this.A1 = new ArrayList<>();
    }

    public void add(iu2 iu2Var) {
        this.A1.add(iu2Var);
        if (iu2Var.getParent() != null) {
            ((krh) iu2Var.getParent()).remove(iu2Var);
        }
        iu2Var.setParent(this);
    }

    public ArrayList<iu2> getChildren() {
        return this.A1;
    }

    public ju2 getRootConstraintContainer() {
        iu2 parent = getParent();
        ju2 ju2Var = this instanceof ju2 ? (ju2) this : null;
        while (parent != null) {
            iu2 parent2 = parent.getParent();
            if (parent instanceof ju2) {
                ju2Var = (ju2) parent;
            }
            parent = parent2;
        }
        return ju2Var;
    }

    public void layout() {
        ArrayList<iu2> arrayList = this.A1;
        if (arrayList == null) {
            return;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            iu2 iu2Var = this.A1.get(i);
            if (iu2Var instanceof krh) {
                ((krh) iu2Var).layout();
            }
        }
    }

    public void remove(iu2 iu2Var) {
        this.A1.remove(iu2Var);
        iu2Var.reset();
    }

    public void removeAllChildren() {
        this.A1.clear();
    }

    @Override // defpackage.iu2
    public void reset() {
        this.A1.clear();
        super.reset();
    }

    @Override // defpackage.iu2
    public void resetSolverVariables(bk1 bk1Var) {
        super.resetSolverVariables(bk1Var);
        int size = this.A1.size();
        for (int i = 0; i < size; i++) {
            this.A1.get(i).resetSolverVariables(bk1Var);
        }
    }

    @Override // defpackage.iu2
    public void setOffset(int i, int i2) {
        super.setOffset(i, i2);
        int size = this.A1.size();
        for (int i3 = 0; i3 < size; i3++) {
            this.A1.get(i3).setOffset(c(), d());
        }
    }

    public krh(int i, int i2, int i3, int i4) {
        super(i, i2, i3, i4);
        this.A1 = new ArrayList<>();
    }

    public krh(int i, int i2) {
        super(i, i2);
        this.A1 = new ArrayList<>();
    }

    public void add(iu2... iu2VarArr) {
        for (iu2 iu2Var : iu2VarArr) {
            add(iu2Var);
        }
    }
}
