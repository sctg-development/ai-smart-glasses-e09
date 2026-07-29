package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public class vj5 {
    public static wj5 a(Class<? extends wj5> cls) throws wj5.a {
        try {
            return cls.getConstructor(null).newInstance(null);
        } catch (Exception e) {
            throw new wj5.a(e);
        }
    }

    public static wj5 b(String str) throws wj5.a {
        try {
            return a(kz1.getClass(str).asSubclass(wj5.class));
        } catch (Exception e) {
            throw new wj5.a(e);
        }
    }

    public static sj5 createFilter(String str, xj5 xj5Var) throws wj5.a {
        return b(str).createFilter(xj5Var);
    }

    public static sj5 createFilterFromFilterSpec(hld hldVar, String str) throws wj5.a {
        j04 description = hldVar.getRunner().getDescription();
        String[] strArrSplit = str.contains("=") ? str.split("=", 2) : new String[]{str, ""};
        return createFilter(strArrSplit[0], new xj5(description, strArrSplit[1]));
    }

    public static sj5 createFilter(Class<? extends wj5> cls, xj5 xj5Var) throws wj5.a {
        return a(cls).createFilter(xj5Var);
    }
}
