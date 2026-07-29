package defpackage;

import im.zego.zegoexpress.ZegoExpressErrorCode;

/* JADX INFO: loaded from: classes4.dex */
public final class ek0 extends rfe {
    public final mqg a;
    public final String b;
    public final jx4<?> c;
    public final ung<?, byte[]> d;
    public final it4 e;

    public static final class b extends rfe.a {
        public mqg a;
        public String b;
        public jx4<?> c;
        public ung<?, byte[]> d;
        public it4 e;

        @Override // rfe.a
        public rfe.a a(it4 it4Var) {
            if (it4Var == null) {
                throw new NullPointerException("Null encoding");
            }
            this.e = it4Var;
            return this;
        }

        @Override // rfe.a
        public rfe.a b(jx4<?> jx4Var) {
            if (jx4Var == null) {
                throw new NullPointerException("Null event");
            }
            this.c = jx4Var;
            return this;
        }

        @Override // rfe.a
        public rfe build() {
            String str = "";
            if (this.a == null) {
                str = " transportContext";
            }
            if (this.b == null) {
                str = str + " transportName";
            }
            if (this.c == null) {
                str = str + " event";
            }
            if (this.d == null) {
                str = str + " transformer";
            }
            if (this.e == null) {
                str = str + " encoding";
            }
            if (str.isEmpty()) {
                return new ek0(this.a, this.b, this.c, this.d, this.e);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // rfe.a
        public rfe.a c(ung<?, byte[]> ungVar) {
            if (ungVar == null) {
                throw new NullPointerException("Null transformer");
            }
            this.d = ungVar;
            return this;
        }

        @Override // rfe.a
        public rfe.a setTransportContext(mqg mqgVar) {
            if (mqgVar == null) {
                throw new NullPointerException("Null transportContext");
            }
            this.a = mqgVar;
            return this;
        }

        @Override // rfe.a
        public rfe.a setTransportName(String str) {
            if (str == null) {
                throw new NullPointerException("Null transportName");
            }
            this.b = str;
            return this;
        }
    }

    @Override // defpackage.rfe
    public jx4<?> a() {
        return this.c;
    }

    @Override // defpackage.rfe
    public ung<?, byte[]> b() {
        return this.d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof rfe)) {
            return false;
        }
        rfe rfeVar = (rfe) obj;
        return this.a.equals(rfeVar.getTransportContext()) && this.b.equals(rfeVar.getTransportName()) && this.c.equals(rfeVar.a()) && this.d.equals(rfeVar.b()) && this.e.equals(rfeVar.getEncoding());
    }

    @Override // defpackage.rfe
    public it4 getEncoding() {
        return this.e;
    }

    @Override // defpackage.rfe
    public mqg getTransportContext() {
        return this.a;
    }

    @Override // defpackage.rfe
    public String getTransportName() {
        return this.b;
    }

    public int hashCode() {
        return ((((((((this.a.hashCode() ^ ZegoExpressErrorCode.CommonEngineNotStarted) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ this.b.hashCode()) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ this.c.hashCode()) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ this.d.hashCode()) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ this.e.hashCode();
    }

    public String toString() {
        return "SendRequest{transportContext=" + this.a + ", transportName=" + this.b + ", event=" + this.c + ", transformer=" + this.d + ", encoding=" + this.e + qqh.e;
    }

    private ek0(mqg mqgVar, String str, jx4<?> jx4Var, ung<?, byte[]> ungVar, it4 it4Var) {
        this.a = mqgVar;
        this.b = str;
        this.c = jx4Var;
        this.d = ungVar;
        this.e = it4Var;
    }
}
