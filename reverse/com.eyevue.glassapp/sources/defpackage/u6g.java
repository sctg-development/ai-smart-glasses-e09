package defpackage;

/* JADX INFO: loaded from: classes.dex */
public interface u6g {

    public static final class a {
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void showMenu$default(u6g u6gVar, ocd ocdVar, dm6 dm6Var, dm6 dm6Var2, dm6 dm6Var3, dm6 dm6Var4, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showMenu");
        }
        u6gVar.showMenu(ocdVar, (i & 2) != 0 ? null : dm6Var, (i & 4) != 0 ? null : dm6Var2, (i & 8) != 0 ? null : dm6Var3, (i & 16) != 0 ? null : dm6Var4);
    }

    @dza
    x6g getStatus();

    void hide();

    void showMenu(@dza ocd ocdVar, @k1b dm6<u1h> dm6Var, @k1b dm6<u1h> dm6Var2, @k1b dm6<u1h> dm6Var3, @k1b dm6<u1h> dm6Var4);
}
