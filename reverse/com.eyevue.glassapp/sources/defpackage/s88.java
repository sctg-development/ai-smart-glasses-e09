package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class s88 extends j78 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s88(@dza p78 p78Var, @dza pje pjeVar) {
        super(p78Var, pjeVar, null);
        t08.checkNotNullParameter(p78Var, "configuration");
        t08.checkNotNullParameter(pjeVar, "module");
        validateConfiguration();
    }

    private final void validateConfiguration() {
        if (t08.areEqual(getSerializersModule(), rje.EmptySerializersModule())) {
            return;
        }
        getSerializersModule().dumpTo(new mmc(getConfiguration().getUseArrayPolymorphism(), getConfiguration().getClassDiscriminator()));
    }
}
