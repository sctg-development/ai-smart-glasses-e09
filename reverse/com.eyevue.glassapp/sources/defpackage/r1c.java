package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
@p9f({"SMAP\nBasicSecureTextField.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicSecureTextField.kt\nandroidx/compose/foundation/text/PasswordInputTransformation\n+ 2 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n*L\n1#1,343:1\n75#2:344\n108#2,2:345\n*S KotlinDebug\n*F\n+ 1 BasicSecureTextField.kt\nandroidx/compose/foundation/text/PasswordInputTransformation\n*L\n268#1:344\n268#1:345,2\n*E\n"})
public final class r1c implements nr7 {
    public static final int d = 0;

    @dza
    public final dm6<u1h> b;

    @dza
    public final uoa c = v6f.mutableIntStateOf(-1);

    public r1c(@dza dm6<u1h> dm6Var) {
        this.b = dm6Var;
    }

    private final void setRevealCodepointIndex(int i) {
        this.c.setIntValue(i);
    }

    public final int getRevealCodepointIndex$foundation_release() {
        return this.c.getIntValue();
    }

    @dza
    public final dm6<u1h> getScheduleHide() {
        return this.b;
    }

    public final void hide() {
        setRevealCodepointIndex(-1);
    }

    @Override // defpackage.nr7
    public void transformInput(@dza d2g d2gVar) {
        if (d2gVar.getChanges().getChangeCount() != 1 || e6g.m1549getLengthimpl(d2gVar.getChanges().mo1212getRangejx7JFs(0)) != 1 || e6g.m1549getLengthimpl(d2gVar.getChanges().mo1211getOriginalRangejx7JFs(0)) != 0 || d2gVar.hasSelection()) {
            setRevealCodepointIndex(-1);
            return;
        }
        int iM1551getMinimpl = e6g.m1551getMinimpl(d2gVar.getChanges().mo1212getRangejx7JFs(0));
        if (getRevealCodepointIndex$foundation_release() != iM1551getMinimpl) {
            this.b.invoke();
            setRevealCodepointIndex(iM1551getMinimpl);
        }
    }
}
