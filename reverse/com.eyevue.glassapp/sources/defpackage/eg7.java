package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public abstract class eg7 {

    public static class b extends eg7 {
        private b() {
        }

        @Override // defpackage.eg7
        @kya
        public String process(@kya String str) {
            return str;
        }
    }

    @kya
    public static eg7 noOp() {
        return new b();
    }

    @kya
    public abstract String process(@kya String str);
}
