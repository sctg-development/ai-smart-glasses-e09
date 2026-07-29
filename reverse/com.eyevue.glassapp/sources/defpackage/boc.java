package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public abstract class boc {

    public static class a extends boc {
        public final /* synthetic */ Object a;
        public final /* synthetic */ String b;

        public a(Object obj, String str) {
            this.a = obj;
            this.b = str;
        }

        @Override // defpackage.boc
        public String getDescription() {
            String str;
            Object obj = this.a;
            if (obj == null) {
                str = "null";
            } else {
                try {
                    str = String.format("\"%s\"", obj);
                } catch (Throwable th) {
                    str = String.format("[toString() threw %s: %s]", th.getClass().getSimpleName(), th.getMessage());
                }
            }
            return String.format("%s <from %s>", str, this.b);
        }

        @Override // defpackage.boc
        public Object getValue() {
            return this.a;
        }

        public String toString() {
            return String.format("[%s]", this.a);
        }
    }

    public static class b extends Exception {
        private static final long serialVersionUID = 1;

        public b() {
        }

        public b(Throwable th) {
            super(th);
        }
    }

    public static boc forValue(String str, Object obj) {
        return new a(obj, str);
    }

    public abstract String getDescription() throws b;

    public abstract Object getValue() throws b;
}
