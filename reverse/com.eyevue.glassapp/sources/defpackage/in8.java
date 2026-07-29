package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nLazyLayoutNearestRangeState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutNearestRangeState.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutNearestRangeState\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,65:1\n81#2:66\n107#2,2:67\n*S KotlinDebug\n*F\n+ 1 LazyLayoutNearestRangeState.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutNearestRangeState\n*L\n31#1:66\n31#1:67,2\n*E\n"})
@ddf(parameters = 1)
public final class in8 implements bff<lu7> {

    @dza
    public static final a e = new a(null);
    public static final int f = 0;
    public final int a;
    public final int b;

    @dza
    public final jqa c;
    public int d;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final lu7 calculateNearestItemsRange(int i, int i2, int i3) {
            int i4 = (i / i2) * i2;
            return y6d.until(Math.max(i4 - i3, 0), i4 + i2 + i3);
        }

        private a() {
        }
    }

    public in8(int i, int i2, int i3) {
        this.a = i2;
        this.b = i3;
        this.c = j7f.mutableStateOf(e.calculateNearestItemsRange(i, i2, i3), j7f.structuralEqualityPolicy());
        this.d = i;
    }

    private void setValue(lu7 lu7Var) {
        this.c.setValue(lu7Var);
    }

    public final void update(int i) {
        if (i != this.d) {
            this.d = i;
            setValue(e.calculateNearestItemsRange(i, this.a, this.b));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.bff
    @dza
    public lu7 getValue() {
        return (lu7) this.c.getValue();
    }
}
