package defpackage;

import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public class e77 extends gu2 implements gd5 {
    public final yef j0;
    public final yef.e k0;
    public ArrayList<Object> l0;
    public g77 m0;

    public e77(yef yefVar, yef.e eVar) {
        super(yefVar);
        this.l0 = new ArrayList<>();
        this.j0 = yefVar;
        this.k0 = eVar;
    }

    public e77 add(Object... objArr) {
        Collections.addAll(this.l0, objArr);
        return this;
    }

    @Override // defpackage.gu2, defpackage.idd, defpackage.gd5
    public void apply() {
    }

    @Override // defpackage.gu2, defpackage.idd
    public iu2 getConstraintWidget() {
        return getHelperWidget();
    }

    public g77 getHelperWidget() {
        return this.m0;
    }

    public yef.e getType() {
        return this.k0;
    }

    public void setHelperWidget(g77 g77Var) {
        this.m0 = g77Var;
    }
}
