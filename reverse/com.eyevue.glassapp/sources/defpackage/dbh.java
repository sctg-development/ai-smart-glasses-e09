package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
@p9f({"SMAP\nVectorCompose.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VectorCompose.kt\nandroidx/compose/ui/graphics/vector/VectorApplier\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,165:1\n1#2:166\n*E\n"})
public final class dbh extends x<y9h> {
    public static final int e = 0;

    public dbh(@dza y9h y9hVar) {
        super(y9hVar);
    }

    private final zy6 asGroup(y9h y9hVar) {
        if (y9hVar instanceof zy6) {
            return (zy6) y9hVar;
        }
        throw new IllegalStateException("Cannot only insert VNode into Group");
    }

    @Override // defpackage.x
    public void b() {
        zy6 zy6VarAsGroup = asGroup(getRoot());
        zy6VarAsGroup.remove(0, zy6VarAsGroup.getNumChildren());
    }

    @Override // defpackage.l40
    public void move(int i, int i2, int i3) {
        asGroup(getCurrent()).move(i, i2, i3);
    }

    @Override // defpackage.l40
    public void remove(int i, int i2) {
        asGroup(getCurrent()).remove(i, i2);
    }

    @Override // defpackage.l40
    public void insertBottomUp(int i, @dza y9h y9hVar) {
        asGroup(getCurrent()).insertAt(i, y9hVar);
    }

    @Override // defpackage.l40
    public void insertTopDown(int i, @dza y9h y9hVar) {
    }
}
