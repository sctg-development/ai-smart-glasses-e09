package androidx.compose.runtime;

import defpackage.ah8;
import defpackage.ddf;
import defpackage.dza;
import defpackage.g7f;
import defpackage.gm6;
import defpackage.h7f;
import defpackage.j6f;
import defpackage.j7f;
import defpackage.k1b;
import defpackage.loa;
import defpackage.p9f;
import defpackage.rff;
import defpackage.sff;
import defpackage.t08;
import defpackage.u1h;
import defpackage.x6f;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nSnapshotFloatState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotFloatState.kt\nandroidx/compose/runtime/SnapshotMutableFloatStateImpl\n+ 2 Snapshot.kt\nandroidx/compose/runtime/snapshots/SnapshotKt\n+ 3 FloatingPointEquality.android.kt\nandroidx/compose/runtime/internal/FloatingPointEquality_androidKt\n+ 4 ActualJvm.jvm.kt\nandroidx/compose/runtime/ActualJvm_jvmKt\n*L\n1#1,189:1\n2420#2:190\n2341#2,2:196\n1843#2:198\n2343#2,5:200\n2420#2:210\n41#3,5:191\n41#3,5:205\n89#4:199\n*S KotlinDebug\n*F\n+ 1 SnapshotFloatState.kt\nandroidx/compose/runtime/SnapshotMutableFloatStateImpl\n*L\n142#1:190\n144#1:196,2\n144#1:198\n144#1:200,5\n175#1:210\n143#1:191,5\n168#1:205,5\n144#1:199\n*E\n"})
@ddf(parameters = 1)
public class b extends rff implements loa, g7f<Float> {
    public static final int d = 0;

    @dza
    public a c;

    public static final class a extends sff {
        public float d;

        public a(float f) {
            this.d = f;
        }

        @Override // defpackage.sff
        public void assign(@dza sff sffVar) {
            t08.checkNotNull(sffVar, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableFloatStateImpl.FloatStateStateRecord");
            this.d = ((a) sffVar).d;
        }

        @Override // defpackage.sff
        @dza
        public sff create() {
            return new a(this.d);
        }

        public final float getValue() {
            return this.d;
        }

        public final void setValue(float f) {
            this.d = f;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.runtime.b$b, reason: collision with other inner class name */
    public static final class C0096b extends ah8 implements gm6<Float, u1h> {
        public C0096b() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(Float f) {
            invoke(f.floatValue());
            return u1h.a;
        }

        public final void invoke(float f) {
            b.this.setFloatValue(f);
        }
    }

    public b(float f) {
        a aVar = new a(f);
        if (j6f.e.isInSnapshot()) {
            a aVar2 = new a(f);
            aVar2.setSnapshotId$runtime_release(1);
            aVar.setNext$runtime_release(aVar2);
        }
        this.c = aVar;
    }

    @Override // defpackage.jqa
    @dza
    public gm6<Float, u1h> component2() {
        return new C0096b();
    }

    @Override // defpackage.qff
    @dza
    public sff getFirstStateRecord() {
        return this.c;
    }

    @Override // defpackage.loa, defpackage.pt5
    public float getFloatValue() {
        return ((a) x6f.readable(this.c, this)).getValue();
    }

    @Override // defpackage.g7f
    @dza
    public h7f<Float> getPolicy() {
        return j7f.structuralEqualityPolicy();
    }

    @Override // defpackage.qff
    @k1b
    public sff mergeRecords(@dza sff sffVar, @dza sff sffVar2, @dza sff sffVar3) {
        t08.checkNotNull(sffVar2, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableFloatStateImpl.FloatStateStateRecord");
        t08.checkNotNull(sffVar3, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableFloatStateImpl.FloatStateStateRecord");
        if (((a) sffVar2).getValue() == ((a) sffVar3).getValue()) {
            return sffVar2;
        }
        return null;
    }

    @Override // defpackage.qff
    public void prependStateRecord(@dza sff sffVar) {
        t08.checkNotNull(sffVar, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableFloatStateImpl.FloatStateStateRecord");
        this.c = (a) sffVar;
    }

    @Override // defpackage.loa
    public void setFloatValue(float f) {
        j6f current;
        a aVar = (a) x6f.current(this.c);
        if (aVar.getValue() == f) {
            return;
        }
        a aVar2 = this.c;
        x6f.getSnapshotInitializer();
        synchronized (x6f.getLock()) {
            current = j6f.e.getCurrent();
            ((a) x6f.overwritableRecord(aVar2, this, current, aVar)).setValue(f);
            u1h u1hVar = u1h.a;
        }
        x6f.notifyWrite(current, this);
    }

    @dza
    public String toString() {
        return "MutableFloatState(value=" + ((a) x6f.current(this.c)).getValue() + ")@" + hashCode();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // defpackage.jqa
    @dza
    public Float component1() {
        return Float.valueOf(getFloatValue());
    }
}
