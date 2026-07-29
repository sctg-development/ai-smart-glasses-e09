package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public class bp2 {

    public class a extends jvd {
        public final /* synthetic */ jvd b;

        public a(jvd jvdVar) throws Throwable {
            this.b = jvdVar;
        }

        @Override // defpackage.jvd
        public ivd runnerForClass(Class<?> cls) throws Throwable {
            return bp2.this.a(this.b, cls);
        }
    }

    public static bp2 serial() {
        return new bp2();
    }

    public ivd a(jvd jvdVar, Class<?> cls) throws Throwable {
        return jvdVar.runnerForClass(cls);
    }

    public ivd getSuite(jvd jvdVar, Class<?>[] clsArr) throws wo7 {
        return new iqf(new a(jvdVar), clsArr);
    }
}
