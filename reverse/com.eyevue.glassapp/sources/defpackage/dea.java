package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class dea {

    public static final class a implements s12 {
        public final bda a;

        /* JADX INFO: renamed from: dea$a$a, reason: collision with other inner class name */
        public final class C0319a<ReqT, RespT> extends jf6.a<ReqT, RespT> {
            public C0319a(l02<ReqT, RespT> l02Var) {
                super(l02Var);
            }

            @Override // defpackage.jf6, defpackage.l02
            public void start(l02.a<RespT> aVar, bda bdaVar) {
                bdaVar.merge(a.this.a);
                super.start(aVar, bdaVar);
            }
        }

        public a(bda bdaVar) {
            this.a = (bda) bqc.checkNotNull(bdaVar, "extraHeaders");
        }

        @Override // defpackage.s12
        public <ReqT, RespT> l02<ReqT, RespT> interceptCall(hea<ReqT, RespT> heaVar, bm1 bm1Var, as1 as1Var) {
            return new C0319a(as1Var.newCall(heaVar, bm1Var));
        }
    }

    public static final class b implements s12 {
        public final AtomicReference<bda> a;
        public final AtomicReference<bda> b;

        public final class a<ReqT, RespT> extends jf6.a<ReqT, RespT> {

            /* JADX INFO: renamed from: dea$b$a$a, reason: collision with other inner class name */
            public final class C0320a extends kf6.a<RespT> {
                public C0320a(l02.a<RespT> aVar) {
                    super(aVar);
                }

                @Override // kf6.a, defpackage.kf6, defpackage.h1c, l02.a
                public void onClose(fhf fhfVar, bda bdaVar) {
                    b.this.b.set(bdaVar);
                    super.onClose(fhfVar, bdaVar);
                }

                @Override // kf6.a, defpackage.kf6, defpackage.h1c, l02.a
                public void onHeaders(bda bdaVar) {
                    b.this.a.set(bdaVar);
                    super.onHeaders(bdaVar);
                }
            }

            public a(l02<ReqT, RespT> l02Var) {
                super(l02Var);
            }

            @Override // defpackage.jf6, defpackage.l02
            public void start(l02.a<RespT> aVar, bda bdaVar) {
                b.this.a.set(null);
                b.this.b.set(null);
                super.start(new C0320a(aVar), bdaVar);
            }
        }

        public b(AtomicReference<bda> atomicReference, AtomicReference<bda> atomicReference2) {
            this.a = (AtomicReference) bqc.checkNotNull(atomicReference, "headersCapture");
            this.b = (AtomicReference) bqc.checkNotNull(atomicReference2, "trailersCapture");
        }

        @Override // defpackage.s12
        public <ReqT, RespT> l02<ReqT, RespT> interceptCall(hea<ReqT, RespT> heaVar, bm1 bm1Var, as1 as1Var) {
            return new a(as1Var.newCall(heaVar, bm1Var));
        }
    }

    private dea() {
    }

    public static s12 newAttachHeadersInterceptor(bda bdaVar) {
        return new a(bdaVar);
    }

    public static s12 newCaptureMetadataInterceptor(AtomicReference<bda> atomicReference, AtomicReference<bda> atomicReference2) {
        return new b(atomicReference, atomicReference2);
    }
}
