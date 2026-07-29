package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nSnapshotStateMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotStateMap.kt\nandroidx/compose/runtime/snapshots/SnapshotStateMap\n+ 2 Snapshot.kt\nandroidx/compose/runtime/snapshots/SnapshotKt\n+ 3 ActualJvm.jvm.kt\nandroidx/compose/runtime/ActualJvm_jvmKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,372:1\n166#1:374\n133#1:375\n167#1,2:377\n137#1:379\n169#1,3:386\n174#1:392\n140#1,5:393\n145#1:399\n133#1:400\n146#1,7:402\n137#1:409\n153#1,6:415\n161#1,3:424\n140#1,5:427\n145#1:433\n133#1:434\n146#1,7:436\n137#1:443\n153#1,6:449\n161#1,3:458\n140#1,5:461\n145#1:467\n133#1:468\n146#1,7:470\n137#1:477\n153#1,6:483\n161#1,3:492\n140#1,5:498\n145#1:504\n133#1:505\n146#1,7:507\n137#1:514\n153#1,6:520\n161#1,3:529\n133#1:532\n133#1:545\n137#1:547\n133#1:558\n137#1:560\n2420#2:373\n2420#2:376\n2313#2,2:380\n1843#2:382\n2315#2,2:384\n2317#2,3:389\n2420#2:401\n2313#2,2:410\n1843#2:412\n2315#2,2:413\n2317#2,3:421\n2420#2:435\n2313#2,2:444\n1843#2:446\n2315#2,2:447\n2317#2,3:455\n2420#2:469\n2313#2,2:478\n1843#2:480\n2315#2,2:481\n2317#2,3:489\n2420#2:506\n2313#2,2:515\n1843#2:517\n2315#2,2:518\n2317#2,3:526\n2420#2:533\n2420#2:534\n2313#2,2:535\n1843#2:537\n2315#2,5:539\n2420#2:546\n2313#2,2:548\n1843#2:550\n2315#2,2:552\n2317#2,3:555\n2420#2:559\n2313#2,2:561\n1843#2:563\n2315#2,2:565\n2317#2,3:568\n89#3:383\n89#3:398\n89#3:432\n89#3:466\n89#3:503\n89#3:538\n89#3:544\n89#3:551\n89#3:554\n89#3:564\n89#3:567\n288#4,2:495\n1#5:497\n*S KotlinDebug\n*F\n+ 1 SnapshotStateMap.kt\nandroidx/compose/runtime/snapshots/SnapshotStateMap\n*L\n81#1:374\n81#1:375\n81#1:377,2\n81#1:379\n81#1:386,3\n81#1:392\n82#1:393,5\n82#1:399\n82#1:400\n82#1:402,7\n82#1:409\n82#1:415,6\n82#1:424,3\n83#1:427,5\n83#1:433\n83#1:434\n83#1:436,7\n83#1:443\n83#1:449,6\n83#1:458,3\n84#1:461,5\n84#1:467\n84#1:468\n84#1:470,7\n84#1:477\n84#1:483,6\n84#1:492,3\n97#1:498,5\n97#1:504\n97#1:505\n97#1:507,7\n97#1:514\n97#1:520,6\n97#1:529,3\n129#1:532\n145#1:545\n152#1:547\n166#1:558\n168#1:560\n77#1:373\n81#1:376\n81#1:380,2\n81#1:382\n81#1:384,2\n81#1:389,3\n82#1:401\n82#1:410,2\n82#1:412\n82#1:413,2\n82#1:421,3\n83#1:435\n83#1:444,2\n83#1:446\n83#1:447,2\n83#1:455,3\n84#1:469\n84#1:478,2\n84#1:480\n84#1:481,2\n84#1:489,3\n97#1:506\n97#1:515,2\n97#1:517\n97#1:518,2\n97#1:526,3\n129#1:533\n133#1:534\n137#1:535,2\n137#1:537\n137#1:539,5\n145#1:546\n152#1:548,2\n152#1:550\n152#1:552,2\n152#1:555,3\n166#1:559\n168#1:561,2\n168#1:563\n168#1:565,2\n168#1:568,3\n81#1:383\n82#1:398\n83#1:432\n84#1:466\n97#1:503\n137#1:538\n144#1:544\n152#1:551\n153#1:554\n168#1:564\n169#1:567\n89#1:495,2\n*E\n"})
@edf
public final class r7f<K, V> implements qff, Map<K, V>, ic8 {
    public static final int e = 0;

