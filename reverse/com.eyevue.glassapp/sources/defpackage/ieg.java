package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes6.dex */
public abstract class ieg {
    public static final ieg A1;
    public static final ieg B1;
    public static final ieg C;
    public static final ieg C1;
    public static final ieg D1;
    public static final ieg E1;
    public static final ieg F;
    public static final ieg F1;
    public static final ieg G1;
    public static final ieg H;
    public static final ieg H1;
    public static final ieg I1;
    public static final ieg J1;
    public static final ieg K1;
    public static final ieg L;
    public static final ieg L1;
    public static final ieg M;
    public static final ieg M1;
    public static final ieg N;
    public static final ieg N1;
    public static final ieg O1;
    public static final ieg P1;
    public static final ieg Q;
    public static final ieg Q1;
    public static final ieg R1;
    public static final ieg S1;
    public static final ieg T1;
    public static final ieg U1;
    public static final ieg V1;
    public static final ieg W1;
    public static final ieg X;
    public static final ieg X1;
    public static final ieg Y;
    public static final ieg Y1;
    public static final ieg Z;
    public static final ieg Z1;
    public static final ieg a;
    public static final ieg a2;
    public static final ieg b;
    public static final ieg b2;
    public static final ieg c;
    public static final ieg c2;
    public static final ieg d;
    public static final ieg d2;
    public static final ieg e;
    public static final char e2 = 0;
    public static final ieg f;
    public static final char[] f2;
    public static final ieg g1;
    public static final char[] g2;
    public static final ieg h1;
    public static final char[] h2;
    public static final ieg i1;
    public static final char[] i2;
    public static final ieg j1;
    public static final char j2 = 65533;
    public static final ieg k1;
    public static final String k2;
    public static final ieg l1;
    public static final char l2 = 65535;
    public static final ieg m;
    public static final ieg m1;
    public static final /* synthetic */ ieg[] m2;
    public static final ieg n1;
    public static final ieg o1;
    public static final ieg p1;
    public static final ieg q1;
    public static final ieg r1;
    public static final ieg s1;
    public static final ieg t1;
    public static final ieg u1;
    public static final ieg v1;
    public static final ieg w1;
    public static final ieg x1;
    public static final ieg y1;
    public static final ieg z1;

    public final enum k extends ieg {
        public k(String str, int i) {
            super(str, i, null);
        }

        @Override // defpackage.ieg
        public void g(heg hegVar, gu1 gu1Var) {
            char cCurrent = gu1Var.current();
            if (cCurrent == 0) {
                hegVar.r(this);
                hegVar.i(gu1Var.a());
            } else {
                if (cCurrent == '&') {
                    hegVar.a(ieg.b);
                    return;
                }
                if (cCurrent == '<') {
                    hegVar.a(ieg.C);
                } else if (cCurrent != 65535) {
                    hegVar.k(gu1Var.b());
                } else {
                    hegVar.j(new beg.e());
                }
            }
        }
    }

