package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nModifierLocalModifierNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModifierLocalModifierNode.kt\nandroidx/compose/ui/modifier/BackwardsCompatLocalMap\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n*L\n1#1,253:1\n53#2,7:254\n*S KotlinDebug\n*F\n+ 1 ModifierLocalModifierNode.kt\nandroidx/compose/ui/modifier/BackwardsCompatLocalMap\n*L\n73#1:254,7\n*E\n"})
public final class hn0 extends zga {
    public static final int c = 8;

    @dza
    public cha<?> b;

    public hn0(@dza cha<?> chaVar) {
        super(null);
        this.b = chaVar;
    }

    @Override // defpackage.zga
    public boolean contains$ui_release(@dza tga<?> tgaVar) {
        return tgaVar == this.b.getKey();
    }

    @Override // defpackage.zga
    @k1b
    public <T> T get$ui_release(@dza tga<T> tgaVar) {
        if (!(tgaVar == this.b.getKey())) {
            op7.throwIllegalStateException("Check failed.");
        }
        return (T) this.b.getValue();
    }

    @dza
    public final cha<?> getElement() {
        return this.b;
    }

    @Override // defpackage.zga
    /* JADX INFO: renamed from: set$ui_release */
    public <T> void mo1089set$ui_release(@dza tga<T> tgaVar, T t) {
        throw new IllegalStateException("Set is not allowed on a backwards compat provider");
    }

    public final void setElement(@dza cha<?> chaVar) {
        this.b = chaVar;
    }
}
