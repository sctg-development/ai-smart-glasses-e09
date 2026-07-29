package defpackage;

import java.io.Serializable;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
@g17
@vp4
public final class p68 extends lc2 implements Serializable {
    private static final long serialVersionUID = 0;
    public final Pattern a;

    public static final class a extends kc2 {
        public final Matcher a;

        public a(Matcher matcher) {
            this.a = (Matcher) bqc.checkNotNull(matcher);
        }

        @Override // defpackage.kc2
        public int end() {
            return this.a.end();
        }

        @Override // defpackage.kc2
        public boolean find() {
            return this.a.find();
        }

        @Override // defpackage.kc2
        public boolean matches() {
            return this.a.matches();
        }

        @Override // defpackage.kc2
        public String replaceAll(String replacement) {
            return this.a.replaceAll(replacement);
        }

        @Override // defpackage.kc2
        public int start() {
            return this.a.start();
        }

        @Override // defpackage.kc2
        public boolean find(int index) {
            return this.a.find(index);
        }
    }

    public p68(Pattern pattern) {
        this.a = (Pattern) bqc.checkNotNull(pattern);
    }

    @Override // defpackage.lc2
    public int flags() {
        return this.a.flags();
    }

    @Override // defpackage.lc2
    public kc2 matcher(CharSequence t) {
        return new a(this.a.matcher(t));
    }

    @Override // defpackage.lc2
    public String pattern() {
        return this.a.pattern();
    }

    @Override // defpackage.lc2
    public String toString() {
        return this.a.toString();
    }
}
