package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
@p9f({"SMAP\nModifierLocalModifierNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModifierLocalModifierNode.kt\nandroidx/compose/ui/modifier/SingleLocalMap\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n*L\n1#1,253:1\n81#2:254\n107#2,2:255\n53#3,7:257\n53#3,7:264\n*S KotlinDebug\n*F\n+ 1 ModifierLocalModifierNode.kt\nandroidx/compose/ui/modifier/SingleLocalMap\n*L\n44#1:254\n44#1:255,2\n51#1:257,7\n57#1:264,7\n*E\n"})
public final class b1f extends zga {
    public static final int d = 0;

    @dza
    public final tga<?> b;

    @dza
    public final jqa c;

    public b1f(@dza tga<?> tgaVar) {
        super(null);
        this.b = tgaVar;
        this.c = o7f.mutableStateOf$default(null, null, 2, null);
    }

    private final Object getValue() {
        return this.c.getValue();
    }

    private final void setValue(Object obj) {
        this.c.setValue(obj);
    }

    @Override // defpackage.zga
    public boolean contains$ui_release(@dza tga<?> tgaVar) {
        return tgaVar == this.b;
    }

    public final void forceValue$ui_release(@k1b Object obj) {
        setValue(obj);
    }

    @Override // defpackage.zga
    @k1b
    public <T> T get$ui_release(@dza tga<T> tgaVar) {
        if (!(tgaVar == this.b)) {
            op7.throwIllegalStateException("Check failed.");
        }
        T t = (T) getValue();
        if (t == null) {
            return null;
        }
        return t;
    }

    @Override // defpackage.zga
    /* JADX INFO: renamed from: set$ui_release */
    public <T> void mo1089set$ui_release(@dza tga<T> tgaVar, T t) {
        if (!(tgaVar == this.b)) {
            op7.throwIllegalStateException("Check failed.");
        }
        setValue(t);
    }
}
