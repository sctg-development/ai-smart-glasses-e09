package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nWindowInsetsPadding.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowInsetsPadding.kt\nandroidx/compose/foundation/layout/InsetsConsumingModifier\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,490:1\n81#2:491\n107#2,2:492\n*S KotlinDebug\n*F\n+ 1 WindowInsetsPadding.kt\nandroidx/compose/foundation/layout/InsetsConsumingModifier\n*L\n402#1:491\n402#1:492,2\n*E\n"})
@edf
public abstract class as7 implements uga, cha<ysh> {

    @dza
    public final jqa a;

    public /* synthetic */ as7(oo3 oo3Var) {
        this();
    }

    private final ysh getConsumedInsets() {
        return (ysh) this.a.getValue();
    }

    private final void setConsumedInsets(ysh yshVar) {
        this.a.setValue(yshVar);
    }

    @dza
    public abstract ysh calculateInsets(@dza ysh yshVar);

    @Override // defpackage.cha
    @dza
    public vzc<ysh> getKey() {
        return vvh.getModifierLocalConsumedWindowInsets();
    }

    @Override // defpackage.uga
    public void onModifierLocalsUpdated(@dza eha ehaVar) {
        setConsumedInsets(calculateInsets((ysh) ehaVar.getCurrent(vvh.getModifierLocalConsumedWindowInsets())));
    }

    private as7() {
        this.a = o7f.mutableStateOf$default(jvh.WindowInsets(0, 0, 0, 0), null, 2, null);
    }

    @Override // defpackage.cha
    @dza
    public ysh getValue() {
        return getConsumedInsets();
    }
}
