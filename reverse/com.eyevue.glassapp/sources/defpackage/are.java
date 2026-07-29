package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
@fb8(name = "SharedPreferencesMigrationKt")
public final class are {

    @dza
    public static final Set<String> a = new LinkedHashSet();

    @p9f({"SMAP\nSharedPreferencesMigration.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedPreferencesMigration.android.kt\nandroidx/datastore/preferences/SharedPreferencesMigrationKt$getMigrationFunction$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,157:1\n1549#2:158\n1620#2,3:159\n515#3:162\n500#3,6:163\n*S KotlinDebug\n*F\n+ 1 SharedPreferencesMigration.android.kt\nandroidx/datastore/preferences/SharedPreferencesMigrationKt$getMigrationFunction$1\n*L\n108#1:158\n108#1:159,3\n111#1:162\n111#1:163,6\n*E\n"})
    @si3(c = "androidx.datastore.preferences.SharedPreferencesMigrationKt$getMigrationFunction$1", f = "SharedPreferencesMigration.android.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends yrf implements an6<cre, jrc, uy2<? super jrc>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public /* synthetic */ Object c;

        public a(uy2<? super a> uy2Var) {
            super(3, uy2Var);
        }

        @Override // defpackage.an6
        @k1b
        public final Object invoke(@dza cre creVar, @dza jrc jrcVar, @k1b uy2<? super jrc> uy2Var) {
            a aVar = new a(uy2Var);
            aVar.b = creVar;
            aVar.c = jrcVar;
            return aVar.invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            w08.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            opd.throwOnFailure(obj);
            cre creVar = (cre) this.b;
            jrc jrcVar = (jrc) this.c;
            Set<jrc.a<?>> setKeySet = jrcVar.asMap().keySet();
            ArrayList arrayList = new ArrayList(u82.collectionSizeOrDefault(setKeySet, 10));
            Iterator<T> it = setKeySet.iterator();
            while (it.hasNext()) {
                arrayList.add(((jrc.a) it.next()).getName());
            }
            Map<String, Object> all = creVar.getAll();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, Object> entry : all.entrySet()) {
                if (!arrayList.contains(entry.getKey())) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            spa mutablePreferences = jrcVar.toMutablePreferences();
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                String str = (String) entry2.getKey();
                Object value = entry2.getValue();
                if (value instanceof Boolean) {
                    mutablePreferences.set(orc.booleanKey(str), value);
                } else if (value instanceof Float) {
                    mutablePreferences.set(orc.floatKey(str), value);
                } else if (value instanceof Integer) {
                    mutablePreferences.set(orc.intKey(str), value);
                } else if (value instanceof Long) {
                    mutablePreferences.set(orc.longKey(str), value);
                } else if (value instanceof String) {
                    mutablePreferences.set(orc.stringKey(str), value);
                } else if (value instanceof Set) {
                    jrc.a<Set<String>> aVarStringSetKey = orc.stringSetKey(str);
                    t08.checkNotNull(value, "null cannot be cast to non-null type kotlin.collections.Set<kotlin.String>");
                    mutablePreferences.set(aVarStringSetKey, (Set) value);
                }
            }
            return mutablePreferences.toPreferences();
        }
    }

    @p9f({"SMAP\nSharedPreferencesMigration.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedPreferencesMigration.android.kt\nandroidx/datastore/preferences/SharedPreferencesMigrationKt$getShouldRunMigration$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,157:1\n1549#2:158\n1620#2,3:159\n1747#2,3:162\n*S KotlinDebug\n*F\n+ 1 SharedPreferencesMigration.android.kt\nandroidx/datastore/preferences/SharedPreferencesMigrationKt$getShouldRunMigration$1\n*L\n147#1:158\n147#1:159,3\n152#1:162,3\n*E\n"})
    @si3(c = "androidx.datastore.preferences.SharedPreferencesMigrationKt$getShouldRunMigration$1", f = "SharedPreferencesMigration.android.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends yrf implements wm6<jrc, uy2<? super Boolean>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ Set<String> c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Set<String> set, uy2<? super b> uy2Var) {
            super(2, uy2Var);
            this.c = set;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            b bVar = new b(this.c, uy2Var);
            bVar.b = obj;
            return bVar;
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza jrc jrcVar, @k1b uy2<? super Boolean> uy2Var) {
            return ((b) create(jrcVar, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            w08.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            opd.throwOnFailure(obj);
            Set<jrc.a<?>> setKeySet = ((jrc) this.b).asMap().keySet();
            ArrayList arrayList = new ArrayList(u82.collectionSizeOrDefault(setKeySet, 10));
            Iterator<T> it = setKeySet.iterator();
            while (it.hasNext()) {
                arrayList.add(((jrc.a) it.next()).getName());
            }
            boolean z = true;
            if (this.c != are.getMIGRATE_ALL_KEYS()) {
                Set<String> set = this.c;
                if ((set instanceof Collection) && set.isEmpty()) {
                    z = false;
                } else {
                    Iterator<T> it2 = set.iterator();
                    while (it2.hasNext()) {
                        if (!arrayList.contains((String) it2.next())) {
                        }
                    }
                    z = false;
                }
            }
            return fb1.boxBoolean(z);
        }
    }

    @gb8
    @dza
    public static final zqe<jrc> SharedPreferencesMigration(@dza dm6<? extends SharedPreferences> dm6Var) {
        t08.checkNotNullParameter(dm6Var, "produceSharedPreferences");
        return SharedPreferencesMigration$default(dm6Var, null, 2, null);
    }

    public static /* synthetic */ zqe SharedPreferencesMigration$default(dm6 dm6Var, Set set, int i, Object obj) {
        if ((i & 2) != 0) {
            set = a;
        }
        return SharedPreferencesMigration((dm6<? extends SharedPreferences>) dm6Var, (Set<String>) set);
    }

    @dza
    public static final Set<String> getMIGRATE_ALL_KEYS() {
        return a;
    }

    private static final an6<cre, jrc, uy2<? super jrc>, Object> getMigrationFunction() {
        return new a(null);
    }

    private static final wm6<jrc, uy2<? super Boolean>, Object> getShouldRunMigration(Set<String> set) {
        return new b(set, null);
    }

    @gb8
    @dza
    public static final zqe<jrc> SharedPreferencesMigration(@dza Context context, @dza String str) {
        t08.checkNotNullParameter(context, "context");
        t08.checkNotNullParameter(str, "sharedPreferencesName");
        return SharedPreferencesMigration$default(context, str, null, 4, null);
    }

    @gb8
    @dza
    public static final zqe<jrc> SharedPreferencesMigration(@dza dm6<? extends SharedPreferences> dm6Var, @dza Set<String> set) {
        t08.checkNotNullParameter(dm6Var, "produceSharedPreferences");
        t08.checkNotNullParameter(set, "keysToMigrate");
        if (set == a) {
            return new zqe<>(dm6Var, (Set) null, getShouldRunMigration(set), getMigrationFunction(), 2, (oo3) null);
        }
        return new zqe<>(dm6Var, set, getShouldRunMigration(set), getMigrationFunction());
    }

    public static /* synthetic */ zqe SharedPreferencesMigration$default(Context context, String str, Set set, int i, Object obj) {
        if ((i & 4) != 0) {
            set = a;
        }
        return SharedPreferencesMigration(context, str, set);
    }

    @gb8
    @dza
    public static final zqe<jrc> SharedPreferencesMigration(@dza Context context, @dza String str, @dza Set<String> set) {
        t08.checkNotNullParameter(context, "context");
        t08.checkNotNullParameter(str, "sharedPreferencesName");
        t08.checkNotNullParameter(set, "keysToMigrate");
        if (set == a) {
            return new zqe<>(context, str, null, getShouldRunMigration(set), getMigrationFunction(), 4, null);
        }
        return new zqe<>(context, str, set, getShouldRunMigration(set), getMigrationFunction());
    }
}
