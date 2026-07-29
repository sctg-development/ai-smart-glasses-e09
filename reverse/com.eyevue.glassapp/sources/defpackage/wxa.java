package defpackage;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class wxa {
    public final Map<Class<? extends jxa>, vxa> a = new HashMap(32);

    public void add(vxa vxaVar) {
        Iterator<Class<? extends jxa>> it = vxaVar.getNodeTypes().iterator();
        while (it.hasNext()) {
            this.a.put(it.next(), vxaVar);
        }
    }

    public void render(jxa jxaVar) {
        vxa vxaVar = this.a.get(jxaVar.getClass());
        if (vxaVar != null) {
            vxaVar.render(jxaVar);
        }
    }
}
