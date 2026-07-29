package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nSnapshotStateMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotStateMap.kt\nandroidx/compose/runtime/snapshots/SnapshotMapEntrySet\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 SnapshotStateMap.kt\nandroidx/compose/runtime/snapshots/SnapshotStateMap\n+ 4 ActualJvm.jvm.kt\nandroidx/compose/runtime/ActualJvm_jvmKt\n+ 5 Snapshot.kt\nandroidx/compose/runtime/snapshots/SnapshotKt\n*L\n1#1,372:1\n1179#2,2:373\n1253#2,4:375\n1726#2,3:423\n96#3,2:379\n140#3,5:381\n145#3:387\n133#3:388\n146#3,5:390\n98#3,7:395\n151#3,2:402\n137#3:404\n153#3,6:410\n161#3,3:419\n105#3:422\n89#4:386\n2420#5:389\n2313#5,2:405\n1843#5:407\n2315#5,2:408\n2317#5,3:416\n*S KotlinDebug\n*F\n+ 1 SnapshotStateMap.kt\nandroidx/compose/runtime/snapshots/SnapshotMapEntrySet\n*L\n221#1:373,2\n221#1:375,4\n228#1:423,3\n222#1:379,2\n222#1:381,5\n222#1:387\n222#1:388\n222#1:390,5\n222#1:395,7\n222#1:402,2\n222#1:404\n222#1:410,6\n222#1:419,3\n222#1:422\n222#1:386\n222#1:389\n222#1:405,2\n222#1:407\n222#1:408,2\n222#1:416,3\n*E\n"})
public final class b7f<K, V> extends d7f<K, V, Map.Entry<K, V>> {
    public b7f(@dza r7f<K, V> r7fVar) {
        super(r7fVar);
    }

    @Override // java.util.Set, java.util.Collection
    public /* bridge */ /* synthetic */ boolean add(Object obj) {
        return ((Boolean) add((Map.Entry) obj)).booleanValue();
    }

    @Override // java.util.Set, java.util.Collection
    public /* bridge */ /* synthetic */ boolean addAll(Collection collection) {
        return ((Boolean) addAll(collection)).booleanValue();
    }

    @Override // java.util.Set, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (kug.isMutableMapEntry(obj)) {
            return contains((Map.Entry) obj);
        }
        return false;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean containsAll(@dza Collection<? extends Object> collection) {
        Collection<? extends Object> collection2 = collection;
        if ((collection2 instanceof Collection) && collection2.isEmpty()) {
            return true;
        }
        Iterator<T> it = collection2.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    @dza
    public Iterator<Map.Entry<K, V>> iterator() {
        return new mff(getMap(), ((nl7) getMap().getReadable$runtime_release().getMap$runtime_release().entrySet()).iterator());
    }

    @Override // java.util.Set, java.util.Collection
    public final /* bridge */ boolean remove(Object obj) {
        if (kug.isMutableMapEntry(obj)) {
            return remove((Map.Entry) obj);
        }
        return false;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean removeAll(@dza Collection<? extends Object> collection) {
        Iterator<? extends Object> it = collection.iterator();
        while (true) {
            boolean z = false;
            while (it.hasNext()) {
                if (getMap().remove(((Map.Entry) it.next()).getKey()) != null || z) {
                    z = true;
                }
            }
            return z;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Set, java.util.Collection
    public boolean retainAll(@dza Collection<? extends Object> collection) {
        rac<K, V> map$runtime_release;
        int modification$runtime_release;
        boolean z;
        j6f current;
        Collection<? extends Object> collection2 = collection;
        LinkedHashMap linkedHashMap = new LinkedHashMap(y6d.coerceAtLeast(og9.mapCapacity(u82.collectionSizeOrDefault(collection2, 10)), 16));
        Iterator<T> it = collection2.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            zvb zvbVar = rtg.to(entry.getKey(), entry.getValue());
            linkedHashMap.put(zvbVar.getFirst(), zvbVar.getSecond());
        }
        r7f<K, V> map = getMap();
        boolean z2 = false;
        do {
            synchronized (s7f.a) {
                sff firstStateRecord = map.getFirstStateRecord();
                t08.checkNotNull(firstStateRecord, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
                r7f.a aVar = (r7f.a) x6f.current((r7f.a) firstStateRecord);
                map$runtime_release = aVar.getMap$runtime_release();
                modification$runtime_release = aVar.getModification$runtime_release();
                u1h u1hVar = u1h.a;
            }
            t08.checkNotNull(map$runtime_release);
            rac.a<K, V> aVarBuilder = map$runtime_release.builder();
            Iterator<Map.Entry<K, V>> it2 = map.entrySet().iterator();
            while (true) {
                z = true;
                if (!it2.hasNext()) {
                    break;
                }
                Map.Entry<K, V> next = it2.next();
                if (!linkedHashMap.containsKey(next.getKey()) || !t08.areEqual(linkedHashMap.get(next.getKey()), next.getValue())) {
                    aVarBuilder.remove(next.getKey());
                    z2 = true;
                }
            }
            u1h u1hVar2 = u1h.a;
            rac<K, V> racVarBuild = aVarBuilder.build();
            if (t08.areEqual(racVarBuild, map$runtime_release)) {
                break;
            }
            sff firstStateRecord2 = map.getFirstStateRecord();
            t08.checkNotNull(firstStateRecord2, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap, V of androidx.compose.runtime.snapshots.SnapshotStateMap>");
            r7f.a aVar2 = (r7f.a) firstStateRecord2;
            x6f.getSnapshotInitializer();
            synchronized (x6f.getLock()) {
                current = j6f.e.getCurrent();
                r7f.a aVar3 = (r7f.a) x6f.writableRecord(aVar2, map, current);
                synchronized (s7f.a) {
                    if (aVar3.getModification$runtime_release() == modification$runtime_release) {
                        aVar3.setMap$runtime_release(racVarBuild);
                        aVar3.setModification$runtime_release(aVar3.getModification$runtime_release() + 1);
                    } else {
                        z = false;
                    }
                }
            }
            x6f.notifyWrite(current, map);
        } while (!z);
        return z2;
    }

    @dza
    public Void add(@dza Map.Entry<K, V> entry) {
        s7f.unsupported();
        throw new bg8();
    }

    @Override // java.util.Set, java.util.Collection
    @dza
    public Void addAll(@dza Collection<? extends Map.Entry<K, V>> collection) {
        s7f.unsupported();
        throw new bg8();
    }

    public boolean contains(@dza Map.Entry<K, V> entry) {
        return t08.areEqual(getMap().get(entry.getKey()), entry.getValue());
    }

    public boolean remove(@dza Map.Entry<K, V> entry) {
        return getMap().remove(entry.getKey()) != null;
    }
}
