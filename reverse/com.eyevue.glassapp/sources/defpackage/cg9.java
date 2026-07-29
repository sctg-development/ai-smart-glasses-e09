package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class cg9 {

    /* JADX INFO: Add missing generic type declarations: [T] */
    @p9f({"SMAP\nMapSaver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MapSaver.kt\nandroidx/compose/runtime/saveable/MapSaverKt$mapSaver$1\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,55:1\n215#2,2:56\n*S KotlinDebug\n*F\n+ 1 MapSaver.kt\nandroidx/compose/runtime/saveable/MapSaverKt$mapSaver$1\n*L\n36#1:56,2\n*E\n"})
    public static final class a<T> extends ah8 implements wm6<q3e, T, List<? extends Object>> {
        public final /* synthetic */ wm6<q3e, T, Map<String, Object>> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(wm6<? super q3e, ? super T, ? extends Map<String, ? extends Object>> wm6Var) {
            super(2);
            this.a = wm6Var;
        }

        @Override // defpackage.wm6
        @dza
        public final List<Object> invoke(@dza q3e q3eVar, T t) {
            ArrayList arrayList = new ArrayList();
            for (Map.Entry<String, Object> entry : this.a.invoke(q3eVar, t).entrySet()) {
                arrayList.add(entry.getKey());
                arrayList.add(entry.getValue());
            }
            return arrayList;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @p9f({"SMAP\nMapSaver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MapSaver.kt\nandroidx/compose/runtime/saveable/MapSaverKt$mapSaver$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,55:1\n1#2:56\n*E\n"})
    public static final class b<T> extends ah8 implements gm6<List<? extends Object>, T> {
        public final /* synthetic */ gm6<Map<String, ? extends Object>, T> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(gm6<? super Map<String, ? extends Object>, ? extends T> gm6Var) {
            super(1);
            this.a = gm6Var;
        }

        @Override // defpackage.gm6
        @k1b
        public final T invoke(@dza List<? extends Object> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (list.size() % 2 != 0) {
                throw new IllegalStateException("non-zero remainder");
            }
            for (int i = 0; i < list.size(); i += 2) {
                Object obj = list.get(i);
                t08.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                linkedHashMap.put((String) obj, list.get(i + 1));
            }
            return this.a.invoke(linkedHashMap);
        }
    }

    @dza
    public static final <T> o3e<T, Object> mapSaver(@dza wm6<? super q3e, ? super T, ? extends Map<String, ? extends Object>> wm6Var, @dza gm6<? super Map<String, ? extends Object>, ? extends T> gm6Var) {
        return sw8.listSaver(new a(wm6Var), new b(gm6Var));
    }
}
