package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@uy7
public abstract class psa extends ywf<String> {
    @dza
    public String g(@dza String str, @dza String str2) {
        t08.checkNotNullParameter(str, "parentName");
        t08.checkNotNullParameter(str2, "childName");
        if (str.length() == 0) {
            return str2;
        }
        return str + jo7.c + str2;
    }

    @dza
    public String h(@dza hhe hheVar, int i) {
        t08.checkNotNullParameter(hheVar, "descriptor");
        return hheVar.getElementName(i);
    }

    @Override // defpackage.ywf
    @dza
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public final String getTag(@dza hhe hheVar, int i) {
        t08.checkNotNullParameter(hheVar, "<this>");
        return j(h(hheVar, i));
    }

    @dza
    public final String j(@dza String str) {
        t08.checkNotNullParameter(str, "nestedName");
        String strD = d();
        if (strD == null) {
            strD = "";
        }
        return g(strD, str);
    }
}
