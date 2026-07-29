package defpackage;

import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nSnapshotStateObserver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotStateObserver.kt\nandroidx/compose/runtime/snapshots/SnapshotStateObserver\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 5 Preconditions.kt\nandroidx/compose/runtime/PreconditionsKt\n*L\n1#1,654:1\n185#1,2:659\n187#1,2:672\n191#1,2:707\n193#1,2:724\n191#1,2:726\n193#1,2:743\n185#1,2:745\n187#1,2:758\n1208#2:655\n1187#2,2:656\n1#3:658\n460#4,11:661\n460#4,11:674\n838#4,15:685\n838#4,15:709\n838#4,15:728\n460#4,11:747\n366#4,12:760\n728#4,2:772\n33#5,7:700\n*S KotlinDebug\n*F\n+ 1 SnapshotStateObserver.kt\nandroidx/compose/runtime/snapshots/SnapshotStateObserver\n*L\n69#1:659,2\n69#1:672,2\n292#1:707,2\n292#1:724,2\n303#1:726,2\n303#1:743,2\n336#1:745,2\n336#1:758,2\n177#1:655\n177#1:656,2\n69#1:661,11\n186#1:674,11\n192#1:685,15\n292#1:709,15\n303#1:728,15\n336#1:747,11\n349#1:760,12\n352#1:772,2\n242#1:700,7\n*E\n"})
public final class t7f {
    public static final int k = 8;

    @dza
    public final gm6<dm6<u1h>, u1h> a;
    public boolean c;

    @k1b
    public ygb g;
    public boolean h;

    @k1b
    public a i;

    @dza
    public final AtomicReference<Object> b = new AtomicReference<>(null);

    @dza
    public final wm6<Set<? extends Object>, j6f, u1h> d = new b();

    @dza
    public final gm6<Object, u1h> e = new c();

    @dza
    public final pqa<a> f = new pqa<>(new a[16], 0);
    public long j = -1;

