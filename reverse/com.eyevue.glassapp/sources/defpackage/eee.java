package defpackage;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nSelectionRegistrarImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionRegistrarImpl.kt\nandroidx/compose/foundation/text/selection/SelectionRegistrarImpl\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,230:1\n81#2:231\n107#2,2:232\n*S KotlinDebug\n*F\n+ 1 SelectionRegistrarImpl.kt\nandroidx/compose/foundation/text/selection/SelectionRegistrarImpl\n*L\n115#1:231\n115#1:232,2\n*E\n"})
public final class eee implements cee {

    @dza
    public static final c o = new c(null);
    public static final int p = 8;

    @dza
    public static final o3e<eee, Long> q = p3e.Saver(a.a, b.a);
    public boolean c;

    @dza
    public final List<bde> d;

    @dza
    public final epa<bde> e;

    @dza
    public AtomicLong f;

    @k1b
    public gm6<? super Long, u1h> g;

    @k1b
    public en6<? super Boolean, ? super ri8, ? super kib, ? super lde, u1h> h;

    @k1b
    public wm6<? super Boolean, ? super Long, u1h> i;

    @k1b
    public kn6<? super Boolean, ? super ri8, ? super kib, ? super kib, ? super Boolean, ? super lde, Boolean> j;

    @k1b
    public dm6<u1h> k;

    @k1b
    public gm6<? super Long, u1h> l;

    @k1b
    public gm6<? super Long, u1h> m;

    @dza
    public final jqa n;

    public static final class a extends ah8 implements wm6<q3e, eee, Long> {
        public static final a a = new a();

        public a() {
            super(2);
        }

        @Override // defpackage.wm6
        @k1b
        public final Long invoke(@dza q3e q3eVar, @dza eee eeeVar) {
            return Long.valueOf(eeeVar.f.get());
        }
    }

    public static final class b extends ah8 implements gm6<Long, eee> {
        public static final b a = new b();

        public b() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ eee invoke(Long l) {
            return invoke(l.longValue());
        }

        @k1b
        public final eee invoke(long j) {
            return new eee(j, null);
        }
    }

    public static final class c {
        public /* synthetic */ c(oo3 oo3Var) {
            this();
        }

        @dza
        public final o3e<eee, Long> getSaver() {
            return eee.q;
        }

        private c() {
        }
    }

    public static final class d extends ah8 implements wm6<bde, bde, Integer> {
        public final /* synthetic */ ri8 a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(ri8 ri8Var) {
            super(2);
            this.a = ri8Var;
        }

        @Override // defpackage.wm6
        @dza
        public final Integer invoke(@dza bde bdeVar, @dza bde bdeVar2) {
            ri8 layoutCoordinates = bdeVar.getLayoutCoordinates();
            ri8 layoutCoordinates2 = bdeVar2.getLayoutCoordinates();
            long jMo1627localPositionOfR5De75A = layoutCoordinates != null ? this.a.mo1627localPositionOfR5De75A(layoutCoordinates, kib.b.m2915getZeroF1C5BW0()) : kib.b.m2915getZeroF1C5BW0();
            long jMo1627localPositionOfR5De75A2 = layoutCoordinates2 != null ? this.a.mo1627localPositionOfR5De75A(layoutCoordinates2, kib.b.m2915getZeroF1C5BW0()) : kib.b.m2915getZeroF1C5BW0();
            return Integer.valueOf(kib.m2900getYimpl(jMo1627localPositionOfR5De75A) == kib.m2900getYimpl(jMo1627localPositionOfR5De75A2) ? wd2.compareValues(Float.valueOf(kib.m2899getXimpl(jMo1627localPositionOfR5De75A)), Float.valueOf(kib.m2899getXimpl(jMo1627localPositionOfR5De75A2))) : wd2.compareValues(Float.valueOf(kib.m2900getYimpl(jMo1627localPositionOfR5De75A)), Float.valueOf(kib.m2900getYimpl(jMo1627localPositionOfR5De75A2))));
        }
    }

