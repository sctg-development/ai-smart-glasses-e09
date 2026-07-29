package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public abstract class beg {
    public final i a;

    public static final class a extends b {
        public a(String str) {
            b(str);
        }

        @Override // beg.b
        public String toString() {
            return "<![CDATA[" + getData() + "]]>";
        }
    }

    public static class b extends beg {
        public String b;

        public b() {
            super(i.Character);
        }

        public b b(String str) {
            this.b = str;
            return this;
        }

        public String getData() {
            return this.b;
        }

        @Override // defpackage.beg
        public beg reset() {
            this.b = null;
            return this;
        }

        public String toString() {
            return getData();
        }
    }

    public static final class c extends beg {
        public final StringBuilder b;
        public boolean c;

        public c() {
            super(i.Comment);
            this.b = new StringBuilder();
            this.c = false;
        }

        public String getData() {
            return this.b.toString();
        }

        @Override // defpackage.beg
        public beg reset() {
            beg.a(this.b);
            this.c = false;
            return this;
        }

        public String toString() {
            return "<!--" + getData() + "-->";
        }
    }

    public static final class d extends beg {
        public final StringBuilder b;
        public String c;
        public final StringBuilder d;
        public final StringBuilder e;
        public boolean f;

        public d() {
            super(i.Doctype);
            this.b = new StringBuilder();
            this.c = null;
            this.d = new StringBuilder();
            this.e = new StringBuilder();
            this.f = false;
        }

        public String b() {
            return this.b.toString();
        }

        public String c() {
            return this.c;
        }

        public String d() {
            return this.d.toString();
        }

        public String getSystemIdentifier() {
            return this.e.toString();
        }

        public boolean isForceQuirks() {
            return this.f;
        }

        @Override // defpackage.beg
        public beg reset() {
            beg.a(this.b);
            this.c = null;
            beg.a(this.d);
            beg.a(this.e);
            this.f = false;
            return this;
        }
    }

    public static final class e extends beg {
        public e() {
            super(i.EOF);
        }

        @Override // defpackage.beg
        public beg reset() {
            return this;
        }
    }

    public static final class f extends h {
        public f() {
            super(i.EndTag);
        }

        public String toString() {
            return "</" + n() + ">";
        }
    }

    public static final class g extends h {
        public g() {
            super(i.StartTag);
            this.j = new bc0();
        }

        public g r(String str, bc0 bc0Var) {
            this.b = str;
            this.j = bc0Var;
            this.c = wya.lowerCase(str);
            return this;
        }

        public String toString() {
            bc0 bc0Var = this.j;
            if (bc0Var == null || bc0Var.size() <= 0) {
                return "<" + n() + ">";
            }
            return "<" + n() + com.blankj.utilcode.util.f.z + this.j.toString() + ">";
        }

        @Override // beg.h, defpackage.beg
        public h reset() {
            super.reset();
            this.j = new bc0();
            return this;
        }
    }

    public static abstract class h extends beg {
        public String b;
        public String c;
        public String d;
        public StringBuilder e;
        public String f;
        public boolean g;
        public boolean h;
        public boolean i;
        public bc0 j;

        public h(@kya i iVar) {
            super(iVar);
            this.e = new StringBuilder();
            this.g = false;
            this.h = false;
            this.i = false;
        }

        private void ensureAttributeValue() {
            this.h = true;
            String str = this.f;
            if (str != null) {
                this.e.append(str);
                this.f = null;
            }
        }

        public final void b(char c) {
            c(String.valueOf(c));
        }

        public final void c(String str) {
            String str2 = this.d;
            if (str2 != null) {
                str = str2.concat(str);
            }
            this.d = str;
        }

        public final void d(char c) {
            ensureAttributeValue();
            this.e.append(c);
        }

        public final void e(String str) {
            ensureAttributeValue();
            if (this.e.length() == 0) {
                this.f = str;
            } else {
                this.e.append(str);
            }
        }

        public final void f(char[] cArr) {
            ensureAttributeValue();
            this.e.append(cArr);
        }

        public final void g(int[] iArr) {
            ensureAttributeValue();
            for (int i : iArr) {
                this.e.appendCodePoint(i);
            }
        }

        public final void h(char c) {
            i(String.valueOf(c));
        }

        public final void i(String str) {
            String str2 = this.b;
            if (str2 != null) {
                str = str2.concat(str);
            }
            this.b = str;
            this.c = wya.lowerCase(str);
        }

        public final void j() {
            if (this.d != null) {
                o();
            }
        }

        public final bc0 k() {
            return this.j;
        }

        public final boolean l() {
            return this.i;
        }

        public final h m(String str) {
            this.b = str;
            this.c = wya.lowerCase(str);
            return this;
        }

        public final String n() {
            String str = this.b;
            z9h.isFalse(str == null || str.length() == 0);
            return this.b;
        }

        public final void o() {
            String string;
            if (this.j == null) {
                this.j = new bc0();
            }
            String str = this.d;
            if (str != null) {
                String strTrim = str.trim();
                this.d = strTrim;
                if (strTrim.length() > 0) {
                    if (this.h) {
                        string = this.e.length() > 0 ? this.e.toString() : this.f;
                    } else {
                        string = this.g ? "" : null;
                    }
                    this.j.put(this.d, string);
                }
            }
            this.d = null;
            this.g = false;
            this.h = false;
            beg.a(this.e);
            this.f = null;
        }

        public final String p() {
            return this.c;
        }

        public final void q() {
            this.g = true;
        }

        @Override // defpackage.beg
        public h reset() {
            this.b = null;
            this.c = null;
            this.d = null;
            beg.a(this.e);
            this.f = null;
            this.g = false;
            this.h = false;
            this.i = false;
            this.j = null;
            return this;
        }
    }

    public enum i {
        Doctype,
        StartTag,
        EndTag,
        Comment,
        Character,
        EOF
    }

    public beg(@kya i iVar) {
        this.a = iVar;
    }

    public static void a(StringBuilder sb) {
        if (sb != null) {
            sb.delete(0, sb.length());
        }
    }

    public abstract beg reset();
}