    static {
        k kVar = new k("Data", 0);
        a = kVar;
        ieg iegVar = new ieg("CharacterReferenceInData", 1) { // from class: ieg.v
            {
                k kVar2 = null;
            }

            @Override // defpackage.ieg
            public void g(heg hegVar, gu1 gu1Var) {
                ieg.readCharRef(hegVar, ieg.a);
            }
        };
        b = iegVar;
        ieg iegVar2 = new ieg("Rcdata", 2) { // from class: ieg.g0
            {
                k kVar2 = null;
            }

            @Override // defpackage.ieg
            public void g(heg hegVar, gu1 gu1Var) {
                char cCurrent = gu1Var.current();
                if (cCurrent == 0) {
                    hegVar.r(this);
                    gu1Var.advance();
                    hegVar.i((char) 65533);
                } else {
                    if (cCurrent == '&') {
                        hegVar.a(ieg.d);
                        return;
                    }
                    if (cCurrent == '<') {
                        hegVar.a(ieg.L);
                    } else if (cCurrent != 65535) {
                        hegVar.k(gu1Var.consumeToAny('&', '<', 0));
                    } else {
                        hegVar.j(new beg.e());
                    }
                }
            }
        };
        c = iegVar2;
        ieg iegVar3 = new ieg("CharacterReferenceInRcdata", 3) { // from class: ieg.r0
            {
                k kVar2 = null;
            }

            @Override // defpackage.ieg
            public void g(heg hegVar, gu1 gu1Var) {
                ieg.readCharRef(hegVar, ieg.c);
            }
        };
        d = iegVar3;
        ieg iegVar4 = new ieg("Rawtext", 4) { // from class: ieg.c1
            {
                k kVar2 = null;
            }

            @Override // defpackage.ieg
            public void g(heg hegVar, gu1 gu1Var) {
                ieg.readData(hegVar, gu1Var, this, ieg.Q);
            }
        };
        e = iegVar4;
        ieg iegVar5 = new ieg("ScriptData", 5) { // from class: ieg.l1
            {
                k kVar2 = null;
            }

            @Override // defpackage.ieg
            public void g(heg hegVar, gu1 gu1Var) {
                ieg.readData(hegVar, gu1Var, this, ieg.Z);
            }
        };
        f = iegVar5;
        ieg iegVar6 = new ieg("PLAINTEXT", 6) { // from class: ieg.m1
            {
                k kVar2 = null;
            }

            @Override // defpackage.ieg
            public void g(heg hegVar, gu1 gu1Var) {
                char cCurrent = gu1Var.current();
                if (cCurrent == 0) {
                    hegVar.r(this);
                    gu1Var.advance();
                    hegVar.i((char) 65533);
                } else if (cCurrent != 65535) {
                    hegVar.k(gu1Var.consumeTo((char) 0));
                } else {
                    hegVar.j(new beg.e());
                }
            }
        };
        m = iegVar6;
        ieg iegVar7 = new ieg("TagOpen", 7) { // from class: ieg.n1
            {
                k kVar2 = null;
            }

            @Override // defpackage.ieg
            public void g(heg hegVar, gu1 gu1Var) {
                char cCurrent = gu1Var.current();
                if (cCurrent == '!') {
                    hegVar.a(ieg.G1);
                    return;
                }
                if (cCurrent == '/') {
                    hegVar.a(ieg.F);
                    return;
                }
                if (cCurrent == '?') {
                    hegVar.a(ieg.F1);
                    return;
                }
                if (gu1Var.u()) {
                    hegVar.f(true);
                    hegVar.v(ieg.H);
                } else {
                    hegVar.r(this);
                    hegVar.i('<');
                    hegVar.v(ieg.a);
                }
            }
        };
        C = iegVar7;
        ieg iegVar8 = new ieg("EndTagOpen", 8) { // from class: ieg.o1
            {
                k kVar2 = null;
            }

            @Override // defpackage.ieg
            public void g(heg hegVar, gu1 gu1Var) {
                if (gu1Var.isEmpty()) {
                    hegVar.q(this);
                    hegVar.k("</");
                    hegVar.v(ieg.a);
                } else if (gu1Var.u()) {
                    hegVar.f(false);
                    hegVar.v(ieg.H);
                } else if (gu1Var.o('>')) {
                    hegVar.r(this);
                    hegVar.a(ieg.a);
                } else {
                    hegVar.r(this);
                    hegVar.a(ieg.F1);
                }
            }
        };
        F = iegVar8;
        ieg iegVar9 = new ieg("TagName", 9) { // from class: ieg.a
            {
                k kVar2 = null;
            }

            @Override // defpackage.ieg
            public void g(heg hegVar, gu1 gu1Var) {
                hegVar.i.i(gu1Var.g());
                char cA = gu1Var.a();
                if (cA == 0) {
                    hegVar.i.i(ieg.k2);
                    return;
                }
                if (cA != ' ') {
                    if (cA == '/') {
                        hegVar.v(ieg.E1);
                        return;
                    }
                    if (cA == '>') {
                        hegVar.p();
                        hegVar.v(ieg.a);
                        return;
                    } else if (cA == 65535) {
                        hegVar.q(this);
                        hegVar.v(ieg.a);
                        return;
                    } else if (cA != '\t' && cA != '\n' && cA != '\f' && cA != '\r') {
                        hegVar.i.h(cA);
                        return;
                    }
                }
                hegVar.v(ieg.w1);
            }
        };
        H = iegVar9;
        ieg iegVar10 = new ieg("RcdataLessthanSign", 10) { // from class: ieg.b
            {
                k kVar2 = null;
            }

            @Override // defpackage.ieg
            public void g(heg hegVar, gu1 gu1Var) {
                if (gu1Var.o(tqh.j)) {
                    hegVar.g();
                    hegVar.a(ieg.M);
                    return;
                }
                if (gu1Var.u() && hegVar.b() != null) {
                    if (!gu1Var.k("</" + hegVar.b())) {
                        hegVar.i = hegVar.f(false).m(hegVar.b());
                        hegVar.p();
                        gu1Var.A();
                        hegVar.v(ieg.a);
                        return;
                    }
                }
                hegVar.k("<");
                hegVar.v(ieg.c);
            }
        };
        L = iegVar10;
        ieg iegVar11 = new ieg("RCDATAEndTagOpen", 11) { // from class: ieg.c
            {
                k kVar2 = null;
            }

            @Override // defpackage.ieg
            public void g(heg hegVar, gu1 gu1Var) {
                if (!gu1Var.u()) {
                    hegVar.k("</");
                    hegVar.v(ieg.c);
                } else {
                    hegVar.f(false);
                    hegVar.i.h(gu1Var.current());
                    hegVar.h.append(gu1Var.current());
                    hegVar.a(ieg.N);
                }
            }
        };
        M = iegVar11;
        ieg iegVar12 = new ieg("RCDATAEndTagName", 12) { // from class: ieg.d
            {
                k kVar2 = null;
            }

            private void anythingElse(heg hegVar, gu1 gu1Var) {
                hegVar.k("</" + hegVar.h.toString());
                gu1Var.A();
                hegVar.v(ieg.c);
            }

            @Override // defpackage.ieg
            public void g(heg hegVar, gu1 gu1Var) {
                if (gu1Var.u()) {
                    String strE = gu1Var.e();
                    hegVar.i.i(strE);
                    hegVar.h.append(strE);
                    return;
                }
                char cA = gu1Var.a();
                if (cA == '\t' || cA == '\n' || cA == '\f' || cA == '\r' || cA == ' ') {
                    if (hegVar.u()) {
                        hegVar.v(ieg.w1);
                        return;
                    } else {
                        anythingElse(hegVar, gu1Var);
                        return;
                    }
                }
                if (cA == '/') {
                    if (hegVar.u()) {
                        hegVar.v(ieg.E1);
                        return;
                    } else {
                        anythingElse(hegVar, gu1Var);
                        return;
                    }
                }
                if (cA != '>') {
                    anythingElse(hegVar, gu1Var);
                } else if (!hegVar.u()) {
                    anythingElse(hegVar, gu1Var);
                } else {
                    hegVar.p();
                    hegVar.v(ieg.a);
                }
            }
        };
        N = iegVar12;
        ieg iegVar13 = new ieg("RawtextLessthanSign", 13) { // from class: ieg.e
            {
                k kVar2 = null;
            }

            @Override // defpackage.ieg
            public void g(heg hegVar, gu1 gu1Var) {
                if (gu1Var.o(tqh.j)) {
                    hegVar.g();
                    hegVar.a(ieg.X);
                } else {
                    hegVar.i('<');
                    hegVar.v(ieg.e);
                }
            }
        };
        Q = iegVar13;
        ieg iegVar14 = new ieg("RawtextEndTagOpen", 14) { // from class: ieg.f
            {
                k kVar2 = null;
            }

            @Override // defpackage.ieg
            public void g(heg hegVar, gu1 gu1Var) {
                ieg.readEndTag(hegVar, gu1Var, ieg.Y, ieg.e);
            }
        };
        X = iegVar14;
        ieg iegVar15 = new ieg("RawtextEndTagName", 15) { // from class: ieg.g
            {
                k kVar2 = null;
            }

            @Override // defpackage.ieg
            public void g(heg hegVar, gu1 gu1Var) {
                ieg.handleDataEndTag(hegVar, gu1Var, ieg.e);
            }
        };
        Y = iegVar15;
        ieg iegVar16 = new ieg("ScriptDataLessthanSign", 16) { // from class: ieg.h
            {
                k kVar2 = null;
            }

            @Override // defpackage.ieg
            public void g(heg hegVar, gu1 gu1Var) {
                char cA = gu1Var.a();
                if (cA == '!') {
                    hegVar.k("<!");
                    hegVar.v(ieg.i1);
                } else if (cA == '/') {
                    hegVar.g();
                    hegVar.v(ieg.g1);
                } else {
                    hegVar.k("<");
                    gu1Var.A();
                    hegVar.v(ieg.f);
                }
            }
        };
        Z = iegVar16;
        ieg iegVar17 = new ieg("ScriptDataEndTagOpen", 17) { // from class: ieg.i
            {
                k kVar2 = null;
            }

            @Override // defpackage.ieg
            public void g(heg hegVar, gu1 gu1Var) {
                ieg.readEndTag(hegVar, gu1Var, ieg.h1, ieg.f);
            }
        };
        g1 = iegVar17;
        ieg iegVar18 = new ieg("ScriptDataEndTagName", 18) { // from class: ieg.j
            {
                k kVar2 = null;
            }

            @Override // defpackage.ieg
            public void g(heg hegVar, gu1 gu1Var) {
                ieg.handleDataEndTag(hegVar, gu1Var, ieg.f);
            }
        };
        h1 = iegVar18;
        ieg iegVar19 = new ieg("ScriptDataEscapeStart", 19) { // from class: ieg.l
            {
                k kVar2 = null;
            }

            @Override // defpackage.ieg
            public void g(heg hegVar, gu1 gu1Var) {
                if (!gu1Var.o('-')) {
                    hegVar.v(ieg.f);
                } else {
                    hegVar.i('-');
                    hegVar.a(ieg.j1);
                }
            }
        };
        i1 = iegVar19;
        ieg iegVar20 = new ieg("ScriptDataEscapeStartDash", 20) { // from class: ieg.m
            {
                k kVar2 = null;
            }

            @Override // defpackage.ieg
            public void g(heg hegVar, gu1 gu1Var) {
                if (!gu1Var.o('-')) {
                    hegVar.v(ieg.f);
                } else {
                    hegVar.i('-');
                    hegVar.a(ieg.m1);
                }
            }
        };
        j1 = iegVar20;
        ieg iegVar21 = new ieg("ScriptDataEscaped", 21) { // from class: ieg.n
            {
                k kVar2 = null;
            }

            @Override // defpackage.ieg
            public void g(heg hegVar, gu1 gu1Var) {
                if (gu1Var.isEmpty()) {
                    hegVar.q(this);
                    hegVar.v(ieg.a);
                    return;
                }
                char cCurrent = gu1Var.current();
                if (cCurrent == 0) {
                    hegVar.r(this);
                    gu1Var.advance();
                    hegVar.i((char) 65533);
                } else if (cCurrent == '-') {
                    hegVar.i('-');
                    hegVar.a(ieg.l1);
                } else if (cCurrent != '<') {
                    hegVar.k(gu1Var.consumeToAny('-', '<', 0));
                } else {
                    hegVar.a(ieg.n1);
                }
            }
        };
        k1 = iegVar21;
        ieg iegVar22 = new ieg("ScriptDataEscapedDash", 22) { // from class: ieg.o
            {
                k kVar2 = null;
            }

            @Override // defpackage.ieg
            public void g(heg hegVar, gu1 gu1Var) {
                if (gu1Var.isEmpty()) {
                    hegVar.q(this);
                    hegVar.v(ieg.a);
                    return;
                }
                char cA = gu1Var.a();
                if (cA == 0) {
                    hegVar.r(this);
                    hegVar.i((char) 65533);
                    hegVar.v(ieg.k1);
                } else if (cA == '-') {
                    hegVar.i(cA);
                    hegVar.v(ieg.m1);
                } else if (cA == '<') {
                    hegVar.v(ieg.n1);
                } else {
                    hegVar.i(cA);
                    hegVar.v(ieg.k1);
                }
            }
        };
        l1 = iegVar22;
        ieg iegVar23 = new ieg("ScriptDataEscapedDashDash", 23) { // from class: ieg.p
            {
                k kVar2 = null;
            }

            @Override // defpackage.ieg
            public void g(heg hegVar, gu1 gu1Var) {
                if (gu1Var.isEmpty()) {
                    hegVar.q(this);
                    hegVar.v(ieg.a);
                    return;
                }
                char cA = gu1Var.a();
                if (cA == 0) {
                    hegVar.r(this);
                    hegVar.i((char) 65533);
                    hegVar.v(ieg.k1);
                } else {
                    if (cA == '-') {
                        hegVar.i(cA);
                        return;
                    }
                    if (cA == '<') {
                        hegVar.v(ieg.n1);
                    } else if (cA != '>') {
                        hegVar.i(cA);
                        hegVar.v(ieg.k1);
                    } else {
                        hegVar.i(cA);
                        hegVar.v(ieg.f);
                    }
                }
            }
        };
        m1 = iegVar23;
        ieg iegVar24 = new ieg("ScriptDataEscapedLessthanSign", 24) { // from class: ieg.q
            {
                k kVar2 = null;
            }

            @Override // defpackage.ieg
            public void g(heg hegVar, gu1 gu1Var) {
                if (!gu1Var.u()) {
                    if (gu1Var.o(tqh.j)) {
                        hegVar.g();
                        hegVar.a(ieg.o1);
                        return;
                    } else {
                        hegVar.i('<');
                        hegVar.v(ieg.k1);
                        return;
                    }
                }
                hegVar.g();
                hegVar.h.append(gu1Var.current());
                hegVar.k("<" + gu1Var.current());
                hegVar.a(ieg.q1);
            }
        };
        n1 = iegVar24;
        ieg iegVar25 = new ieg("ScriptDataEscapedEndTagOpen", 25) { // from class: ieg.r
            {
                k kVar2 = null;
            }

            @Override // defpackage.ieg
            public void g(heg hegVar, gu1 gu1Var) {
                if (!gu1Var.u()) {
                    hegVar.k("</");
                    hegVar.v(ieg.k1);
                } else {
                    hegVar.f(false);
                    hegVar.i.h(gu1Var.current());
                    hegVar.h.append(gu1Var.current());
                    hegVar.a(ieg.p1);
                }
            }
        };
        o1 = iegVar25;
        ieg iegVar26 = new ieg("ScriptDataEscapedEndTagName", 26) { // from class: ieg.s
            {
                k kVar2 = null;
            }

            @Override // defpackage.ieg
            public void g(heg hegVar, gu1 gu1Var) {
                ieg.handleDataEndTag(hegVar, gu1Var, ieg.k1);
            }
        };
        p1 = iegVar26;
        ieg iegVar27 = new ieg("ScriptDataDoubleEscapeStart", 27) { // from class: ieg.t
            {
                k kVar2 = null;
            }

            @Override // defpackage.ieg
            public void g(heg hegVar, gu1 gu1Var) {
                ieg.handleDataDoubleEscapeTag(hegVar, gu1Var, ieg.r1, ieg.k1);
            }
        };
        q1 = iegVar27;
        ieg iegVar28 = new ieg("ScriptDataDoubleEscaped", 28) { // from class: ieg.u
            {
                k kVar2 = null;
            }

            @Override // defpackage.ieg
            public void g(heg hegVar, gu1 gu1Var) {
                char cCurrent = gu1Var.current();
                if (cCurrent == 0) {
                    hegVar.r(this);
                    gu1Var.advance();
                    hegVar.i((char) 65533);
                } else if (cCurrent == '-') {
                    hegVar.i(cCurrent);
                    hegVar.a(ieg.s1);
                } else if (cCurrent == '<') {
                    hegVar.i(cCurrent);
                    hegVar.a(ieg.u1);
                } else if (cCurrent != 65535) {
                    hegVar.k(gu1Var.consumeToAny('-', '<', 0));
                } else {
                    hegVar.q(this);
                    hegVar.v(ieg.a);
                }
            }
        };
        r1 = iegVar28;
        ieg iegVar29 = new ieg("ScriptDataDoubleEscapedDash", 29) { // from class: ieg.w
            {
                k kVar2 = null;
            }

            @Override // defpackage.ieg
            public void g(heg hegVar, gu1 gu1Var) {
                char cA = gu1Var.a();
                if (cA == 0) {
                    hegVar.r(this);
                    hegVar.i((char) 65533);
                    hegVar.v(ieg.r1);
                } else if (cA == '-') {
                    hegVar.i(cA);
                    hegVar.v(ieg.t1);
                } else if (cA == '<') {
                    hegVar.i(cA);
                    hegVar.v(ieg.u1);
                } else if (cA != 65535) {
                    hegVar.i(cA);
                    hegVar.v(ieg.r1);
                } else {
                    hegVar.q(this);
                    hegVar.v(ieg.a);
                }
            }
        };
        s1 = iegVar29;
        ieg iegVar30 = new ieg("ScriptDataDoubleEscapedDashDash", 30) { // from class: ieg.x
            {
                k kVar2 = null;
            }

            @Override // defpackage.ieg
            public void g(heg hegVar, gu1 gu1Var) {
                char cA = gu1Var.a();
                if (cA == 0) {
                    hegVar.r(this);
                    hegVar.i((char) 65533);
                    hegVar.v(ieg.r1);
                    return;
                }
                if (cA == '-') {
                    hegVar.i(cA);
                    return;
                }
                if (cA == '<') {
                    hegVar.i(cA);
                    hegVar.v(ieg.u1);
                } else if (cA == '>') {
                    hegVar.i(cA);
                    hegVar.v(ieg.f);
                } else if (cA != 65535) {
                    hegVar.i(cA);
                    hegVar.v(ieg.r1);
                } else {
                    hegVar.q(this);
                    hegVar.v(ieg.a);
                }
            }
        };
        t1 = iegVar30;
        ieg iegVar31 = new ieg("ScriptDataDoubleEscapedLessthanSign", 31) { // from class: ieg.y
            {
                k kVar2 = null;
            }

            @Override // defpackage.ieg
            public void g(heg hegVar, gu1 gu1Var) {
                if (!gu1Var.o(tqh.j)) {
                    hegVar.v(ieg.r1);
                    return;
                }
                hegVar.i(tqh.j);
                hegVar.g();
                hegVar.a(ieg.v1);
            }
        };
        u1 = iegVar31;
        ieg iegVar32 = new ieg("ScriptDataDoubleEscapeEnd", 32) { // from class: ieg.z
            {
                k kVar2 = null;
            }

            @Override // defpackage.ieg
            public void g(heg hegVar, gu1 gu1Var) {
                ieg.handleDataDoubleEscapeTag(hegVar, gu1Var, ieg.k1, ieg.r1);
            }
        };
        v1 = iegVar32;
        ieg iegVar33 = new ieg("BeforeAttributeName", 33) { // from class: ieg.a0
            {
                k kVar2 = null;
            }

            @Override // defpackage.ieg
            public void g(heg hegVar, gu1 gu1Var) {
                char cA = gu1Var.a();
                if (cA == 0) {
                    hegVar.r(this);
                    hegVar.i.o();
                    gu1Var.A();
                    hegVar.v(ieg.x1);
                    return;
                }
                if (cA != ' ') {
                    if (cA != '\"' && cA != '\'') {
                        if (cA == '/') {
                            hegVar.v(ieg.E1);
                            return;
                        }
                        if (cA == 65535) {
                            hegVar.q(this);
                            hegVar.v(ieg.a);
                            return;
                        }
                        if (cA == '\t' || cA == '\n' || cA == '\f' || cA == '\r') {
                            return;
                        }
                        switch (cA) {
                            case '<':
                            case '=':
                                break;
                            case '>':
                                hegVar.p();
                                hegVar.v(ieg.a);
                                break;
                            default:
                                hegVar.i.o();
                                gu1Var.A();
                                hegVar.v(ieg.x1);
                                break;
                        }
                        return;
                    }
                    hegVar.r(this);
                    hegVar.i.o();
                    hegVar.i.b(cA);
                    hegVar.v(ieg.x1);
                }
            }
        };
        w1 = iegVar33;
        ieg iegVar34 = new ieg("AttributeName", 34) { // from class: ieg.b0
            {
                k kVar2 = null;
            }

            @Override // defpackage.ieg
            public void g(heg hegVar, gu1 gu1Var) {
                hegVar.i.c(gu1Var.i(ieg.h2));
                char cA = gu1Var.a();
                if (cA == 0) {
                    hegVar.r(this);
                    hegVar.i.b((char) 65533);
                    return;
                }
                if (cA != ' ') {
                    if (cA != '\"' && cA != '\'') {
                        if (cA == '/') {
                            hegVar.v(ieg.E1);
                            return;
                        }
                        if (cA == 65535) {
                            hegVar.q(this);
                            hegVar.v(ieg.a);
                            return;
                        }
                        if (cA != '\t' && cA != '\n' && cA != '\f' && cA != '\r') {
                            switch (cA) {
                                case '<':
                                    break;
                                case '=':
                                    hegVar.v(ieg.z1);
                                    break;
                                case '>':
                                    hegVar.p();
                                    hegVar.v(ieg.a);
                                    break;
                                default:
                                    hegVar.i.b(cA);
                                    break;
                            }
                            return;
                        }
                    }
                    hegVar.r(this);
                    hegVar.i.b(cA);
                    return;
                }
                hegVar.v(ieg.y1);
            }
        };
        x1 = iegVar34;
        ieg iegVar35 = new ieg("AfterAttributeName", 35) { // from class: ieg.c0
            {
                k kVar2 = null;
            }

            @Override // defpackage.ieg
            public void g(heg hegVar, gu1 gu1Var) {
                char cA = gu1Var.a();
                if (cA == 0) {
                    hegVar.r(this);
                    hegVar.i.b((char) 65533);
                    hegVar.v(ieg.x1);
                    return;
                }
                if (cA != ' ') {
                    if (cA != '\"' && cA != '\'') {
                        if (cA == '/') {
                            hegVar.v(ieg.E1);
                            return;
                        }
                        if (cA == 65535) {
                            hegVar.q(this);
                            hegVar.v(ieg.a);
                            return;
                        }
                        if (cA == '\t' || cA == '\n' || cA == '\f' || cA == '\r') {
                            return;
                        }
                        switch (cA) {
                            case '<':
                                break;
                            case '=':
                                hegVar.v(ieg.z1);
                                break;
                            case '>':
                                hegVar.p();
                                hegVar.v(ieg.a);
                                break;
                            default:
                                hegVar.i.o();
                                gu1Var.A();
                                hegVar.v(ieg.x1);
                                break;
                        }
                        return;
                    }
                    hegVar.r(this);
                    hegVar.i.o();
                    hegVar.i.b(cA);
                    hegVar.v(ieg.x1);
                }
            }
        };
        y1 = iegVar35;
        ieg iegVar36 = new ieg("BeforeAttributeValue", 36) { // from class: ieg.d0
            {
                k kVar2 = null;
            }

            @Override // defpackage.ieg
            public void g(heg hegVar, gu1 gu1Var) {
                char cA = gu1Var.a();
                if (cA == 0) {
                    hegVar.r(this);
                    hegVar.i.d((char) 65533);
                    hegVar.v(ieg.C1);
                    return;
                }
                if (cA != ' ') {
                    if (cA == '\"') {
                        hegVar.v(ieg.A1);
                        return;
                    }
                    if (cA != '`') {
                        if (cA == 65535) {
                            hegVar.q(this);
                            hegVar.p();
                            hegVar.v(ieg.a);
                            return;
                        }
                        if (cA == '\t' || cA == '\n' || cA == '\f' || cA == '\r') {
                            return;
                        }
                        if (cA == '&') {
                            gu1Var.A();
                            hegVar.v(ieg.C1);
                            return;
                        }
                        if (cA == '\'') {
                            hegVar.v(ieg.B1);
                            return;
                        }
                        switch (cA) {
                            case '<':
                            case '=':
                                break;
                            case '>':
                                hegVar.r(this);
                                hegVar.p();
                                hegVar.v(ieg.a);
                                break;
                            default:
                                gu1Var.A();
                                hegVar.v(ieg.C1);
                                break;
                        }
                        return;
                    }
                    hegVar.r(this);
                    hegVar.i.d(cA);
                    hegVar.v(ieg.C1);
                }
            }
        };
        z1 = iegVar36;
        ieg iegVar37 = new ieg("AttributeValue_doubleQuoted", 37) { // from class: ieg.e0
            {
                k kVar2 = null;
            }

            @Override // defpackage.ieg
            public void g(heg hegVar, gu1 gu1Var) {
                String strConsumeToAny = gu1Var.consumeToAny(ieg.g2);
                if (strConsumeToAny.length() > 0) {
                    hegVar.i.e(strConsumeToAny);
                } else {
                    hegVar.i.q();
                }
                char cA = gu1Var.a();
                if (cA == 0) {
                    hegVar.r(this);
                    hegVar.i.d((char) 65533);
                    return;
                }
                if (cA == '\"') {
                    hegVar.v(ieg.D1);
                    return;
                }
                if (cA != '&') {
                    if (cA != 65535) {
                        hegVar.i.d(cA);
                        return;
                    } else {
                        hegVar.q(this);
                        hegVar.v(ieg.a);
                        return;
                    }
                }
                int[] iArrC = hegVar.c('\"', true);
                if (iArrC != null) {
                    hegVar.i.g(iArrC);
                } else {
                    hegVar.i.d('&');
                }
            }
        };
        A1 = iegVar37;
        ieg iegVar38 = new ieg("AttributeValue_singleQuoted", 38) { // from class: ieg.f0
            {
                k kVar2 = null;
            }

            @Override // defpackage.ieg
            public void g(heg hegVar, gu1 gu1Var) {
                String strConsumeToAny = gu1Var.consumeToAny(ieg.f2);
                if (strConsumeToAny.length() > 0) {
                    hegVar.i.e(strConsumeToAny);
                } else {
                    hegVar.i.q();
                }
                char cA = gu1Var.a();
                if (cA == 0) {
                    hegVar.r(this);
                    hegVar.i.d((char) 65533);
                    return;
                }
                if (cA == 65535) {
                    hegVar.q(this);
                    hegVar.v(ieg.a);
                    return;
                }
                if (cA != '&') {
                    if (cA != '\'') {
                        hegVar.i.d(cA);
                        return;
                    } else {
                        hegVar.v(ieg.D1);
                        return;
                    }
                }
                int[] iArrC = hegVar.c('\'', true);
                if (iArrC != null) {
                    hegVar.i.g(iArrC);
                } else {
                    hegVar.i.d('&');
                }
            }
        };
        B1 = iegVar38;
        ieg iegVar39 = new ieg("AttributeValue_unquoted", 39) { // from class: ieg.h0
            {
                k kVar2 = null;
            }

            @Override // defpackage.ieg
            public void g(heg hegVar, gu1 gu1Var) {
                String strI = gu1Var.i(ieg.i2);
                if (strI.length() > 0) {
                    hegVar.i.e(strI);
                }
                char cA = gu1Var.a();
                if (cA == 0) {
                    hegVar.r(this);
                    hegVar.i.d((char) 65533);
                    return;
                }
                if (cA != ' ') {
                    if (cA != '\"' && cA != '`') {
                        if (cA == 65535) {
                            hegVar.q(this);
                            hegVar.v(ieg.a);
                            return;
                        }
                        if (cA != '\t' && cA != '\n' && cA != '\f' && cA != '\r') {
                            if (cA == '&') {
                                int[] iArrC = hegVar.c('>', true);
                                if (iArrC != null) {
                                    hegVar.i.g(iArrC);
                                    return;
                                } else {
                                    hegVar.i.d('&');
                                    return;
                                }
                            }
                            if (cA != '\'') {
                                switch (cA) {
                                    case '<':
                                    case '=':
                                        break;
                                    case '>':
                                        hegVar.p();
                                        hegVar.v(ieg.a);
                                        break;
                                    default:
                                        hegVar.i.d(cA);
                                        break;
                                }
                                return;
                            }
                        }
                    }
                    hegVar.r(this);
                    hegVar.i.d(cA);
                    return;
                }
                hegVar.v(ieg.w1);
            }
        };
        C1 = iegVar39;
        ieg iegVar40 = new ieg("AfterAttributeValue_quoted", 40) { // from class: ieg.i0
            {
                k kVar2 = null;
            }

            @Override // defpackage.ieg
            public void g(heg hegVar, gu1 gu1Var) {
                char cA = gu1Var.a();
                if (cA == '\t' || cA == '\n' || cA == '\f' || cA == '\r' || cA == ' ') {
                    hegVar.v(ieg.w1);
                    return;
                }
                if (cA == '/') {
                    hegVar.v(ieg.E1);
                    return;
                }
                if (cA == '>') {
                    hegVar.p();
                    hegVar.v(ieg.a);
                } else if (cA == 65535) {
                    hegVar.q(this);
                    hegVar.v(ieg.a);
                } else {
                    hegVar.r(this);
                    gu1Var.A();
                    hegVar.v(ieg.w1);
                }
            }
        };
        D1 = iegVar40;
        ieg iegVar41 = new ieg("SelfClosingStartTag", 41) { // from class: ieg.j0
            {
                k kVar2 = null;
            }

            @Override // defpackage.ieg
            public void g(heg hegVar, gu1 gu1Var) {
                char cA = gu1Var.a();
                if (cA == '>') {
                    hegVar.i.i = true;
                    hegVar.p();
                    hegVar.v(ieg.a);
                } else if (cA == 65535) {
                    hegVar.q(this);
                    hegVar.v(ieg.a);
                } else {
                    hegVar.r(this);
                    gu1Var.A();
                    hegVar.v(ieg.w1);
                }
            }
        };
        E1 = iegVar41;
        ieg iegVar42 = new ieg("BogusComment", 42) { // from class: ieg.k0
            {
                k kVar2 = null;
            }

            @Override // defpackage.ieg
            public void g(heg hegVar, gu1 gu1Var) {
                gu1Var.A();
                beg.c cVar = new beg.c();
                cVar.c = true;
                cVar.b.append(gu1Var.consumeTo('>'));
                hegVar.j(cVar);
                hegVar.a(ieg.a);
            }
        };
        F1 = iegVar42;
        ieg iegVar43 = new ieg("MarkupDeclarationOpen", 43) { // from class: ieg.l0
            {
                k kVar2 = null;
            }

            @Override // defpackage.ieg
            public void g(heg hegVar, gu1 gu1Var) {
                if (gu1Var.m("--")) {
                    hegVar.d();
                    hegVar.v(ieg.H1);
                } else if (gu1Var.n("DOCTYPE")) {
                    hegVar.v(ieg.N1);
                } else if (gu1Var.m("[CDATA[")) {
                    hegVar.g();
                    hegVar.v(ieg.d2);
                } else {
                    hegVar.r(this);
                    hegVar.a(ieg.F1);
                }
            }
        };
        G1 = iegVar43;
        ieg iegVar44 = new ieg("CommentStart", 44) { // from class: ieg.m0
            {
                k kVar2 = null;
            }

            @Override // defpackage.ieg
            public void g(heg hegVar, gu1 gu1Var) {
                char cA = gu1Var.a();
                if (cA == 0) {
                    hegVar.r(this);
                    hegVar.n.b.append((char) 65533);
                    hegVar.v(ieg.J1);
                    return;
                }
                if (cA == '-') {
                    hegVar.v(ieg.I1);
                    return;
                }
                if (cA == '>') {
                    hegVar.r(this);
                    hegVar.n();
                    hegVar.v(ieg.a);
                } else if (cA != 65535) {
                    hegVar.n.b.append(cA);
                    hegVar.v(ieg.J1);
                } else {
                    hegVar.q(this);
                    hegVar.n();
                    hegVar.v(ieg.a);
                }
            }
        };
        H1 = iegVar44;
        ieg iegVar45 = new ieg("CommentStartDash", 45) { // from class: ieg.n0
            {
                k kVar2 = null;
            }

            @Override // defpackage.ieg
            public void g(heg hegVar, gu1 gu1Var) {
                char cA = gu1Var.a();
                if (cA == 0) {
                    hegVar.r(this);
                    hegVar.n.b.append((char) 65533);
                    hegVar.v(ieg.J1);
                    return;
                }
                if (cA == '-') {
                    hegVar.v(ieg.I1);
                    return;
                }
                if (cA == '>') {
                    hegVar.r(this);
                    hegVar.n();
                    hegVar.v(ieg.a);
                } else if (cA != 65535) {
                    hegVar.n.b.append(cA);
                    hegVar.v(ieg.J1);
                } else {
                    hegVar.q(this);
                    hegVar.n();
                    hegVar.v(ieg.a);
                }
            }
        };
        I1 = iegVar45;
        ieg iegVar46 = new ieg("Comment", 46) { // from class: ieg.o0
            {
                k kVar2 = null;
            }

            @Override // defpackage.ieg
            public void g(heg hegVar, gu1 gu1Var) {
                char cCurrent = gu1Var.current();
                if (cCurrent == 0) {
                    hegVar.r(this);
                    gu1Var.advance();
                    hegVar.n.b.append((char) 65533);
                } else if (cCurrent == '-') {
                    hegVar.a(ieg.K1);
                } else {
                    if (cCurrent != 65535) {
                        hegVar.n.b.append(gu1Var.consumeToAny('-', 0));
                        return;
                    }
                    hegVar.q(this);
                    hegVar.n();
                    hegVar.v(ieg.a);
                }
            }
        };
        J1 = iegVar46;
        ieg iegVar47 = new ieg("CommentEndDash", 47) { // from class: ieg.p0
            {
                k kVar2 = null;
            }

            @Override // defpackage.ieg
            public void g(heg hegVar, gu1 gu1Var) {
                char cA = gu1Var.a();
                if (cA == 0) {
                    hegVar.r(this);
                    StringBuilder sb = hegVar.n.b;
                    sb.append('-');
                    sb.append((char) 65533);
                    hegVar.v(ieg.J1);
                    return;
                }
                if (cA == '-') {
                    hegVar.v(ieg.L1);
                    return;
                }
                if (cA == 65535) {
                    hegVar.q(this);
                    hegVar.n();
                    hegVar.v(ieg.a);
                } else {
                    StringBuilder sb2 = hegVar.n.b;
                    sb2.append('-');
                    sb2.append(cA);
                    hegVar.v(ieg.J1);
                }
            }
        };
        K1 = iegVar47;
        ieg iegVar48 = new ieg("CommentEnd", 48) { // from class: ieg.q0
            {
                k kVar2 = null;
            }

            @Override // defpackage.ieg
            public void g(heg hegVar, gu1 gu1Var) {
                char cA = gu1Var.a();
                if (cA == 0) {
                    hegVar.r(this);
                    StringBuilder sb = hegVar.n.b;
                    sb.append("--");
                    sb.append((char) 65533);
                    hegVar.v(ieg.J1);
                    return;
                }
                if (cA == '!') {
                    hegVar.r(this);
                    hegVar.v(ieg.M1);
                    return;
                }
                if (cA == '-') {
                    hegVar.r(this);
                    hegVar.n.b.append('-');
                    return;
                }
                if (cA == '>') {
                    hegVar.n();
                    hegVar.v(ieg.a);
                } else if (cA == 65535) {
                    hegVar.q(this);
                    hegVar.n();
                    hegVar.v(ieg.a);
                } else {
                    hegVar.r(this);
                    StringBuilder sb2 = hegVar.n.b;
                    sb2.append("--");
                    sb2.append(cA);
                    hegVar.v(ieg.J1);
                }
            }
        };
        L1 = iegVar48;
        ieg iegVar49 = new ieg("CommentEndBang", 49) { // from class: ieg.s0
            {
                k kVar2 = null;
            }

            @Override // defpackage.ieg
            public void g(heg hegVar, gu1 gu1Var) {
                char cA = gu1Var.a();
                if (cA == 0) {
                    hegVar.r(this);
                    StringBuilder sb = hegVar.n.b;
                    sb.append("--!");
                    sb.append((char) 65533);
                    hegVar.v(ieg.J1);
                    return;
                }
                if (cA == '-') {
                    hegVar.n.b.append("--!");
                    hegVar.v(ieg.K1);
                    return;
                }
                if (cA == '>') {
                    hegVar.n();
                    hegVar.v(ieg.a);
                } else if (cA == 65535) {
                    hegVar.q(this);
                    hegVar.n();
                    hegVar.v(ieg.a);
                } else {
                    StringBuilder sb2 = hegVar.n.b;
                    sb2.append("--!");
                    sb2.append(cA);
                    hegVar.v(ieg.J1);
                }
            }
        };
        M1 = iegVar49;
        ieg iegVar50 = new ieg("Doctype", 50) { // from class: ieg.t0
            {
                k kVar2 = null;
            }

            @Override // defpackage.ieg
            public void g(heg hegVar, gu1 gu1Var) {
                char cA = gu1Var.a();
                if (cA == '\t' || cA == '\n' || cA == '\f' || cA == '\r' || cA == ' ') {
                    hegVar.v(ieg.O1);
                    return;
                }
                if (cA != '>') {
                    if (cA != 65535) {
                        hegVar.r(this);
                        hegVar.v(ieg.O1);
                        return;
                    }
                    hegVar.q(this);
                }
                hegVar.r(this);
                hegVar.e();
                hegVar.m.f = true;
                hegVar.o();
                hegVar.v(ieg.a);
            }
        };
        N1 = iegVar50;
        ieg iegVar51 = new ieg("BeforeDoctypeName", 51) { // from class: ieg.u0
            {
                k kVar2 = null;
            }

            @Override // defpackage.ieg
            public void g(heg hegVar, gu1 gu1Var) {
                if (gu1Var.u()) {
                    hegVar.e();
                    hegVar.v(ieg.P1);
                    return;
                }
                char cA = gu1Var.a();
                if (cA == 0) {
                    hegVar.r(this);
                    hegVar.e();
                    hegVar.m.b.append((char) 65533);
                    hegVar.v(ieg.P1);
                    return;
                }
                if (cA != ' ') {
                    if (cA == 65535) {
                        hegVar.q(this);
                        hegVar.e();
                        hegVar.m.f = true;
                        hegVar.o();
                        hegVar.v(ieg.a);
                        return;
                    }
                    if (cA == '\t' || cA == '\n' || cA == '\f' || cA == '\r') {
                        return;
                    }
                    hegVar.e();
                    hegVar.m.b.append(cA);
                    hegVar.v(ieg.P1);
                }
            }
        };
        O1 = iegVar51;
        ieg iegVar52 = new ieg("DoctypeName", 52) { // from class: ieg.v0
            {
                k kVar2 = null;
            }

            @Override // defpackage.ieg
            public void g(heg hegVar, gu1 gu1Var) {
                if (gu1Var.u()) {
                    hegVar.m.b.append(gu1Var.e());
                    return;
                }
                char cA = gu1Var.a();
                if (cA == 0) {
                    hegVar.r(this);
                    hegVar.m.b.append((char) 65533);
                    return;
                }
                if (cA != ' ') {
                    if (cA == '>') {
                        hegVar.o();
                        hegVar.v(ieg.a);
                        return;
                    }
                    if (cA == 65535) {
                        hegVar.q(this);
                        hegVar.m.f = true;
                        hegVar.o();
                        hegVar.v(ieg.a);
                        return;
                    }
                    if (cA != '\t' && cA != '\n' && cA != '\f' && cA != '\r') {
                        hegVar.m.b.append(cA);
                        return;
                    }
                }
                hegVar.v(ieg.Q1);
            }
        };
        P1 = iegVar52;
        ieg iegVar53 = new ieg("AfterDoctypeName", 53) { // from class: ieg.w0
            {
                k kVar2 = null;
            }

            @Override // defpackage.ieg
            public void g(heg hegVar, gu1 gu1Var) {
                if (gu1Var.isEmpty()) {
                    hegVar.q(this);
                    hegVar.m.f = true;
                    hegVar.o();
                    hegVar.v(ieg.a);
                    return;
                }
                if (gu1Var.q('\t', '\n', '\r', '\f', ' ')) {
                    gu1Var.advance();
                    return;
                }
                if (gu1Var.o('>')) {
                    hegVar.o();
                    hegVar.a(ieg.a);
                    return;
                }
                if (gu1Var.n(ec4.a)) {
                    hegVar.m.c = ec4.a;
                    hegVar.v(ieg.R1);
                } else if (gu1Var.n(ec4.b)) {
                    hegVar.m.c = ec4.b;
                    hegVar.v(ieg.X1);
                } else {
                    hegVar.r(this);
                    hegVar.m.f = true;
                    hegVar.a(ieg.c2);
                }
            }
        };
        Q1 = iegVar53;
        ieg iegVar54 = new ieg("AfterDoctypePublicKeyword", 54) { // from class: ieg.x0
            {
                k kVar2 = null;
            }

            @Override // defpackage.ieg
            public void g(heg hegVar, gu1 gu1Var) {
                char cA = gu1Var.a();
                if (cA == '\t' || cA == '\n' || cA == '\f' || cA == '\r' || cA == ' ') {
                    hegVar.v(ieg.S1);
                    return;
                }
                if (cA == '\"') {
                    hegVar.r(this);
                    hegVar.v(ieg.T1);
                    return;
                }
                if (cA == '\'') {
                    hegVar.r(this);
                    hegVar.v(ieg.U1);
                    return;
                }
                if (cA == '>') {
                    hegVar.r(this);
                    hegVar.m.f = true;
                    hegVar.o();
                    hegVar.v(ieg.a);
                    return;
                }
                if (cA != 65535) {
                    hegVar.r(this);
                    hegVar.m.f = true;
                    hegVar.v(ieg.c2);
                } else {
                    hegVar.q(this);
                    hegVar.m.f = true;
                    hegVar.o();
                    hegVar.v(ieg.a);
                }
            }
        };
        R1 = iegVar54;
        ieg iegVar55 = new ieg("BeforeDoctypePublicIdentifier", 55) { // from class: ieg.y0
            {
                k kVar2 = null;
            }

            @Override // defpackage.ieg
            public void g(heg hegVar, gu1 gu1Var) {
                char cA = gu1Var.a();
                if (cA == '\t' || cA == '\n' || cA == '\f' || cA == '\r' || cA == ' ') {
                    return;
                }
                if (cA == '\"') {
                    hegVar.v(ieg.T1);
                    return;
                }
                if (cA == '\'') {
                    hegVar.v(ieg.U1);
                    return;
                }
                if (cA == '>') {
                    hegVar.r(this);
                    hegVar.m.f = true;
                    hegVar.o();
                    hegVar.v(ieg.a);
                    return;
                }
                if (cA != 65535) {
                    hegVar.r(this);
                    hegVar.m.f = true;
                    hegVar.v(ieg.c2);
                } else {
                    hegVar.q(this);
                    hegVar.m.f = true;
                    hegVar.o();
                    hegVar.v(ieg.a);
                }
            }
        };
        S1 = iegVar55;
        ieg iegVar56 = new ieg("DoctypePublicIdentifier_doubleQuoted", 56) { // from class: ieg.z0
            {
                k kVar2 = null;
            }

            @Override // defpackage.ieg
            public void g(heg hegVar, gu1 gu1Var) {
                char cA = gu1Var.a();
                if (cA == 0) {
                    hegVar.r(this);
                    hegVar.m.d.append((char) 65533);
                    return;
                }
                if (cA == '\"') {
                    hegVar.v(ieg.V1);
                    return;
                }
                if (cA == '>') {
                    hegVar.r(this);
                    hegVar.m.f = true;
                    hegVar.o();
                    hegVar.v(ieg.a);
                    return;
                }
                if (cA != 65535) {
                    hegVar.m.d.append(cA);
                    return;
                }
                hegVar.q(this);
                hegVar.m.f = true;
                hegVar.o();
                hegVar.v(ieg.a);
            }
        };
        T1 = iegVar56;
        ieg iegVar57 = new ieg("DoctypePublicIdentifier_singleQuoted", 57) { // from class: ieg.a1
            {
                k kVar2 = null;
            }

            @Override // defpackage.ieg
            public void g(heg hegVar, gu1 gu1Var) {
                char cA = gu1Var.a();
                if (cA == 0) {
                    hegVar.r(this);
                    hegVar.m.d.append((char) 65533);
                    return;
                }
                if (cA == '\'') {
                    hegVar.v(ieg.V1);
                    return;
                }
                if (cA == '>') {
                    hegVar.r(this);
                    hegVar.m.f = true;
                    hegVar.o();
                    hegVar.v(ieg.a);
                    return;
                }
                if (cA != 65535) {
                    hegVar.m.d.append(cA);
                    return;
                }
                hegVar.q(this);
                hegVar.m.f = true;
                hegVar.o();
                hegVar.v(ieg.a);
            }
        };
        U1 = iegVar57;
        ieg iegVar58 = new ieg("AfterDoctypePublicIdentifier", 58) { // from class: ieg.b1
            {
                k kVar2 = null;
            }

            @Override // defpackage.ieg
            public void g(heg hegVar, gu1 gu1Var) {
                char cA = gu1Var.a();
                if (cA == '\t' || cA == '\n' || cA == '\f' || cA == '\r' || cA == ' ') {
                    hegVar.v(ieg.W1);
                    return;
                }
                if (cA == '\"') {
                    hegVar.r(this);
                    hegVar.v(ieg.Z1);
                    return;
                }
                if (cA == '\'') {
                    hegVar.r(this);
                    hegVar.v(ieg.a2);
                    return;
                }
                if (cA == '>') {
                    hegVar.o();
                    hegVar.v(ieg.a);
                } else if (cA != 65535) {
                    hegVar.r(this);
                    hegVar.m.f = true;
                    hegVar.v(ieg.c2);
                } else {
                    hegVar.q(this);
                    hegVar.m.f = true;
                    hegVar.o();
                    hegVar.v(ieg.a);
                }
            }
        };
        V1 = iegVar58;
        ieg iegVar59 = new ieg("BetweenDoctypePublicAndSystemIdentifiers", 59) { // from class: ieg.d1
            {
                k kVar2 = null;
            }

            @Override // defpackage.ieg
            public void g(heg hegVar, gu1 gu1Var) {
                char cA = gu1Var.a();
                if (cA == '\t' || cA == '\n' || cA == '\f' || cA == '\r' || cA == ' ') {
                    return;
                }
                if (cA == '\"') {
                    hegVar.r(this);
                    hegVar.v(ieg.Z1);
                    return;
                }
                if (cA == '\'') {
                    hegVar.r(this);
                    hegVar.v(ieg.a2);
                    return;
                }
                if (cA == '>') {
                    hegVar.o();
                    hegVar.v(ieg.a);
                } else if (cA != 65535) {
                    hegVar.r(this);
                    hegVar.m.f = true;
                    hegVar.v(ieg.c2);
                } else {
                    hegVar.q(this);
                    hegVar.m.f = true;
                    hegVar.o();
                    hegVar.v(ieg.a);
                }
            }
        };
        W1 = iegVar59;
        ieg iegVar60 = new ieg("AfterDoctypeSystemKeyword", 60) { // from class: ieg.e1
            {
                k kVar2 = null;
            }

            @Override // defpackage.ieg
            public void g(heg hegVar, gu1 gu1Var) {
                char cA = gu1Var.a();
                if (cA == '\t' || cA == '\n' || cA == '\f' || cA == '\r' || cA == ' ') {
                    hegVar.v(ieg.Y1);
                    return;
                }
                if (cA == '\"') {
                    hegVar.r(this);
                    hegVar.v(ieg.Z1);
                    return;
                }
                if (cA == '\'') {
                    hegVar.r(this);
                    hegVar.v(ieg.a2);
                    return;
                }
                if (cA == '>') {
                    hegVar.r(this);
                    hegVar.m.f = true;
                    hegVar.o();
                    hegVar.v(ieg.a);
                    return;
                }
                if (cA != 65535) {
                    hegVar.r(this);
                    hegVar.m.f = true;
                    hegVar.o();
                } else {
                    hegVar.q(this);
                    hegVar.m.f = true;
                    hegVar.o();
                    hegVar.v(ieg.a);
                }
            }
        };
        X1 = iegVar60;
        ieg iegVar61 = new ieg("BeforeDoctypeSystemIdentifier", 61) { // from class: ieg.f1
            {
                k kVar2 = null;
            }

            @Override // defpackage.ieg
            public void g(heg hegVar, gu1 gu1Var) {
                char cA = gu1Var.a();
                if (cA == '\t' || cA == '\n' || cA == '\f' || cA == '\r' || cA == ' ') {
                    return;
                }
                if (cA == '\"') {
                    hegVar.v(ieg.Z1);
                    return;
                }
                if (cA == '\'') {
                    hegVar.v(ieg.a2);
                    return;
                }
                if (cA == '>') {
                    hegVar.r(this);
                    hegVar.m.f = true;
                    hegVar.o();
                    hegVar.v(ieg.a);
                    return;
                }
                if (cA != 65535) {
                    hegVar.r(this);
                    hegVar.m.f = true;
                    hegVar.v(ieg.c2);
                } else {
                    hegVar.q(this);
                    hegVar.m.f = true;
                    hegVar.o();
                    hegVar.v(ieg.a);
                }
            }
        };
        Y1 = iegVar61;
        ieg iegVar62 = new ieg("DoctypeSystemIdentifier_doubleQuoted", 62) { // from class: ieg.g1
            {
                k kVar2 = null;
            }

            @Override // defpackage.ieg
            public void g(heg hegVar, gu1 gu1Var) {
                char cA = gu1Var.a();
                if (cA == 0) {
                    hegVar.r(this);
                    hegVar.m.e.append((char) 65533);
                    return;
                }
                if (cA == '\"') {
                    hegVar.v(ieg.b2);
                    return;
                }
                if (cA == '>') {
                    hegVar.r(this);
                    hegVar.m.f = true;
                    hegVar.o();
                    hegVar.v(ieg.a);
                    return;
                }
                if (cA != 65535) {
                    hegVar.m.e.append(cA);
                    return;
                }
                hegVar.q(this);
                hegVar.m.f = true;
                hegVar.o();
                hegVar.v(ieg.a);
            }
        };
        Z1 = iegVar62;
        ieg iegVar63 = new ieg("DoctypeSystemIdentifier_singleQuoted", 63) { // from class: ieg.h1
            {
                k kVar2 = null;
            }

            @Override // defpackage.ieg
            public void g(heg hegVar, gu1 gu1Var) {
                char cA = gu1Var.a();
                if (cA == 0) {
                    hegVar.r(this);
                    hegVar.m.e.append((char) 65533);
                    return;
                }
                if (cA == '\'') {
                    hegVar.v(ieg.b2);
                    return;
                }
                if (cA == '>') {
                    hegVar.r(this);
                    hegVar.m.f = true;
                    hegVar.o();
                    hegVar.v(ieg.a);
                    return;
                }
                if (cA != 65535) {
                    hegVar.m.e.append(cA);
                    return;
                }
                hegVar.q(this);
                hegVar.m.f = true;
                hegVar.o();
                hegVar.v(ieg.a);
            }
        };
        a2 = iegVar63;
        ieg iegVar64 = new ieg("AfterDoctypeSystemIdentifier", 64) { // from class: ieg.i1
            {
                k kVar2 = null;
            }

            @Override // defpackage.ieg
            public void g(heg hegVar, gu1 gu1Var) {
                char cA = gu1Var.a();
                if (cA == '\t' || cA == '\n' || cA == '\f' || cA == '\r' || cA == ' ') {
                    return;
                }
                if (cA == '>') {
                    hegVar.o();
                    hegVar.v(ieg.a);
                } else if (cA != 65535) {
                    hegVar.r(this);
                    hegVar.v(ieg.c2);
                } else {
                    hegVar.q(this);
                    hegVar.m.f = true;
                    hegVar.o();
                    hegVar.v(ieg.a);
                }
            }
        };
        b2 = iegVar64;
        ieg iegVar65 = new ieg("BogusDoctype", 65) { // from class: ieg.j1
            {
                k kVar2 = null;
            }

            @Override // defpackage.ieg
            public void g(heg hegVar, gu1 gu1Var) {
                char cA = gu1Var.a();
                if (cA == '>') {
                    hegVar.o();
                    hegVar.v(ieg.a);
                } else {
                    if (cA != 65535) {
                        return;
                    }
                    hegVar.o();
                    hegVar.v(ieg.a);
                }
            }
        };
        c2 = iegVar65;
        ieg iegVar66 = new ieg("CdataSection", 66) { // from class: ieg.k1
            {
                k kVar2 = null;
            }

            @Override // defpackage.ieg
            public void g(heg hegVar, gu1 gu1Var) {
                hegVar.h.append(gu1Var.h("]]>"));
                if (gu1Var.m("]]>") || gu1Var.isEmpty()) {
                    hegVar.j(new beg.a(hegVar.h.toString()));
                    hegVar.v(ieg.a);
                }
            }
        };
        d2 = iegVar66;
        m2 = new ieg[]{kVar, iegVar, iegVar2, iegVar3, iegVar4, iegVar5, iegVar6, iegVar7, iegVar8, iegVar9, iegVar10, iegVar11, iegVar12, iegVar13, iegVar14, iegVar15, iegVar16, iegVar17, iegVar18, iegVar19, iegVar20, iegVar21, iegVar22, iegVar23, iegVar24, iegVar25, iegVar26, iegVar27, iegVar28, iegVar29, iegVar30, iegVar31, iegVar32, iegVar33, iegVar34, iegVar35, iegVar36, iegVar37, iegVar38, iegVar39, iegVar40, iegVar41, iegVar42, iegVar43, iegVar44, iegVar45, iegVar46, iegVar47, iegVar48, iegVar49, iegVar50, iegVar51, iegVar52, iegVar53, iegVar54, iegVar55, iegVar56, iegVar57, iegVar58, iegVar59, iegVar60, iegVar61, iegVar62, iegVar63, iegVar64, iegVar65, iegVar66};
        f2 = new char[]{0, '&', '\''};
        g2 = new char[]{0, '\"', '&'};
        h2 = new char[]{0, '\t', '\n', '\f', '\r', ' ', '\"', '\'', tqh.j, '<', '=', '>'};
        i2 = new char[]{0, '\t', '\n', '\f', '\r', ' ', '\"', '&', '\'', '<', '=', '>', '`'};
        k2 = String.valueOf((char) 65533);
    }

