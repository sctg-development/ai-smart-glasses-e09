package androidx.compose.runtime;

import defpackage.ah8;
import defpackage.ddf;
import defpackage.dza;
import defpackage.fb8;
import defpackage.g7f;
import defpackage.gm6;
import defpackage.h7f;
import defpackage.j6f;
import defpackage.k1b;
import defpackage.p9f;
import defpackage.rff;
import defpackage.sff;
import defpackage.t08;
import defpackage.u1h;
import defpackage.x6f;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nSnapshotState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotState.kt\nandroidx/compose/runtime/SnapshotMutableStateImpl\n+ 2 Snapshot.kt\nandroidx/compose/runtime/snapshots/SnapshotKt\n+ 3 ActualJvm.jvm.kt\nandroidx/compose/runtime/ActualJvm_jvmKt\n*L\n1#1,313:1\n2420#2:314\n2341#2,2:315\n1843#2:317\n2343#2,5:319\n2420#2:324\n2420#2:325\n89#3:318\n*S KotlinDebug\n*F\n+ 1 SnapshotState.kt\nandroidx/compose/runtime/SnapshotMutableStateImpl\n*L\n136#1:314\n138#1:315,2\n138#1:317\n138#1:319,5\n185#1:324\n221#1:325\n138#1:318\n*E\n"})
@ddf(parameters = 2)
public class e<T> extends rff implements g7f<T> {
    public static final int e = 0;

    @dza
    public final h7f<T> c;

    @dza
    public a<T> d;

    public static final class a<T> extends sff {
        public T d;

        public a(T t) {
            this.d = t;
        }

        @Override // defpackage.sff
        public void assign(@dza sff sffVar) {
            t08.checkNotNull(sffVar, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord>");
            this.d = ((a) sffVar).d;
        }

        @Override // defpackage.sff
        @dza
        public sff create() {
            return new a(this.d);
        }

        public final T getValue() {
            return this.d;
        }

        public final void setValue(T t) {
            this.d = t;
        }
    }

    public static final class b extends ah8 implements gm6<T, u1h> {
        public final /* synthetic */ e<T> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(e<T> eVar) {
            super(1);
            this.a = eVar;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(Object obj) {
            invoke2(obj);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(T t) {
            this.a.setValue(t);
        }
    }

    public e(T t, @dza h7f<T> h7fVar) {
        this.c = h7fVar;
        a<T> aVar = new a<>(t);
        if (j6f.e.isInSnapshot()) {
            a aVar2 = new a(t);
            aVar2.setSnapshotId$runtime_release(1);
            aVar.setNext$runtime_release(aVar2);
        }
        this.d = aVar;
    }

    public static /* synthetic */ void getDebuggerDisplayValue$annotations() {
    }

    public static /* synthetic */ void getValue$annotations() {
    }

    @Override // defpackage.jqa
    public T component1() {
        return getValue();
    }

    @Override // defpackage.jqa
    @dza
    public gm6<T, u1h> component2() {
        return new b(this);
    }

    @fb8(name = "getDebuggerDisplayValue")
    public final T getDebuggerDisplayValue() {
        return (T) ((a) x6f.current(this.d)).getValue();
    }

    @Override // defpackage.qff
    @dza
    public sff getFirstStateRecord() {
        return this.d;
    }

    @Override // defpackage.g7f
    @dza
    public h7f<T> getPolicy() {
        return this.c;
    }

    @Override // defpackage.jqa, defpackage.bff
    public T getValue() {
        return (T) ((a) x6f.readable(this.d, this)).getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.qff
    @k1b
    public sff mergeRecords(@dza sff sffVar, @dza sff sffVar2, @dza sff sffVar3) {
        t08.checkNotNull(sffVar, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl>");
        a aVar = (a) sffVar;
        t08.checkNotNull(sffVar2, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl>");
        a aVar2 = (a) sffVar2;
        t08.checkNotNull(sffVar3, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl>");
        a aVar3 = (a) sffVar3;
        if (getPolicy().equivalent(aVar2.getValue(), aVar3.getValue())) {
            return sffVar2;
        }
        Object objMerge = getPolicy().merge(aVar.getValue(), aVar2.getValue(), aVar3.getValue());
        if (objMerge == null) {
            return null;
        }
        sff sffVarCreate = aVar3.create();
        t08.checkNotNull(sffVarCreate, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl.mergeRecords$lambda$4>");
        ((a) sffVarCreate).setValue(objMerge);
        return sffVarCreate;
    }

    @Override // defpackage.qff
    public void prependStateRecord(@dza sff sffVar) {
        t08.checkNotNull(sffVar, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl>");
        this.d = (a) sffVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.jqa
    public void setValue(T t) {
        j6f current;
        a aVar = (a) x6f.current(this.d);
        if (getPolicy().equivalent(aVar.getValue(), t)) {
            return;
        }
        a<T> aVar2 = this.d;
        x6f.getSnapshotInitializer();
        synchronized (x6f.getLock()) {
            current = j6f.e.getCurrent();
            ((a) x6f.overwritableRecord(aVar2, this, current, aVar)).setValue(t);
            u1h u1hVar = u1h.a;
        }
        x6f.notifyWrite(current, this);
    }

    @dza
    public String toString() {
        return "MutableState(value=" + ((a) x6f.current(this.d)).getValue() + ")@" + hashCode();
    }
}
