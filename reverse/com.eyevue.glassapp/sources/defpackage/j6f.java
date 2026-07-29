package defpackage;

import java.util.Collection;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nSnapshot.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot\n+ 2 Snapshot.kt\nandroidx/compose/runtime/snapshots/SnapshotKt\n+ 3 ActualJvm.jvm.kt\nandroidx/compose/runtime/ActualJvm_jvmKt\n+ 4 Preconditions.kt\nandroidx/compose/runtime/PreconditionsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,2431:1\n1843#2:2432\n1843#2:2441\n89#3:2433\n89#3:2442\n50#4,7:2434\n33#4,7:2443\n1#5:2450\n*S KotlinDebug\n*F\n+ 1 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot\n*L\n100#1:2432\n251#1:2441\n100#1:2433\n251#1:2442\n186#1:2434,7\n280#1:2443,7\n*E\n"})
public abstract class j6f {

    @dza
    public static final a e = new a(null);
    public static final int f = 8;
    public static final int g = 1;

    @dza
    public t6f a;
    public int b;
    public boolean c;
    public int d;

    @p9f({"SMAP\nSnapshot.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot\n+ 4 Snapshot.kt\nandroidx/compose/runtime/snapshots/SnapshotKt\n+ 5 ActualJvm.jvm.kt\nandroidx/compose/runtime/ActualJvm_jvmKt\n*L\n1#1,2431:1\n547#1:2438\n547#1:2444\n550#1:2445\n1#2:2432\n138#3,5:2433\n138#3,5:2439\n1843#4:2446\n1843#4:2448\n1843#4:2450\n1843#4:2452\n1843#4:2454\n89#5:2447\n89#5:2449\n89#5:2451\n89#5:2453\n89#5:2455\n*S KotlinDebug\n*F\n+ 1 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n*L\n493#1:2438\n555#1:2444\n559#1:2445\n462#1:2433,5\n529#1:2439,5\n623#1:2446\n650#1:2448\n688#1:2450\n627#1:2452\n655#1:2454\n623#1:2447\n650#1:2449\n688#1:2451\n627#1:2453\n655#1:2455\n*E\n"})
    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        private final boolean getCanBeReused(hqg hqgVar) {
            return hqgVar.getThreadId$runtime_release() == he.currentThreadId();
        }

        @o1d
        public static /* synthetic */ void getCurrentThreadSnapshot$annotations() {
        }

