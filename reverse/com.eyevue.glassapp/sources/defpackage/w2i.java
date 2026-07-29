package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class w2i {
    public static final List a(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            a3i a3iVar = (a3i) it.next();
            Bundle bundle = new Bundle();
            bundle.putInt("event_type", a3iVar.a());
            bundle.putLong("event_timestamp", a3iVar.b());
            arrayList.add(bundle);
        }
        return arrayList;
    }

    public static final void b(int i, List list) {
        list.add(a3i.c(i, System.currentTimeMillis()));
    }
}
