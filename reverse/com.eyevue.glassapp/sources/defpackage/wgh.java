package defpackage;

import android.view.View;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nViewInterop.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewInterop.android.kt\nandroidx/compose/ui/node/ViewInterop_androidKt\n+ 2 ViewInterop.android.kt\nandroidx/compose/ui/node/MergedViewAdapter\n+ 3 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,92:1\n48#2:93\n49#2,4:103\n116#3,2:94\n33#3,6:96\n118#3:102\n*S KotlinDebug\n*F\n+ 1 ViewInterop.android.kt\nandroidx/compose/ui/node/ViewInterop_androidKt\n*L\n39#1:93\n39#1:103,4\n39#1:94,2\n39#1:96,6\n39#1:102\n*E\n"})
public final class wgh {
    public static final int a = tagKey("ViewAdapter");

    @dza
    @fpd({fpd.a.LIBRARY_GROUP})
    public static final <T extends ofh> T getOrAddAdapter(@dza View view, int i, @dza dm6<? extends T> dm6Var) {
        ofh ofhVar;
        oba viewAdapter = getViewAdapter(view);
        List<ofh> adapters = viewAdapter.getAdapters();
        int size = adapters.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                ofhVar = null;
                break;
            }
            ofhVar = adapters.get(i2);
            if (ofhVar.getId() == i) {
                break;
            }
            i2++;
        }
        T t = ofhVar instanceof ofh ? (T) ofhVar : null;
        if (t != null) {
            return t;
        }
        T tInvoke = dm6Var.invoke();
        viewAdapter.getAdapters().add(tInvoke);
        return tInvoke;
    }

    @dza
    public static final oba getViewAdapter(@dza View view) {
        int i = a;
        Object tag = view.getTag(i);
        oba obaVar = tag instanceof oba ? (oba) tag : null;
        if (obaVar != null) {
            return obaVar;
        }
        oba obaVar2 = new oba();
        view.setTag(i, obaVar2);
        return obaVar2;
    }

    @k1b
    public static final oba getViewAdapterIfExists(@dza View view) {
        Object tag = view.getTag(a);
        if (tag instanceof oba) {
            return (oba) tag;
        }
        return null;
    }

    public static final int tagKey(@dza String str) {
        return str.hashCode() | 50331648;
    }
}
