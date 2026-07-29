package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nViewInterop.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewInterop.android.kt\nandroidx/compose/ui/node/MergedViewAdapter\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,92:1\n116#2,2:93\n33#2,6:95\n118#2:101\n33#2,6:102\n33#2,6:108\n33#2,6:114\n*S KotlinDebug\n*F\n+ 1 ViewInterop.android.kt\nandroidx/compose/ui/node/MergedViewAdapter\n*L\n48#1:93,2\n48#1:95,6\n48#1:101\n56#1:102,6\n60#1:108,6\n64#1:114,6\n*E\n"})
public final class oba implements ofh {
    public static final int c = 8;
    public final int a;

    @dza
    public final List<ofh> b = new ArrayList();

    @Override // defpackage.ofh
    public void didInsert(@dza View view, @dza ViewGroup viewGroup) {
        List<ofh> list = this.b;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            list.get(i).didInsert(view, viewGroup);
        }
    }

    @Override // defpackage.ofh
    public void didUpdate(@dza View view, @dza ViewGroup viewGroup) {
        List<ofh> list = this.b;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            list.get(i).didUpdate(view, viewGroup);
        }
    }

    @dza
    public final <T extends ofh> T get(int i, @dza dm6<? extends T> dm6Var) {
        ofh ofhVar;
        List<ofh> adapters = getAdapters();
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
        getAdapters().add(tInvoke);
        return tInvoke;
    }

    @dza
    public final List<ofh> getAdapters() {
        return this.b;
    }

    @Override // defpackage.ofh
    public int getId() {
        return this.a;
    }

    @Override // defpackage.ofh
    public void willInsert(@dza View view, @dza ViewGroup viewGroup) {
        List<ofh> list = this.b;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            list.get(i).willInsert(view, viewGroup);
        }
    }
}
