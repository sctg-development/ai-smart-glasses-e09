package defpackage;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY_GROUP_PREFIX})
public class gea {

    @dza
    public final Map<String, Integer> a = new HashMap();

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public boolean approveCall(@dza String str, int i) {
        t08.checkNotNullParameter(str, "name");
        Integer num = this.a.get(str);
        int iIntValue = num != null ? num.intValue() : 0;
        boolean z = (iIntValue & i) != 0;
        this.a.put(str, Integer.valueOf(i | iIntValue));
        return !z;
    }
}
