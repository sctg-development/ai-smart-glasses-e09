package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nSaveableStateRegistry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SaveableStateRegistry.kt\nandroidx/compose/runtime/saveable/SaveableStateRegistryImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,171:1\n1#2:172\n361#3,7:173\n215#4,2:180\n*S KotlinDebug\n*F\n+ 1 SaveableStateRegistry.kt\nandroidx/compose/runtime/saveable/SaveableStateRegistryImpl\n*L\n131#1:173,7\n146#1:180,2\n*E\n"})
public final class e3e implements d3e {

    @dza
    public final gm6<Object, Boolean> a;

    @dza
    public final Map<String, List<Object>> b;

    @dza
    public final Map<String, List<dm6<Object>>> c;

    public static final class a implements d3e.a {
        public final /* synthetic */ String b;
        public final /* synthetic */ dm6<Object> c;

        public a(String str, dm6<? extends Object> dm6Var) {
            this.b = str;
            this.c = dm6Var;
        }

        @Override // d3e.a
        public void unregister() {
            List list = (List) e3e.this.c.remove(this.b);
            if (list != null) {
                list.remove(this.c);
            }
            if (list == null || list.isEmpty()) {
                return;
            }
            e3e.this.c.put(this.b, list);
        }
    }

    public e3e(@k1b Map<String, ? extends List<? extends Object>> map, @dza gm6<Object, Boolean> gm6Var) {
        Map<String, List<Object>> mutableMap;
        this.a = gm6Var;
        this.b = (map == null || (mutableMap = pg9.toMutableMap(map)) == null) ? new LinkedHashMap<>() : mutableMap;
        this.c = new LinkedHashMap();
    }

    @Override // defpackage.d3e
    public boolean canBeSaved(@dza Object obj) {
        return this.a.invoke(obj).booleanValue();
    }

    @Override // defpackage.d3e
    @k1b
    public Object consumeRestored(@dza String str) {
        List<Object> listRemove = this.b.remove(str);
        if (listRemove == null || listRemove.isEmpty()) {
            return null;
        }
        if (listRemove.size() > 1) {
            this.b.put(str, listRemove.subList(1, listRemove.size()));
        }
        return listRemove.get(0);
    }

    @Override // defpackage.d3e
    @dza
    public Map<String, List<Object>> performSave() {
        Map<String, List<Object>> mutableMap = pg9.toMutableMap(this.b);
        for (Map.Entry<String, List<dm6<Object>>> entry : this.c.entrySet()) {
            String key = entry.getKey();
            List<dm6<Object>> value = entry.getValue();
            if (value.size() == 1) {
                Object objInvoke = value.get(0).invoke();
                if (objInvoke == null) {
                    continue;
                } else {
                    if (!canBeSaved(objInvoke)) {
                        throw new IllegalStateException(egd.generateCannotBeSavedErrorMessage(objInvoke).toString());
                    }
                    mutableMap.put(key, t82.arrayListOf(objInvoke));
                }
            } else {
                int size = value.size();
                ArrayList arrayList = new ArrayList(size);
                for (int i = 0; i < size; i++) {
                    Object objInvoke2 = value.get(i).invoke();
                    if (objInvoke2 != null && !canBeSaved(objInvoke2)) {
                        throw new IllegalStateException(egd.generateCannotBeSavedErrorMessage(objInvoke2).toString());
                    }
                    arrayList.add(objInvoke2);
                }
                mutableMap.put(key, arrayList);
            }
        }
        return mutableMap;
    }

    @Override // defpackage.d3e
    @dza
    public d3e.a registerProvider(@dza String str, @dza dm6<? extends Object> dm6Var) {
        if (f3e.fastIsBlank(str)) {
            throw new IllegalArgumentException("Registered key is empty or blank");
        }
        Map<String, List<dm6<Object>>> map = this.c;
        List<dm6<Object>> arrayList = map.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            map.put(str, arrayList);
        }
        arrayList.add(dm6Var);
        return new a(str, dm6Var);
    }
}
