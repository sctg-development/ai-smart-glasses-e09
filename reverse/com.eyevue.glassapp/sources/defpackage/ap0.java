package defpackage;

import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
public abstract class ap0 implements i04 {
    private String descriptionOf(Object obj) {
        try {
            return String.valueOf(obj);
        } catch (Exception unused) {
            return obj.getClass().getName() + "@" + Integer.toHexString(obj.hashCode());
        }
    }

    private void toJavaSyntax(String str) {
        a('\"');
        for (int i = 0; i < str.length(); i++) {
            toJavaSyntax(str.charAt(i));
        }
        a('\"');
    }

    public abstract void a(char c);

    @Override // defpackage.i04
    public i04 appendDescriptionOf(hee heeVar) {
        heeVar.describeTo(this);
        return this;
    }

    @Override // defpackage.i04
    public i04 appendList(String str, String str2, String str3, Iterable<? extends hee> iterable) {
        return appendList(str, str2, str3, iterable.iterator());
    }

    @Override // defpackage.i04
    public i04 appendText(String str) {
        b(str);
        return this;
    }

    @Override // defpackage.i04
    public i04 appendValue(Object obj) {
        if (obj == null) {
            b("null");
        } else if (obj instanceof String) {
            toJavaSyntax((String) obj);
        } else if (obj instanceof Character) {
            a('\"');
            toJavaSyntax(((Character) obj).charValue());
            a('\"');
        } else if (obj instanceof Short) {
            a('<');
            b(descriptionOf(obj));
            b("s>");
        } else if (obj instanceof Long) {
            a('<');
            b(descriptionOf(obj));
            b("L>");
        } else if (obj instanceof Float) {
            a('<');
            b(descriptionOf(obj));
            b("F>");
        } else if (obj.getClass().isArray()) {
            appendValueList("[", ", ", "]", new f60(obj));
        } else {
            a('<');
            b(descriptionOf(obj));
            a('>');
        }
        return this;
    }

    @Override // defpackage.i04
    public <T> i04 appendValueList(String str, String str2, String str3, T... tArr) {
        return appendValueList(str, str2, str3, Arrays.asList(tArr));
    }

    public void b(String str) {
        for (int i = 0; i < str.length(); i++) {
            a(str.charAt(i));
        }
    }

    private i04 appendList(String str, String str2, String str3, Iterator<? extends hee> it) {
        b(str);
        boolean z = false;
        while (it.hasNext()) {
            if (z) {
                b(str2);
            }
            appendDescriptionOf(it.next());
            z = true;
        }
        b(str3);
        return this;
    }

    @Override // defpackage.i04
    public <T> i04 appendValueList(String str, String str2, String str3, Iterable<T> iterable) {
        return appendValueList(str, str2, str3, iterable.iterator());
    }

    private <T> i04 appendValueList(String str, String str2, String str3, Iterator<T> it) {
        return appendList(str, str2, str3, new jee(it));
    }

    private void toJavaSyntax(char c) {
        if (c == '\t') {
            b("\\t");
            return;
        }
        if (c == '\n') {
            b("\\n");
            return;
        }
        if (c == '\r') {
            b("\\r");
        } else if (c != '\"') {
            a(c);
        } else {
            b("\\\"");
        }
    }
}
