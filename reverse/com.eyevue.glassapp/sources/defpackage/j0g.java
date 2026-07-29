package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public class j0g extends uzf {

    public class a implements nyc {
        public final /* synthetic */ d0g a;

        public a(d0g d0gVar) throws Exception {
            this.a = d0gVar;
        }

        @Override // defpackage.nyc
        public void protect() throws Exception {
            j0g.this.a();
            j0g.this.basicRun(this.a);
            j0g.this.b();
        }
    }

    public j0g(ozf ozfVar) {
        super(ozfVar);
    }

    public void a() throws Exception {
    }

    public void b() throws Exception {
    }

    @Override // defpackage.uzf, defpackage.ozf
    public void run(d0g d0gVar) {
        d0gVar.runProtected(this, new a(d0gVar));
    }
}
