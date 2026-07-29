package defpackage;

import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes6.dex */
@h55("https://github.com/grpc/grpc-java/issues/2189")
public final class fqg implements lke {

    /* JADX INFO: Add missing generic type declarations: [ReqT] */
    public class a<ReqT> extends kh6.a<ReqT> {
        public final /* synthetic */ yje b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(yje.a aVar, yje yjeVar) {
            super(aVar);
            this.b = yjeVar;
        }

        private void closeWithException(nhf nhfVar) {
            bda trailers = nhfVar.getTrailers();
            if (trailers == null) {
                trailers = new bda();
            }
            this.b.close(nhfVar.getStatus(), trailers);
        }

        @Override // kh6.a, defpackage.kh6, defpackage.j1c, yje.a
        public void onCancel() {
            try {
                super.onCancel();
            } catch (nhf e) {
                closeWithException(e);
            }
        }

        @Override // kh6.a, defpackage.kh6, defpackage.j1c, yje.a
        public void onComplete() {
            try {
                super.onComplete();
            } catch (nhf e) {
                closeWithException(e);
            }
        }

        @Override // kh6.a, defpackage.kh6, defpackage.j1c, yje.a
        public void onHalfClose() {
            try {
                super.onHalfClose();
            } catch (nhf e) {
                closeWithException(e);
            }
        }

        @Override // defpackage.kh6, yje.a
        public void onMessage(ReqT reqt) {
            try {
                super.onMessage(reqt);
            } catch (nhf e) {
                closeWithException(e);
            }
        }

        @Override // kh6.a, defpackage.kh6, defpackage.j1c, yje.a
        public void onReady() {
            try {
                super.onReady();
            } catch (nhf e) {
                closeWithException(e);
            }
        }
    }

    public static class b<ReqT, RespT> extends jh6.a<ReqT, RespT> {
        public static final String d = "Encountered error during serialized access";
        public final vje b;
        public boolean c;

        public class a implements Runnable {
            public final /* synthetic */ xne a;

            public a(xne xneVar) {
                this.a = xneVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.a.set(b.super.getAuthority());
            }
        }

        /* JADX INFO: renamed from: fqg$b$b, reason: collision with other inner class name */
        public class RunnableC0368b implements Runnable {
            public final /* synthetic */ Object a;

            public RunnableC0368b(Object obj) {
                this.a = obj;
            }

            @Override // java.lang.Runnable
            public void run() {
                b.super.sendMessage(this.a);
            }
        }

        public class c implements Runnable {
            public final /* synthetic */ int a;

            public c(int i) {
                this.a = i;
            }

            @Override // java.lang.Runnable
            public void run() {
                b.super.request(this.a);
            }
        }

        public class d implements Runnable {
            public final /* synthetic */ bda a;

            public d(bda bdaVar) {
                this.a = bdaVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                b.super.sendHeaders(this.a);
            }
        }

        public class e implements Runnable {
            public final /* synthetic */ fhf a;
            public final /* synthetic */ bda b;

            public e(fhf fhfVar, bda bdaVar) {
                this.a = fhfVar;
                this.b = bdaVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (b.this.c) {
                    return;
                }
                b.this.c = true;
                b.super.close(this.a, this.b);
            }
        }

        public class f implements Runnable {
            public final /* synthetic */ xne a;

            public f(xne xneVar) {
                this.a = xneVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.a.set(Boolean.valueOf(b.super.isReady()));
            }
        }

        public class g implements Runnable {
            public final /* synthetic */ xne a;

            public g(xne xneVar) {
                this.a = xneVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.a.set(Boolean.valueOf(b.super.isCancelled()));
            }
        }

        public class h implements Runnable {
            public final /* synthetic */ boolean a;

            public h(boolean z) {
                this.a = z;
            }

            @Override // java.lang.Runnable
            public void run() {
                b.super.setMessageCompression(this.a);
            }
        }

        public class i implements Runnable {
            public final /* synthetic */ String a;

            public i(String str) {
                this.a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                b.super.setCompression(this.a);
            }
        }

        public class j implements Runnable {
            public final /* synthetic */ xne a;

            public j(xne xneVar) {
                this.a = xneVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.a.set(b.super.getAttributes());
            }
        }

        public b(yje<ReqT, RespT> yjeVar) {
            super(yjeVar);
            this.b = new vje(sia.directExecutor());
            this.c = false;
        }

        @Override // jh6.a, defpackage.jh6, defpackage.i1c, defpackage.yje
        public void close(fhf fhfVar, bda bdaVar) {
            this.b.execute(new e(fhfVar, bdaVar));
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // jh6.a, defpackage.jh6, defpackage.i1c, defpackage.yje
        public cc0 getAttributes() {
            xne xneVarCreate = xne.create();
            this.b.execute(new j(xneVarCreate));
            try {
                return (cc0) xneVarCreate.get();
            } catch (InterruptedException e2) {
                throw new RuntimeException(d, e2);
            } catch (ExecutionException e3) {
                throw new RuntimeException(d, e3);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // jh6.a, defpackage.jh6, defpackage.i1c, defpackage.yje
        @i1b
        public String getAuthority() {
            xne xneVarCreate = xne.create();
            this.b.execute(new a(xneVarCreate));
            try {
                return (String) xneVarCreate.get();
            } catch (InterruptedException e2) {
                throw new RuntimeException(d, e2);
            } catch (ExecutionException e3) {
                throw new RuntimeException(d, e3);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // jh6.a, defpackage.jh6, defpackage.i1c, defpackage.yje
        public boolean isCancelled() {
            xne xneVarCreate = xne.create();
            this.b.execute(new g(xneVarCreate));
            try {
                return ((Boolean) xneVarCreate.get()).booleanValue();
            } catch (InterruptedException e2) {
                throw new RuntimeException(d, e2);
            } catch (ExecutionException e3) {
                throw new RuntimeException(d, e3);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // jh6.a, defpackage.jh6, defpackage.i1c, defpackage.yje
        public boolean isReady() {
            xne xneVarCreate = xne.create();
            this.b.execute(new f(xneVarCreate));
            try {
                return ((Boolean) xneVarCreate.get()).booleanValue();
            } catch (InterruptedException e2) {
                throw new RuntimeException(d, e2);
            } catch (ExecutionException e3) {
                throw new RuntimeException(d, e3);
            }
        }

        @Override // jh6.a, defpackage.jh6, defpackage.i1c, defpackage.yje
        public void request(int i2) {
            this.b.execute(new c(i2));
        }

        @Override // jh6.a, defpackage.jh6, defpackage.i1c, defpackage.yje
        public void sendHeaders(bda bdaVar) {
            this.b.execute(new d(bdaVar));
        }

        @Override // defpackage.jh6, defpackage.yje
        public void sendMessage(RespT respt) {
            this.b.execute(new RunnableC0368b(respt));
        }

        @Override // jh6.a, defpackage.jh6, defpackage.i1c, defpackage.yje
        public void setCompression(String str) {
            this.b.execute(new i(str));
        }

        @Override // jh6.a, defpackage.jh6, defpackage.i1c, defpackage.yje
        public void setMessageCompression(boolean z) {
            this.b.execute(new h(z));
        }
    }

    private fqg() {
    }

    public static lke instance() {
        return new fqg();
    }

    @Override // defpackage.lke
    public <ReqT, RespT> yje.a<ReqT> interceptCall(yje<ReqT, RespT> yjeVar, bda bdaVar, ake<ReqT, RespT> akeVar) {
        b bVar = new b(yjeVar);
        return new a(akeVar.startCall(bVar, bdaVar), bVar);
    }
}
