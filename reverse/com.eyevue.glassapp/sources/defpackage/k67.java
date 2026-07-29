package defpackage;

/* JADX INFO: loaded from: classes6.dex */
@ex7
public final class k67 extends pg6 {
    public final xy8.f a;

    @nkh
    public static final class a extends xh6 {
        public final xy8.j a;
        public final xy8.l b;

        /* JADX INFO: renamed from: k67$a$a, reason: collision with other inner class name */
        public class C0464a implements xy8.l {
            public final /* synthetic */ xy8.l a;

            public C0464a(xy8.l lVar) {
                this.a = lVar;
            }

            @Override // xy8.l
            public void onSubchannelState(zs2 zs2Var) {
                this.a.onSubchannelState(zs2Var);
                a.this.b.onSubchannelState(zs2Var);
            }
        }

        public a(xy8.j jVar, xy8.l lVar) {
            this.a = (xy8.j) bqc.checkNotNull(jVar, "delegate");
            this.b = (xy8.l) bqc.checkNotNull(lVar, "healthListener");
        }

        @Override // defpackage.xh6
        public xy8.j delegate() {
            return this.a;
        }

        @Override // defpackage.xh6, xy8.j
        public cc0 getAttributes() {
            return super.getAttributes().toBuilder().set(xy8.d, Boolean.TRUE).build();
        }

        @Override // defpackage.xh6, xy8.j
        public void start(xy8.l lVar) {
            this.a.start(new C0464a(lVar));
        }
    }

    public k67(xy8.f fVar) {
        this.a = (xy8.f) bqc.checkNotNull(fVar, "helper");
    }

    @Override // defpackage.pg6
    public xy8.f a() {
        return this.a;
    }

    @Override // defpackage.pg6, xy8.f
    public xy8.j createSubchannel(xy8.b bVar) {
        xy8.l lVar = (xy8.l) bVar.getOption(xy8.c);
        xy8.j jVarCreateSubchannel = super.createSubchannel(bVar);
        return (lVar == null || jVarCreateSubchannel.getAttributes().get(xy8.d) != null) ? jVarCreateSubchannel : new a(jVarCreateSubchannel, lVar);
    }
}
