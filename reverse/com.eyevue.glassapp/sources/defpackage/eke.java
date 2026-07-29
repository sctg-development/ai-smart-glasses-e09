package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class eke {

    @nkh
    public static final String a = "Too many requests";

    @nkh
    public static final String b = "Half-closed without a request";

    public interface a<ReqT, RespT> extends f<ReqT, RespT> {
        @Override // eke.f
        sif<ReqT> invoke(sif<RespT> sifVar);
    }

    public interface b<ReqT, RespT> extends f<ReqT, RespT> {
        @Override // eke.f
        sif<ReqT> invoke(sif<RespT> sifVar);
    }

    public static class c<V> implements sif<V> {
        @Override // defpackage.sif
        public void onCompleted() {
        }

        @Override // defpackage.sif
        public void onError(Throwable th) {
        }

        @Override // defpackage.sif
        public void onNext(V v) {
        }
    }

    public static final class d<ReqT, RespT> extends dke<RespT> {
        public final yje<ReqT, RespT> a;
        public final boolean b;
        public volatile boolean c;
        public boolean d;
        public boolean f;
        public Runnable g;
        public Runnable h;
        public Runnable k;
        public boolean e = true;
        public boolean i = false;
        public boolean j = false;

        public d(yje<ReqT, RespT> yjeVar, boolean z) {
            this.a = yjeVar;
            this.b = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void freeze() {
            this.d = true;
        }

        @Override // defpackage.dm1
        public void disableAutoInboundFlowControl() {
            disableAutoRequest();
        }

        @Override // defpackage.dke
        public void disableAutoRequest() {
            bqc.checkState(!this.d, "Cannot disable auto flow control after initialization");
            this.e = false;
        }

        @Override // defpackage.dke
        public boolean isCancelled() {
            return this.a.isCancelled();
        }

        @Override // defpackage.dke, defpackage.dm1
        public boolean isReady() {
            return this.a.isReady();
        }

        @Override // defpackage.sif
        public void onCompleted() {
            this.a.close(fhf.e, new bda());
            this.j = true;
        }

        @Override // defpackage.sif
        public void onError(Throwable th) {
            bda bdaVarTrailersFromThrowable = fhf.trailersFromThrowable(th);
            if (bdaVarTrailersFromThrowable == null) {
                bdaVarTrailersFromThrowable = new bda();
            }
            this.a.close(fhf.fromThrowable(th), bdaVarTrailersFromThrowable);
            this.i = true;
        }

        @Override // defpackage.sif
        public void onNext(RespT respt) {
            if (this.c && this.b) {
                throw fhf.f.withDescription("call already cancelled. Use ServerCallStreamObserver.setOnCancelHandler() to disable this exception").asRuntimeException();
            }
            bqc.checkState(!this.i, "Stream was terminated by error, no further calls are allowed");
            bqc.checkState(!this.j, "Stream is already completed, no further calls are allowed");
            if (!this.f) {
                this.a.sendHeaders(new bda());
                this.f = true;
            }
            this.a.sendMessage(respt);
        }

        @Override // defpackage.dke, defpackage.dm1
        public void request(int i) {
            this.a.request(i);
        }

        @Override // defpackage.dke
        public void setCompression(String str) {
            this.a.setCompression(str);
        }

        @Override // defpackage.dke, defpackage.dm1
        public void setMessageCompression(boolean z) {
            this.a.setMessageCompression(z);
        }

        @Override // defpackage.dke
        public void setOnCancelHandler(Runnable runnable) {
            bqc.checkState(!this.d, "Cannot alter onCancelHandler after initialization. May only be called during the initial call to the application, before the service returns its StreamObserver");
            this.h = runnable;
        }

        @Override // defpackage.dke
        public void setOnCloseHandler(Runnable runnable) {
            bqc.checkState(!this.d, "Cannot alter onCloseHandler after initialization. May only be called during the initial call to the application, before the service returns its StreamObserver");
            this.k = runnable;
        }

        @Override // defpackage.dke, defpackage.dm1
        public void setOnReadyHandler(Runnable runnable) {
            bqc.checkState(!this.d, "Cannot alter onReadyHandler after initialization. May only be called during the initial call to the application, before the service returns its StreamObserver");
            this.g = runnable;
        }
    }

    public interface e<ReqT, RespT> extends i<ReqT, RespT> {
        @Override // eke.i
        void invoke(ReqT reqt, sif<RespT> sifVar);
    }

    public interface f<ReqT, RespT> {
        sif<ReqT> invoke(sif<RespT> sifVar);
    }

    public static final class g<ReqT, RespT> implements ake<ReqT, RespT> {
        public final f<ReqT, RespT> a;
        public final boolean b;

        public final class a extends yje.a<ReqT> {
            public final sif<ReqT> a;
            public final d<ReqT, RespT> b;
            public final yje<ReqT, RespT> c;
            public boolean d = false;

            public a(sif<ReqT> sifVar, d<ReqT, RespT> dVar, yje<ReqT, RespT> yjeVar) {
                this.a = sifVar;
                this.b = dVar;
                this.c = yjeVar;
            }

            @Override // yje.a
            public void onCancel() {
                if (this.b.h != null) {
                    this.b.h.run();
                } else {
                    this.b.c = true;
                }
                if (this.d) {
                    return;
                }
                this.a.onError(fhf.f.withDescription("client cancelled").asRuntimeException());
            }

            @Override // yje.a
            public void onComplete() {
                if (this.b.k != null) {
                    this.b.k.run();
                }
            }

            @Override // yje.a
            public void onHalfClose() {
                this.d = true;
                this.a.onCompleted();
            }

            @Override // yje.a
            public void onMessage(ReqT reqt) {
                this.a.onNext(reqt);
                if (this.b.e) {
                    this.c.request(1);
                }
            }

            @Override // yje.a
            public void onReady() {
                if (this.b.g != null) {
                    this.b.g.run();
                }
            }
        }

        public g(f<ReqT, RespT> fVar, boolean z) {
            this.a = fVar;
            this.b = z;
        }

        @Override // defpackage.ake
        public yje.a<ReqT> startCall(yje<ReqT, RespT> yjeVar, bda bdaVar) {
            d dVar = new d(yjeVar, this.b);
            sif<ReqT> sifVarInvoke = this.a.invoke(dVar);
            dVar.freeze();
            if (dVar.e) {
                yjeVar.request(1);
            }
            return new a(sifVarInvoke, dVar, yjeVar);
        }
    }

    public interface h<ReqT, RespT> extends i<ReqT, RespT> {
        @Override // eke.i
        void invoke(ReqT reqt, sif<RespT> sifVar);
    }

    public interface i<ReqT, RespT> {
        void invoke(ReqT reqt, sif<RespT> sifVar);
    }

    public static final class j<ReqT, RespT> implements ake<ReqT, RespT> {
        public final i<ReqT, RespT> a;
        public final boolean b;

        public final class a extends yje.a<ReqT> {
            public final yje<ReqT, RespT> a;
            public final d<ReqT, RespT> b;
            public boolean c = true;
            public boolean d;
            public ReqT e;

            public a(d<ReqT, RespT> dVar, yje<ReqT, RespT> yjeVar) {
                this.a = yjeVar;
                this.b = dVar;
            }

            @Override // yje.a
            public void onCancel() {
                if (this.b.h != null) {
                    this.b.h.run();
                } else {
                    this.b.c = true;
                }
            }

            @Override // yje.a
            public void onComplete() {
                if (this.b.k != null) {
                    this.b.k.run();
                }
            }

            @Override // yje.a
            public void onHalfClose() {
                if (this.c) {
                    if (this.e == null) {
                        this.a.close(fhf.s.withDescription(eke.b), new bda());
                        return;
                    }
                    j.this.a.invoke(this.e, this.b);
                    this.e = null;
                    this.b.freeze();
                    if (this.d) {
                        onReady();
                    }
                }
            }

            @Override // yje.a
            public void onMessage(ReqT reqt) {
                if (this.e == null) {
                    this.e = reqt;
                } else {
                    this.a.close(fhf.s.withDescription(eke.a), new bda());
                    this.c = false;
                }
            }

            @Override // yje.a
            public void onReady() {
                this.d = true;
                if (this.b.g != null) {
                    this.b.g.run();
                }
            }
        }

        public j(i<ReqT, RespT> iVar, boolean z) {
            this.a = iVar;
            this.b = z;
        }

        @Override // defpackage.ake
        public yje.a<ReqT> startCall(yje<ReqT, RespT> yjeVar, bda bdaVar) {
            bqc.checkArgument(yjeVar.getMethodDescriptor().getType().clientSendsOneMessage(), "asyncUnaryRequestCall is only for clientSendsOneMessage methods");
            d dVar = new d(yjeVar, this.b);
            yjeVar.request(2);
            return new a(dVar, yjeVar);
        }
    }

    private eke() {
    }

    public static <ReqT, RespT> ake<ReqT, RespT> asyncBidiStreamingCall(a<ReqT, RespT> aVar) {
        return new g(aVar, true);
    }

    public static <ReqT, RespT> ake<ReqT, RespT> asyncClientStreamingCall(b<ReqT, RespT> bVar) {
        return new g(bVar, false);
    }

    public static <ReqT, RespT> ake<ReqT, RespT> asyncServerStreamingCall(e<ReqT, RespT> eVar) {
        return new j(eVar, true);
    }

    public static <ReqT, RespT> ake<ReqT, RespT> asyncUnaryCall(h<ReqT, RespT> hVar) {
        return new j(hVar, false);
    }

    public static <ReqT> sif<ReqT> asyncUnimplementedStreamingCall(hea<?, ?> heaVar, sif<?> sifVar) {
        asyncUnimplementedUnaryCall(heaVar, sifVar);
        return new c();
    }

    public static void asyncUnimplementedUnaryCall(hea<?, ?> heaVar, sif<?> sifVar) {
        bqc.checkNotNull(heaVar, "methodDescriptor");
        bqc.checkNotNull(sifVar, "responseObserver");
        sifVar.onError(fhf.r.withDescription(String.format("Method %s is unimplemented", heaVar.getFullMethodName())).asRuntimeException());
    }
}
