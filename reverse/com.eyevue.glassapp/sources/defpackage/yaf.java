package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
@d17
@zj7(containerOf = {"R", "C", b15.X4})
@np4
public final class yaf<R, C, V> extends qfd<R, C, V> {
    public static final em7<Object, Object, Object> m = new yaf(qk7.of(), ml7.of(), ml7.of());
    public final uk7<R, uk7<C, V>> c;
    public final uk7<C, uk7<R, V>> d;
    public final int[] e;
    public final int[] f;

    /* JADX WARN: Multi-variable type inference failed */
    public yaf(qk7<lvf.a<R, C, V>> qk7Var, ml7<R> ml7Var, ml7<C> ml7Var2) {
        uk7 uk7VarP = lg9.p(ml7Var);
        LinkedHashMap linkedHashMapNewLinkedHashMap = lg9.newLinkedHashMap();
        i3h<R> it = ml7Var.iterator();
        while (it.hasNext()) {
            linkedHashMapNewLinkedHashMap.put(it.next(), new LinkedHashMap());
        }
        LinkedHashMap linkedHashMapNewLinkedHashMap2 = lg9.newLinkedHashMap();
        i3h<C> it2 = ml7Var2.iterator();
        while (it2.hasNext()) {
            linkedHashMapNewLinkedHashMap2.put(it2.next(), new LinkedHashMap());
        }
        int[] iArr = new int[qk7Var.size()];
        int[] iArr2 = new int[qk7Var.size()];
        for (int i = 0; i < qk7Var.size(); i++) {
            lvf.a<R, C, V> aVar = qk7Var.get(i);
            R rowKey = aVar.getRowKey();
            C columnKey = aVar.getColumnKey();
            V value = aVar.getValue();
            Integer num = (Integer) uk7VarP.get(rowKey);
            Objects.requireNonNull(num);
            iArr[i] = num.intValue();
            Map map = (Map) linkedHashMapNewLinkedHashMap.get(rowKey);
            Objects.requireNonNull(map);
            Map map2 = map;
            iArr2[i] = map2.size();
            k(rowKey, columnKey, map2.put(columnKey, value), value);
            Map map3 = (Map) linkedHashMapNewLinkedHashMap2.get(columnKey);
            Objects.requireNonNull(map3);
            map3.put(rowKey, value);
        }
        this.e = iArr;
        this.f = iArr2;
        uk7.d dVar = new uk7.d(linkedHashMapNewLinkedHashMap.size());
        for (Map.Entry entry : linkedHashMapNewLinkedHashMap.entrySet()) {
            dVar.put(entry.getKey(), uk7.copyOf((Map) entry.getValue()));
        }
        this.c = dVar.buildOrThrow();
        uk7.d dVar2 = new uk7.d(linkedHashMapNewLinkedHashMap2.size());
        for (Map.Entry entry2 : linkedHashMapNewLinkedHashMap2.entrySet()) {
            dVar2.put(entry2.getKey(), uk7.copyOf((Map) entry2.getValue()));
        }
        this.d = dVar2.buildOrThrow();
    }

    @Override // defpackage.qfd
    public lvf.a<R, C, V> getCell(int index) {
        Map.Entry<R, uk7<C, V>> entry = this.c.entrySet().asList().get(this.e[index]);
        uk7<C, V> value = entry.getValue();
        Map.Entry<C, V> entry2 = value.entrySet().asList().get(this.f[index]);
        return em7.f(entry.getKey(), entry2.getKey(), entry2.getValue());
    }

    @Override // defpackage.qfd
    public V getValue(int index) {
        uk7<C, V> uk7Var = this.c.values().asList().get(this.e[index]);
        return uk7Var.values().asList().get(this.f[index]);
    }

    @Override // defpackage.lvf
    public int size() {
        return this.e.length;
    }

    @Override // defpackage.qfd, defpackage.em7
    @g17
    @i48
    public Object writeReplace() {
        uk7 uk7VarP = lg9.p(columnKeySet());
        int[] iArr = new int[cellSet().size()];
        i3h<lvf.a<R, C, V>> it = cellSet().iterator();
        int i = 0;
        while (it.hasNext()) {
            Integer num = (Integer) uk7VarP.get(it.next().getColumnKey());
            Objects.requireNonNull(num);
            iArr[i] = num.intValue();
            i++;
        }
        return em7.b.a(this, this.e, iArr);
    }

    @Override // defpackage.em7, defpackage.lvf
    public uk7<C, Map<R, V>> columnMap() {
        return uk7.copyOf((Map) this.d);
    }

    @Override // defpackage.em7, defpackage.lvf
    public uk7<R, Map<C, V>> rowMap() {
        return uk7.copyOf((Map) this.c);
    }
}
