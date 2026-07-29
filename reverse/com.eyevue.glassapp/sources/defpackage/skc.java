package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class skc {
    public static final int f = 8;

    @dza
    public final qj8 a;

    @dza
    public final q77 b;

    @dza
    public final pkc c = new pkc();

    @dza
    public final r77 d = new r77();
    public boolean e;

    public skc(@dza qj8 qj8Var) {
        this.a = qj8Var;
        this.b = new q77(qj8Var.getCoordinates());
    }

    /* JADX INFO: renamed from: process-BIzXfog$default, reason: not valid java name */
    public static /* synthetic */ int m4391processBIzXfog$default(skc skcVar, qkc qkcVar, inc incVar, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = true;
        }
        return skcVar.m4392processBIzXfog(qkcVar, incVar, z);
    }

    public final void clearPreviouslyHitModifierNodes() {
        this.b.clearPreviouslyHitModifierNodeCache();
    }

    @dza
    public final qj8 getRoot() {
        return this.a;
    }

    /* JADX INFO: renamed from: process-BIzXfog, reason: not valid java name */
    public final int m4392processBIzXfog(@dza qkc qkcVar, @dza inc incVar, boolean z) {
        int i;
        boolean z2;
        if (this.e) {
            return tkc.ProcessResult(false, false);
        }
        boolean z3 = true;
        try {
            this.e = true;
            ry7 ry7VarProduce = this.c.produce(qkcVar, incVar);
            int size = ry7VarProduce.getChanges().size();
            while (true) {
                if (i >= size) {
                    z2 = true;
                    break;
                }
                okc okcVarValueAt = ry7VarProduce.getChanges().valueAt(i);
                i = (okcVarValueAt.getPressed() || okcVarValueAt.getPreviousPressed()) ? 0 : i + 1;
                z2 = false;
                break;
            }
            int size2 = ry7VarProduce.getChanges().size();
            for (int i2 = 0; i2 < size2; i2++) {
                okc okcVarValueAt2 = ry7VarProduce.getChanges().valueAt(i2);
                if (z2 || bkc.changedToDownIgnoreConsumed(okcVarValueAt2)) {
                    qj8.m3980hitTestM_7yMNQ$ui_release$default(this.a, okcVarValueAt2.m3606getPositionF1C5BW0(), this.d, glc.m1969equalsimpl0(okcVarValueAt2.m3609getTypeT8wyACA(), glc.b.m1976getTouchT8wyACA()), false, 8, null);
                    if (!this.d.isEmpty()) {
                        this.b.m3918addHitPathQJqDSyo(okcVarValueAt2.m3604getIdJ3iCeTQ(), this.d, bkc.changedToDownIgnoreConsumed(okcVarValueAt2));
                        this.d.clear();
                    }
                }
            }
            this.b.removeDetachedPointerInputNodes();
            boolean zDispatchChanges = this.b.dispatchChanges(ry7VarProduce, z);
            if (ry7VarProduce.getSuppressMovementConsumption()) {
                z3 = false;
                break;
            }
            int size3 = ry7VarProduce.getChanges().size();
            int i3 = 0;
            while (true) {
                if (i3 >= size3) {
                    z3 = false;
                    break;
                }
                okc okcVarValueAt3 = ry7VarProduce.getChanges().valueAt(i3);
                if (bkc.positionChangedIgnoreConsumed(okcVarValueAt3) && okcVarValueAt3.isConsumed()) {
                    break;
                }
                i3++;
            }
            return tkc.ProcessResult(zDispatchChanges, z3);
        } finally {
            this.e = false;
        }
    }

    public final void processCancel() {
        if (this.e) {
            return;
        }
        this.c.clear();
        this.b.processCancel();
    }
}
