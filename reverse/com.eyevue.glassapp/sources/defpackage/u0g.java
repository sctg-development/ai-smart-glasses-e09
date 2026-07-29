package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class u0g extends uyb {
    @Override // defpackage.uyb
    public List<boc> getValueSources(tyb tybVar) {
        ArrayList arrayList = new ArrayList();
        for (int i : ((t0g) tybVar.getAnnotation(t0g.class)).ints()) {
            arrayList.add(boc.forValue("ints", Integer.valueOf(i)));
        }
        return arrayList;
    }
}
