package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nDerivedState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DerivedState.kt\nandroidx/compose/runtime/DerivedSnapshotState\n+ 2 DerivedState.kt\nandroidx/compose/runtime/SnapshotStateKt__DerivedStateKt\n+ 3 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 4 ObjectIntMap.kt\nandroidx/collection/ObjectIntMap\n+ 5 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 6 Snapshot.kt\nandroidx/compose/runtime/snapshots/SnapshotKt\n+ 7 ActualJvm.jvm.kt\nandroidx/compose/runtime/ActualJvm_jvmKt\n*L\n1#1,400:1\n372#2,2:401\n374#2,2:414\n75#2,4:416\n377#2,2:446\n75#2,4:448\n372#2,2:452\n374#2,5:465\n460#3,11:403\n460#3,11:454\n401#4,4:420\n373#4,6:424\n383#4,3:431\n386#4,2:435\n406#4,2:437\n389#4,6:439\n408#4:445\n1810#5:430\n1672#5:434\n1843#6:470\n1843#6:472\n2420#6:474\n2420#6:475\n2420#6:476\n89#7:471\n89#7:473\n*S KotlinDebug\n*F\n+ 1 DerivedState.kt\nandroidx/compose/runtime/DerivedSnapshotState\n*L\n179#1:401,2\n179#1:414,2\n181#1:416,4\n179#1:446,2\n195#1:448,4\n197#1:452,2\n197#1:465,5\n179#1:403,11\n197#1:454,11\n183#1:420,4\n183#1:424,6\n183#1:431,3\n183#1:435,2\n183#1:437,2\n183#1:439,6\n183#1:445\n183#1:430\n183#1:434\n220#1:470\n243#1:472\n282#1:474\n293#1:475\n301#1:476\n220#1:471\n243#1:473\n*E\n"})
public final class yz3<T> extends rff implements zz3<T> {

    @dza
    public final dm6<T> c;

    @k1b
    public final h7f<T> d;

    @dza
    public a<T> e = new a<>();

    @p9f({"SMAP\nDerivedState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DerivedState.kt\nandroidx/compose/runtime/DerivedSnapshotState$ResultRecord\n+ 2 Snapshot.kt\nandroidx/compose/runtime/snapshots/SnapshotKt\n+ 3 ActualJvm.jvm.kt\nandroidx/compose/runtime/ActualJvm_jvmKt\n+ 4 DerivedState.kt\nandroidx/compose/runtime/SnapshotStateKt__DerivedStateKt\n+ 5 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 6 ObjectIntMap.kt\nandroidx/collection/ObjectIntMap\n+ 7 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1#1,400:1\n1843#2:401\n1843#2:403\n1843#2:405\n89#3:402\n89#3:404\n89#3:406\n372#4,2:407\n374#4,2:420\n377#4,2:448\n460#5,11:409\n401#6,4:422\n373#6,6:426\n383#6,3:433\n386#6,2:437\n406#6,2:439\n389#6,6:441\n408#6:447\n1810#7:432\n1672#7:436\n*S KotlinDebug\n*F\n+ 1 DerivedState.kt\nandroidx/compose/runtime/DerivedSnapshotState$ResultRecord\n*L\n110#1:401\n117#1:403\n128#1:405\n110#1:402\n117#1:404\n128#1:406\n130#1:407,2\n130#1:420,2\n130#1:448,2\n130#1:409,11\n131#1:422,4\n131#1:426,6\n131#1:433,3\n131#1:437,2\n131#1:439,2\n131#1:441,6\n131#1:447\n131#1:432\n131#1:436\n*E\n"})
    @ddf(parameters = 0)
    public static final class a<T> extends sff implements zz3.a<T> {

        @dza
        public static final C0807a i = new C0807a(null);
        public static final int j = 8;

        @dza
        public static final Object k = new Object();
        public int d;
        public int e;

        @dza
        public f3b<qff> f = g3b.emptyObjectIntMap();

        @k1b
        public Object g = k;
        public int h;

