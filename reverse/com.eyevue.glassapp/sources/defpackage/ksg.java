package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public abstract class ksg {

    public static class a extends ksg {
        @Override // defpackage.ksg
        public <T extends Appendable & CharSequence> void a(@kya T t, @kya String str) {
            int length;
            T t2 = t;
            int length2 = t2.length();
            int length3 = str.length();
            boolean z = false;
            for (int i = 0; i < length3; i++) {
                char cCharAt = str.charAt(i);
                if (Character.isWhitespace(cCharAt)) {
                    z = true;
                } else {
                    if (z && (length = t2.length()) > 0 && !Character.isWhitespace(t2.charAt(length - 1))) {
                        e40.a(t, ' ');
                    }
                    e40.a(t, cCharAt);
                    z = false;
                }
            }
            if (!z || length2 >= t2.length()) {
                return;
            }
            e40.a(t, ' ');
        }
    }

    @kya
    public static ksg b() {
        return new a();
    }

    public abstract <T extends Appendable & CharSequence> void a(@kya T t, @kya String str);
}
