package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public abstract class rh9 {

    public class a extends rh9 {
        public final /* synthetic */ qh9.b a;
        public final /* synthetic */ eh9 b;

        public a(qh9.b bVar, eh9 eh9Var) {
            this.a = bVar;
            this.b = eh9Var;
        }

        @Override // defpackage.rh9
        @kya
        public qh9 a() {
            return this.a.build(this.b, new kjd());
        }
    }

    @kya
    public static rh9 b(@kya qh9.b bVar, @kya eh9 eh9Var) {
        return new a(bVar, eh9Var);
    }

    @kya
    public abstract qh9 a();
}
