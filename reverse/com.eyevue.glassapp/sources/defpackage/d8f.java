package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public class d8f extends a3 {

    public class a implements qh9.c<f8f> {
        public a() {
        }

        @Override // qh9.c
        public void visit(@kya qh9 qh9Var, @kya f8f f8fVar) {
            qh9Var.ensureNewLine();
        }
    }

    @kya
    public static d8f create() {
        return new d8f();
    }

    @Override // defpackage.a3, defpackage.lh9
    public void configureVisitor(@kya qh9.b bVar) {
        bVar.on(f8f.class, new a());
    }
}
