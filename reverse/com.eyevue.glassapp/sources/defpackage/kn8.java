package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nLazyLayoutPinnableItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutPinnableItem.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutPinnableItem\n+ 2 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 4 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,174:1\n75#2:175\n108#2,2:176\n75#2:178\n108#2,2:179\n81#3:181\n107#3,2:182\n81#3:184\n107#3,2:185\n602#4,8:187\n1#5:195\n*S KotlinDebug\n*F\n+ 1 LazyLayoutPinnableItem.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutPinnableItem\n*L\n117#1:175\n117#1:176,2\n123#1:178\n123#1:179,2\n128#1:181\n128#1:182,2\n134#1:184\n134#1:185,2\n137#1:187,8\n*E\n"})
public final class kn8 implements vec, vec.a, mn8.a {

    @k1b
    public final Object a;

    @dza
    public final mn8 b;

    @dza
    public final uoa c = v6f.mutableIntStateOf(-1);

    @dza
    public final uoa d = v6f.mutableIntStateOf(0);

    @dza
    public final jqa e = o7f.mutableStateOf$default(null, null, 2, null);

    @dza
    public final jqa f = o7f.mutableStateOf$default(null, null, 2, null);

    public kn8(@k1b Object obj, @dza mn8 mn8Var) {
        this.a = obj;
        this.b = mn8Var;
    }

    private final vec.a getParentHandle() {
        return (vec.a) this.e.getValue();
    }

    private final int getPinsCount() {
        return this.d.getIntValue();
    }

    private final vec get_parentPinnableContainer() {
        return (vec) this.f.getValue();
    }

    private final void setParentHandle(vec.a aVar) {
        this.e.setValue(aVar);
    }

    private final void setPinsCount(int i) {
        this.d.setIntValue(i);
    }

    private final void set_parentPinnableContainer(vec vecVar) {
        this.f.setValue(vecVar);
    }

    @Override // mn8.a
    public int getIndex() {
        return this.c.getIntValue();
    }

    @Override // mn8.a
    @k1b
    public Object getKey() {
        return this.a;
    }

    @k1b
    public final vec getParentPinnableContainer() {
        return get_parentPinnableContainer();
    }

    public final void onDisposed() {
        int pinsCount = getPinsCount();
        for (int i = 0; i < pinsCount; i++) {
            release();
        }
    }

    @Override // defpackage.vec
    @dza
    public vec.a pin() {
        if (getPinsCount() == 0) {
            this.b.pin$foundation_release(this);
            vec parentPinnableContainer = getParentPinnableContainer();
            setParentHandle(parentPinnableContainer != null ? parentPinnableContainer.pin() : null);
        }
        setPinsCount(getPinsCount() + 1);
        return this;
    }

    @Override // vec.a
    public void release() {
        if (getPinsCount() <= 0) {
            throw new IllegalStateException("Release should only be called once");
        }
        setPinsCount(getPinsCount() - 1);
        if (getPinsCount() == 0) {
            this.b.release$foundation_release(this);
            vec.a parentHandle = getParentHandle();
            if (parentHandle != null) {
                parentHandle.release();
            }
            setParentHandle(null);
        }
    }

    public void setIndex(int i) {
        this.c.setIntValue(i);
    }

    public final void setParentPinnableContainer(@k1b vec vecVar) {
        j6f.a aVar = j6f.e;
        j6f currentThreadSnapshot = aVar.getCurrentThreadSnapshot();
        gm6<Object, u1h> readObserver = currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null;
        j6f j6fVarMakeCurrentNonObservable = aVar.makeCurrentNonObservable(currentThreadSnapshot);
        try {
            if (vecVar != get_parentPinnableContainer()) {
                set_parentPinnableContainer(vecVar);
                if (getPinsCount() > 0) {
                    vec.a parentHandle = getParentHandle();
                    if (parentHandle != null) {
                        parentHandle.release();
                    }
                    setParentHandle(vecVar != null ? vecVar.pin() : null);
                }
            }
            u1h u1hVar = u1h.a;
        } finally {
            aVar.restoreNonObservable(currentThreadSnapshot, j6fVarMakeCurrentNonObservable, readObserver);
        }
    }
}
