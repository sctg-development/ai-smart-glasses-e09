package defpackage;

import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class u12 {
    public static final u12 e = new a().build();
    public final xbg a;
    public final List<j59> b;
    public final bv6 c;
    public final String d;

    public static final class a {
        public xbg a = null;
        public List<j59> b = new ArrayList();
        public bv6 c = null;
        public String d = "";

        public a addLogSourceMetrics(j59 j59Var) {
            this.b.add(j59Var);
            return this;
        }

        public u12 build() {
            return new u12(this.a, Collections.unmodifiableList(this.b), this.c, this.d);
        }

        public a setAppNamespace(String str) {
            this.d = str;
            return this;
        }

        public a setGlobalMetrics(bv6 bv6Var) {
            this.c = bv6Var;
            return this;
        }

        public a setLogSourceMetricsList(List<j59> list) {
            this.b = list;
            return this;
        }

        public a setWindow(xbg xbgVar) {
            this.a = xbgVar;
            return this;
        }
    }

    public u12(xbg xbgVar, List<j59> list, bv6 bv6Var, String str) {
        this.a = xbgVar;
        this.b = list;
        this.c = bv6Var;
        this.d = str;
    }

    public static u12 getDefaultInstance() {
        return e;
    }

    public static a newBuilder() {
        return new a();
    }

    @czc(tag = 4)
    public String getAppNamespace() {
        return this.d;
    }

    @us4.b
    public bv6 getGlobalMetrics() {
        bv6 bv6Var = this.c;
        return bv6Var == null ? bv6.getDefaultInstance() : bv6Var;
    }

    @us4.a(name = "globalMetrics")
    @czc(tag = 3)
    public bv6 getGlobalMetricsInternal() {
        return this.c;
    }

    @us4.a(name = "logSourceMetrics")
    @czc(tag = 2)
    public List<j59> getLogSourceMetricsList() {
        return this.b;
    }

    @us4.b
    public xbg getWindow() {
        xbg xbgVar = this.a;
        return xbgVar == null ? xbg.getDefaultInstance() : xbgVar;
    }

    @us4.a(name = "window")
    @czc(tag = 1)
    public xbg getWindowInternal() {
        return this.a;
    }

    public byte[] toByteArray() {
        return wyc.encode(this);
    }

    public void writeTo(OutputStream outputStream) throws IOException {
        wyc.encode(this, outputStream);
    }
}
