package defpackage;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class y0d implements szf {
    public static final List<Exception> a = Collections.emptyList();

    @Override // defpackage.szf
    public List<Exception> validateTestClass(qzf qzfVar) {
        if (qzfVar.isPublic()) {
            return a;
        }
        return Collections.singletonList(new Exception("The class " + qzfVar.getName() + " is not public."));
    }
}