    @dza
    public sff a;

    @dza
    public final Set<Map.Entry<K, V>> b;

    @dza
    public final Set<K> c;

    @dza
    public final Collection<V> d;

    @p9f({"SMAP\nSnapshotStateMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotStateMap.kt\nandroidx/compose/runtime/snapshots/SnapshotStateMap$StateMapStateRecord\n+ 2 ActualJvm.jvm.kt\nandroidx/compose/runtime/ActualJvm_jvmKt\n*L\n1#1,372:1\n89#2:373\n*S KotlinDebug\n*F\n+ 1 SnapshotStateMap.kt\nandroidx/compose/runtime/snapshots/SnapshotStateMap$StateMapStateRecord\n*L\n186#1:373\n*E\n"})
    @ddf(parameters = 0)
    public static final class a<K, V> extends sff {
        public static final int f = 8;

        @dza
        public rac<K, ? extends V> d;
        public int e;

        public a(@dza rac<K, ? extends V> racVar) {
            this.d = racVar;
        }

        @Override // defpackage.sff
        public void assign(@dza sff sffVar) {
            t08.checkNotNull(sffVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord, V of androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord>");
            a aVar = (a) sffVar;
            synchronized (s7f.a) {
                this.d = aVar.d;
                this.e = aVar.e;
                u1h u1hVar = u1h.a;
            }
        }

        @Override // defpackage.sff
        @dza
        public sff create() {
            return new a(this.d);
        }

        @dza
        public final rac<K, V> getMap$runtime_release() {
            return this.d;
        }

        public final int getModification$runtime_release() {
            return this.e;
        }

        public final void setMap$runtime_release(@dza rac<K, ? extends V> racVar) {
            this.d = racVar;
        }

        public final void setModification$runtime_release(int i) {
            this.e = i;
        }
    }

    public r7f() {
        rac racVarPersistentHashMapOf = z75.persistentHashMapOf();
        a aVar = new a(racVarPersistentHashMapOf);
        if (j6f.e.isInSnapshot()) {
            a aVar2 = new a(racVarPersistentHashMapOf);
            aVar2.setSnapshotId$runtime_release(1);
            aVar.setNext$runtime_release(aVar2);
        }
        this.a = aVar;
        this.b = new b7f(this);
        this.c = new c7f(this);
        this.d = new e7f(this);
    }

    public static /* synthetic */ void getDebuggerDisplayValue$annotations() {
    }

    public static /* synthetic */ void getReadable$runtime_release$annotations() {
    }

