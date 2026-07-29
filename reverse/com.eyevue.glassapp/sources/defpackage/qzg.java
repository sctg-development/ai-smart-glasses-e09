package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class qzg extends x<qj8> {
    public static final int e = 0;

    public qzg(@dza qj8 qj8Var) {
        super(qj8Var);
    }

    @Override // defpackage.x
    public void b() {
        getRoot().removeAll$ui_release();
    }

    @Override // defpackage.l40
    public void move(int i, int i2, int i3) {
        getCurrent().move$ui_release(i, i2, i3);
    }

    @Override // defpackage.l40
    public void onEndChanges() {
        super.onEndChanges();
        gtb owner$ui_release = getRoot().getOwner$ui_release();
        if (owner$ui_release != null) {
            owner$ui_release.onEndApplyChanges();
        }
    }

    @Override // defpackage.l40
    public void remove(int i, int i2) {
        getCurrent().removeAt$ui_release(i, i2);
    }

    @Override // defpackage.l40
    public void insertBottomUp(int i, @dza qj8 qj8Var) {
        getCurrent().insertAt$ui_release(i, qj8Var);
    }

    @Override // defpackage.l40
    public void insertTopDown(int i, @dza qj8 qj8Var) {
    }
}