    public static final class b extends ah8 implements wm6<Set<? extends Object>, j6f, u1h> {
        public b() {
            super(2);
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(Set<? extends Object> set, j6f j6fVar) {
            invoke2(set, j6fVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza Set<? extends Object> set, @dza j6f j6fVar) {
            t7f.this.addChanges(set);
            if (t7f.this.drainChanges()) {
                t7f.this.sendNotifications();
            }
        }
    }

    public static final class c extends ah8 implements gm6<Object, u1h> {
        public c() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(Object obj) {
            invoke2(obj);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza Object obj) {
            if (t7f.this.h) {
                return;
            }
            pqa pqaVar = t7f.this.f;
            t7f t7fVar = t7f.this;
            synchronized (pqaVar) {
                a aVar = t7fVar.i;
                t08.checkNotNull(aVar);
                aVar.recordRead(obj);
                u1h u1hVar = u1h.a;
            }
        }
    }

    @p9f({"SMAP\nSnapshotStateObserver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotStateObserver.kt\nandroidx/compose/runtime/snapshots/SnapshotStateObserver$sendNotifications$1\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n*L\n1#1,654:1\n460#2,11:655\n*S KotlinDebug\n*F\n+ 1 SnapshotStateObserver.kt\nandroidx/compose/runtime/snapshots/SnapshotStateObserver$sendNotifications$1\n*L\n88#1:655,11\n*E\n"})
    public static final class d extends ah8 implements dm6<u1h> {
        public d() {
            super(0);
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            do {
                pqa pqaVar = t7f.this.f;
                t7f t7fVar = t7f.this;
                synchronized (pqaVar) {
                    try {
                        if (!t7fVar.c) {
                            t7fVar.c = true;
                            try {
                                pqa pqaVar2 = t7fVar.f;
                                int size = pqaVar2.getSize();
                                if (size > 0) {
                                    Object[] content = pqaVar2.getContent();
                                    int i = 0;
                                    do {
                                        ((a) content[i]).notifyInvalidatedScopes();
                                        i++;
                                    } while (i < size);
                                }
                                t7fVar.c = false;
                            } catch (Throwable th) {
                                t7fVar.c = false;
                                throw th;
                            }
                        }
                        u1h u1hVar = u1h.a;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            } while (t7f.this.drainChanges());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public t7f(@dza gm6<? super dm6<u1h>, u1h> gm6Var) {
        this.a = gm6Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void addChanges(Set<? extends Object> set) {
        Object obj;
        List listPlus;
        do {
            obj = this.b.get();
            if (obj == null) {
                listPlus = set;
            } else if (obj instanceof Set) {
                listPlus = t82.listOf((Object[]) new Set[]{obj, set});
            } else {
                if (!(obj instanceof List)) {
                    report();
                    throw new bg8();
                }
                listPlus = d92.plus((Collection) obj, (Iterable) s82.listOf(set));
            }
        } while (!fra.a(this.b, obj, listPlus));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean drainChanges() {
        boolean z;
        synchronized (this.f) {
            z = this.c;
        }
        if (z) {
            return false;
        }
        boolean z2 = false;
        while (true) {
            Set<? extends Object> setRemoveChanges = removeChanges();
            if (setRemoveChanges == null) {
                return z2;
            }
            synchronized (this.f) {
                try {
                    pqa<a> pqaVar = this.f;
                    int size = pqaVar.getSize();
                    if (size > 0) {
                        a[] content = pqaVar.getContent();
                        int i = 0;
                        do {
                            z2 = content[i].recordInvalidation(setRemoveChanges) || z2;
                            i++;
                        } while (i < size);
                    }
                    u1h u1hVar = u1h.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private final <T> a ensureMap(gm6<? super T, u1h> gm6Var) {
        a aVar;
        pqa<a> pqaVar = this.f;
        int size = pqaVar.getSize();
        if (size <= 0) {
            aVar = null;
            break;
        }
        a[] content = pqaVar.getContent();
        int i = 0;
        while (true) {
            aVar = content[i];
            if (aVar.getOnChanged() == gm6Var) {
                break;
            }
            i++;
            if (i >= size) {
                aVar = null;
                break;
            }
        }
        a aVar2 = aVar;
        if (aVar2 != null) {
            return aVar2;
        }
        t08.checkNotNull(gm6Var, "null cannot be cast to non-null type kotlin.Function1<kotlin.Any, kotlin.Unit>");
        a aVar3 = new a((gm6) kug.beforeCheckcastToFunctionOfArity(gm6Var, 1));
        this.f.add(aVar3);
        return aVar3;
    }

    private final void forEachScopeMap(gm6<? super a, u1h> gm6Var) {
        synchronized (this.f) {
            try {
                pqa<a> pqaVar = this.f;
                int size = pqaVar.getSize();
                if (size > 0) {
                    a[] content = pqaVar.getContent();
                    int i = 0;
                    do {
                        gm6Var.invoke(content[i]);
                        i++;
                    } while (i < size);
                }
                u1h u1hVar = u1h.a;
                wp7.finallyStart(1);
            } finally {
                wp7.finallyStart(1);
                wp7.finallyEnd(1);
            }
        }
    }

    private final Set<Object> removeChanges() {
        Object obj;
        Object objSubList;
        Set<Object> set;
        do {
            obj = this.b.get();
            objSubList = null;
            if (obj == null) {
                return null;
            }
            if (obj instanceof Set) {
                set = (Set) obj;
            } else {
                if (!(obj instanceof List)) {
                    report();
                    throw new bg8();
                }
                List list = (List) obj;
                Set<Object> set2 = (Set) list.get(0);
                if (list.size() == 2) {
                    objSubList = list.get(1);
                } else if (list.size() > 2) {
                    objSubList = list.subList(1, list.size());
                }
                set = set2;
            }
        } while (!fra.a(this.b, obj, objSubList));
        return set;
    }

    private final void removeScopeMapIf(gm6<? super a, Boolean> gm6Var) {
        synchronized (this.f) {
            try {
                pqa<a> pqaVar = this.f;
                int size = pqaVar.getSize();
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    if (gm6Var.invoke(pqaVar.getContent()[i2]).booleanValue()) {
                        i++;
                    } else if (i > 0) {
                        pqaVar.getContent()[i2 - i] = pqaVar.getContent()[i2];
                    }
                }
                int i3 = size - i;
                q70.fill(pqaVar.getContent(), (Object) null, i3, size);
                pqaVar.setSize(i3);
                u1h u1hVar = u1h.a;
                wp7.finallyStart(1);
            } finally {
                wp7.finallyStart(1);
                wp7.finallyEnd(1);
            }
        }
    }

    private final Void report() {
        qm2.composeRuntimeError("Unexpected notification");
        throw new bg8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendNotifications() {
        this.a.invoke(new d());
    }

    public final void clear(@dza Object obj) {
        synchronized (this.f) {
            try {
                pqa<a> pqaVar = this.f;
                int size = pqaVar.getSize();
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    a aVar = pqaVar.getContent()[i2];
                    aVar.clearScopeObservations(obj);
                    if (!aVar.hasScopeObservations()) {
                        i++;
                    } else if (i > 0) {
                        pqaVar.getContent()[i2 - i] = pqaVar.getContent()[i2];
                    }
                }
                int i3 = size - i;
                q70.fill(pqaVar.getContent(), (Object) null, i3, size);
                pqaVar.setSize(i3);
                u1h u1hVar = u1h.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void clearIf(@dza gm6<Object, Boolean> gm6Var) {
        synchronized (this.f) {
            try {
                pqa<a> pqaVar = this.f;
                int size = pqaVar.getSize();
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    a aVar = pqaVar.getContent()[i2];
                    aVar.removeScopeIf(gm6Var);
                    if (!aVar.hasScopeObservations()) {
                        i++;
                    } else if (i > 0) {
                        pqaVar.getContent()[i2 - i] = pqaVar.getContent()[i2];
                    }
                }
                int i3 = size - i;
                q70.fill(pqaVar.getContent(), (Object) null, i3, size);
                pqaVar.setSize(i3);
                u1h u1hVar = u1h.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @c0g
    public final void notifyChanges(@dza Set<? extends Object> set, @dza j6f j6fVar) {
        this.d.invoke(set, j6fVar);
    }

    public final <T> void observeReads(@dza T t, @dza gm6<? super T, u1h> gm6Var, @dza dm6<u1h> dm6Var) {
        a aVarEnsureMap;
        synchronized (this.f) {
            aVarEnsureMap = ensureMap(gm6Var);
        }
        boolean z = this.h;
        a aVar = this.i;
        long j = this.j;
        if (j != -1) {
            if (!(j == he.currentThreadId())) {
                gqc.throwIllegalArgumentException("Detected multithreaded access to SnapshotStateObserver: previousThreadId=" + j + "), currentThread={id=" + he.currentThreadId() + ", name=" + he.currentThreadName() + "}. Note that observation on multiple threads in layout/draw is not supported. Make sure your measure/layout/draw for each Owner (AndroidComposeView) is executed on the same thread.");
            }
        }
        try {
            this.h = false;
            this.i = aVarEnsureMap;
            this.j = Thread.currentThread().getId();
            aVarEnsureMap.observe(t, this.e, dm6Var);
        } finally {
            this.i = aVar;
            this.h = z;
            this.j = j;
        }
    }

    public final void start() {
        this.g = j6f.e.registerApplyObserver(this.d);
    }

    public final void stop() {
        ygb ygbVar = this.g;
        if (ygbVar != null) {
            ygbVar.dispose();
        }
    }

    @qz3(message = "Replace with Snapshot.withoutReadObservation()", replaceWith = @bkd(expression = "Snapshot.withoutReadObservation(block)", imports = {"androidx.compose.runtime.snapshots.Snapshot"}))
    public final void withNoObservations(@dza dm6<u1h> dm6Var) {
        boolean z = this.h;
        this.h = true;
        try {
            dm6Var.invoke();
        } finally {
            this.h = z;
        }
    }

    @p9f({"SMAP\nSnapshotStateObserver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotStateObserver.kt\nandroidx/compose/runtime/snapshots/SnapshotStateObserver$ObservedScopeMap\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 ObjectIntMap.kt\nandroidx/collection/ObjectIntMap\n+ 4 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 5 StateObjectImpl.kt\nandroidx/compose/runtime/snapshots/ReaderKind$Companion\n+ 6 DerivedState.kt\nandroidx/compose/runtime/SnapshotStateKt__DerivedStateKt\n+ 7 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 8 ObjectIntMap.kt\nandroidx/collection/MutableObjectIntMap\n+ 9 ScatterMap.kt\nandroidx/collection/MutableScatterMap\n+ 10 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 11 ScatterSetWrapper.kt\nandroidx/compose/runtime/collection/ScatterSetWrapperKt\n+ 12 ScatterSet.kt\nandroidx/collection/ScatterSet\n+ 13 ScopeMap.kt\nandroidx/compose/runtime/collection/ScopeMap\n+ 14 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,654:1\n1208#2:655\n1187#2,2:656\n415#3,3:658\n373#3,6:661\n383#3,3:668\n386#3,2:672\n419#3:674\n420#3:676\n389#3,6:677\n421#3:683\n373#3,6:695\n383#3,3:702\n386#3,2:706\n389#3,6:712\n401#3,4:719\n373#3,6:723\n383#3,3:730\n386#3,2:734\n406#3,2:736\n389#3,6:738\n408#3:744\n401#3,4:760\n373#3,6:764\n383#3,3:771\n386#3,2:775\n406#3,2:777\n389#3,6:779\n408#3:785\n1810#4:667\n1672#4:671\n1810#4:701\n1672#4:705\n1810#4:729\n1672#4:733\n1810#4:752\n1672#4:756\n1810#4:770\n1672#4:774\n1810#4:810\n1672#4:814\n1810#4:835\n1672#4:839\n1810#4:859\n1672#4:863\n1810#4:904\n1672#4:908\n1810#4:941\n1672#4:945\n1810#4:982\n1672#4:986\n1810#4:1006\n1672#4:1010\n1810#4:1051\n1672#4:1055\n1810#4:1088\n1672#4:1092\n1810#4:1137\n1672#4:1141\n1810#4:1168\n1672#4:1172\n51#5:675\n51#5:684\n51#5:818\n392#6,6:685\n398#6,2:692\n48#7:691\n460#7,11:1110\n843#8:694\n845#8,4:708\n849#8:718\n1047#9:745\n1049#9:759\n1050#9,3:786\n1053#9:795\n363#10,6:746\n373#10,3:753\n376#10,2:757\n379#10,6:789\n48#11,3:796\n53#11:969\n55#11:1109\n267#12,4:799\n237#12,7:803\n248#12,3:811\n251#12,2:815\n272#12:817\n267#12,4:824\n237#12,7:828\n248#12,3:836\n251#12,2:840\n272#12:842\n267#12,4:848\n237#12,7:852\n248#12,3:860\n251#12,2:864\n272#12,2:866\n254#12,6:868\n274#12:874\n273#12:879\n254#12,6:880\n274#12:886\n267#12,4:893\n237#12,7:897\n248#12,3:905\n251#12,2:909\n272#12,2:911\n254#12,6:913\n274#12:919\n267#12,4:930\n237#12,7:934\n248#12,3:942\n251#12,2:946\n272#12,2:948\n254#12,6:950\n274#12:956\n273#12:961\n254#12,6:962\n274#12:968\n267#12,4:971\n237#12,7:975\n248#12,3:983\n251#12,2:987\n272#12:989\n267#12,4:995\n237#12,7:999\n248#12,3:1007\n251#12,2:1011\n272#12,2:1013\n254#12,6:1015\n274#12:1021\n273#12:1026\n254#12,6:1027\n274#12:1033\n267#12,4:1040\n237#12,7:1044\n248#12,3:1052\n251#12,2:1056\n272#12,2:1058\n254#12,6:1060\n274#12:1066\n267#12,4:1077\n237#12,7:1081\n248#12,3:1089\n251#12,2:1093\n272#12,2:1095\n254#12,6:1097\n274#12:1103\n267#12,4:1126\n237#12,7:1130\n248#12,3:1138\n251#12,2:1142\n272#12,2:1144\n254#12,6:1146\n274#12:1152\n267#12,4:1157\n237#12,7:1161\n248#12,3:1169\n251#12,2:1173\n272#12,2:1175\n254#12,6:1177\n274#12:1183\n77#13,5:819\n77#13,5:843\n85#13,4:875\n85#13:887\n77#13,5:888\n85#13,4:920\n88#13:924\n77#13,5:925\n85#13,4:957\n77#13,5:990\n85#13,4:1022\n85#13:1034\n77#13,5:1035\n85#13,4:1067\n88#13:1071\n77#13,5:1072\n85#13,4:1104\n77#13,5:1121\n85#13,4:1153\n1855#14:970\n1856#14:1108\n*S KotlinDebug\n*F\n+ 1 SnapshotStateObserver.kt\nandroidx/compose/runtime/snapshots/SnapshotStateObserver$ObservedScopeMap\n*L\n399#1:655\n399#1:656,2\n471#1:658,3\n471#1:661,6\n471#1:668,3\n471#1:672,2\n471#1:674\n471#1:676\n471#1:677,6\n471#1:683\n514#1:695,6\n514#1:702,3\n514#1:706,2\n514#1:712,6\n528#1:719,4\n528#1:723,6\n528#1:730,3\n528#1:734,2\n528#1:736,2\n528#1:738,6\n528#1:744\n540#1:760,4\n540#1:764,6\n540#1:771,3\n540#1:775,2\n540#1:777,2\n540#1:779,6\n540#1:785\n471#1:667\n471#1:671\n514#1:701\n514#1:705\n528#1:729\n528#1:733\n537#1:752\n537#1:756\n540#1:770\n540#1:774\n581#1:810\n581#1:814\n590#1:835\n590#1:839\n601#1:859\n601#1:863\n601#1:904\n601#1:908\n612#1:941\n612#1:945\n590#1:982\n590#1:986\n601#1:1006\n601#1:1010\n601#1:1051\n601#1:1055\n612#1:1088\n612#1:1092\n632#1:1137\n632#1:1141\n649#1:1168\n649#1:1172\n473#1:675\n481#1:684\n583#1:818\n501#1:685,6\n501#1:692,2\n501#1:691\n619#1:1110,11\n514#1:694\n514#1:708,4\n514#1:718\n537#1:745\n537#1:759\n537#1:786,3\n537#1:795\n537#1:746,6\n537#1:753,3\n537#1:757,2\n537#1:789,6\n581#1:796,3\n581#1:969\n581#1:1109\n581#1:799,4\n581#1:803,7\n581#1:811,3\n581#1:815,2\n581#1:817\n590#1:824,4\n590#1:828,7\n590#1:836,3\n590#1:840,2\n590#1:842\n601#1:848,4\n601#1:852,7\n601#1:860,3\n601#1:864,2\n601#1:866,2\n601#1:868,6\n601#1:874\n590#1:879\n590#1:880,6\n590#1:886\n601#1:893,4\n601#1:897,7\n601#1:905,3\n601#1:909,2\n601#1:911,2\n601#1:913,6\n601#1:919\n612#1:930,4\n612#1:934,7\n612#1:942,3\n612#1:946,2\n612#1:948,2\n612#1:950,6\n612#1:956\n581#1:961\n581#1:962,6\n581#1:968\n590#1:971,4\n590#1:975,7\n590#1:983,3\n590#1:987,2\n590#1:989\n601#1:995,4\n601#1:999,7\n601#1:1007,3\n601#1:1011,2\n601#1:1013,2\n601#1:1015,6\n601#1:1021\n590#1:1026\n590#1:1027,6\n590#1:1033\n601#1:1040,4\n601#1:1044,7\n601#1:1052,3\n601#1:1056,2\n601#1:1058,2\n601#1:1060,6\n601#1:1066\n612#1:1077,4\n612#1:1081,7\n612#1:1089,3\n612#1:1093,2\n612#1:1095,2\n612#1:1097,6\n612#1:1103\n632#1:1126,4\n632#1:1130,7\n632#1:1138,3\n632#1:1142,2\n632#1:1144,2\n632#1:1146,6\n632#1:1152\n649#1:1157,4\n649#1:1161,7\n649#1:1169,3\n649#1:1173,2\n649#1:1175,2\n649#1:1177,6\n649#1:1183\n590#1:819,5\n601#1:843,5\n601#1:875,4\n590#1:887\n601#1:888,5\n601#1:920,4\n590#1:924\n612#1:925,5\n612#1:957,4\n601#1:990,5\n601#1:1022,4\n590#1:1034\n601#1:1035,5\n601#1:1067,4\n590#1:1071\n612#1:1072,5\n612#1:1104,4\n632#1:1121,5\n632#1:1153,4\n581#1:970\n581#1:1108\n*E\n"})
    public static final class a {

        @dza
        public final gm6<Object, u1h> a;

        @k1b
        public Object b;

        @k1b
        public opa<Object> c;
        public int j;
        public int d = -1;

        @dza
        public final e8e<Object, Object> e = new e8e<>();

        @dza
        public final cqa<Object, opa<Object>> f = new cqa<>(0, 1, null);

        @dza
        public final eqa<Object> g = new eqa<>(0, 1, null);

        @dza
        public final pqa<zz3<?>> h = new pqa<>(new zz3[16], 0);

        @dza
        public final a04 i = new C0688a();

        @dza
        public final e8e<Object, zz3<?>> k = new e8e<>();

        @dza
        public final HashMap<zz3<?>, Object> l = new HashMap<>();

        /* JADX INFO: renamed from: t7f$a$a, reason: collision with other inner class name */
        public static final class C0688a implements a04 {
            public C0688a() {
            }

            @Override // defpackage.a04
            public void done(@dza zz3<?> zz3Var) {
                a.this.j--;
            }

            @Override // defpackage.a04
            public void start(@dza zz3<?> zz3Var) {
                a.this.j++;
            }
        }

        public a(@dza gm6<Object, u1h> gm6Var) {
            this.a = gm6Var;
        }

        private final void clearObsoleteStateReads(Object obj) {
            int i = this.d;
            opa<Object> opaVar = this.c;
            if (opaVar == null) {
                return;
            }
            long[] jArr = opaVar.a;
            int length = jArr.length - 2;
            if (length < 0) {
                return;
            }
            int i2 = 0;
            while (true) {
                long j = jArr[i2];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i3 = 8 - ((~(i2 - length)) >>> 31);
                    for (int i4 = 0; i4 < i3; i4++) {
                        if ((255 & j) < 128) {
                            int i5 = (i2 << 3) + i4;
                            Object obj2 = opaVar.b[i5];
                            boolean z = opaVar.c[i5] != i;
                            if (z) {
                                removeObservation(obj, obj2);
                            }
                            if (z) {
                                opaVar.removeValueAt(i5);
                            }
                        }
                        j >>= 8;
                    }
                    if (i3 != 8) {
                        return;
                    }
                }
                if (i2 == length) {
                    return;
                } else {
                    i2++;
                }
            }
        }

        private final void removeObservation(Object obj, Object obj2) {
            this.e.remove(obj2, obj);
            if (!(obj2 instanceof zz3) || this.e.contains(obj2)) {
                return;
            }
            this.k.removeScope(obj2);
            this.l.remove(obj2);
        }

        public final void clear() {
            this.e.clear();
            this.f.clear();
            this.k.clear();
            this.l.clear();
        }

        public final void clearScopeObservations(@dza Object obj) {
            opa<Object> opaVarRemove = this.f.remove(obj);
            if (opaVarRemove == null) {
                return;
            }
            Object[] objArr = opaVarRemove.b;
            int[] iArr = opaVarRemove.c;
            long[] jArr = opaVarRemove.a;
            int length = jArr.length - 2;
            if (length < 0) {
                return;
            }
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            int i4 = (i << 3) + i3;
                            Object obj2 = objArr[i4];
                            int i5 = iArr[i4];
                            removeObservation(obj, obj2);
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        return;
                    }
                }
                if (i == length) {
                    return;
                } else {
                    i++;
                }
            }
        }

        @dza
        public final a04 getDerivedStateObserver() {
            return this.i;
        }

        @dza
        public final gm6<Object, u1h> getOnChanged() {
            return this.a;
        }

        public final boolean hasScopeObservations() {
            return this.f.isNotEmpty();
        }

        /* JADX WARN: Code duplicated, block: B:14:0x0044 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:15:0x0046 A[LOOP:0: B:5:0x0011->B:15:0x0046, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:19:0x0049 A[EDGE_INSN: B:19:0x0049->B:16:0x0049 BREAK  A[LOOP:0: B:5:0x0011->B:15:0x0046], SYNTHETIC] */
        public final void notifyInvalidatedScopes() {
            eqa<Object> eqaVar = this.g;
            gm6<Object, u1h> gm6Var = this.a;
            Object[] objArr = eqaVar.b;
            long[] jArr = eqaVar.a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i = 0;
                while (true) {
                    long j = jArr[i];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i != length) {
                            break;
                            break;
                        }
                        i++;
                    } else {
                        int i2 = 8 - ((~(i - length)) >>> 31);
                        for (int i3 = 0; i3 < i2; i3++) {
                            if ((255 & j) < 128) {
                                gm6Var.invoke(objArr[(i << 3) + i3]);
                            }
                            j >>= 8;
                        }
                        if (i2 != 8) {
                            break;
                        } else if (i != length) {
                            break;
                        } else {
                            i++;
                        }
                    }
                }
            }
            eqaVar.clear();
        }

        public final void observe(@dza Object obj, @dza gm6<Object, u1h> gm6Var, @dza dm6<u1h> dm6Var) {
            Object obj2 = this.b;
            opa<Object> opaVar = this.c;
            int i = this.d;
            this.b = obj;
            this.c = this.f.get(obj);
            if (this.d == -1) {
                this.d = x6f.currentSnapshot().getId();
            }
            a04 a04Var = this.i;
            pqa<a04> pqaVarDerivedStateObservers = j7f.derivedStateObservers();
            try {
                pqaVarDerivedStateObservers.add(a04Var);
                j6f.e.observe(gm6Var, null, dm6Var);
                pqaVarDerivedStateObservers.removeAt(pqaVarDerivedStateObservers.getSize() - 1);
                Object obj3 = this.b;
                t08.checkNotNull(obj3);
                clearObsoleteStateReads(obj3);
                this.b = obj2;
                this.c = opaVar;
                this.d = i;
            } catch (Throwable th) {
                pqaVarDerivedStateObservers.removeAt(pqaVarDerivedStateObservers.getSize() - 1);
                throw th;
            }
        }

        /* JADX WARN: Code duplicated, block: B:120:0x0316 A[DONT_INVERT, PHI: r20
          0x0316: PHI (r20v40 boolean) = (r20v39 boolean), (r20v41 boolean) binds: [B:110:0x02e6, B:119:0x0314] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:121:0x0318 A[LOOP:6: B:109:0x02d8->B:121:0x0318, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:124:0x0323  */
        /* JADX WARN: Code duplicated, block: B:141:0x03c3 A[PHI: r1 r15 r20 r35 r43
          0x03c3: PHI (r1v32 java.util.HashMap<zz3<?>, java.lang.Object>) = 
          (r1v5 java.util.HashMap<zz3<?>, java.lang.Object>)
          (r1v5 java.util.HashMap<zz3<?>, java.lang.Object>)
          (r1v33 java.util.HashMap<zz3<?>, java.lang.Object>)
         binds: [B:227:0x0601, B:231:0x0610, B:140:0x03be] A[DONT_GENERATE, DONT_INLINE]
          0x03c3: PHI (r15v12 java.lang.String) = (r15v1 java.lang.String), (r15v1 java.lang.String), (r15v13 java.lang.String) binds: [B:227:0x0601, B:231:0x0610, B:140:0x03be] A[DONT_GENERATE, DONT_INLINE]
          0x03c3: PHI (r20v29 boolean) = (r20v2 boolean), (r20v2 boolean), (r20v1 boolean) binds: [B:227:0x0601, B:231:0x0610, B:140:0x03be] A[DONT_GENERATE, DONT_INLINE]
          0x03c3: PHI (r35v14 e8e<java.lang.Object, zz3<?>>) = (r35v3 e8e<java.lang.Object, zz3<?>>), (r35v3 e8e<java.lang.Object, zz3<?>>), (r35v1 e8e<java.lang.Object, zz3<?>>) binds: [B:227:0x0601, B:231:0x0610, B:140:0x03be] A[DONT_GENERATE, DONT_INLINE]
          0x03c3: PHI (r43v13 java.util.Iterator) = (r43v2 java.util.Iterator), (r43v2 java.util.Iterator), (r43v14 java.util.Iterator) binds: [B:227:0x0601, B:231:0x0610, B:140:0x03be] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:142:0x03d1  */
        /* JADX WARN: Code duplicated, block: B:184:0x04c6  */
        /* JADX WARN: Code duplicated, block: B:221:0x05dd A[DONT_INVERT, PHI: r20
          0x05dd: PHI (r20v11 boolean) = (r20v10 boolean), (r20v12 boolean) binds: [B:211:0x05ad, B:220:0x05db] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:222:0x05df A[LOOP:18: B:210:0x059f->B:222:0x05df, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:225:0x05ee  */
        /* JADX WARN: Code duplicated, block: B:228:0x0603  */
        /* JADX WARN: Code duplicated, block: B:230:0x0607  */
        /* JADX WARN: Code duplicated, block: B:232:0x0612  */
        /* JADX WARN: Code duplicated, block: B:235:0x0624  */
        /* JADX WARN: Code duplicated, block: B:237:0x0631  */
        /* JADX WARN: Code duplicated, block: B:239:0x063b  */
        /* JADX WARN: Code duplicated, block: B:240:0x0649  */
        /* JADX WARN: Code duplicated, block: B:245:0x0659  */
        /* JADX WARN: Code duplicated, block: B:247:0x0661 A[LOOP:16: B:233:0x0614->B:247:0x0661, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:248:0x0665  */
        /* JADX WARN: Code duplicated, block: B:273:0x0320 A[EDGE_INSN: B:273:0x0320->B:123:0x0320 BREAK  A[LOOP:6: B:109:0x02d8->B:121:0x0318], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:278:0x02bb A[EDGE_INSN: B:278:0x02bb->B:102:0x02bb BREAK  A[LOOP:8: B:86:0x0257->B:98:0x0297], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:286:0x0676 A[EDGE_INSN: B:286:0x0676->B:249:0x0676 BREAK  A[LOOP:16: B:233:0x0614->B:247:0x0661], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:287:0x0676 A[EDGE_INSN: B:287:0x0676->B:249:0x0676 BREAK  A[LOOP:16: B:233:0x0614->B:247:0x0661], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:300:0x05f7 A[EDGE_INSN: B:300:0x05f7->B:226:0x05f7 BREAK  A[LOOP:18: B:210:0x059f->B:222:0x05df], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:60:0x0172  */
        /* JADX WARN: Code duplicated, block: B:97:0x0295 A[DONT_INVERT, PHI: r20
          0x0295: PHI (r20v46 boolean) = (r20v45 boolean), (r20v47 boolean) binds: [B:87:0x0265, B:96:0x0293] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:98:0x0297 A[LOOP:8: B:86:0x0257->B:98:0x0297, LOOP_END] */
        public final boolean recordInvalidation(@dza Set<? extends Object> set) {
            boolean z;
            e8e<Object, zz3<?>> e8eVar;
            Iterator it;
            HashMap<zz3<?>, Object> map;
            Object obj;
            String str;
            Object obj2;
            Object[] objArr;
            long[] jArr;
            int length;
            int i;
            long j;
            int i2;
            int i3;
            char c;
            Object obj3;
            char c2;
            HashMap<zz3<?>, Object> map2;
            long[] jArr2;
            Object[] objArr2;
            Iterator it2;
            HashMap<zz3<?>, Object> map3;
            Object obj4;
            e8e<Object, zz3<?>> e8eVar2;
            long[] jArr3;
            Object[] objArr3;
            int i4;
            String str2;
            long[] jArr4;
            char c3;
            long[] jArr5;
            e8e<Object, zz3<?>> e8eVar3;
            HashMap<zz3<?>, Object> map4;
            e8e<Object, Object> e8eVar4;
            Object[] objArr4;
            String str3;
            int i5;
            long[] jArr6;
            e8e<Object, zz3<?>> e8eVar5;
            HashMap<zz3<?>, Object> map5;
            e8e<Object, Object> e8eVar6;
            Object[] objArr5;
            String str4;
            int i6;
            int i7;
            long j2;
            int i8;
            Object obj5;
            char c4;
            Object obj6;
            char c5;
            HashMap<zz3<?>, Object> map6;
            Object[] objArr6;
            e8e<Object, zz3<?>> e8eVar7;
            HashMap<zz3<?>, Object> map7;
            e8e<Object, Object> e8eVar8;
            String str5;
            long j3;
            Object obj7;
            Object[] objArr7;
            char c6;
            e8e<Object, zz3<?>> e8eVar9 = this.k;
            HashMap<zz3<?>, Object> map8 = this.l;
            e8e<Object, Object> e8eVar10 = this.e;
            eqa<Object> eqaVar = this.g;
            String str6 = "null cannot be cast to non-null type androidx.compose.runtime.DerivedState<kotlin.Any?>";
            char c7 = 7;
            long j4 = -9187201950435737472L;
            int i9 = 0;
            if (set instanceof q5e) {
                o5e set$runtime_release = ((q5e) set).getSet$runtime_release();
                Object[] objArr8 = set$runtime_release.b;
                long[] jArr7 = set$runtime_release.a;
                int length2 = jArr7.length - 2;
                if (length2 >= 0) {
                    int i10 = 0;
                    z = false;
                    while (true) {
                        long j5 = jArr7[i10];
                        length2 = length2;
                        if ((((~j5) << c7) & j5 & j4) != j4) {
                            int i11 = 8 - ((~(i10 - length2)) >>> 31);
                            int i12 = 0;
                            while (i12 < i11) {
                                if ((j5 & 255) < 128) {
                                    Object obj8 = objArr8[(i10 << 3) + i12];
                                    if (obj8 instanceof rff) {
                                        h9d.a aVar = h9d.b;
                                        if (!((rff) obj8).m4130isReadInh_f27i8$runtime_release(h9d.m2144constructorimpl(2))) {
                                            jArr6 = jArr7;
                                            e8eVar5 = e8eVar9;
                                            map5 = map8;
                                            e8eVar6 = e8eVar10;
                                            objArr5 = objArr8;
                                            str4 = str6;
                                            i6 = i11;
                                            i7 = i12;
                                            j2 = j5;
                                            i8 = i10;
                                        }
                                    }
                                    if (!e8eVar9.contains(obj8) || (obj6 = e8eVar9.getMap().get(obj8)) == null) {
                                        jArr6 = jArr7;
                                        e8eVar5 = e8eVar9;
                                        map5 = map8;
                                        e8eVar6 = e8eVar10;
                                        objArr5 = objArr8;
                                        str4 = str6;
                                        i6 = i11;
                                        i7 = i12;
                                        j2 = j5;
                                        i8 = i10;
                                        obj5 = obj8;
                                    } else if (obj6 instanceof eqa) {
                                        eqa eqaVar2 = (eqa) obj6;
                                        Object[] objArr9 = eqaVar2.b;
                                        long[] jArr8 = eqaVar2.a;
                                        jArr6 = jArr7;
                                        int length3 = jArr8.length - 2;
                                        if (length3 >= 0) {
                                            objArr5 = objArr8;
                                            i6 = i11;
                                            i7 = i12;
                                            int i13 = 0;
                                            while (true) {
                                                long j6 = jArr8[i13];
                                                long[] jArr9 = jArr8;
                                                i8 = i10;
                                                if ((((~j6) << 7) & j6 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                    int i14 = 8 - ((~(i13 - length3)) >>> 31);
                                                    int i15 = 0;
                                                    while (i15 < i14) {
                                                        if ((j6 & 255) < 128) {
                                                            objArr7 = objArr9;
                                                            zz3<?> zz3Var = (zz3) objArr9[(i13 << 3) + i15];
                                                            t08.checkNotNull(zz3Var, str6);
                                                            str5 = str6;
                                                            Object obj9 = map8.get(zz3Var);
                                                            h7f<?> policy = zz3Var.getPolicy();
                                                            if (policy == null) {
                                                                policy = j7f.structuralEqualityPolicy();
                                                            }
                                                            e8eVar7 = e8eVar9;
                                                            j3 = j5;
                                                            if (policy.equivalent(zz3Var.getCurrentRecord().getCurrentValue(), obj9)) {
                                                                map7 = map8;
                                                                e8eVar8 = e8eVar10;
                                                                obj7 = obj8;
                                                                this.h.add(zz3Var);
                                                            } else {
                                                                Object obj10 = e8eVar10.getMap().get(zz3Var);
                                                                if (obj10 == null) {
                                                                    map7 = map8;
                                                                    e8eVar8 = e8eVar10;
                                                                    obj7 = obj8;
                                                                } else if (obj10 instanceof eqa) {
                                                                    eqa eqaVar3 = (eqa) obj10;
                                                                    Object[] objArr10 = eqaVar3.b;
                                                                    long[] jArr10 = eqaVar3.a;
                                                                    int length4 = jArr10.length - 2;
                                                                    if (length4 >= 0) {
                                                                        obj7 = obj8;
                                                                        int i16 = 0;
                                                                        while (true) {
                                                                            long j7 = jArr10[i16];
                                                                            long[] jArr11 = jArr10;
                                                                            map7 = map8;
                                                                            if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                                                int i17 = 8 - ((~(i16 - length4)) >>> 31);
                                                                                int i18 = 0;
                                                                                while (i18 < i17) {
                                                                                    if ((j7 & 255) < 128) {
                                                                                        eqaVar.add(objArr10[(i16 << 3) + i18]);
                                                                                        c6 = '\b';
                                                                                        z = true;
                                                                                    } else {
                                                                                        c6 = '\b';
                                                                                    }
                                                                                    j7 >>= c6;
                                                                                    i18++;
                                                                                    e8eVar10 = e8eVar10;
                                                                                }
                                                                                e8eVar8 = e8eVar10;
                                                                                if (i17 != 8) {
                                                                                    break;
                                                                                }
                                                                            } else {
                                                                                e8eVar8 = e8eVar10;
                                                                            }
                                                                            if (i16 == length4) {
                                                                                break;
                                                                            }
                                                                            i16++;
                                                                            map8 = map7;
                                                                            jArr10 = jArr11;
                                                                            e8eVar10 = e8eVar8;
                                                                        }
                                                                    } else {
                                                                        map7 = map8;
                                                                        e8eVar8 = e8eVar10;
                                                                        obj7 = obj8;
                                                                    }
                                                                } else {
                                                                    map7 = map8;
                                                                    e8eVar8 = e8eVar10;
                                                                    obj7 = obj8;
                                                                    eqaVar.add(obj10);
                                                                    z = true;
                                                                }
                                                            }
                                                        } else {
                                                            e8eVar7 = e8eVar9;
                                                            map7 = map8;
                                                            e8eVar8 = e8eVar10;
                                                            str5 = str6;
                                                            j3 = j5;
                                                            obj7 = obj8;
                                                            objArr7 = objArr9;
                                                        }
                                                        j6 >>= 8;
                                                        i15++;
                                                        str6 = str5;
                                                        objArr9 = objArr7;
                                                        obj8 = obj7;
                                                        e8eVar9 = e8eVar7;
                                                        j5 = j3;
                                                        map8 = map7;
                                                        e8eVar10 = e8eVar8;
                                                    }
                                                    e8eVar5 = e8eVar9;
                                                    map6 = map8;
                                                    e8eVar6 = e8eVar10;
                                                    str4 = str6;
                                                    j2 = j5;
                                                    obj5 = obj8;
                                                    objArr6 = objArr9;
                                                    if (i14 != 8) {
                                                        break;
                                                    }
                                                } else {
                                                    e8eVar5 = e8eVar9;
                                                    map6 = map8;
                                                    e8eVar6 = e8eVar10;
                                                    str4 = str6;
                                                    j2 = j5;
                                                    obj5 = obj8;
                                                    objArr6 = objArr9;
                                                }
                                                if (i13 == length3) {
                                                    break;
                                                }
                                                i13++;
                                                i10 = i8;
                                                jArr8 = jArr9;
                                                str6 = str4;
                                                objArr9 = objArr6;
                                                obj8 = obj5;
                                                e8eVar9 = e8eVar5;
                                                j5 = j2;
                                                map8 = map6;
                                                e8eVar10 = e8eVar6;
                                            }
                                        } else {
                                            e8eVar5 = e8eVar9;
                                            map6 = map8;
                                            e8eVar6 = e8eVar10;
                                            objArr5 = objArr8;
                                            str4 = str6;
                                            i6 = i11;
                                            i7 = i12;
                                            j2 = j5;
                                            i8 = i10;
                                            obj5 = obj8;
                                        }
                                        map5 = map6;
                                    } else {
                                        jArr6 = jArr7;
                                        e8eVar5 = e8eVar9;
                                        e8eVar6 = e8eVar10;
                                        objArr5 = objArr8;
                                        str4 = str6;
                                        i6 = i11;
                                        i7 = i12;
                                        j2 = j5;
                                        i8 = i10;
                                        obj5 = obj8;
                                        zz3<?> zz3Var2 = (zz3) obj6;
                                        map5 = map8;
                                        Object obj11 = map5.get(zz3Var2);
                                        h7f<?> policy2 = zz3Var2.getPolicy();
                                        if (policy2 == null) {
                                            policy2 = j7f.structuralEqualityPolicy();
                                        }
                                        if (policy2.equivalent(zz3Var2.getCurrentRecord().getCurrentValue(), obj11)) {
                                            this.h.add(zz3Var2);
                                        } else {
                                            Object obj12 = e8eVar6.getMap().get(zz3Var2);
                                            if (obj12 != null) {
                                                if (obj12 instanceof eqa) {
                                                    eqa eqaVar4 = (eqa) obj12;
                                                    Object[] objArr11 = eqaVar4.b;
                                                    long[] jArr12 = eqaVar4.a;
                                                    int length5 = jArr12.length - 2;
                                                    if (length5 >= 0) {
                                                        int i19 = 0;
                                                        while (true) {
                                                            long j8 = jArr12[i19];
                                                            if ((((~j8) << 7) & j8 & (-9187201950435737472L)) == -9187201950435737472L) {
                                                                if (i19 != length5) {
                                                                    break;
                                                                    break;
                                                                }
                                                                i19++;
                                                            } else {
                                                                int i20 = 8 - ((~(i19 - length5)) >>> 31);
                                                                for (int i21 = 0; i21 < i20; i21++) {
                                                                    if ((j8 & 255) < 128) {
                                                                        eqaVar.add(objArr11[(i19 << 3) + i21]);
                                                                        c5 = '\b';
                                                                        z = true;
                                                                    } else {
                                                                        c5 = '\b';
                                                                    }
                                                                    j8 >>= c5;
                                                                }
                                                                if (i20 != 8) {
                                                                    break;
                                                                }
                                                                if (i19 != length5) {
                                                                    break;
                                                                }
                                                                i19++;
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    eqaVar.add(obj12);
                                                    z = true;
                                                }
                                            }
                                        }
                                    }
                                    Object obj13 = e8eVar6.getMap().get(obj5);
                                    if (obj13 != null) {
                                        if (obj13 instanceof eqa) {
                                            eqa eqaVar5 = (eqa) obj13;
                                            Object[] objArr12 = eqaVar5.b;
                                            long[] jArr13 = eqaVar5.a;
                                            int length6 = jArr13.length - 2;
                                            if (length6 >= 0) {
                                                int i22 = 0;
                                                while (true) {
                                                    long j9 = jArr13[i22];
                                                    if ((((~j9) << 7) & j9 & (-9187201950435737472L)) == -9187201950435737472L) {
                                                        if (i22 != length6) {
                                                            break;
                                                            break;
                                                        }
                                                        i22++;
                                                    } else {
                                                        int i23 = 8 - ((~(i22 - length6)) >>> 31);
                                                        for (int i24 = 0; i24 < i23; i24++) {
                                                            if ((j9 & 255) < 128) {
                                                                eqaVar.add(objArr12[(i22 << 3) + i24]);
                                                                c4 = '\b';
                                                                z = true;
                                                            } else {
                                                                c4 = '\b';
                                                            }
                                                            j9 >>= c4;
                                                        }
                                                        if (i23 != 8) {
                                                            break;
                                                        }
                                                        if (i22 != length6) {
                                                            break;
                                                        }
                                                        i22++;
                                                    }
                                                }
                                            }
                                        } else {
                                            eqaVar.add(obj13);
                                            z = true;
                                        }
                                    }
                                } else {
                                    jArr6 = jArr7;
                                    e8eVar5 = e8eVar9;
                                    map5 = map8;
                                    e8eVar6 = e8eVar10;
                                    objArr5 = objArr8;
                                    str4 = str6;
                                    i6 = i11;
                                    i7 = i12;
                                    j2 = j5;
                                    i8 = i10;
                                }
                                j5 = j2 >> 8;
                                i12 = i7 + 1;
                                map8 = map5;
                                jArr7 = jArr6;
                                objArr8 = objArr5;
                                i11 = i6;
                                i10 = i8;
                                str6 = str4;
                                e8eVar9 = e8eVar5;
                                e8eVar10 = e8eVar6;
                            }
                            jArr5 = jArr7;
                            e8eVar3 = e8eVar9;
                            map4 = map8;
                            e8eVar4 = e8eVar10;
                            objArr4 = objArr8;
                            str3 = str6;
                            int i25 = i10;
                            if (i11 != 8) {
                                break;
                            }
                            i5 = i25;
                        } else {
                            jArr5 = jArr7;
                            e8eVar3 = e8eVar9;
                            map4 = map8;
                            e8eVar4 = e8eVar10;
                            objArr4 = objArr8;
                            str3 = str6;
                            i5 = i10;
                        }
                        if (i5 == length2) {
                            break;
                        }
                        i10 = i5 + 1;
                        map8 = map4;
                        jArr7 = jArr5;
                        objArr8 = objArr4;
                        str6 = str3;
                        e8eVar9 = e8eVar3;
                        e8eVar10 = e8eVar4;
                        c7 = 7;
                        j4 = -9187201950435737472L;
                    }
                } else {
                    z = false;
                }
            } else {
                e8e<Object, zz3<?>> e8eVar11 = e8eVar9;
                HashMap<zz3<?>, Object> map9 = map8;
                String str7 = "null cannot be cast to non-null type androidx.compose.runtime.DerivedState<kotlin.Any?>";
                Iterator it3 = set.iterator();
                z = false;
                while (it3.hasNext()) {
                    Object next = it3.next();
                    if (next instanceof rff) {
                        h9d.a aVar2 = h9d.b;
                        if (((rff) next).m4130isReadInh_f27i8$runtime_release(h9d.m2144constructorimpl(2))) {
                            e8eVar = e8eVar11;
                            if (e8eVar.contains(next) || (obj3 = e8eVar.getMap().get(next)) == null) {
                                it = it3;
                                map = map9;
                                obj = next;
                                e8eVar11 = e8eVar;
                                str = str7;
                            } else if (obj3 instanceof eqa) {
                                eqa eqaVar6 = (eqa) obj3;
                                Object[] objArr13 = eqaVar6.b;
                                long[] jArr14 = eqaVar6.a;
                                int length7 = jArr14.length - 2;
                                if (length7 >= 0) {
                                    int i26 = 0;
                                    while (true) {
                                        long j10 = jArr14[i26];
                                        if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i27 = 8 - ((~(i26 - length7)) >>> 31);
                                            int i28 = 0;
                                            while (i28 < i27) {
                                                if ((j10 & 255) < 128) {
                                                    zz3<?> zz3Var3 = (zz3) objArr13[(i26 << 3) + i28];
                                                    str2 = str7;
                                                    t08.checkNotNull(zz3Var3, str2);
                                                    it2 = it3;
                                                    Object obj14 = map9.get(zz3Var3);
                                                    h7f<?> policy3 = zz3Var3.getPolicy();
                                                    if (policy3 == null) {
                                                        policy3 = j7f.structuralEqualityPolicy();
                                                    }
                                                    e8eVar2 = e8eVar;
                                                    jArr3 = jArr14;
                                                    if (policy3.equivalent(zz3Var3.getCurrentRecord().getCurrentValue(), obj14)) {
                                                        map3 = map9;
                                                        obj4 = next;
                                                        objArr3 = objArr13;
                                                        i4 = length7;
                                                        this.h.add(zz3Var3);
                                                    } else {
                                                        Object obj15 = e8eVar10.getMap().get(zz3Var3);
                                                        if (obj15 == null) {
                                                            map3 = map9;
                                                            obj4 = next;
                                                            objArr3 = objArr13;
                                                            i4 = length7;
                                                        } else if (obj15 instanceof eqa) {
                                                            eqa eqaVar7 = (eqa) obj15;
                                                            Object[] objArr14 = eqaVar7.b;
                                                            long[] jArr15 = eqaVar7.a;
                                                            int length8 = jArr15.length - 2;
                                                            if (length8 >= 0) {
                                                                map3 = map9;
                                                                obj4 = next;
                                                                int i29 = 0;
                                                                while (true) {
                                                                    long j11 = jArr15[i29];
                                                                    objArr3 = objArr13;
                                                                    i4 = length7;
                                                                    if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                                        int i30 = 8 - ((~(i29 - length8)) >>> 31);
                                                                        int i31 = 0;
                                                                        while (i31 < i30) {
                                                                            if ((j11 & 255) < 128) {
                                                                                eqaVar.add(objArr14[(i29 << 3) + i31]);
                                                                                c3 = '\b';
                                                                                z = true;
                                                                            } else {
                                                                                c3 = '\b';
                                                                            }
                                                                            j11 >>= c3;
                                                                            i31++;
                                                                            jArr15 = jArr15;
                                                                        }
                                                                        jArr4 = jArr15;
                                                                        if (i30 != 8) {
                                                                            break;
                                                                        }
                                                                    } else {
                                                                        jArr4 = jArr15;
                                                                    }
                                                                    if (i29 == length8) {
                                                                        break;
                                                                    }
                                                                    i29++;
                                                                    objArr13 = objArr3;
                                                                    length7 = i4;
                                                                    jArr15 = jArr4;
                                                                }
                                                            } else {
                                                                map3 = map9;
                                                                obj4 = next;
                                                                objArr3 = objArr13;
                                                                i4 = length7;
                                                            }
                                                        } else {
                                                            map3 = map9;
                                                            obj4 = next;
                                                            objArr3 = objArr13;
                                                            i4 = length7;
                                                            eqaVar.add(obj15);
                                                            z = true;
                                                        }
                                                    }
                                                } else {
                                                    it2 = it3;
                                                    map3 = map9;
                                                    obj4 = next;
                                                    e8eVar2 = e8eVar;
                                                    jArr3 = jArr14;
                                                    objArr3 = objArr13;
                                                    i4 = length7;
                                                    str2 = str7;
                                                }
                                                j10 >>= 8;
                                                i28++;
                                                it3 = it2;
                                                str7 = str2;
                                                next = obj4;
                                                jArr14 = jArr3;
                                                objArr13 = objArr3;
                                                length7 = i4;
                                                e8eVar = e8eVar2;
                                                map9 = map3;
                                            }
                                            it = it3;
                                            map2 = map9;
                                            obj = next;
                                            e8eVar11 = e8eVar;
                                            jArr2 = jArr14;
                                            objArr2 = objArr13;
                                            int i32 = length7;
                                            str = str7;
                                            if (i27 != 8) {
                                                break;
                                            }
                                            length7 = i32;
                                        } else {
                                            it = it3;
                                            map2 = map9;
                                            obj = next;
                                            e8eVar11 = e8eVar;
                                            jArr2 = jArr14;
                                            objArr2 = objArr13;
                                            str = str7;
                                        }
                                        if (i26 == length7) {
                                            break;
                                        }
                                        i26++;
                                        it3 = it;
                                        str7 = str;
                                        next = obj;
                                        jArr14 = jArr2;
                                        objArr13 = objArr2;
                                        e8eVar = e8eVar11;
                                        map9 = map2;
                                    }
                                } else {
                                    it = it3;
                                    map2 = map9;
                                    obj = next;
                                    e8eVar11 = e8eVar;
                                    str = str7;
                                }
                                map = map2;
                            } else {
                                it = it3;
                                obj = next;
                                e8eVar11 = e8eVar;
                                str = str7;
                                zz3<?> zz3Var4 = (zz3) obj3;
                                map = map9;
                                Object obj16 = map.get(zz3Var4);
                                h7f<?> policy4 = zz3Var4.getPolicy();
                                if (policy4 == null) {
                                    policy4 = j7f.structuralEqualityPolicy();
                                }
                                if (policy4.equivalent(zz3Var4.getCurrentRecord().getCurrentValue(), obj16)) {
                                    this.h.add(zz3Var4);
                                } else {
                                    Object obj17 = e8eVar10.getMap().get(zz3Var4);
                                    if (obj17 != null) {
                                        if (obj17 instanceof eqa) {
                                            eqa eqaVar8 = (eqa) obj17;
                                            Object[] objArr15 = eqaVar8.b;
                                            long[] jArr16 = eqaVar8.a;
                                            int length9 = jArr16.length - 2;
                                            if (length9 >= 0) {
                                                int i33 = 0;
                                                while (true) {
                                                    long j12 = jArr16[i33];
                                                    if ((((~j12) << 7) & j12 & (-9187201950435737472L)) == -9187201950435737472L) {
                                                        if (i33 != length9) {
                                                            break;
                                                            break;
                                                        }
                                                        i33++;
                                                    } else {
                                                        int i34 = 8 - ((~(i33 - length9)) >>> 31);
                                                        for (int i35 = 0; i35 < i34; i35++) {
                                                            if ((j12 & 255) < 128) {
                                                                eqaVar.add(objArr15[(i33 << 3) + i35]);
                                                                c2 = '\b';
                                                                z = true;
                                                            } else {
                                                                c2 = '\b';
                                                            }
                                                            j12 >>= c2;
                                                        }
                                                        if (i34 != 8) {
                                                            break;
                                                        }
                                                        if (i33 != length9) {
                                                            break;
                                                        }
                                                        i33++;
                                                    }
                                                }
                                            }
                                        } else {
                                            eqaVar.add(obj17);
                                            z = true;
                                        }
                                    }
                                }
                            }
                            obj2 = e8eVar10.getMap().get(obj);
                            if (obj2 == null) {
                                if (obj2 instanceof eqa) {
                                    eqa eqaVar9 = (eqa) obj2;
                                    objArr = eqaVar9.b;
                                    jArr = eqaVar9.a;
                                    length = jArr.length - 2;
                                    if (length >= 0) {
                                        i = 0;
                                        while (true) {
                                            j = jArr[i];
                                            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                                i2 = 8 - ((~(i - length)) >>> 31);
                                                for (i3 = 0; i3 < i2; i3++) {
                                                    if ((j & 255) < 128) {
                                                        eqaVar.add(objArr[(i << 3) + i3]);
                                                        c = '\b';
                                                        z = true;
                                                    } else {
                                                        c = '\b';
                                                    }
                                                    j >>= c;
                                                }
                                                if (i2 == 8) {
                                                    break;
                                                }
                                            }
                                            if (i != length) {
                                                break;
                                            }
                                            i++;
                                        }
                                    }
                                } else {
                                    eqaVar.add(obj2);
                                    z = true;
                                }
                            }
                        } else {
                            it = it3;
                            map = map9;
                            str = str7;
                        }
                    } else {
                        e8eVar = e8eVar11;
                        if (e8eVar.contains(next)) {
                            it = it3;
                            map = map9;
                            obj = next;
                            e8eVar11 = e8eVar;
                            str = str7;
                        } else {
                            it = it3;
                            map = map9;
                            obj = next;
                            e8eVar11 = e8eVar;
                            str = str7;
                        }
                        obj2 = e8eVar10.getMap().get(obj);
                        if (obj2 == null) {
                            if (obj2 instanceof eqa) {
                                eqa eqaVar10 = (eqa) obj2;
                                objArr = eqaVar10.b;
                                jArr = eqaVar10.a;
                                length = jArr.length - 2;
                                if (length >= 0) {
                                    i = 0;
                                    while (true) {
                                        j = jArr[i];
                                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                            i2 = 8 - ((~(i - length)) >>> 31);
                                            while (i3 < i2) {
                                                if ((j & 255) < 128) {
                                                    eqaVar.add(objArr[(i << 3) + i3]);
                                                    c = '\b';
                                                    z = true;
                                                } else {
                                                    c = '\b';
                                                }
                                                j >>= c;
                                            }
                                            if (i2 == 8) {
                                                break;
                                                break;
                                            }
                                        }
                                        if (i != length) {
                                            break;
                                            break;
                                        }
                                        i++;
                                    }
                                }
                            } else {
                                eqaVar.add(obj2);
                                z = true;
                            }
                        }
                    }
                    map9 = map;
                    str7 = str;
                    it3 = it;
                }
            }
            if (this.h.isNotEmpty()) {
                pqa<zz3<?>> pqaVar = this.h;
                int size = pqaVar.getSize();
                if (size > 0) {
                    zz3<?>[] content = pqaVar.getContent();
                    while (true) {
                        rereadDerivedState(content[i9]);
                        int i36 = i9 + 1;
                        if (i36 >= size) {
                            break;
                        }
                        i9 = i36;
                    }
                }
                this.h.clear();
            }
            return z;
        }

        public final void recordRead(@dza Object obj) {
            Object obj2 = this.b;
            t08.checkNotNull(obj2);
            int i = this.d;
            opa<Object> opaVar = this.c;
            if (opaVar == null) {
                opaVar = new opa<>(0, 1, null);
                this.c = opaVar;
                this.f.set(obj2, opaVar);
                u1h u1hVar = u1h.a;
            }
            recordRead(obj, i, obj2, opaVar);
        }

        public final void removeScopeIf(@dza gm6<Object, Boolean> gm6Var) {
            long[] jArr;
            int i;
            long[] jArr2;
            int i2;
            long j;
            int i3;
            long j2;
            int i4;
            cqa<Object, opa<Object>> cqaVar = this.f;
            long[] jArr3 = cqaVar.a;
            int length = jArr3.length - 2;
            if (length < 0) {
                return;
            }
            int i5 = 0;
            while (true) {
                long j3 = jArr3[i5];
                long j4 = -9187201950435737472L;
                if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i6 = 8;
                    int i7 = 8 - ((~(i5 - length)) >>> 31);
                    int i8 = 0;
                    while (i8 < i7) {
                        if ((j3 & 255) < 128) {
                            int i9 = (i5 << 3) + i8;
                            Object obj = cqaVar.b[i9];
                            opa opaVar = (opa) cqaVar.c[i9];
                            Boolean boolInvoke = gm6Var.invoke(obj);
                            if (boolInvoke.booleanValue()) {
                                Object[] objArr = opaVar.b;
                                int[] iArr = opaVar.c;
                                long[] jArr4 = opaVar.a;
                                int length2 = jArr4.length - 2;
                                jArr2 = jArr3;
                                if (length2 >= 0) {
                                    i3 = i7;
                                    int i10 = 0;
                                    while (true) {
                                        long j5 = jArr4[i10];
                                        i2 = i5;
                                        j = j3;
                                        j2 = -9187201950435737472L;
                                        if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i11 = 8 - ((~(i10 - length2)) >>> 31);
                                            for (int i12 = 0; i12 < i11; i12++) {
                                                if ((j5 & 255) < 128) {
                                                    int i13 = (i10 << 3) + i12;
                                                    Object obj2 = objArr[i13];
                                                    int i14 = iArr[i13];
                                                    removeObservation(obj, obj2);
                                                }
                                                j5 >>= 8;
                                            }
                                            if (i11 != 8) {
                                                break;
                                            }
                                        }
                                        if (i10 == length2) {
                                            break;
                                        }
                                        i10++;
                                        i5 = i2;
                                        j3 = j;
                                    }
                                } else {
                                    i2 = i5;
                                    j = j3;
                                    i3 = i7;
                                    j2 = -9187201950435737472L;
                                }
                            } else {
                                jArr2 = jArr3;
                                i2 = i5;
                                j = j3;
                                i3 = i7;
                                j2 = j4;
                            }
                            if (boolInvoke.booleanValue()) {
                                cqaVar.removeValueAt(i9);
                            }
                            i4 = 8;
                        } else {
                            jArr2 = jArr3;
                            i2 = i5;
                            j = j3;
                            i3 = i7;
                            j2 = j4;
                            i4 = i6;
                        }
                        j3 = j >> i4;
                        i8++;
                        i6 = i4;
                        j4 = j2;
                        jArr3 = jArr2;
                        i7 = i3;
                        i5 = i2;
                    }
                    jArr = jArr3;
                    int i15 = i5;
                    if (i7 != i6) {
                        return;
                    } else {
                        i = i15;
                    }
                } else {
                    jArr = jArr3;
                    i = i5;
                }
                if (i == length) {
                    return;
                }
                i5 = i + 1;
                jArr3 = jArr;
            }
        }

        public final void rereadDerivedState(@dza zz3<?> zz3Var) {
            long[] jArr;
            int i;
            opa<Object> opaVar;
            cqa<Object, opa<Object>> cqaVar = this.f;
            int id = x6f.currentSnapshot().getId();
            Object obj = this.e.getMap().get(zz3Var);
            if (obj == null) {
                return;
            }
            if (!(obj instanceof eqa)) {
                opa<Object> opaVar2 = cqaVar.get(obj);
                if (opaVar2 == null) {
                    opaVar2 = new opa<>(0, 1, null);
                    cqaVar.set(obj, opaVar2);
                    u1h u1hVar = u1h.a;
                }
                recordRead(zz3Var, id, obj, opaVar2);
                return;
            }
            eqa eqaVar = (eqa) obj;
            Object[] objArr = eqaVar.b;
            long[] jArr2 = eqaVar.a;
            int length = jArr2.length - 2;
            if (length < 0) {
                return;
            }
            int i2 = 0;
            while (true) {
                long j = jArr2[i2];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i3 = 8;
                    int i4 = 8 - ((~(i2 - length)) >>> 31);
                    int i5 = 0;
                    while (i5 < i4) {
                        if ((j & 255) < 128) {
                            Object obj2 = objArr[(i2 << 3) + i5];
                            opa<Object> opaVar3 = cqaVar.get(obj2);
                            if (opaVar3 == null) {
                                opaVar = new opa<>(0, 1, null);
                                cqaVar.set(obj2, opaVar);
                                u1h u1hVar2 = u1h.a;
                            } else {
                                opaVar = opaVar3;
                            }
                            recordRead(zz3Var, id, obj2, opaVar);
                            i = 8;
                        } else {
                            i = i3;
                        }
                        j >>= i;
                        i5++;
                        i3 = i;
                        jArr2 = jArr2;
                    }
                    jArr = jArr2;
                    if (i4 != i3) {
                        return;
                    }
                } else {
                    jArr = jArr2;
                }
                if (i2 == length) {
                    return;
                }
                i2++;
                jArr2 = jArr;
            }
        }

        /* JADX WARN: Code duplicated, block: B:25:0x008b A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:26:0x008d A[LOOP:0: B:11:0x003b->B:26:0x008d, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:36:0x0091 A[EDGE_INSN: B:36:0x0091->B:27:0x0091 BREAK  A[LOOP:0: B:11:0x003b->B:26:0x008d], SYNTHETIC] */
        private final void recordRead(Object obj, int i, Object obj2, opa<Object> opaVar) {
            int i2;
            int i3;
            if (this.j > 0) {
                return;
            }
            int iPut = opaVar.put(obj, i, -1);
            if (!(obj instanceof zz3) || iPut == i) {
                i2 = -1;
            } else {
                zz3.a currentRecord = ((zz3) obj).getCurrentRecord();
                this.l.put(obj, currentRecord.getCurrentValue());
                f3b<qff> dependencies = currentRecord.getDependencies();
                e8e<Object, zz3<?>> e8eVar = this.k;
                e8eVar.removeScope(obj);
                Object[] objArr = dependencies.b;
                long[] jArr = dependencies.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i4 = 0;
                    while (true) {
                        long j = jArr[i4];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i4 != length) {
                                break;
                                break;
                            }
                            i4++;
                        } else {
                            int i5 = 8;
                            int i6 = 8 - ((~(i4 - length)) >>> 31);
                            int i7 = 0;
                            while (i7 < i6) {
                                if ((j & 255) < 128) {
                                    qff qffVar = (qff) objArr[(i4 << 3) + i7];
                                    if (qffVar instanceof rff) {
                                        h9d.a aVar = h9d.b;
                                        ((rff) qffVar).m4131recordReadInh_f27i8$runtime_release(h9d.m2144constructorimpl(2));
                                    }
                                    e8eVar.add(qffVar, obj);
                                    i3 = 8;
                                } else {
                                    i3 = i5;
                                }
                                j >>= i3;
                                i7++;
                                i5 = i3;
                            }
                            if (i6 != i5) {
                                break;
                            } else if (i4 != length) {
                                break;
                            } else {
                                i4++;
                            }
                        }
                    }
                }
                i2 = -1;
            }
            if (iPut == i2) {
                if (obj instanceof rff) {
                    h9d.a aVar2 = h9d.b;
                    ((rff) obj).m4131recordReadInh_f27i8$runtime_release(h9d.m2144constructorimpl(2));
                }
                this.e.add(obj, obj2);
            }
        }
    }

    public final void clear() {
        synchronized (this.f) {
            try {
                pqa<a> pqaVar = this.f;
                int size = pqaVar.getSize();
                if (size > 0) {
                    a[] content = pqaVar.getContent();
                    int i = 0;
                    do {
                        content[i].clear();
                        i++;
                    } while (i < size);
                }
                u1h u1hVar = u1h.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
