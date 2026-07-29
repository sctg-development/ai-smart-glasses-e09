package androidx.compose.runtime;

import defpackage.ah8;
import defpackage.ddf;
import defpackage.dza;
import defpackage.fb8;
import defpackage.g7f;
import defpackage.gm6;
import defpackage.h7f;
import defpackage.j6f;
import defpackage.j7f;
import defpackage.k1b;
import defpackage.nx7;
import defpackage.p9f;
import defpackage.rff;
import defpackage.sff;
import defpackage.t08;
import defpackage.u1h;
import defpackage.uoa;
import defpackage.x6f;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nSnapshotIntState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotMutableIntStateImpl\n+ 2 Snapshot.kt\nandroidx/compose/runtime/snapshots/SnapshotKt\n+ 3 ActualJvm.jvm.kt\nandroidx/compose/runtime/ActualJvm_jvmKt\n*L\n1#1,197:1\n2420#2:198\n2341#2,2:199\n1843#2:201\n2343#2,5:203\n2420#2:208\n2420#2:209\n89#3:202\n*S KotlinDebug\n*F\n+ 1 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotMutableIntStateImpl\n*L\n145#1:198\n147#1:199,2\n147#1:201\n147#1:203,5\n178#1:208\n185#1:209\n147#1:202\n*E\n"})
@ddf(parameters = 1)
public class c extends rff implements uoa, g7f<Integer> {
    public static final int d = 0;

    @dza
    public a c;

    public static final class a extends sff {
        public int d;

        public a(int i) {
            this.d = i;
        }

        @Override // defpackage.sff
        public void assign(@dza sff sffVar) {
            t08.checkNotNull(sffVar, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableIntStateImpl.IntStateStateRecord");
            this.d = ((a) sffVar).d;
        }

        @Override // defpackage.sff
        @dza
        public sff create() {
            return new a(this.d);
        }

        public final int getValue() {
            return this.d;
        }

        public final void setValue(int i) {
            this.d = i;
        }
    }

    public static final class b extends ah8 implements gm6<Integer, u1h> {
        public b() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(Integer num) {
            invoke(num.intValue());
            return u1h.a;
        }

        public final void invoke(int i) {
            c.this.setIntValue(i);
        }
    }

    public c(int i) {
        a aVar = new a(i);
        if (j6f.e.isInSnapshot()) {
            a aVar2 = new a(i);
            aVar2.setSnapshotId$runtime_release(1);
            aVar.setNext$runtime_release(aVar2);
        }
        this.c = aVar;
    }

    @nx7
    public static /* synthetic */ void getDebuggerDisplayValue$annotations() {
    }

    @Override // defpackage.jqa
    @dza
    public gm6<Integer, u1h> component2() {
        return new b();
    }

    @fb8(name = "getDebuggerDisplayValue")
    public final int getDebuggerDisplayValue() {
        return ((a) x6f.current(this.c)).getValue();
    }

    @Override // defpackage.qff
    @dza
    public sff getFirstStateRecord() {
        return this.c;
    }

    @Override // defpackage.uoa, defpackage.cv7
    public int getIntValue() {
        return ((a) x6f.readable(this.c, this)).getValue();
    }

    @Override // defpackage.g7f
    @dza
    public h7f<Integer> getPolicy() {
        return j7f.structuralEqualityPolicy();
    }

    @Override // defpackage.qff
    @k1b
    public sff mergeRecords(@dza sff sffVar, @dza sff sffVar2, @dza sff sffVar3) {
        t08.checkNotNull(sffVar2, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableIntStateImpl.IntStateStateRecord");
        t08.checkNotNull(sffVar3, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableIntStateImpl.IntStateStateRecord");
        if (((a) sffVar2).getValue() == ((a) sffVar3).getValue()) {
            return sffVar2;
        }
        return null;
    }

    @Override // defpackage.qff
    public void prependStateRecord(@dza sff sffVar) {
        t08.checkNotNull(sffVar, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableIntStateImpl.IntStateStateRecord");
        this.c = (a) sffVar;
    }

    @Override // defpackage.uoa
    public void setIntValue(int i) {
        j6f current;
        a aVar = (a) x6f.current(this.c);
        if (aVar.getValue() != i) {
            a aVar2 = this.c;
            x6f.getSnapshotInitializer();
            synchronized (x6f.getLock()) {
                current = j6f.e.getCurrent();
                ((a) x6f.overwritableRecord(aVar2, this, current, aVar)).setValue(i);
                u1h u1hVar = u1h.a;
            }
            x6f.notifyWrite(current, this);
        }
    }

    @dza
    public String toString() {
        return "MutableIntState(value=" + ((a) x6f.current(this.c)).getValue() + ")@" + hashCode();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // defpackage.jqa
    @dza
    public Integer component1() {
        return Integer.valueOf(getIntValue());
    }
}
