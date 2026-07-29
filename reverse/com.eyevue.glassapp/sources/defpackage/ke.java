package defpackage;

import java.lang.reflect.Field;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nActual.jvm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Actual.jvm.kt\nandroidx/compose/ui/Actual_jvmKt\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,54:1\n6442#2:55\n33#3,6:56\n*S KotlinDebug\n*F\n+ 1 Actual.jvm.kt\nandroidx/compose/ui/Actual_jvmKt\n*L\n38#1:55\n39#1:56,6\n*E\n"})
public final class ke {

    @p9f({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 Actual.jvm.kt\nandroidx/compose/ui/Actual_jvmKt\n*L\n1#1,328:1\n38#2:329\n*E\n"})
    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return wd2.compareValues(((Field) t).getName(), ((Field) t2).getName());
        }
    }

    public static final boolean areObjectsOfSameType(@dza Object obj, @dza Object obj2) {
        return obj.getClass() == obj2.getClass();
    }

    @dza
    public static final Object classKeyForObject(@dza Object obj) {
        return obj.getClass();
    }

    public static final void tryPopulateReflectively(@dza ms7 ms7Var, @dza gha<?> ghaVar) {
        List listSortedWith = a80.sortedWith(ghaVar.getClass().getDeclaredFields(), new a());
        int size = listSortedWith.size();
        for (int i = 0; i < size; i++) {
            Field field = (Field) listSortedWith.get(i);
            if (!field.getDeclaringClass().isAssignableFrom(gha.class)) {
                try {
                    field.setAccessible(true);
                    ms7Var.getProperties().set(field.getName(), field.get(ghaVar));
                } catch (IllegalAccessException | SecurityException unused) {
                }
            }
        }
    }
}
