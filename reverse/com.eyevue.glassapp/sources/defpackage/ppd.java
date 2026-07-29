package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public class ppd {

    public static class a extends fvg<euc> {
        public final /* synthetic */ int c;

        public a(int i) {
            this.c = i;
        }

        @Override // defpackage.hee
        public void describeTo(i04 i04Var) {
            i04Var.appendText("has " + this.c + " failures");
        }

        @Override // defpackage.fvg
        public boolean matchesSafely(euc eucVar) {
            return eucVar.failureCount() == this.c;
        }
    }

    public static class b extends yp0<Object> {
        public final /* synthetic */ String a;

        public b(String str) {
            this.a = str;
        }

        @Override // defpackage.hee
        public void describeTo(i04 i04Var) {
            i04Var.appendText("has single failure containing " + this.a);
        }

        @Override // defpackage.oi9
        public boolean matches(Object obj) {
            return obj.toString().contains(this.a) && ppd.failureCountIs(1).matches(obj);
        }
    }

    public static class c extends yp0<euc> {
        public final /* synthetic */ String a;

        public c(String str) {
            this.a = str;
        }

        @Override // defpackage.hee
        public void describeTo(i04 i04Var) {
            i04Var.appendText("has failure containing " + this.a);
        }

        @Override // defpackage.oi9
        public boolean matches(Object obj) {
            return obj.toString().contains(this.a);
        }
    }

    public static oi9<euc> failureCountIs(int i) {
        return new a(i);
    }

    public static oi9<euc> hasFailureContaining(String str) {
        return new c(str);
    }

    public static oi9<Object> hasSingleFailureContaining(String str) {
        return new b(str);
    }

    public static oi9<euc> isSuccessful() {
        return failureCountIs(0);
    }
}
