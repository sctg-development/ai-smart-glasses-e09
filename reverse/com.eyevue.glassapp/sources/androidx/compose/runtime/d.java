package androidx.compose.runtime;

import defpackage.ah8;
import defpackage.ddf;
import defpackage.dza;
import defpackage.g7f;
import defpackage.gm6;
import defpackage.gpa;
import defpackage.h7f;
import defpackage.j6f;
import defpackage.j7f;
import defpackage.k1b;
import defpackage.p9f;
import defpackage.rff;
import defpackage.sff;
import defpackage.t08;
import defpackage.u1h;
import defpackage.x6f;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nSnapshotLongState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotLongState.kt\nandroidx/compose/runtime/SnapshotMutableLongStateImpl\n+ 2 Snapshot.kt\nandroidx/compose/runtime/snapshots/SnapshotKt\n+ 3 ActualJvm.jvm.kt\nandroidx/compose/runtime/ActualJvm_jvmKt\n*L\n1#1,189:1\n2420#2:190\n2341#2,2:191\n1843#2:193\n2343#2,5:195\n2420#2:200\n89#3:194\n*S KotlinDebug\n*F\n+ 1 SnapshotLongState.kt\nandroidx/compose/runtime/SnapshotMutableLongStateImpl\n*L\n142#1:190\n144#1:191,2\n144#1:193\n144#1:195,5\n175#1:200\n144#1:194\n*E\n"})
@ddf(parameters = 1)
public class d extends rff implements gpa, g7f<Long> {
    public static final int d = 0;

    @dza
    public a c;

    public static final class a extends sff {
        public long d;

        public a(long j) {
            this.d = j;
        }

        @Override // defpackage.sff
        public void assign(@dza sff sffVar) {
            t08.checkNotNull(sffVar, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableLongStateImpl.LongStateStateRecord");
            this.d = ((a) sffVar).d;
        }

        @Override // defpackage.sff
        @dza
        public sff create() {
            return new a(this.d);
        }

        public final long getValue() {
            return this.d;
        }

        public final void setValue(long j) {
            this.d = j;
        }
    }

    public static final class b extends ah8 implements gm6<Long, u1h> {
        public b() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(Long l) {
            invoke(l.longValue());
            return u1h.a;
        }

        public final void invoke(long j) {
            d.this.setLongValue(j);
        }
    }

    public d(long j) {
        a aVar = new a(j);
        if (j6f.e.isInSnapshot()) {
            a aVar2 = new a(j);
            aVar2.setSnapshotId$runtime_release(1);
            aVar.setNext$runtime_release(aVar2);
        }
        this.c = aVar;
    }

    @Override // defpackage.jqa
    @dza
    public gm6<Long, u1h> component2() {
        return new b();
    }

    @Override // defpackage.qff
    @dza
    public sff getFirstStateRecord() {
        return this.c;
    }

    @Override // defpackage.gpa, defpackage.u89
    public long getLongValue() {
        return ((a) x6f.readable(this.c, this)).getValue();
    }

    @Override // defpackage.g7f
    @dza
    public h7f<Long> getPolicy() {
        return j7f.structuralEqualityPolicy();
    }

    @Override // defpackage.qff
    @k1b
    public sff mergeRecords(@dza sff sffVar, @dza sff sffVar2, @dza sff sffVar3) {
        t08.checkNotNull(sffVar2, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableLongStateImpl.LongStateStateRecord");
        t08.checkNotNull(sffVar3, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableLongStateImpl.LongStateStateRecord");
        if (((a) sffVar2).getValue() == ((a) sffVar3).getValue()) {
            return sffVar2;
        }
        return null;
    }

    @Override // defpackage.qff
    public void prependStateRecord(@dza sff sffVar) {
        t08.checkNotNull(sffVar, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableLongStateImpl.LongStateStateRecord");
        this.c = (a) sffVar;
    }

    @Override // defpackage.gpa
    public void setLongValue(long j) {
        j6f current;
        a aVar = (a) x6f.current(this.c);
        if (aVar.getValue() != j) {
            a aVar2 = this.c;
            x6f.getSnapshotInitializer();
            synchronized (x6f.getLock()) {
                current = j6f.e.getCurrent();
                ((a) x6f.overwritableRecord(aVar2, this, current, aVar)).setValue(j);
                u1h u1hVar = u1h.a;
            }
            x6f.notifyWrite(current, this);
        }
    }

    @dza
    public String toString() {
        return "MutableLongState(value=" + ((a) x6f.current(this.c)).getValue() + ")@" + hashCode();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // defpackage.jqa
    @dza
    public Long component1() {
        return Long.valueOf(getLongValue());
    }
}
