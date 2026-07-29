package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
public final class heg {
    public static final char r = 65533;
    public static final char[] s;
    public static final int t = 128;
    public static final int[] u = {8364, 129, 8218, svg.c.c, 8222, 8230, 8224, 8225, 710, 8240, 352, 8249, 338, 141, 381, 143, 144, 8216, 8217, 8220, 8221, 8226, 8211, 8212, 732, 8482, 353, 8250, 339, 157, 382, 376};
    public final gu1 a;
    public final s0c b;
    public beg d;
    public beg.h i;
    public String o;
    public ieg c = ieg.a;
    public boolean e = false;
    public String f = null;
    public StringBuilder g = new StringBuilder(1024);
    public StringBuilder h = new StringBuilder(1024);
    public beg.g j = new beg.g();
    public beg.f k = new beg.f();
    public beg.b l = new beg.b();
    public beg.d m = new beg.d();
    public beg.c n = new beg.c();
    public final int[] p = new int[1];
    public final int[] q = new int[2];

    static {
        char[] cArr = {'\t', '\n', '\r', '\f', ' ', '<', '&'};
        s = cArr;
        Arrays.sort(cArr);
    }

    public heg(gu1 gu1Var, s0c s0cVar) {
        this.a = gu1Var;
        this.b = s0cVar;
    }

    private void characterReferenceError(String str) {
        if (this.b.a()) {
            this.b.add(new r0c(this.a.pos(), "Invalid character reference: %s", str));
        }
    }

    public void a(ieg iegVar) {
        this.a.advance();
        this.c = iegVar;
    }

    public String b() {
        return this.o;
    }

    public int[] c(Character ch, boolean z) {
        int iIntValue;
        if (this.a.isEmpty()) {
            return null;
        }
        if ((ch != null && ch.charValue() == this.a.current()) || this.a.r(s)) {
            return null;
        }
        int[] iArr = this.p;
        this.a.l();
        if (this.a.m("#")) {
            boolean zN = this.a.n("X");
            gu1 gu1Var = this.a;
            String strD = zN ? gu1Var.d() : gu1Var.c();
            if (strD.length() == 0) {
                characterReferenceError("numeric reference with no numerals");
                this.a.z();
                return null;
            }
            if (!this.a.m(";")) {
                characterReferenceError("missing semicolon");
            }
            try {
                iIntValue = Integer.valueOf(strD, zN ? 16 : 10).intValue();
            } catch (NumberFormatException unused) {
                iIntValue = -1;
            }
            if (iIntValue == -1 || ((iIntValue >= 55296 && iIntValue <= 57343) || iIntValue > 1114111)) {
                characterReferenceError("character outside of valid range");
                iArr[0] = 65533;
                return iArr;
            }
            if (iIntValue >= 128) {
                int[] iArr2 = u;
                if (iIntValue < iArr2.length + 128) {
                    characterReferenceError("character is not a valid unicode code point");
                    iIntValue = iArr2[iIntValue - 128];
                }
            }
            iArr[0] = iIntValue;
            return iArr;
        }
        String strF = this.a.f();
        boolean zO = this.a.o(tqh.l);
        if (!jc2.isNamedEntity(strF) || !zO) {
            this.a.z();
            if (zO) {
                characterReferenceError(String.format("invalid named referenece '%s'", strF));
            }
            return null;
        }
        if (z && (this.a.u() || this.a.s() || this.a.q('=', '-', '_'))) {
            this.a.z();
            return null;
        }
        if (!this.a.m(";")) {
            characterReferenceError("missing semicolon");
        }
        int iCodepointsForName = jc2.codepointsForName(strF, this.q);
        if (iCodepointsForName == 1) {
            iArr[0] = this.q[0];
            return iArr;
        }
        if (iCodepointsForName == 2) {
            return this.q;
        }
        z9h.fail("Unexpected characters returned for " + strF);
        return this.q;
    }

    public void d() {
        this.n.reset();
    }

    public void e() {
        this.m.reset();
    }

    public beg.h f(boolean z) {
        beg.h hVarReset = z ? this.j.reset() : this.k.reset();
        this.i = hVarReset;
        return hVarReset;
    }

    public void g() {
        beg.a(this.h);
    }

    public boolean h() {
        return true;
    }

    public void i(char c) {
        k(String.valueOf(c));
    }

    public void j(beg begVar) {
        z9h.isFalse(this.e, "There is an unread token pending!");
        this.d = begVar;
        this.e = true;
        beg.i iVar = begVar.a;
        if (iVar == beg.i.StartTag) {
            this.o = ((beg.g) begVar).b;
        } else {
            if (iVar != beg.i.EndTag || ((beg.f) begVar).j == null) {
                return;
            }
            s("Attributes incorrectly present on end tag");
        }
    }

    public void k(String str) {
        if (this.f == null) {
            this.f = str;
            return;
        }
        if (this.g.length() == 0) {
            this.g.append(this.f);
        }
        this.g.append(str);
    }

    public void l(char[] cArr) {
        k(String.valueOf(cArr));
    }

    public void m(int[] iArr) {
        k(new String(iArr, 0, iArr.length));
    }

    public void n() {
        j(this.n);
    }

    public void o() {
        j(this.m);
    }

    public void p() {
        this.i.j();
        j(this.i);
    }

    public void q(ieg iegVar) {
        if (this.b.a()) {
            this.b.add(new r0c(this.a.pos(), "Unexpectedly reached end of file (EOF) in input state [%s]", iegVar));
        }
    }

    public void r(ieg iegVar) {
        if (this.b.a()) {
            this.b.add(new r0c(this.a.pos(), "Unexpected character '%s' in input state [%s]", Character.valueOf(this.a.current()), iegVar));
        }
    }

    public beg read() {
        while (!this.e) {
            this.c.g(this, this.a);
        }
        if (this.g.length() > 0) {
            String string = this.g.toString();
            StringBuilder sb = this.g;
            sb.delete(0, sb.length());
            this.f = null;
            return this.l.b(string);
        }
        String str = this.f;
        if (str == null) {
            this.e = false;
            return this.d;
        }
        beg.b bVarB = this.l.b(str);
        this.f = null;
        return bVarB;
    }

    public void s(String str) {
        if (this.b.a()) {
            this.b.add(new r0c(this.a.pos(), str));
        }
    }

    public ieg t() {
        return this.c;
    }

    public boolean u() {
        return this.o != null && this.i.n().equalsIgnoreCase(this.o);
    }

    public void v(ieg iegVar) {
        this.c = iegVar;
    }
}
