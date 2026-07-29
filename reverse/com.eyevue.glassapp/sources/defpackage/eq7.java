package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class eq7 implements dq7 {
    public final List<xy3> a;
    public final Map<String, ju8> b;

    public eq7(List<xy3> list, Map<String, ju8> map) {
        this.a = list;
        this.b = map;
    }

    @Override // defpackage.dq7
    public List<xy3> getCustomDelimiterProcessors() {
        return this.a;
    }

    @Override // defpackage.dq7
    public ju8 getLinkReferenceDefinition(String str) {
        return this.b.get(str);
    }
}
