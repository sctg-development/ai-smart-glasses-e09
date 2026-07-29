package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@uy7
public abstract class osa extends xwf<String> {
    @dza
    public String j(@dza String str, @dza String str2) {
        t08.checkNotNullParameter(str, "parentName");
        t08.checkNotNullParameter(str2, "childName");
        if (str.length() == 0) {
            return str2;
        }
        return str + jo7.c + str2;
    }

    @dza
    public String k(@dza hhe hheVar, int i) {
        t08.checkNotNullParameter(hheVar, "descriptor");
        return hheVar.getElementName(i);
    }

    @Override // defpackage.xwf
    @dza
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public final String getTag(@dza hhe hheVar, int i) {
        t08.checkNotNullParameter(hheVar, "<this>");
        return m(k(hheVar, i));
    }

    @dza
    public final String m(@dza String str) {
        t08.checkNotNullParameter(str, "nestedName");
        String strG = g();
        if (strG == null) {
            strG = "";
        }
        return j(strG, str);
    }

    @dza
    public final String n() {
        return getTagStack$kotlinx_serialization_core().isEmpty() ? "$" : d92.joinToString$default(getTagStack$kotlinx_serialization_core(), ".", "$.", null, 0, null, null, 60, null);
    }
}
