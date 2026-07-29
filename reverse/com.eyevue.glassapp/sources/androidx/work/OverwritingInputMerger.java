package androidx.work;

import defpackage.ar7;
import defpackage.kya;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class OverwritingInputMerger extends ar7 {
    @Override // defpackage.ar7
    @kya
    public b merge(@kya List<b> inputs) {
        b.a aVar = new b.a();
        HashMap map = new HashMap();
        Iterator<b> it = inputs.iterator();
        while (it.hasNext()) {
            map.putAll(it.next().getKeyValueMap());
        }
        aVar.putAll(map);
        return aVar.build();
    }
}
