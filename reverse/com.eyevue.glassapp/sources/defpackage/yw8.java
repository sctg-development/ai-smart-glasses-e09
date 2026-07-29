package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nListUtils.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ListUtils.android.kt\nandroidx/compose/ui/text/android/ListUtils_androidKt\n*L\n1#1,86:1\n33#1,6:87\n*S KotlinDebug\n*F\n+ 1 ListUtils.android.kt\nandroidx/compose/ui/text/android/ListUtils_androidKt\n*L\n55#1:87,6\n*E\n"})
public final class yw8 {
    public static final <T> void fastForEach(@dza List<? extends T> list, @dza gm6<? super T, u1h> gm6Var) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            gm6Var.invoke(list.get(i));
        }
    }

    @dza
    public static final <T, R, C extends Collection<? super R>> C fastMapTo(@dza List<? extends T> list, @dza C c, @dza gm6<? super T, ? extends R> gm6Var) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            c.add(gm6Var.invoke(list.get(i)));
        }
        return c;
    }

    @dza
    public static final <T, R> List<R> fastZipWithNext(@dza List<? extends T> list, @dza wm6<? super T, ? super T, ? extends R> wm6Var) {
        if (list.size() == 0 || list.size() == 1) {
            return t82.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        int i = 0;
        a06 a06Var = list.get(0);
        int lastIndex = t82.getLastIndex(list);
        while (i < lastIndex) {
            i++;
            T t = list.get(i);
            arrayList.add(wm6Var.invoke(a06Var, t));
            a06Var = t;
        }
        return arrayList;
    }
}
