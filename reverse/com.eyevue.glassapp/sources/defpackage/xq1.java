package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public abstract class xq1 implements wj5 {
    private List<Class<?>> parseCategories(String str) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        for (String str2 : str.split(",")) {
            arrayList.add(kz1.getClass(str2));
        }
        return arrayList;
    }

    public abstract sj5 a(List<Class<?>> list);

    @Override // defpackage.wj5
    public sj5 createFilter(xj5 xj5Var) throws wj5.a {
        try {
            return a(parseCategories(xj5Var.getArgs()));
        } catch (ClassNotFoundException e) {
            throw new wj5.a(e);
        }
    }
}
