package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class o58 {
    public final List<String> a = new ArrayList();
    public final List<Class<?>> b = new ArrayList();
    public final List<Throwable> c = new ArrayList();

    public static class a extends Exception {
        private static final long serialVersionUID = 1;

        public a(String str) {
            super(str);
        }
    }

    private hld applyFilterSpecs(hld hldVar) {
        try {
            Iterator<String> it = this.a.iterator();
            while (it.hasNext()) {
                hldVar = hldVar.filterWith(vj5.createFilterFromFilterSpec(hldVar, it.next()));
            }
            return hldVar;
        } catch (wj5.a e) {
            return errorReport(e);
        }
    }

    private String[] copyArray(String[] strArr, int i, int i2) {
        ArrayList arrayList = new ArrayList();
        while (i != i2) {
            arrayList.add(strArr[i]);
            i++;
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    private hld errorReport(Throwable th) {
        return hld.errorReport(o58.class, th);
    }

    public static o58 parse(String[] strArr) {
        o58 o58Var = new o58();
        o58Var.parseArgs(strArr);
        return o58Var;
    }

    private void parseArgs(String[] strArr) {
        b(a(strArr));
    }

    public String[] a(String... strArr) {
        String strSubstring;
        int i = 0;
        while (i != strArr.length) {
            String str = strArr[i];
            if (str.equals("--")) {
                return copyArray(strArr, i + 1, strArr.length);
            }
            if (!str.startsWith("--")) {
                return copyArray(strArr, i, strArr.length);
            }
            if (str.startsWith("--filter=") || str.equals("--filter")) {
                if (str.equals("--filter")) {
                    i++;
                    if (i >= strArr.length) {
                        this.c.add(new a(str + " value not specified"));
                        break;
                    }
                    strSubstring = strArr[i];
                } else {
                    strSubstring = str.substring(str.indexOf(61) + 1);
                }
                this.a.add(strSubstring);
            } else {
                this.c.add(new a("JUnit knows nothing about the " + str + " option"));
            }
            i++;
        }
        return new String[0];
    }

    public void b(String[] strArr) {
        for (String str : strArr) {
            try {
                this.b.add(kz1.getClass(str));
            } catch (ClassNotFoundException e) {
                this.c.add(new IllegalArgumentException("Could not find class [" + str + "]", e));
            }
        }
    }

    public hld createRequest(bp2 bp2Var) {
        if (!this.c.isEmpty()) {
            return errorReport(new wo7(this.c));
        }
        List<Class<?>> list = this.b;
        return applyFilterSpecs(hld.classes(bp2Var, (Class[]) list.toArray(new Class[list.size()])));
    }

    public List<Class<?>> getClasses() {
        return Collections.unmodifiableList(this.b);
    }

    public List<String> getFilterSpecs() {
        return Collections.unmodifiableList(this.a);
    }
}