    private final <R> R mutate(gm6<? super Map<K, V>, ? extends R> gm6Var) {
        rac<K, V> map$runtime_release;
        int modification$runtime_release;
        R rInvoke;
        j6f current;
        boolean z;
        do {
            synchronized (s7f.a) {
                try {
                    sff firstStateRecord = getFirstStateRecord();
                    t08.checkNotNull(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                    a aVar = (a) x6f.current((a) firstStateRecord);
                    map$runtime_release = aVar.getMap$runtime_release();
                    modification$runtime_release = aVar.getModification$runtime_release();
                    u1h u1hVar = u1h.a;
                    wp7.finallyStart(1);
                } catch (Throwable th) {
                    wp7.finallyStart(1);
                    wp7.finallyEnd(1);
                    throw th;
                }
            }
            wp7.finallyEnd(1);
            t08.checkNotNull(map$runtime_release);
            rac.a<K, V> aVarBuilder = map$runtime_release.builder();
            rInvoke = gm6Var.invoke(aVarBuilder);
            rac<K, V> racVarBuild = aVarBuilder.build();
            if (t08.areEqual(racVarBuild, map$runtime_release)) {
                break;
            }
            sff firstStateRecord2 = getFirstStateRecord();
            t08.checkNotNull(firstStateRecord2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
            a aVar2 = (a) firstStateRecord2;
            x6f.getSnapshotInitializer();
            synchronized (x6f.getLock()) {
                try {
                    current = j6f.e.getCurrent();
                    a aVar3 = (a) x6f.writableRecord(aVar2, this, current);
                    synchronized (s7f.a) {
                        try {
                            if (aVar3.getModification$runtime_release() == modification$runtime_release) {
                                aVar3.setMap$runtime_release(racVarBuild);
                                aVar3.setModification$runtime_release(aVar3.getModification$runtime_release() + 1);
                                z = true;
                            } else {
                                z = false;
                            }
                            wp7.finallyStart(1);
                        } catch (Throwable th2) {
                            wp7.finallyStart(1);
                            wp7.finallyEnd(1);
                            throw th2;
                        }
                    }
                    wp7.finallyEnd(1);
                    wp7.finallyStart(1);
                } catch (Throwable th3) {
                    wp7.finallyStart(1);
                    wp7.finallyEnd(1);
                    throw th3;
                }
            }
            wp7.finallyEnd(1);
            x6f.notifyWrite(current, this);
        } while (!z);
        return rInvoke;
    }

    private final void update(gm6<? super rac<K, ? extends V>, ? extends rac<K, ? extends V>> gm6Var) {
        j6f current;
        sff firstStateRecord = getFirstStateRecord();
        t08.checkNotNull(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
        a aVar = (a) x6f.current((a) firstStateRecord);
        rac<K, ? extends V> racVarInvoke = gm6Var.invoke(aVar.getMap$runtime_release());
        if (racVarInvoke != aVar.getMap$runtime_release()) {
            sff firstStateRecord2 = getFirstStateRecord();
            t08.checkNotNull(firstStateRecord2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
            a aVar2 = (a) firstStateRecord2;
            x6f.getSnapshotInitializer();
            synchronized (x6f.getLock()) {
                try {
                    current = j6f.e.getCurrent();
                    a aVar3 = (a) x6f.writableRecord(aVar2, this, current);
                    synchronized (s7f.a) {
                        try {
                            aVar3.setMap$runtime_release(racVarInvoke);
                            aVar3.setModification$runtime_release(aVar3.getModification$runtime_release() + 1);
                            wp7.finallyStart(1);
                        } catch (Throwable th) {
                            wp7.finallyStart(1);
                            wp7.finallyEnd(1);
                            throw th;
                        }
                    }
                    wp7.finallyEnd(1);
                    wp7.finallyStart(1);
                } catch (Throwable th2) {
                    wp7.finallyStart(1);
                    wp7.finallyEnd(1);
                    throw th2;
                }
            }
            wp7.finallyEnd(1);
            x6f.notifyWrite(current, this);
        }
    }

    private final <R> R withCurrent(gm6<? super a<K, V>, ? extends R> gm6Var) {
        sff firstStateRecord = getFirstStateRecord();
        t08.checkNotNull(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
        return gm6Var.invoke(x6f.current((a) firstStateRecord));
    }

    private final <R> R writable(gm6<? super a<K, V>, ? extends R> gm6Var) {
        j6f current;
        R rInvoke;
        sff firstStateRecord = getFirstStateRecord();
        t08.checkNotNull(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
        a aVar = (a) firstStateRecord;
        x6f.getSnapshotInitializer();
        synchronized (x6f.getLock()) {
            try {
                current = j6f.e.getCurrent();
                rInvoke = gm6Var.invoke(x6f.writableRecord(aVar, this, current));
                wp7.finallyStart(1);
            } catch (Throwable th) {
                wp7.finallyStart(1);
                wp7.finallyEnd(1);
                throw th;
            }
        }
        wp7.finallyEnd(1);
        x6f.notifyWrite(current, this);
        return rInvoke;
    }

    public final boolean all$runtime_release(@dza gm6<? super Map.Entry<? extends K, ? extends V>, Boolean> gm6Var) {
        Iterator<E> it = ((nl7) getReadable$runtime_release().getMap$runtime_release().entrySet()).iterator();
        while (it.hasNext()) {
            if (!gm6Var.invoke((Map.Entry) it.next()).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public final boolean any$runtime_release(@dza gm6<? super Map.Entry<? extends K, ? extends V>, Boolean> gm6Var) {
        Iterator<E> it = ((nl7) getReadable$runtime_release().getMap$runtime_release().entrySet()).iterator();
        while (it.hasNext()) {
            if (gm6Var.invoke((Map.Entry) it.next()).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map
    public void clear() {
        j6f current;
        sff firstStateRecord = getFirstStateRecord();
        t08.checkNotNull(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
        a aVar = (a) x6f.current((a) firstStateRecord);
        aVar.getMap$runtime_release();
        rac<K, V> racVarPersistentHashMapOf = z75.persistentHashMapOf();
        if (racVarPersistentHashMapOf != aVar.getMap$runtime_release()) {
            sff firstStateRecord2 = getFirstStateRecord();
            t08.checkNotNull(firstStateRecord2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
            a aVar2 = (a) firstStateRecord2;
            x6f.getSnapshotInitializer();
            synchronized (x6f.getLock()) {
                current = j6f.e.getCurrent();
                a aVar3 = (a) x6f.writableRecord(aVar2, this, current);
                synchronized (s7f.a) {
                    aVar3.setMap$runtime_release(racVarPersistentHashMapOf);
                    aVar3.setModification$runtime_release(aVar3.getModification$runtime_release() + 1);
                }
            }
            x6f.notifyWrite(current, this);
        }
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return getReadable$runtime_release().getMap$runtime_release().containsKey(obj);
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return getReadable$runtime_release().getMap$runtime_release().containsValue(obj);
    }

    @Override // java.util.Map
    public final /* bridge */ Set<Map.Entry<K, V>> entrySet() {
        return getEntries();
    }

    @Override // java.util.Map
    @k1b
    public V get(Object obj) {
        return getReadable$runtime_release().getMap$runtime_release().get(obj);
    }

    @fb8(name = "getDebuggerDisplayValue")
    @dza
    public final Map<K, V> getDebuggerDisplayValue() {
        sff firstStateRecord = getFirstStateRecord();
        t08.checkNotNull(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
        return ((a) x6f.current((a) firstStateRecord)).getMap$runtime_release();
    }

    @dza
    public Set<Map.Entry<K, V>> getEntries() {
        return this.b;
    }

    @Override // defpackage.qff
    @dza
    public sff getFirstStateRecord() {
        return this.a;
    }

    @dza
    public Set<K> getKeys() {
        return this.c;
    }

    public final int getModification$runtime_release() {
        return getReadable$runtime_release().getModification$runtime_release();
    }

    @dza
    public final a<K, V> getReadable$runtime_release() {
        sff firstStateRecord = getFirstStateRecord();
        t08.checkNotNull(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
        return (a) x6f.readable((a) firstStateRecord, this);
    }

    public int getSize() {
        return getReadable$runtime_release().getMap$runtime_release().size();
    }

    @dza
    public Collection<V> getValues() {
        return this.d;
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return getReadable$runtime_release().getMap$runtime_release().isEmpty();
    }

    @Override // java.util.Map
    public final /* bridge */ Set<K> keySet() {
        return getKeys();
    }

    @Override // defpackage.qff
    public void prependStateRecord(@dza sff sffVar) {
        t08.checkNotNull(sffVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
        this.a = (a) sffVar;
    }

    @Override // java.util.Map
    @k1b
    public V put(K k, V v) {
        rac<K, V> map$runtime_release;
        int modification$runtime_release;
        V vPut;
        j6f current;
        boolean z;
        do {
            synchronized (s7f.a) {
                sff firstStateRecord = getFirstStateRecord();
                t08.checkNotNull(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                a aVar = (a) x6f.current((a) firstStateRecord);
                map$runtime_release = aVar.getMap$runtime_release();
                modification$runtime_release = aVar.getModification$runtime_release();
                u1h u1hVar = u1h.a;
            }
            t08.checkNotNull(map$runtime_release);
            rac.a<K, V> aVarBuilder = map$runtime_release.builder();
            vPut = aVarBuilder.put(k, v);
            rac<K, V> racVarBuild = aVarBuilder.build();
            if (t08.areEqual(racVarBuild, map$runtime_release)) {
                break;
            }
            sff firstStateRecord2 = getFirstStateRecord();
            t08.checkNotNull(firstStateRecord2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
            a aVar2 = (a) firstStateRecord2;
            x6f.getSnapshotInitializer();
            synchronized (x6f.getLock()) {
                current = j6f.e.getCurrent();
                a aVar3 = (a) x6f.writableRecord(aVar2, this, current);
                synchronized (s7f.a) {
                    if (aVar3.getModification$runtime_release() == modification$runtime_release) {
                        aVar3.setMap$runtime_release(racVarBuild);
                        z = true;
                        aVar3.setModification$runtime_release(aVar3.getModification$runtime_release() + 1);
                    } else {
                        z = false;
                    }
                }
            }
            x6f.notifyWrite(current, this);
        } while (!z);
        return vPut;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0077 */
    @Override // java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void putAll(@defpackage.dza java.util.Map<? extends K, ? extends V> r8) {
        /*
            r7 = this;
        L0:
            java.lang.Object r0 = defpackage.s7f.access$getSync$p()
            monitor-enter(r0)
            sff r1 = r7.getFirstStateRecord()     // Catch: java.lang.Throwable -> L7e
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>"
            defpackage.t08.checkNotNull(r1, r2)     // Catch: java.lang.Throwable -> L7e
            r7f$a r1 = (r7f.a) r1     // Catch: java.lang.Throwable -> L7e
            sff r1 = defpackage.x6f.current(r1)     // Catch: java.lang.Throwable -> L7e
            r7f$a r1 = (r7f.a) r1     // Catch: java.lang.Throwable -> L7e
            rac r2 = r1.getMap$runtime_release()     // Catch: java.lang.Throwable -> L7e
            int r1 = r1.getModification$runtime_release()     // Catch: java.lang.Throwable -> L7e
            u1h r3 = defpackage.u1h.a     // Catch: java.lang.Throwable -> L7e
            monitor-exit(r0)
            defpackage.t08.checkNotNull(r2)
            rac$a r0 = r2.builder()
            r0.putAll(r8)
            rac r0 = r0.build()
            boolean r2 = defpackage.t08.areEqual(r0, r2)
            if (r2 != 0) goto L7d
            sff r2 = r7.getFirstStateRecord()
            java.lang.String r3 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>"
            defpackage.t08.checkNotNull(r2, r3)
            r7f$a r2 = (r7f.a) r2
            defpackage.x6f.getSnapshotInitializer()
            java.lang.Object r3 = defpackage.x6f.getLock()
            monitor-enter(r3)
            j6f$a r4 = defpackage.j6f.e     // Catch: java.lang.Throwable -> L77
            j6f r4 = r4.getCurrent()     // Catch: java.lang.Throwable -> L77
            sff r2 = defpackage.x6f.writableRecord(r2, r7, r4)     // Catch: java.lang.Throwable -> L77
            r7f$a r2 = (r7f.a) r2     // Catch: java.lang.Throwable -> L77
            java.lang.Object r5 = defpackage.s7f.access$getSync$p()     // Catch: java.lang.Throwable -> L77
            monitor-enter(r5)     // Catch: java.lang.Throwable -> L77
            int r6 = r2.getModification$runtime_release()     // Catch: java.lang.Throwable -> L6c
            if (r6 != r1) goto L6e
            r2.setMap$runtime_release(r0)     // Catch: java.lang.Throwable -> L6c
            int r0 = r2.getModification$runtime_release()     // Catch: java.lang.Throwable -> L6c
            r1 = 1
            int r0 = r0 + r1
            r2.setModification$runtime_release(r0)     // Catch: java.lang.Throwable -> L6c
            goto L6f
        L6c:
            r8 = move-exception
            goto L79
        L6e:
            r1 = 0
        L6f:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L77
            monitor-exit(r3)
            defpackage.x6f.notifyWrite(r4, r7)
            if (r1 == 0) goto L0
            goto L7d
        L77:
            r8 = move-exception
            goto L7b
        L79:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L77
            throw r8     // Catch: java.lang.Throwable -> L77
        L7b:
            monitor-exit(r3)
            throw r8
        L7d:
            return
        L7e:
            r8 = move-exception
            monitor-exit(r0)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r7f.putAll(java.util.Map):void");
    }

    @Override // java.util.Map
    @k1b
    public V remove(Object obj) {
        rac<K, V> map$runtime_release;
        int modification$runtime_release;
        V vRemove;
        j6f current;
        boolean z;
        do {
            synchronized (s7f.a) {
                sff firstStateRecord = getFirstStateRecord();
                t08.checkNotNull(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                a aVar = (a) x6f.current((a) firstStateRecord);
                map$runtime_release = aVar.getMap$runtime_release();
                modification$runtime_release = aVar.getModification$runtime_release();
                u1h u1hVar = u1h.a;
            }
            t08.checkNotNull(map$runtime_release);
            rac.a<K, V> aVarBuilder = map$runtime_release.builder();
            vRemove = aVarBuilder.remove(obj);
            rac<K, V> racVarBuild = aVarBuilder.build();
            if (t08.areEqual(racVarBuild, map$runtime_release)) {
                break;
            }
            sff firstStateRecord2 = getFirstStateRecord();
            t08.checkNotNull(firstStateRecord2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
            a aVar2 = (a) firstStateRecord2;
            x6f.getSnapshotInitializer();
            synchronized (x6f.getLock()) {
                current = j6f.e.getCurrent();
                a aVar3 = (a) x6f.writableRecord(aVar2, this, current);
                synchronized (s7f.a) {
                    if (aVar3.getModification$runtime_release() == modification$runtime_release) {
                        aVar3.setMap$runtime_release(racVarBuild);
                        z = true;
                        aVar3.setModification$runtime_release(aVar3.getModification$runtime_release() + 1);
                    } else {
                        z = false;
                    }
                }
            }
            x6f.notifyWrite(current, this);
        } while (!z);
        return vRemove;
    }

    public final boolean removeIf$runtime_release(@dza gm6<? super Map.Entry<K, V>, Boolean> gm6Var) {
        rac<K, V> map$runtime_release;
        int modification$runtime_release;
        j6f current;
        boolean z;
        boolean z2 = false;
        do {
            synchronized (s7f.a) {
                try {
                    sff firstStateRecord = getFirstStateRecord();
                    t08.checkNotNull(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                    a aVar = (a) x6f.current((a) firstStateRecord);
                    map$runtime_release = aVar.getMap$runtime_release();
                    modification$runtime_release = aVar.getModification$runtime_release();
                    u1h u1hVar = u1h.a;
                    wp7.finallyStart(1);
                } catch (Throwable th) {
                    wp7.finallyStart(1);
                    wp7.finallyEnd(1);
                    throw th;
                }
            }
            wp7.finallyEnd(1);
            t08.checkNotNull(map$runtime_release);
            rac.a<K, V> aVarBuilder = map$runtime_release.builder();
            for (Map.Entry<K, V> entry : entrySet()) {
                if (gm6Var.invoke(entry).booleanValue()) {
                    aVarBuilder.remove(entry.getKey());
                    z2 = true;
                }
            }
            u1h u1hVar2 = u1h.a;
            rac<K, V> racVarBuild = aVarBuilder.build();
            if (t08.areEqual(racVarBuild, map$runtime_release)) {
                break;
            }
            sff firstStateRecord2 = getFirstStateRecord();
            t08.checkNotNull(firstStateRecord2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
            a aVar2 = (a) firstStateRecord2;
            x6f.getSnapshotInitializer();
            synchronized (x6f.getLock()) {
                try {
                    current = j6f.e.getCurrent();
                    a aVar3 = (a) x6f.writableRecord(aVar2, this, current);
                    synchronized (s7f.a) {
                        try {
                            if (aVar3.getModification$runtime_release() == modification$runtime_release) {
                                aVar3.setMap$runtime_release(racVarBuild);
                                aVar3.setModification$runtime_release(aVar3.getModification$runtime_release() + 1);
                                z = true;
                            } else {
                                z = false;
                            }
                            wp7.finallyStart(1);
                        } catch (Throwable th2) {
                            wp7.finallyStart(1);
                            wp7.finallyEnd(1);
                            throw th2;
                        }
                    }
                    wp7.finallyEnd(1);
                    wp7.finallyStart(1);
                } catch (Throwable th3) {
                    wp7.finallyStart(1);
                    wp7.finallyEnd(1);
                    throw th3;
                }
            }
            wp7.finallyEnd(1);
            x6f.notifyWrite(current, this);
        } while (!z);
        return z2;
    }

    public final boolean removeValue$runtime_release(V v) {
        Object next;
        Iterator<T> it = entrySet().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!t08.areEqual(((Map.Entry) next).getValue(), v));
        Map.Entry entry = (Map.Entry) next;
        if (entry == null) {
            return false;
        }
        remove(entry.getKey());
        return true;
    }

    @Override // java.util.Map
    public final /* bridge */ int size() {
        return getSize();
    }

    @dza
    public final Map<K, V> toMap() {
        return getReadable$runtime_release().getMap$runtime_release();
    }

    @dza
    public String toString() {
        sff firstStateRecord = getFirstStateRecord();
        t08.checkNotNull(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
        return "SnapshotStateMap(value=" + ((a) x6f.current((a) firstStateRecord)).getMap$runtime_release() + ")@" + hashCode();
    }

    @Override // java.util.Map
    public final /* bridge */ Collection<V> values() {
        return getValues();
    }
}
