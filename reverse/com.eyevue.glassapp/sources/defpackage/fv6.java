package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
@p9f({"SMAP\nSnapshot.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Snapshot.kt\nandroidx/compose/runtime/snapshots/GlobalSnapshot\n+ 2 Snapshot.kt\nandroidx/compose/runtime/snapshots/SnapshotKt\n+ 3 ActualJvm.jvm.kt\nandroidx/compose/runtime/ActualJvm_jvmKt\n*L\n1#1,2431:1\n1843#2:2432\n1843#2:2434\n89#3:2433\n89#3:2435\n*S KotlinDebug\n*F\n+ 1 Snapshot.kt\nandroidx/compose/runtime/snapshots/GlobalSnapshot\n*L\n1444#1:2432\n1490#1:2434\n1444#1:2433\n1490#1:2435\n*E\n"})
public final class fv6 extends gqa {
    public static final int t = 0;

    @p9f({"SMAP\nSnapshot.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Snapshot.kt\nandroidx/compose/runtime/snapshots/GlobalSnapshot$1$1$1\n+ 2 ListUtils.kt\nandroidx/compose/runtime/snapshots/ListUtilsKt\n*L\n1#1,2431:1\n33#2,6:2432\n*S KotlinDebug\n*F\n+ 1 Snapshot.kt\nandroidx/compose/runtime/snapshots/GlobalSnapshot$1$1$1\n*L\n1447#1:2432,6\n*E\n"})
    public static final class a extends ah8 implements gm6<Object, u1h> {
        public final /* synthetic */ List<gm6<Object, u1h>> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(List<? extends gm6<Object, u1h>> list) {
            super(1);
            this.a = list;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(Object obj) {
            invoke2(obj);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza Object obj) {
            List<gm6<Object, u1h>> list = this.a;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                list.get(i).invoke(obj);
            }
        }
    }

    @p9f({"SMAP\nSnapshot.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Snapshot.kt\nandroidx/compose/runtime/snapshots/GlobalSnapshot$takeNestedMutableSnapshot$1\n+ 2 Snapshot.kt\nandroidx/compose/runtime/snapshots/SnapshotKt\n+ 3 ActualJvm.jvm.kt\nandroidx/compose/runtime/ActualJvm_jvmKt\n*L\n1#1,2431:1\n1843#2:2432\n89#3:2433\n*S KotlinDebug\n*F\n+ 1 Snapshot.kt\nandroidx/compose/runtime/snapshots/GlobalSnapshot$takeNestedMutableSnapshot$1\n*L\n1467#1:2432\n1467#1:2433\n*E\n"})
    public static final class b extends ah8 implements gm6<t6f, gqa> {
        public final /* synthetic */ gm6<Object, u1h> a;
        public final /* synthetic */ gm6<Object, u1h> b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(gm6<Object, u1h> gm6Var, gm6<Object, u1h> gm6Var2) {
            super(1);
            this.a = gm6Var;
            this.b = gm6Var2;
        }

        @Override // defpackage.gm6
        @dza
        public final gqa invoke(@dza t6f t6fVar) {
            int i;
            synchronized (x6f.getLock()) {
                i = x6f.f;
                x6f.f = i + 1;
            }
            return new gqa(i, t6fVar, this.a, this.b);
        }
    }

    @p9f({"SMAP\nSnapshot.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Snapshot.kt\nandroidx/compose/runtime/snapshots/GlobalSnapshot$takeNestedSnapshot$1\n+ 2 Snapshot.kt\nandroidx/compose/runtime/snapshots/SnapshotKt\n+ 3 ActualJvm.jvm.kt\nandroidx/compose/runtime/ActualJvm_jvmKt\n*L\n1#1,2431:1\n1843#2:2432\n89#3:2433\n*S KotlinDebug\n*F\n+ 1 Snapshot.kt\nandroidx/compose/runtime/snapshots/GlobalSnapshot$takeNestedSnapshot$1\n*L\n1456#1:2432\n1456#1:2433\n*E\n"})
    public static final class c extends ah8 implements gm6<t6f, j9d> {
        public final /* synthetic */ gm6<Object, u1h> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(gm6<Object, u1h> gm6Var) {
            super(1);
            this.a = gm6Var;
        }

        @Override // defpackage.gm6
        @dza
        public final j9d invoke(@dza t6f t6fVar) {
            int i;
            synchronized (x6f.getLock()) {
                i = x6f.f;
                x6f.f = i + 1;
            }
            return new j9d(i, t6fVar, this.a);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public fv6(int i, @dza t6f t6fVar) {
        gm6 aVar;
        synchronized (x6f.getLock()) {
            List list = x6f.j;
            aVar = (gm6) d92.singleOrNull(list);
            aVar = aVar == null ? new a(list) : aVar;
        }
        super(i, t6fVar, null, aVar);
    }

    @Override // defpackage.gqa
    @dza
    public l6f apply() {
        throw new IllegalStateException("Cannot apply the global snapshot directly. Call Snapshot.advanceGlobalSnapshot");
    }

    @Override // defpackage.gqa, defpackage.j6f
    public void dispose() {
        synchronized (x6f.getLock()) {
            releasePinnedSnapshotLocked$runtime_release();
            u1h u1hVar = u1h.a;
        }
    }

    @Override // defpackage.gqa, defpackage.j6f
    public void notifyObjectsInitialized$runtime_release() {
        x6f.advanceGlobalSnapshot();
    }

    @Override // defpackage.gqa
    @dza
    public gqa takeNestedMutableSnapshot(@k1b gm6<Object, u1h> gm6Var, @k1b gm6<Object, u1h> gm6Var2) {
        return (gqa) x6f.takeNewSnapshot(new b(gm6Var, gm6Var2));
    }

    @Override // defpackage.gqa, defpackage.j6f
    @dza
    public j6f takeNestedSnapshot(@k1b gm6<Object, u1h> gm6Var) {
        return x6f.takeNewSnapshot(new c(gm6Var));
    }

    @Override // defpackage.gqa, defpackage.j6f
    @dza
    /* JADX INFO: renamed from: nestedActivated$runtime_release, reason: merged with bridge method [inline-methods] */
    public Void mo1907nestedActivated$runtime_release(@dza j6f j6fVar) {
        s7f.unsupported();
        throw new bg8();
    }

    @Override // defpackage.gqa, defpackage.j6f
    @dza
    /* JADX INFO: renamed from: nestedDeactivated$runtime_release, reason: merged with bridge method [inline-methods] */
    public Void mo1908nestedDeactivated$runtime_release(@dza j6f j6fVar) {
        s7f.unsupported();
        throw new bg8();
    }
}