        /* JADX INFO: renamed from: yz3$a$a, reason: collision with other inner class name */
        public static final class C0807a {
            public /* synthetic */ C0807a(oo3 oo3Var) {
                this();
            }

            @dza
            public final Object getUnset() {
                return a.k;
            }

            private C0807a() {
            }
        }

        @Override // defpackage.sff
        public void assign(@dza sff sffVar) {
            t08.checkNotNull(sffVar, "null cannot be cast to non-null type androidx.compose.runtime.DerivedSnapshotState.ResultRecord<T of androidx.compose.runtime.DerivedSnapshotState.ResultRecord>");
            a aVar = (a) sffVar;
            setDependencies(aVar.getDependencies());
            this.g = aVar.g;
            this.h = aVar.h;
        }

        @Override // defpackage.sff
        @dza
        public sff create() {
            return new a();
        }

        @Override // zz3.a
        public T getCurrentValue() {
            return (T) this.g;
        }

        @Override // zz3.a
        @dza
        public f3b<qff> getDependencies() {
            return this.f;
        }

        @k1b
        public final Object getResult() {
            return this.g;
        }

        public final int getResultHash() {
            return this.h;
        }

        public final int getValidSnapshotId() {
            return this.d;
        }

        public final int getValidSnapshotWriteCount() {
            return this.e;
        }

        public final boolean isValid(@dza zz3<?> zz3Var, @dza j6f j6fVar) {
            boolean z;
            boolean z2;
            synchronized (x6f.getLock()) {
                z = true;
                z2 = (this.d == j6fVar.getId() && this.e == j6fVar.getWriteCount$runtime_release()) ? false : true;
            }
            if (this.g == k || (z2 && this.h != readableHash(zz3Var, j6fVar))) {
                z = false;
            }
            if (z && z2) {
                synchronized (x6f.getLock()) {
                    this.d = j6fVar.getId();
                    this.e = j6fVar.getWriteCount$runtime_release();
                    u1h u1hVar = u1h.a;
                }
            }
            return z;
        }

        /* JADX WARN: Code duplicated, block: B:40:0x00a5 A[Catch: all -> 0x007c, LOOP:1: B:16:0x003c->B:40:0x00a5, LOOP_END, TryCatch #1 {all -> 0x007c, blocks: (B:13:0x002f, B:16:0x003c, B:18:0x004c, B:20:0x0058, B:22:0x0062, B:34:0x0098, B:25:0x0071, B:27:0x0075, B:31:0x0086, B:30:0x007e, B:42:0x00aa, B:40:0x00a5), top: B:64:0x002f }] */
        /* JADX WARN: Code duplicated, block: B:68:0x00a1 A[EDGE_INSN: B:68:0x00a1->B:38:0x00a1 BREAK  A[LOOP:1: B:16:0x003c->B:40:0x00a5], SYNTHETIC] */
        public final int readableHash(@dza zz3<?> zz3Var, @dza j6f j6fVar) {
            f3b<qff> dependencies;
            int i2;
            int i3;
            synchronized (x6f.getLock()) {
                dependencies = getDependencies();
            }
            char c = 7;
            if (!dependencies.isNotEmpty()) {
                return 7;
            }
            pqa<a04> pqaVarDerivedStateObservers = j7f.derivedStateObservers();
            int size = pqaVarDerivedStateObservers.getSize();
            if (size > 0) {
                a04[] content = pqaVarDerivedStateObservers.getContent();
                int i4 = 0;
                do {
                    content[i4].start(zz3Var);
                    i4++;
                } while (i4 < size);
            }
            try {
                Object[] objArr = dependencies.b;
                int[] iArr = dependencies.c;
                long[] jArr = dependencies.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int iIdentityHashCode = 7;
                    int i5 = 0;
                    while (true) {
                        long j2 = jArr[i5];
                        if ((((~j2) << c) & j2 & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i5 != length) {
                                break;
                                break;
                            }
                            i5++;
                            c = 7;
                        } else {
                            int i6 = 8;
                            int i7 = 8 - ((~(i5 - length)) >>> 31);
                            int i8 = 0;
                            while (i8 < i7) {
                                if ((j2 & 255) < 128) {
                                    int i9 = (i5 << 3) + i8;
                                    qff qffVar = (qff) objArr[i9];
                                    if (iArr[i9] == 1) {
                                        sff sffVarCurrent = qffVar instanceof yz3 ? ((yz3) qffVar).current(j6fVar) : x6f.current(qffVar.getFirstStateRecord(), j6fVar);
                                        iIdentityHashCode = (((iIdentityHashCode * 31) + he.identityHashCode(sffVarCurrent)) * 31) + sffVarCurrent.getSnapshotId$runtime_release();
                                    }
                                    i3 = 8;
                                } else {
                                    i3 = i6;
                                }
                                j2 >>= i3;
                                i8++;
                                i6 = i3;
                            }
                            if (i7 != i6) {
                                break;
                            }
                            if (i5 != length) {
                                break;
                            }
                            i5++;
                            c = 7;
                        }
                    }
                    i2 = iIdentityHashCode;
                } else {
                    i2 = 7;
                }
                u1h u1hVar = u1h.a;
                int size2 = pqaVarDerivedStateObservers.getSize();
                if (size2 <= 0) {
                    return i2;
                }
                a04[] content2 = pqaVarDerivedStateObservers.getContent();
                int i10 = 0;
                do {
                    content2[i10].done(zz3Var);
                    i10++;
                } while (i10 < size2);
                return i2;
            } catch (Throwable th) {
                int size3 = pqaVarDerivedStateObservers.getSize();
                if (size3 > 0) {
                    a04[] content3 = pqaVarDerivedStateObservers.getContent();
                    int i11 = 0;
                    do {
                        content3[i11].done(zz3Var);
                        i11++;
                    } while (i11 < size3);
                }
                throw th;
            }
        }

