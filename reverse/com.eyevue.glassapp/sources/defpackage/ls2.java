package defpackage;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public class ls2 {
    public static final int d = 30;
    public final boolean a;
    public final boolean b;
    public final jcg c;

    public static class a {
        public boolean a = false;
        public boolean b = false;
        public jcg c = new jcg(30, TimeUnit.SECONDS);

        public ls2 build() {
            return new ls2(this.a, this.b, this.c);
        }

        public a setAutoConnect(boolean z) {
            this.a = z;
            return this;
        }

        public a setOperationTimeout(jcg jcgVar) {
            this.c = jcgVar;
            return this;
        }

        public a setSuppressIllegalOperationCheck(boolean z) {
            this.b = z;
            return this;
        }
    }

    public ls2(boolean z, boolean z2, jcg jcgVar) {
        this.a = z;
        this.b = z2;
        this.c = jcgVar;
    }
}