        public static /* synthetic */ void getPreexistingSnapshotId$annotations() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Object observe$default(a aVar, gm6 gm6Var, gm6 gm6Var2, dm6 dm6Var, int i, Object obj) {
            if ((i & 1) != 0) {
                gm6Var = null;
            }
            if ((i & 2) != 0) {
                gm6Var2 = null;
            }
            return aVar.observe(gm6Var, gm6Var2, dm6Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void registerApplyObserver$lambda$6(wm6 wm6Var) {
            synchronized (x6f.getLock()) {
                x6f.i = d92.minus(x6f.i, wm6Var);
                u1h u1hVar = u1h.a;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void registerGlobalWriteObserver$lambda$9(gm6 gm6Var) {
            synchronized (x6f.getLock()) {
                x6f.j = d92.minus(x6f.j, gm6Var);
                u1h u1hVar = u1h.a;
            }
            x6f.advanceGlobalSnapshot();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ gqa takeMutableSnapshot$default(a aVar, gm6 gm6Var, gm6 gm6Var2, int i, Object obj) {
            if ((i & 1) != 0) {
                gm6Var = null;
            }
            if ((i & 2) != 0) {
                gm6Var2 = null;
            }
            return aVar.takeMutableSnapshot(gm6Var, gm6Var2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ j6f takeSnapshot$default(a aVar, gm6 gm6Var, int i, Object obj) {
            if ((i & 1) != 0) {
                gm6Var = null;
            }
            return aVar.takeSnapshot(gm6Var);
        }

        @dza
        @o1d
        public final j6f createNonObservableSnapshot() {
            return x6f.a((j6f) x6f.c.get(), null, false, 6, null);
        }

        @dza
        public final j6f getCurrent() {
            return x6f.currentSnapshot();
        }

        @k1b
        public final j6f getCurrentThreadSnapshot() {
            return (j6f) x6f.c.get();
        }

        public final <T> T global(@dza dm6<? extends T> dm6Var) {
            j6f j6fVarRemoveCurrent = removeCurrent();
            T tInvoke = dm6Var.invoke();
            j6f.e.restoreCurrent(j6fVarRemoveCurrent);
            return tInvoke;
        }

        public final boolean isApplyObserverNotificationPending() {
            return x6f.m.get() > 0;
        }

        public final boolean isInSnapshot() {
            return x6f.c.get() != null;
        }

        @dza
        @o1d
        public final j6f makeCurrentNonObservable(@k1b j6f j6fVar) {
            if (j6fVar instanceof hqg) {
                hqg hqgVar = (hqg) j6fVar;
                if (hqgVar.getThreadId$runtime_release() == he.currentThreadId()) {
                    hqgVar.setReadObserver(null);
                    return j6fVar;
                }
            }
            if (j6fVar instanceof iqg) {
                iqg iqgVar = (iqg) j6fVar;
                if (iqgVar.getThreadId$runtime_release() == he.currentThreadId()) {
                    iqgVar.setReadObserver(null);
                    return j6fVar;
                }
            }
            j6f j6fVarA = x6f.a(j6fVar, null, false, 6, null);
            j6fVarA.makeCurrent();
            return j6fVarA;
        }

        public final void notifyObjectsInitialized() {
            x6f.currentSnapshot().notifyObjectsInitialized$runtime_release();
        }

        public final <T> T observe(@k1b gm6<Object, u1h> gm6Var, @k1b gm6<Object, u1h> gm6Var2, @dza dm6<? extends T> dm6Var) {
            j6f hqgVar;
            if (gm6Var == null && gm6Var2 == null) {
                return dm6Var.invoke();
            }
            j6f j6fVar = (j6f) x6f.c.get();
            if (j6fVar instanceof hqg) {
                hqg hqgVar2 = (hqg) j6fVar;
                if (hqgVar2.getThreadId$runtime_release() == he.currentThreadId()) {
                    gm6<Object, u1h> readObserver$runtime_release = hqgVar2.getReadObserver();
                    gm6<Object, u1h> writeObserver$runtime_release = hqgVar2.getWriteObserver$runtime_release();
                    try {
                        ((hqg) j6fVar).setReadObserver(x6f.b(gm6Var, readObserver$runtime_release, false, 4, null));
                        ((hqg) j6fVar).setWriteObserver(x6f.mergedWriteObserver(gm6Var2, writeObserver$runtime_release));
                        return dm6Var.invoke();
                    } finally {
                        hqgVar2.setReadObserver(readObserver$runtime_release);
                        hqgVar2.setWriteObserver(writeObserver$runtime_release);
                    }
                }
            }
            if (j6fVar == null || (j6fVar instanceof gqa)) {
                hqgVar = new hqg(j6fVar instanceof gqa ? (gqa) j6fVar : null, gm6Var, gm6Var2, true, false);
            } else {
                if (gm6Var == null) {
                    return dm6Var.invoke();
                }
                hqgVar = j6fVar.takeNestedSnapshot(gm6Var);
            }
            try {
                j6f j6fVarMakeCurrent = hqgVar.makeCurrent();
                try {
                    T tInvoke = dm6Var.invoke();
                    hqgVar.restoreCurrent(j6fVarMakeCurrent);
                    hqgVar.dispose();
                    return tInvoke;
                } catch (Throwable th) {
                    hqgVar.restoreCurrent(j6fVarMakeCurrent);
                    throw th;
                }
            } catch (Throwable th2) {
                hqgVar.dispose();
                throw th2;
            }
        }

        @nx7
        public final int openSnapshotCount() {
            return d92.toList(x6f.e).size();
        }

        @dza
        public final ygb registerApplyObserver(@dza final wm6<? super Set<? extends Object>, ? super j6f, u1h> wm6Var) {
            x6f.advanceGlobalSnapshot(x6f.a);
            synchronized (x6f.getLock()) {
                x6f.i = d92.plus((Collection<? extends wm6<? super Set<? extends Object>, ? super j6f, u1h>>) x6f.i, wm6Var);
                u1h u1hVar = u1h.a;
            }
            return new ygb() { // from class: h6f
                @Override // defpackage.ygb
                public final void dispose() {
                    j6f.a.registerApplyObserver$lambda$6(wm6Var);
                }
            };
        }

        @dza
        public final ygb registerGlobalWriteObserver(@dza final gm6<Object, u1h> gm6Var) {
            synchronized (x6f.getLock()) {
                x6f.j = d92.plus((Collection<? extends gm6<Object, u1h>>) x6f.j, gm6Var);
                u1h u1hVar = u1h.a;
            }
            x6f.advanceGlobalSnapshot();
            return new ygb() { // from class: i6f
                @Override // defpackage.ygb
                public final void dispose() {
                    j6f.a.registerGlobalWriteObserver$lambda$9(gm6Var);
                }
            };
        }

        @k1b
        @o1d
        public final j6f removeCurrent() {
            j6f j6fVar = (j6f) x6f.c.get();
            if (j6fVar != null) {
                x6f.c.set(null);
            }
            return j6fVar;
        }

        @o1d
        public final void restoreCurrent(@k1b j6f j6fVar) {
            if (j6fVar != null) {
                x6f.c.set(j6fVar);
            }
        }

        @o1d
        public final void restoreNonObservable(@k1b j6f j6fVar, @dza j6f j6fVar2, @k1b gm6<Object, u1h> gm6Var) {
            if (j6fVar != j6fVar2) {
                j6fVar2.restoreCurrent(j6fVar);
                j6fVar2.dispose();
            } else if (j6fVar instanceof hqg) {
                ((hqg) j6fVar).setReadObserver(gm6Var);
            } else {
                if (j6fVar instanceof iqg) {
                    ((iqg) j6fVar).setReadObserver(gm6Var);
                    return;
                }
                throw new IllegalStateException(("Non-transparent snapshot was reused: " + j6fVar).toString());
            }
        }

        public final void sendApplyNotifications() {
            boolean z;
            synchronized (x6f.getLock()) {
                eqa<qff> modified$runtime_release = ((fv6) x6f.k.get()).getModified$runtime_release();
                z = false;
                if (modified$runtime_release != null && modified$runtime_release.isNotEmpty()) {
                    z = true;
                }
            }
            if (z) {
                x6f.advanceGlobalSnapshot();
            }
        }

        @dza
        public final gqa takeMutableSnapshot(@k1b gm6<Object, u1h> gm6Var, @k1b gm6<Object, u1h> gm6Var2) {
            gqa gqaVarTakeNestedMutableSnapshot;
            j6f j6fVarCurrentSnapshot = x6f.currentSnapshot();
            gqa gqaVar = j6fVarCurrentSnapshot instanceof gqa ? (gqa) j6fVarCurrentSnapshot : null;
            if (gqaVar == null || (gqaVarTakeNestedMutableSnapshot = gqaVar.takeNestedMutableSnapshot(gm6Var, gm6Var2)) == null) {
                throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
            }
            return gqaVarTakeNestedMutableSnapshot;
        }

        @dza
        public final j6f takeSnapshot(@k1b gm6<Object, u1h> gm6Var) {
            return x6f.currentSnapshot().takeNestedSnapshot(gm6Var);
        }

        public final <R> R withMutableSnapshot(@dza dm6<? extends R> dm6Var) {
            gqa gqaVarTakeMutableSnapshot$default = takeMutableSnapshot$default(this, null, null, 3, null);
            try {
                j6f j6fVarMakeCurrent = gqaVarTakeMutableSnapshot$default.makeCurrent();
                try {
                    R rInvoke = dm6Var.invoke();
                    wp7.finallyStart(1);
                    gqaVarTakeMutableSnapshot$default.restoreCurrent(j6fVarMakeCurrent);
                    wp7.finallyEnd(1);
                    gqaVarTakeMutableSnapshot$default.apply().check();
                    wp7.finallyStart(1);
                    gqaVarTakeMutableSnapshot$default.dispose();
                    return rInvoke;
                } finally {
                    wp7.finallyStart(1);
                    gqaVarTakeMutableSnapshot$default.restoreCurrent(j6fVarMakeCurrent);
                    wp7.finallyEnd(1);
                }
            } catch (Throwable th) {
                wp7.finallyStart(1);
                gqaVarTakeMutableSnapshot$default.dispose();
                wp7.finallyEnd(1);
                throw th;
            }
        }

        public final <T> T withoutReadObservation(@dza dm6<? extends T> dm6Var) {
            j6f currentThreadSnapshot = getCurrentThreadSnapshot();
            gm6<Object, u1h> readObserver = currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null;
            j6f j6fVarMakeCurrentNonObservable = makeCurrentNonObservable(currentThreadSnapshot);
            try {
                return dm6Var.invoke();
            } finally {
                wp7.finallyStart(1);
                restoreNonObservable(currentThreadSnapshot, j6fVarMakeCurrentNonObservable, readObserver);
                wp7.finallyEnd(1);
            }
        }

        private a() {
        }

        private final boolean getCanBeReused(iqg iqgVar) {
            return iqgVar.getThreadId$runtime_release() == he.currentThreadId();
        }
    }

    public /* synthetic */ j6f(int i, t6f t6fVar, oo3 oo3Var) {
        this(i, t6fVar);
    }

    private static /* synthetic */ void getPinningTrackingHandle$annotations() {
    }

    @o1d
    public static /* synthetic */ void getReadObserver$annotations() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ j6f takeNestedSnapshot$default(j6f j6fVar, gm6 gm6Var, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: takeNestedSnapshot");
        }
        if ((i & 1) != 0) {
            gm6Var = null;
        }
        return j6fVar.takeNestedSnapshot(gm6Var);
    }

    public final void closeAndReleasePinning$runtime_release() {
        synchronized (x6f.getLock()) {
            closeLocked$runtime_release();
            releasePinnedSnapshotsForCloseLocked$runtime_release();
            u1h u1hVar = u1h.a;
        }
    }

    public void closeLocked$runtime_release() {
        x6f.e = x6f.e.clear(getId());
    }

    public void dispose() {
        this.c = true;
        synchronized (x6f.getLock()) {
            releasePinnedSnapshotLocked$runtime_release();
            u1h u1hVar = u1h.a;
        }
    }

    public final <T> T enter(@dza dm6<? extends T> dm6Var) {
        j6f j6fVarMakeCurrent = makeCurrent();
        try {
            return dm6Var.invoke();
        } finally {
            wp7.finallyStart(1);
            restoreCurrent(j6fVarMakeCurrent);
            wp7.finallyEnd(1);
        }
    }

    public final boolean getDisposed$runtime_release() {
        return this.c;
    }

    public int getId() {
        return this.b;
    }

    @dza
    public t6f getInvalid$runtime_release() {
        return this.a;
    }

    @k1b
    public abstract eqa<qff> getModified$runtime_release();

    @k1b
    public abstract gm6<Object, u1h> getReadObserver();

    public abstract boolean getReadOnly();

    @dza
    public abstract j6f getRoot();

    public int getWriteCount$runtime_release() {
        return 0;
    }

    @k1b
    public abstract gm6<Object, u1h> getWriteObserver$runtime_release();

    public abstract boolean hasPendingChanges();

    public final boolean isPinned$runtime_release() {
        return this.d >= 0;
    }

    @k1b
    @o1d
    public j6f makeCurrent() {
        j6f j6fVar = (j6f) x6f.c.get();
        x6f.c.set(this);
        return j6fVar;
    }

    /* JADX INFO: renamed from: nestedActivated$runtime_release */
    public abstract void mo1907nestedActivated$runtime_release(@dza j6f j6fVar);

    /* JADX INFO: renamed from: nestedDeactivated$runtime_release */
    public abstract void mo1908nestedDeactivated$runtime_release(@dza j6f j6fVar);

    public abstract void notifyObjectsInitialized$runtime_release();

    /* JADX INFO: renamed from: recordModified$runtime_release */
    public abstract void mo3479recordModified$runtime_release(@dza qff qffVar);

    public final void releasePinnedSnapshotLocked$runtime_release() {
        int i = this.d;
        if (i >= 0) {
            x6f.releasePinningLocked(i);
            this.d = -1;
        }
    }

    public void releasePinnedSnapshotsForCloseLocked$runtime_release() {
        releasePinnedSnapshotLocked$runtime_release();
    }

    @o1d
    public void restoreCurrent(@k1b j6f j6fVar) {
        x6f.c.set(j6fVar);
    }

    public final void setDisposed$runtime_release(boolean z) {
        this.c = z;
    }

    public void setId$runtime_release(int i) {
        this.b = i;
    }

    public void setInvalid$runtime_release(@dza t6f t6fVar) {
        this.a = t6fVar;
    }

    public void setWriteCount$runtime_release(int i) {
        throw new IllegalStateException("Updating write count is not supported for this snapshot");
    }

    @dza
    public abstract j6f takeNestedSnapshot(@k1b gm6<Object, u1h> gm6Var);

    public final int takeoverPinnedSnapshot$runtime_release() {
        int i = this.d;
        this.d = -1;
        return i;
    }

    @k1b
    @m55
    public final j6f unsafeEnter() {
        return makeCurrent();
    }

    @m55
    public final void unsafeLeave(@k1b j6f j6fVar) {
        if (!(x6f.c.get() == this)) {
            gqc.throwIllegalStateException("Cannot leave snapshot; " + this + " is not the current snapshot");
        }
        restoreCurrent(j6fVar);
    }

    public final void validateNotDisposed$runtime_release() {
        if (this.c) {
            gqc.throwIllegalArgumentException("Cannot use a disposed snapshot");
        }
    }

    private j6f(int i, t6f t6fVar) {
        this.a = t6fVar;
        this.b = i;
        this.d = i != 0 ? x6f.trackPinning(i, getInvalid$runtime_release()) : -1;
    }
}