    private ieg(String str, int i3) {
        super(str, i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void handleDataDoubleEscapeTag(heg hegVar, gu1 gu1Var, ieg iegVar, ieg iegVar2) {
        if (gu1Var.u()) {
            String strE = gu1Var.e();
            hegVar.h.append(strE);
            hegVar.k(strE);
            return;
        }
        char cA = gu1Var.a();
        if (cA != '\t' && cA != '\n' && cA != '\f' && cA != '\r' && cA != ' ' && cA != '/' && cA != '>') {
            gu1Var.A();
            hegVar.v(iegVar2);
        } else {
            if (hegVar.h.toString().equals("script")) {
                hegVar.v(iegVar);
            } else {
                hegVar.v(iegVar2);
            }
            hegVar.i(cA);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void handleDataEndTag(heg hegVar, gu1 gu1Var, ieg iegVar) {
        if (gu1Var.u()) {
            String strE = gu1Var.e();
            hegVar.i.i(strE);
            hegVar.h.append(strE);
            return;
        }
        if (hegVar.u() && !gu1Var.isEmpty()) {
            char cA = gu1Var.a();
            if (cA == '\t' || cA == '\n' || cA == '\f' || cA == '\r' || cA == ' ') {
                hegVar.v(w1);
                return;
            }
            if (cA == '/') {
                hegVar.v(E1);
                return;
            } else {
                if (cA == '>') {
                    hegVar.p();
                    hegVar.v(a);
                    return;
                }
                hegVar.h.append(cA);
            }
        }
        hegVar.k("</" + hegVar.h.toString());
        hegVar.v(iegVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void readCharRef(heg hegVar, ieg iegVar) {
        int[] iArrC = hegVar.c(null, false);
        if (iArrC == null) {
            hegVar.i('&');
        } else {
            hegVar.m(iArrC);
        }
        hegVar.v(iegVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void readData(heg hegVar, gu1 gu1Var, ieg iegVar, ieg iegVar2) {
        char cCurrent = gu1Var.current();
        if (cCurrent == 0) {
            hegVar.r(iegVar);
            gu1Var.advance();
            hegVar.i((char) 65533);
        } else if (cCurrent == '<') {
            hegVar.a(iegVar2);
        } else if (cCurrent != 65535) {
            hegVar.k(gu1Var.consumeToAny('<', 0));
        } else {
            hegVar.j(new beg.e());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void readEndTag(heg hegVar, gu1 gu1Var, ieg iegVar, ieg iegVar2) {
        if (gu1Var.u()) {
            hegVar.f(false);
            hegVar.v(iegVar);
        } else {
            hegVar.k("</");
            hegVar.v(iegVar2);
        }
    }

    public static ieg valueOf(String str) {
        return (ieg) Enum.valueOf(ieg.class, str);
    }

    public static ieg[] values() {
        return (ieg[]) m2.clone();
    }

    public abstract void g(heg hegVar, gu1 gu1Var);

    public /* synthetic */ ieg(String str, int i3, k kVar) {
        this(str, i3);
    }
}
