package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nApplier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Applier.kt\nandroidx/compose/runtime/OffsetApplier\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,289:1\n4551#2,7:290\n4551#2,7:297\n*S KotlinDebug\n*F\n+ 1 Applier.kt\nandroidx/compose/runtime/OffsetApplier\n*L\n263#1:290,7\n286#1:297,7\n*E\n"})
public final class lib<N> implements l40<N> {
    public static final int d = 8;

    @dza
    public final l40<N> a;
    public final int b;
    public int c;

    public lib(@dza l40<N> l40Var, int i) {
        this.a = l40Var;
        this.b = i;
    }

    @Override // defpackage.l40
    public void clear() {
        qm2.composeImmediateRuntimeError("Clear is not valid on OffsetApplier");
    }

    @Override // defpackage.l40
    public void down(N n) {
        this.c++;
        this.a.down(n);
    }

    @Override // defpackage.l40
    public N getCurrent() {
        return this.a.getCurrent();
    }

    @Override // defpackage.l40
    public void insertBottomUp(int i, N n) {
        this.a.insertBottomUp(i + (this.c == 0 ? this.b : 0), n);
    }

    @Override // defpackage.l40
    public void insertTopDown(int i, N n) {
        this.a.insertTopDown(i + (this.c == 0 ? this.b : 0), n);
    }

    @Override // defpackage.l40
    public void move(int i, int i2, int i3) {
        int i4 = this.c == 0 ? this.b : 0;
        this.a.move(i + i4, i2 + i4, i3);
    }

    @Override // defpackage.l40
    public void remove(int i, int i2) {
        this.a.remove(i + (this.c == 0 ? this.b : 0), i2);
    }

    @Override // defpackage.l40
    public void up() {
        if (!(this.c > 0)) {
            qm2.composeImmediateRuntimeError("OffsetApplier up called with no corresponding down");
        }
        this.c--;
        this.a.up();
    }
}
