package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class zud {
    @nxe(version = "1.3")
    public static final void runSuspend(@dza gm6<? super uy2<? super u1h>, ? extends Object> gm6Var) {
        t08.checkNotNullParameter(gm6Var, "block");
        yud yudVar = new yud();
        zy2.startCoroutine(gm6Var, yudVar);
        yudVar.await();
    }
}