    public /* synthetic */ eee(long j, oo3 oo3Var) {
        this(j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int sort$lambda$2(wm6 wm6Var, Object obj, Object obj2) {
        return ((Number) wm6Var.invoke(obj, obj2)).intValue();
    }

    @k1b
    public final gm6<Long, u1h> getAfterSelectableUnsubscribe$foundation_release() {
        return this.m;
    }

    @k1b
    public final gm6<Long, u1h> getOnPositionChangeCallback$foundation_release() {
        return this.g;
    }

    @k1b
    public final gm6<Long, u1h> getOnSelectableChangeCallback$foundation_release() {
        return this.l;
    }

    @k1b
    public final kn6<Boolean, ri8, kib, kib, Boolean, lde, Boolean> getOnSelectionUpdateCallback$foundation_release() {
        return this.j;
    }

    @k1b
    public final dm6<u1h> getOnSelectionUpdateEndCallback$foundation_release() {
        return this.k;
    }

    @k1b
    public final wm6<Boolean, Long, u1h> getOnSelectionUpdateSelectAll$foundation_release() {
        return this.i;
    }

    @k1b
    public final en6<Boolean, ri8, kib, lde, u1h> getOnSelectionUpdateStartCallback$foundation_release() {
        return this.h;
    }

    @dza
    public final f89<bde> getSelectableMap$foundation_release() {
        return this.e;
    }

    @dza
    public final List<bde> getSelectables$foundation_release() {
        return this.d;
    }

    public final boolean getSorted$foundation_release() {
        return this.c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.cee
    @dza
    public f89<fde> getSubselections() {
        return (f89) this.n.getValue();
    }

    @Override // defpackage.cee
    public long nextSelectableId() {
        long andIncrement = this.f.getAndIncrement();
        while (andIncrement == 0) {
            andIncrement = this.f.getAndIncrement();
        }
        return andIncrement;
    }

    @Override // defpackage.cee
    public void notifyPositionChange(long j) {
        this.c = false;
        gm6<? super Long, u1h> gm6Var = this.g;
        if (gm6Var != null) {
            gm6Var.invoke(Long.valueOf(j));
        }
    }

    @Override // defpackage.cee
    public void notifySelectableChange(long j) {
        gm6<? super Long, u1h> gm6Var = this.l;
        if (gm6Var != null) {
            gm6Var.invoke(Long.valueOf(j));
        }
    }

    @Override // defpackage.cee
    /* JADX INFO: renamed from: notifySelectionUpdate-njBpvok */
    public boolean mo1021notifySelectionUpdatenjBpvok(@dza ri8 ri8Var, long j, long j2, boolean z, @dza lde ldeVar, boolean z2) {
        kn6<? super Boolean, ? super ri8, ? super kib, ? super kib, ? super Boolean, ? super lde, Boolean> kn6Var = this.j;
        if (kn6Var != null) {
            return kn6Var.invoke(Boolean.valueOf(z2), ri8Var, kib.m2888boximpl(j), kib.m2888boximpl(j2), Boolean.valueOf(z), ldeVar).booleanValue();
        }
        return true;
    }

    @Override // defpackage.cee
    public void notifySelectionUpdateEnd() {
        dm6<u1h> dm6Var = this.k;
        if (dm6Var != null) {
            dm6Var.invoke();
        }
    }

    @Override // defpackage.cee
    public void notifySelectionUpdateSelectAll(long j, boolean z) {
        wm6<? super Boolean, ? super Long, u1h> wm6Var = this.i;
        if (wm6Var != null) {
            wm6Var.invoke(Boolean.valueOf(z), Long.valueOf(j));
        }
    }

    @Override // defpackage.cee
    /* JADX INFO: renamed from: notifySelectionUpdateStart-ubNVwUQ */
    public void mo1022notifySelectionUpdateStartubNVwUQ(@dza ri8 ri8Var, long j, @dza lde ldeVar, boolean z) {
        en6<? super Boolean, ? super ri8, ? super kib, ? super lde, u1h> en6Var = this.h;
        if (en6Var != null) {
            en6Var.invoke(Boolean.valueOf(z), ri8Var, kib.m2888boximpl(j), ldeVar);
        }
    }

    public final void setAfterSelectableUnsubscribe$foundation_release(@k1b gm6<? super Long, u1h> gm6Var) {
        this.m = gm6Var;
    }

    public final void setOnPositionChangeCallback$foundation_release(@k1b gm6<? super Long, u1h> gm6Var) {
        this.g = gm6Var;
    }

    public final void setOnSelectableChangeCallback$foundation_release(@k1b gm6<? super Long, u1h> gm6Var) {
        this.l = gm6Var;
    }

    public final void setOnSelectionUpdateCallback$foundation_release(@k1b kn6<? super Boolean, ? super ri8, ? super kib, ? super kib, ? super Boolean, ? super lde, Boolean> kn6Var) {
        this.j = kn6Var;
    }

    public final void setOnSelectionUpdateEndCallback$foundation_release(@k1b dm6<u1h> dm6Var) {
        this.k = dm6Var;
    }

    public final void setOnSelectionUpdateSelectAll$foundation_release(@k1b wm6<? super Boolean, ? super Long, u1h> wm6Var) {
        this.i = wm6Var;
    }

    public final void setOnSelectionUpdateStartCallback$foundation_release(@k1b en6<? super Boolean, ? super ri8, ? super kib, ? super lde, u1h> en6Var) {
        this.h = en6Var;
    }

    public final void setSorted$foundation_release(boolean z) {
        this.c = z;
    }

    public void setSubselections(@dza f89<fde> f89Var) {
        this.n.setValue(f89Var);
    }

    @dza
    public final List<bde> sort(@dza ri8 ri8Var) {
        if (!this.c) {
            List<bde> list = this.d;
            final d dVar = new d(ri8Var);
            x82.sortWith(list, new Comparator() { // from class: dee
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return eee.sort$lambda$2(dVar, obj, obj2);
                }
            });
            this.c = true;
        }
        return getSelectables$foundation_release();
    }

    @Override // defpackage.cee
    @dza
    public bde subscribe(@dza bde bdeVar) {
        if (bdeVar.getSelectableId() == 0) {
            throw new IllegalArgumentException(("The selectable contains an invalid id: " + bdeVar.getSelectableId()).toString());
        }
        if (!this.e.containsKey(bdeVar.getSelectableId())) {
            this.e.set(bdeVar.getSelectableId(), bdeVar);
            this.d.add(bdeVar);
            this.c = false;
            return bdeVar;
        }
        throw new IllegalArgumentException(("Another selectable with the id: " + bdeVar + ".selectableId has already subscribed.").toString());
    }

    @Override // defpackage.cee
    public void unsubscribe(@dza bde bdeVar) {
        if (this.e.containsKey(bdeVar.getSelectableId())) {
            this.d.remove(bdeVar);
            this.e.remove(bdeVar.getSelectableId());
            gm6<? super Long, u1h> gm6Var = this.m;
            if (gm6Var != null) {
                gm6Var.invoke(Long.valueOf(bdeVar.getSelectableId()));
            }
        }
    }

    private eee(long j) {
        this.d = new ArrayList();
        this.e = g89.mutableLongObjectMapOf();
        this.f = new AtomicLong(j);
        this.n = o7f.mutableStateOf$default(g89.emptyLongObjectMap(), null, 2, null);
    }

    public eee() {
        this(1L);
    }
}
