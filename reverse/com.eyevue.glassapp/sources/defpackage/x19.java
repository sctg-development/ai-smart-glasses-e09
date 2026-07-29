package defpackage;

import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public interface x19 {
    Locale get(int i);

    @l1b
    Locale getFirstMatch(@kya String[] strArr);

    Object getLocaleList();

    @nu7(from = -1)
    int indexOf(Locale locale);

    boolean isEmpty();

    @nu7(from = 0)
    int size();

    String toLanguageTags();
}
