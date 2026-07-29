package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class g77 extends iu2 implements d77 {
    public iu2[] A1 = new iu2[4];
    public int B1 = 0;

    @Override // defpackage.d77
    public void add(iu2 iu2Var) {
        if (iu2Var == this || iu2Var == null) {
            return;
        }
        int i = this.B1 + 1;
        iu2[] iu2VarArr = this.A1;
        if (i > iu2VarArr.length) {
            this.A1 = (iu2[]) Arrays.copyOf(iu2VarArr, iu2VarArr.length * 2);
        }
        iu2[] iu2VarArr2 = this.A1;
        int i2 = this.B1;
        iu2VarArr2[i2] = iu2Var;
        this.B1 = i2 + 1;
    }

    public void addDependents(ArrayList<mrh> arrayList, int i, mrh mrhVar) {
        for (int i2 = 0; i2 < this.B1; i2++) {
            mrhVar.add(this.A1[i2]);
        }
        for (int i3 = 0; i3 < this.B1; i3++) {
            kz6.findDependents(this.A1[i3], i, arrayList, mrhVar);
        }
    }

    @Override // defpackage.iu2
    public void copy(iu2 iu2Var, HashMap<iu2, iu2> map) {
        super.copy(iu2Var, map);
        g77 g77Var = (g77) iu2Var;
        this.B1 = 0;
        int i = g77Var.B1;
        for (int i2 = 0; i2 < i; i2++) {
            add(map.get(g77Var.A1[i2]));
        }
    }

    public int findGroupInDependents(int i) {
        int i2;
        int i3;
        for (int i4 = 0; i4 < this.B1; i4++) {
            iu2 iu2Var = this.A1[i4];
            if (i == 0 && (i3 = iu2Var.S0) != -1) {
                return i3;
            }
            if (i == 1 && (i2 = iu2Var.T0) != -1) {
                return i2;
            }
        }
        return -1;
    }

    @Override // defpackage.d77
    public void removeAllIds() {
        this.B1 = 0;
        Arrays.fill(this.A1, (Object) null);
    }

    @Override // defpackage.d77
    public void updateConstraints(ju2 ju2Var) {
    }
}
