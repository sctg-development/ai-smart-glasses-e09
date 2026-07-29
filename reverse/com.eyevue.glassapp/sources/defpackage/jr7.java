package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
@p9f({"SMAP\nInputModeManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InputModeManager.kt\nandroidx/compose/ui/input/InputModeManagerImpl\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,77:1\n81#2:78\n107#2,2:79\n*S KotlinDebug\n*F\n+ 1 InputModeManager.kt\nandroidx/compose/ui/input/InputModeManagerImpl\n*L\n72#1:78\n72#1:79,2\n*E\n"})
public final class jr7 implements ir7 {
    public static final int c = 0;

    @dza
    public final gm6<hr7, Boolean> a;

    @dza
    public final jqa b;

    public /* synthetic */ jr7(int i, gm6 gm6Var, oo3 oo3Var) {
        this(i, gm6Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.ir7
    /* JADX INFO: renamed from: getInputMode-aOaMEAU */
    public int mo2319getInputModeaOaMEAU() {
        return ((hr7) this.b.getValue()).m2227unboximpl();
    }

    @Override // defpackage.ir7
    @o55
    /* JADX INFO: renamed from: requestInputMode-iuPiT84 */
    public boolean mo2320requestInputModeiuPiT84(int i) {
        return this.a.invoke(hr7.m2221boximpl(i)).booleanValue();
    }

    /* JADX INFO: renamed from: setInputMode-iuPiT84, reason: not valid java name */
    public void m2489setInputModeiuPiT84(int i) {
        this.b.setValue(hr7.m2221boximpl(i));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private jr7(int i, gm6<? super hr7, Boolean> gm6Var) {
        this.a = gm6Var;
        this.b = o7f.mutableStateOf$default(hr7.m2221boximpl(i), null, 2, null);
    }
}
