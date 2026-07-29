package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class cw4 extends uyb {
    public Class<?> a;

    public cw4(Class<?> cls) {
        this.a = cls;
    }

    @Override // defpackage.uyb
    public List<boc> getValueSources(tyb tybVar) {
        Object[] enumConstants = this.a.getEnumConstants();
        ArrayList arrayList = new ArrayList();
        for (Object obj : enumConstants) {
            arrayList.add(boc.forValue(obj.toString(), obj));
        }
        return arrayList;
    }
}
