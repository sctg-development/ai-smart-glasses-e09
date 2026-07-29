package androidx.compose.runtime;

import defpackage.ah8;
import defpackage.ddf;
import defpackage.dza;
import defpackage.eoa;
import defpackage.g7f;
import defpackage.gm6;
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
@p9f({"SMAP\nSnapshotDoubleState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotDoubleState.kt\nandroidx/compose/runtime/SnapshotMutableDoubleStateImpl\n+ 2 Snapshot.kt\nandroidx/compose/runtime/snapshots/SnapshotKt\n+ 3 FloatingPointEquality.android.kt\nandroidx/compose/runtime/internal/FloatingPointEquality_androidKt\n+ 4 ActualJvm.jvm.kt\nandroidx/compose/runtime/ActualJvm_jvmKt\n*L\n1#1,193:1\n2420#2:194\n2341#2,2:200\n1843#2:202\n2343#2,5:204\n2420#2:214\n49#3,5:195\n49#3,5:209\n89#4:203\n*S KotlinDebug\n*F\n+ 1 SnapshotDoubleState.kt\nandroidx/compose/runtime/SnapshotMutableDoubleStateImpl\n*L\n146#1:194\n148#1:200,2\n148#1:202\n148#1:204,5\n179#1:214\n147#1:195,5\n172#1:209,5\n148#1:203\n*E\n"})
@ddf(parameters = 1)
public class a extends rff implements eoa, g7f<Double> {
    public static final int d = 0;

    @dza
    public C0095a c;

    /* JADX INFO: renamed from: androidx.compose.runtime.a$a, reason: collision with other inner class name */
    public static final class C0095a extends sff {
        public double d;

        public C0095a(double d) {
            this.d = d;
        }

        @Override // defpackage.sff
        public void assign(@dza sff sffVar) {
            t08.checkNotNull(sffVar, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableDoubleStateImpl.DoubleStateStateRecord");
            this.d = ((C0095a) sffVar).d;
        }

        @Override // defpackage.sff
        @dza
        public sff create() {
            return new C0095a(this.d);
        }

        public final double getValue() {
            return this.d;
        }

        public final void setValue(double d) {
            this.d = d;
        }
    }

    public static final class b extends ah8 implements gm6<Double, u1h> {
        public b() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(Double d) {
            invoke(d.doubleValue());
            return u1h.a;
        }

        public final void invoke(double d) {
            a.this.setDoubleValue(d);
        }
    }

    public a(double d2) {
        C0095a c0095a = new C0095a(d2);
        if (j6f.e.isInSnapshot()) {
            C0095a c0095a2 = new C0095a(d2);
            c0095a2.setSnapshotId$runtime_release(1);
            c0095a.setNext$runtime_release(c0095a2);
        }
        this.c = c0095a;
    }

    @Override // defpackage.jqa
    @dza
    public gm6<Double, u1h> component2() {
        return new b();
    }

    @Override // defpackage.eoa, defpackage.pd4
    public double getDoubleValue() {
        return ((C0095a) x6f.readable(this.c, this)).getValue();
    }

    @Override // defpackage.qff
    @dza
    public sff getFirstStateRecord() {
        return this.c;
    }

    @Override // defpackage.g7f
    @dza
    public h7f<Double> getPolicy() {
        return j7f.structuralEqualityPolicy();
    }

    @Override // defpackage.qff
    @k1b
    public sff mergeRecords(@dza sff sffVar, @dza sff sffVar2, @dza sff sffVar3) {
        t08.checkNotNull(sffVar2, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableDoubleStateImpl.DoubleStateStateRecord");
        t08.checkNotNull(sffVar3, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableDoubleStateImpl.DoubleStateStateRecord");
        if (((C0095a) sffVar2).getValue() == ((C0095a) sffVar3).getValue()) {
            return sffVar2;
        }
        return null;
    }

    @Override // defpackage.qff
    public void prependStateRecord(@dza sff sffVar) {
        t08.checkNotNull(sffVar, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableDoubleStateImpl.DoubleStateStateRecord");
        this.c = (C0095a) sffVar;
    }

    @Override // defpackage.eoa
    public void setDoubleValue(double d2) {
        j6f current;
        C0095a c0095a = (C0095a) x6f.current(this.c);
        if (c0095a.getValue() == d2) {
            return;
        }
        C0095a c0095a2 = this.c;
        x6f.getSnapshotInitializer();
        synchronized (x6f.getLock()) {
            current = j6f.e.getCurrent();
            ((C0095a) x6f.overwritableRecord(c0095a2, this, current, c0095a)).setValue(d2);
            u1h u1hVar = u1h.a;
        }
        x6f.notifyWrite(current, this);
    }

    @dza
    public String toString() {
        return "MutableDoubleState(value=" + ((C0095a) x6f.current(this.c)).getValue() + ")@" + hashCode();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // defpackage.jqa
    @dza
    public Double component1() {
        return Double.valueOf(getDoubleValue());
    }
}
