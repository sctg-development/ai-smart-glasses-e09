package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes6.dex */
@h55("https://github.com/grpc/grpc-java/issues/1914")
public final class tm2 extends zl1 {
    public final zl1 a;
    public final zl1 b;

    public static final class a extends zl1.a {
        public final zl1.a a;
        public final bda b;

        public a(zl1.a aVar, bda bdaVar) {
            this.a = aVar;
            this.b = bdaVar;
        }

        @Override // zl1.a
        public void apply(bda bdaVar) {
            bqc.checkNotNull(bdaVar, "headers");
            bda bdaVar2 = new bda();
            bdaVar2.merge(this.b);
            bdaVar2.merge(bdaVar);
            this.a.apply(bdaVar2);
        }

        @Override // zl1.a
        public void fail(fhf fhfVar) {
            this.a.fail(fhfVar);
        }
    }

    public final class b extends zl1.a {
        public final zl1.b a;
        public final Executor b;
        public final zl1.a c;
        public final ax2 d;

        public b(zl1.b bVar, Executor executor, zl1.a aVar, ax2 ax2Var) {
            this.a = bVar;
            this.b = executor;
            this.c = (zl1.a) bqc.checkNotNull(aVar, "delegate");
            this.d = (ax2) bqc.checkNotNull(ax2Var, "context");
        }

        @Override // zl1.a
        public void apply(bda bdaVar) {
            bqc.checkNotNull(bdaVar, "headers");
            ax2 ax2VarAttach = this.d.attach();
            try {
                tm2.this.b.applyRequestMetadata(this.a, this.b, new a(this.c, bdaVar));
            } finally {
                this.d.detach(ax2VarAttach);
            }
        }

        @Override // zl1.a
        public void fail(fhf fhfVar) {
            this.c.fail(fhfVar);
        }
    }

    public tm2(zl1 zl1Var, zl1 zl1Var2) {
        this.a = (zl1) bqc.checkNotNull(zl1Var, "creds1");
        this.b = (zl1) bqc.checkNotNull(zl1Var2, "creds2");
    }

    @Override // defpackage.zl1
    public void applyRequestMetadata(zl1.b bVar, Executor executor, zl1.a aVar) {
        this.a.applyRequestMetadata(bVar, executor, new b(bVar, executor, aVar, ax2.current()));
    }
}