        public void setDependencies(@dza f3b<qff> f3bVar) {
            this.f = f3bVar;
        }

        public final void setResult(@k1b Object obj) {
            this.g = obj;
        }

        public final void setResultHash(int i2) {
            this.h = i2;
        }

        public final void setValidSnapshotId(int i2) {
            this.d = i2;
        }

        public final void setValidSnapshotWriteCount(int i2) {
            this.e = i2;
        }
    }

    public static final class b extends ah8 implements gm6<Object, u1h> {
        public final /* synthetic */ yz3<T> a;
        public final /* synthetic */ tu7 b;
        public final /* synthetic */ opa<qff> c;
        public final /* synthetic */ int d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(yz3<T> yz3Var, tu7 tu7Var, opa<qff> opaVar, int i) {
            super(1);
            this.a = yz3Var;
            this.b = tu7Var;
            this.c = opaVar;
            this.d = i;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(Object obj) {
            invoke2(obj);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza Object obj) {
            if (obj == this.a) {
                throw new IllegalStateException("A derived state calculation cannot read itself");
            }
            if (obj instanceof qff) {
                int element = this.b.getElement();
                opa<qff> opaVar = this.c;
                opaVar.set(obj, Math.min(element - this.d, opaVar.getOrDefault(obj, Integer.MAX_VALUE)));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public yz3(@dza dm6<? extends T> dm6Var, @k1b h7f<T> h7fVar) {
        this.c = dm6Var;
        this.d = h7fVar;
    }

    /* JADX WARN: Code duplicated, block: B:110:0x00b4 A[EDGE_INSN: B:110:0x00b4->B:34:0x00b4 BREAK  A[LOOP:1: B:18:0x0059->B:33:0x00ad], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x00ab A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x00ad A[Catch: all -> 0x0046, LOOP:1: B:18:0x0059->B:33:0x00ad, LOOP_END, TryCatch #1 {all -> 0x0046, blocks: (B:10:0x0029, B:12:0x0039, B:15:0x0049, B:18:0x0059, B:20:0x006e, B:22:0x007a, B:24:0x0084, B:26:0x009b, B:29:0x00a2, B:33:0x00ad, B:34:0x00b4), top: B:104:0x0029 }] */
    /* JADX WARN: Multi-variable type inference failed */
    private final a<T> currentRecord(a<T> aVar, j6f j6fVar, boolean z, dm6<? extends T> dm6Var) {
        j6f.a aVar2;
        h7f<T> policy;
        int i;
        a<T> aVar3 = aVar;
        if (!aVar3.isValid(this, j6fVar)) {
            int i2 = 0;
            opa opaVar = new opa(0, 1, null);
            tu7 tu7Var = (tu7) k7f.a.get();
            if (tu7Var == null) {
                tu7Var = new tu7(0);
                k7f.a.set(tu7Var);
            }
            int element = tu7Var.getElement();
            pqa<a04> pqaVarDerivedStateObservers = j7f.derivedStateObservers();
            int size = pqaVarDerivedStateObservers.getSize();
            if (size > 0) {
                a04[] content = pqaVarDerivedStateObservers.getContent();
                int i3 = 0;
                while (true) {
                    content[i3].start(this);
                    int i4 = i3 + 1;
                    if (i4 >= size) {
                        break;
                    }
                    i3 = i4;
                }
            }
            try {
                tu7Var.setElement(element + 1);
                Object objObserve = j6f.e.observe(new b(this, tu7Var, opaVar, element), null, dm6Var);
                tu7Var.setElement(element);
                int size2 = pqaVarDerivedStateObservers.getSize();
                if (size2 > 0) {
                    a04[] content2 = pqaVarDerivedStateObservers.getContent();
                    do {
                        content2[i2].done(this);
                        i2++;
                    } while (i2 < size2);
                }
                synchronized (x6f.getLock()) {
                    try {
                        aVar2 = j6f.e;
                        j6f current = aVar2.getCurrent();
                        if (aVar.getResult() == a.i.getUnset() || (policy = getPolicy()) == 0 || !policy.equivalent(objObserve, aVar.getResult())) {
                            aVar3 = (a) x6f.newWritableRecord(this.e, this, current);
                            aVar3.setDependencies(opaVar);
                            aVar3.setResultHash(aVar3.readableHash(this, current));
                            aVar3.setResult(objObserve);
                        } else {
                            aVar3.setDependencies(opaVar);
                            aVar3.setResultHash(aVar3.readableHash(this, current));
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                tu7 tu7Var2 = (tu7) k7f.a.get();
                if (tu7Var2 != null && tu7Var2.getElement() == 0) {
                    aVar2.notifyObjectsInitialized();
                    synchronized (x6f.getLock()) {
                        j6f current2 = aVar2.getCurrent();
                        aVar3.setValidSnapshotId(current2.getId());
                        aVar3.setValidSnapshotWriteCount(current2.getWriteCount$runtime_release());
                        u1h u1hVar = u1h.a;
                    }
                }
                return aVar3;
            } catch (Throwable th2) {
                int size3 = pqaVarDerivedStateObservers.getSize();
                if (size3 > 0) {
                    a04[] content3 = pqaVarDerivedStateObservers.getContent();
                    do {
                        content3[i2].done(this);
                        i2++;
                    } while (i2 < size3);
                }
                throw th2;
            }
        }
        if (z) {
            pqa<a04> pqaVarDerivedStateObservers2 = j7f.derivedStateObservers();
            int size4 = pqaVarDerivedStateObservers2.getSize();
            if (size4 > 0) {
                a04[] content4 = pqaVarDerivedStateObservers2.getContent();
                int i5 = 0;
                do {
                    content4[i5].start(this);
                    i5++;
                } while (i5 < size4);
            }
            try {
                f3b<qff> dependencies = aVar.getDependencies();
                tu7 tu7Var3 = (tu7) k7f.a.get();
                if (tu7Var3 == null) {
                    tu7Var3 = new tu7(0);
                    k7f.a.set(tu7Var3);
                }
                int element2 = tu7Var3.getElement();
                Object[] objArr = dependencies.b;
                int[] iArr = dependencies.c;
                long[] jArr = dependencies.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i6 = 0;
                    while (true) {
                        long j = jArr[i6];
                        long[] jArr2 = jArr;
                        if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i6 != length) {
                                break;
                                break;
                            }
                            i6++;
                            jArr = jArr2;
                        } else {
                            int i7 = 8;
                            int i8 = 8 - ((~(i6 - length)) >>> 31);
                            int i9 = 0;
                            while (i9 < i8) {
                                if ((j & 255) < 128) {
                                    int i10 = (i6 << 3) + i9;
                                    qff qffVar = (qff) objArr[i10];
                                    tu7Var3.setElement(element2 + iArr[i10]);
                                    gm6<Object, u1h> readObserver = j6fVar.getReadObserver();
                                    if (readObserver != null) {
                                        readObserver.invoke(qffVar);
                                    }
                                    i = 8;
                                } else {
                                    i = i7;
                                }
                                j >>= i;
                                i9++;
                                i7 = i;
                            }
                            if (i8 != i7) {
                                break;
                            }
                            if (i6 != length) {
                                break;
                            }
                            i6++;
                            jArr = jArr2;
                        }
                    }
                }
                tu7Var3.setElement(element2);
                u1h u1hVar2 = u1h.a;
                int size5 = pqaVarDerivedStateObservers2.getSize();
                if (size5 > 0) {
                    a04[] content5 = pqaVarDerivedStateObservers2.getContent();
                    int i11 = 0;
                    do {
                        content5[i11].done(this);
                        i11++;
                    } while (i11 < size5);
                }
            } catch (Throwable th3) {
                int size6 = pqaVarDerivedStateObservers2.getSize();
                if (size6 > 0) {
                    a04[] content6 = pqaVarDerivedStateObservers2.getContent();
                    int i12 = 0;
                    do {
                        content6[i12].done(this);
                        i12++;
                    } while (i12 < size6);
                }
                throw th3;
            }
        }
        return aVar3;
    }

    private final String displayValue() {
        a aVar = (a) x6f.current(this.e);
        return aVar.isValid(this, j6f.e.getCurrent()) ? String.valueOf(aVar.getResult()) : "<Not calculated>";
    }

    public static /* synthetic */ void getDebuggerDisplayValue$annotations() {
    }

    @dza
    public final sff current(@dza j6f j6fVar) {
        return currentRecord((a) x6f.current(this.e, j6fVar), j6fVar, false, this.c);
    }

    @Override // defpackage.zz3
    @dza
    public zz3.a<T> getCurrentRecord() {
        j6f current = j6f.e.getCurrent();
        return currentRecord((a) x6f.current(this.e, current), current, false, this.c);
    }

    @fb8(name = "getDebuggerDisplayValue")
    @k1b
    public final T getDebuggerDisplayValue() {
        a aVar = (a) x6f.current(this.e);
        if (aVar.isValid(this, j6f.e.getCurrent())) {
            return (T) aVar.getResult();
        }
        return null;
    }

    @Override // defpackage.qff
    @dza
    public sff getFirstStateRecord() {
        return this.e;
    }

    @Override // defpackage.zz3
    @k1b
    public h7f<T> getPolicy() {
        return this.d;
    }

    @Override // defpackage.bff
    public T getValue() {
        j6f.a aVar = j6f.e;
        gm6<Object, u1h> readObserver = aVar.getCurrent().getReadObserver();
        if (readObserver != null) {
            readObserver.invoke(this);
        }
        j6f current = aVar.getCurrent();
        return (T) currentRecord((a) x6f.current(this.e, current), current, true, this.c).getResult();
    }

    @Override // defpackage.qff
    public void prependStateRecord(@dza sff sffVar) {
        t08.checkNotNull(sffVar, "null cannot be cast to non-null type androidx.compose.runtime.DerivedSnapshotState.ResultRecord<T of androidx.compose.runtime.DerivedSnapshotState>");
        this.e = (a) sffVar;
    }

    @dza
    public String toString() {
        return "DerivedState(value=" + displayValue() + ")@" + hashCode();
    }
}
