package defpackage;

import android.os.LocaleList;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
@smd(24)
public final class y19 implements x19 {
    public final LocaleList a;

    public y19(Object obj) {
        this.a = (LocaleList) obj;
    }

    public boolean equals(Object obj) {
        return this.a.equals(((x19) obj).getLocaleList());
    }

    @Override // defpackage.x19
    public Locale get(int i) {
        return this.a.get(i);
    }

    @Override // defpackage.x19
    @l1b
    public Locale getFirstMatch(@kya String[] strArr) {
        return this.a.getFirstMatch(strArr);
    }

    @Override // defpackage.x19
    public Object getLocaleList() {
        return this.a;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @Override // defpackage.x19
    public int indexOf(Locale locale) {
        return this.a.indexOf(locale);
    }

    @Override // defpackage.x19
    public boolean isEmpty() {
        return this.a.isEmpty();
    }

    @Override // defpackage.x19
    public int size() {
        return this.a.size();
    }

    @Override // defpackage.x19
    public String toLanguageTags() {
        return this.a.toLanguageTags();
    }

    public String toString() {
        return this.a.toString();
    }
}
