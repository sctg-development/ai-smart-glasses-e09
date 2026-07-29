package defpackage;

import android.text.TextUtils;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes6.dex */
public abstract class y83 {

    public static class b extends y83 {

        public static class a implements Iterable<z83> {
            public final String a;

            /* JADX INFO: renamed from: y83$b$a$a, reason: collision with other inner class name */
            public class C0791a implements Iterator<z83> {
                public final z83 a;
                public final StringBuilder b;
                public final int c;
                public int d;

                private C0791a() {
                    this.a = new z83();
                    this.b = new StringBuilder();
                    this.c = a.this.a.length();
                }

                private boolean hasNextPrepared() {
                    return hasValues(this.a.key(), this.a.value());
                }

                private boolean hasValues(@l1b String str, @l1b String str2) {
                    return (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) ? false : true;
                }

                private void prepareNext() {
                    this.a.a("", "");
                    this.b.setLength(0);
                    String strTrim = null;
                    boolean z = false;
                    String strTrim2 = null;
                    for (int i = this.d; i < this.c; i++) {
                        char cCharAt = a.this.a.charAt(i);
                        if (strTrim == null) {
                            if (':' == cCharAt) {
                                if (this.b.length() > 0) {
                                    strTrim = this.b.toString().trim();
                                }
                                this.b.setLength(0);
                            } else if (';' == cCharAt) {
                                this.b.setLength(0);
                            } else if (Character.isWhitespace(cCharAt)) {
                                if (this.b.length() > 0) {
                                    z = true;
                                }
                            } else if (z) {
                                this.b.setLength(0);
                                this.b.append(cCharAt);
                                z = false;
                            } else {
                                this.b.append(cCharAt);
                            }
                        } else if (strTrim2 != null) {
                            continue;
                        } else if (Character.isWhitespace(cCharAt)) {
                            if (this.b.length() > 0) {
                                this.b.append(cCharAt);
                            }
                        } else if (';' == cCharAt) {
                            strTrim2 = this.b.toString().trim();
                            this.b.setLength(0);
                            if (hasValues(strTrim, strTrim2)) {
                                this.d = i + 1;
                                this.a.a(strTrim, strTrim2);
                                return;
                            }
                        } else {
                            this.b.append(cCharAt);
                        }
                    }
                    if (strTrim == null || this.b.length() <= 0) {
                        return;
                    }
                    this.a.a(strTrim, this.b.toString().trim());
                    this.d = this.c;
                }

                @Override // java.util.Iterator
                public boolean hasNext() {
                    prepareNext();
                    return hasNextPrepared();
                }

                @Override // java.util.Iterator
                public z83 next() {
                    if (hasNextPrepared()) {
                        return this.a;
                    }
                    throw new NoSuchElementException();
                }
            }

            public a(@kya String str) {
                this.a = str;
            }

            @Override // java.lang.Iterable
            @kya
            public Iterator<z83> iterator() {
                return new C0791a();
            }
        }

        @Override // defpackage.y83
        @kya
        public Iterable<z83> parse(@kya String str) {
            return new a(str);
        }
    }

    @kya
    public static y83 create() {
        return new b();
    }

    @kya
    public abstract Iterable<z83> parse(@kya String str);
}
