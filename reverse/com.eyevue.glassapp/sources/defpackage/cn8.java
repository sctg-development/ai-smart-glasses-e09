package defpackage;

import androidx.compose.ui.layout.z;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@u55
public final class cn8 implements z {

    @dza
    public final ym8 a;

    @dza
    public final Map<Object, Integer> b = new LinkedHashMap();

    public cn8(@dza ym8 ym8Var) {
        this.a = ym8Var;
    }

    @Override // androidx.compose.ui.layout.z
    public boolean areCompatible(@k1b Object obj, @k1b Object obj2) {
        return t08.areEqual(this.a.getContentType(obj), this.a.getContentType(obj2));
    }

    @Override // androidx.compose.ui.layout.z
    public void getSlotsToRetain(@dza z.a aVar) {
        this.b.clear();
        Iterator<Object> it = aVar.iterator();
        while (it.hasNext()) {
            Object contentType = this.a.getContentType(it.next());
            Integer num = this.b.get(contentType);
            int iIntValue = num != null ? num.intValue() : 0;
            if (iIntValue == 7) {
                it.remove();
            } else {
                this.b.put(contentType, Integer.valueOf(iIntValue + 1));
            }
        }
    }
}
