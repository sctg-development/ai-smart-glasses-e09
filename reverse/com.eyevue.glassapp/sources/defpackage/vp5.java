package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
@zz6
public final class vp5 {
    public static final int A = 11;
    public static final int B = 12;
    public static final int C = 13;
    public static volatile jle D = null;
    public static final String a = "google.firestore.v1.Firestore";
    public static volatile hea<zr6, qa4> b = null;
    public static volatile hea<wv8, yv8> c = null;
    public static volatile hea<y4h, qa4> d = null;
    public static volatile hea<by3, jr4> e = null;
    public static volatile hea<lu0, nu0> f = null;
    public static volatile hea<hy0, jy0> g = null;
    public static volatile hea<ac2, cc2> h = null;
    public static volatile hea<csd, jr4> i = null;
    public static volatile hea<tud, vud> j = null;
    public static volatile hea<kud, mud> k = null;
    public static volatile hea<hzh, jzh> l = null;
    public static volatile hea<fx8, hx8> m = null;
    public static volatile hea<qv8, sv8> n = null;
    public static volatile hea<p53, qa4> o = null;
    public static final int p = 0;
    public static final int q = 1;
    public static final int r = 2;
    public static final int s = 3;
    public static final int t = 4;
    public static final int u = 5;
    public static final int v = 6;
    public static final int w = 7;
    public static final int x = 8;
    public static final int y = 9;
    public static final int z = 10;

    public class a implements i5.a<h> {
        @Override // i5.a
        public h newStub(as1 as1Var, bm1 bm1Var) {
            return new h(as1Var, bm1Var, null);
        }
    }

    public class b implements i5.a<e> {
        @Override // i5.a
        public e newStub(as1 as1Var, bm1 bm1Var) {
            return new e(as1Var, bm1Var, null);
        }
    }

    public class c implements i5.a<f> {
        @Override // i5.a
        public f newStub(as1 as1Var, bm1 bm1Var) {
            return new f(as1Var, bm1Var, null);
        }
    }

    public interface d {
        default void batchGetDocuments(lu0 lu0Var, sif<nu0> sifVar) {
            eke.asyncUnimplementedUnaryCall(vp5.getBatchGetDocumentsMethod(), sifVar);
        }

        default void beginTransaction(hy0 hy0Var, sif<jy0> sifVar) {
            eke.asyncUnimplementedUnaryCall(vp5.getBeginTransactionMethod(), sifVar);
        }

        default void commit(ac2 ac2Var, sif<cc2> sifVar) {
            eke.asyncUnimplementedUnaryCall(vp5.getCommitMethod(), sifVar);
        }

        default void createDocument(p53 p53Var, sif<qa4> sifVar) {
            eke.asyncUnimplementedUnaryCall(vp5.getCreateDocumentMethod(), sifVar);
        }

        default void deleteDocument(by3 by3Var, sif<jr4> sifVar) {
            eke.asyncUnimplementedUnaryCall(vp5.getDeleteDocumentMethod(), sifVar);
        }

        default void getDocument(zr6 zr6Var, sif<qa4> sifVar) {
            eke.asyncUnimplementedUnaryCall(vp5.getGetDocumentMethod(), sifVar);
        }

        default void listCollectionIds(qv8 qv8Var, sif<sv8> sifVar) {
            eke.asyncUnimplementedUnaryCall(vp5.getListCollectionIdsMethod(), sifVar);
        }

        default void listDocuments(wv8 wv8Var, sif<yv8> sifVar) {
            eke.asyncUnimplementedUnaryCall(vp5.getListDocumentsMethod(), sifVar);
        }

        default sif<fx8> listen(sif<hx8> sifVar) {
            return eke.asyncUnimplementedStreamingCall(vp5.getListenMethod(), sifVar);
        }

        default void rollback(csd csdVar, sif<jr4> sifVar) {
            eke.asyncUnimplementedUnaryCall(vp5.getRollbackMethod(), sifVar);
        }

        default void runAggregationQuery(kud kudVar, sif<mud> sifVar) {
            eke.asyncUnimplementedUnaryCall(vp5.getRunAggregationQueryMethod(), sifVar);
        }

        default void runQuery(tud tudVar, sif<vud> sifVar) {
            eke.asyncUnimplementedUnaryCall(vp5.getRunQueryMethod(), sifVar);
        }

        default void updateDocument(y4h y4hVar, sif<qa4> sifVar) {
            eke.asyncUnimplementedUnaryCall(vp5.getUpdateDocumentMethod(), sifVar);
        }

        default sif<hzh> write(sif<jzh> sifVar) {
            return eke.asyncUnimplementedStreamingCall(vp5.getWriteMethod(), sifVar);
        }
    }

    public static final class e extends l0<e> {
        public /* synthetic */ e(as1 as1Var, bm1 bm1Var, a aVar) {
            this(as1Var, bm1Var);
        }

        @Override // defpackage.i5
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public e a(as1 as1Var, bm1 bm1Var) {
            return new e(as1Var, bm1Var);
        }

        public Iterator<nu0> batchGetDocuments(lu0 lu0Var) {
            return o02.blockingServerStreamingCall(getChannel(), vp5.getBatchGetDocumentsMethod(), getCallOptions(), lu0Var);
        }

        public jy0 beginTransaction(hy0 hy0Var) {
            return (jy0) o02.blockingUnaryCall(getChannel(), vp5.getBeginTransactionMethod(), getCallOptions(), hy0Var);
        }

        public cc2 commit(ac2 ac2Var) {
            return (cc2) o02.blockingUnaryCall(getChannel(), vp5.getCommitMethod(), getCallOptions(), ac2Var);
        }

        public qa4 createDocument(p53 p53Var) {
            return (qa4) o02.blockingUnaryCall(getChannel(), vp5.getCreateDocumentMethod(), getCallOptions(), p53Var);
        }

        public jr4 deleteDocument(by3 by3Var) {
            return (jr4) o02.blockingUnaryCall(getChannel(), vp5.getDeleteDocumentMethod(), getCallOptions(), by3Var);
        }

        public qa4 getDocument(zr6 zr6Var) {
            return (qa4) o02.blockingUnaryCall(getChannel(), vp5.getGetDocumentMethod(), getCallOptions(), zr6Var);
        }

        public sv8 listCollectionIds(qv8 qv8Var) {
            return (sv8) o02.blockingUnaryCall(getChannel(), vp5.getListCollectionIdsMethod(), getCallOptions(), qv8Var);
        }

        public yv8 listDocuments(wv8 wv8Var) {
            return (yv8) o02.blockingUnaryCall(getChannel(), vp5.getListDocumentsMethod(), getCallOptions(), wv8Var);
        }

        public jr4 rollback(csd csdVar) {
            return (jr4) o02.blockingUnaryCall(getChannel(), vp5.getRollbackMethod(), getCallOptions(), csdVar);
        }

        public Iterator<mud> runAggregationQuery(kud kudVar) {
            return o02.blockingServerStreamingCall(getChannel(), vp5.getRunAggregationQueryMethod(), getCallOptions(), kudVar);
        }

        public Iterator<vud> runQuery(tud tudVar) {
            return o02.blockingServerStreamingCall(getChannel(), vp5.getRunQueryMethod(), getCallOptions(), tudVar);
        }

        public qa4 updateDocument(y4h y4hVar) {
            return (qa4) o02.blockingUnaryCall(getChannel(), vp5.getUpdateDocumentMethod(), getCallOptions(), y4hVar);
        }

        private e(as1 as1Var, bm1 bm1Var) {
            super(as1Var, bm1Var);
        }
    }

    public static final class f extends r1<f> {
        public /* synthetic */ f(as1 as1Var, bm1 bm1Var, a aVar) {
            this(as1Var, bm1Var);
        }

        @Override // defpackage.i5
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public f a(as1 as1Var, bm1 bm1Var) {
            return new f(as1Var, bm1Var);
        }

        public lx8<jy0> beginTransaction(hy0 hy0Var) {
            return o02.futureUnaryCall(getChannel().newCall(vp5.getBeginTransactionMethod(), getCallOptions()), hy0Var);
        }

        public lx8<cc2> commit(ac2 ac2Var) {
            return o02.futureUnaryCall(getChannel().newCall(vp5.getCommitMethod(), getCallOptions()), ac2Var);
        }

        public lx8<qa4> createDocument(p53 p53Var) {
            return o02.futureUnaryCall(getChannel().newCall(vp5.getCreateDocumentMethod(), getCallOptions()), p53Var);
        }

        public lx8<jr4> deleteDocument(by3 by3Var) {
            return o02.futureUnaryCall(getChannel().newCall(vp5.getDeleteDocumentMethod(), getCallOptions()), by3Var);
        }

        public lx8<qa4> getDocument(zr6 zr6Var) {
            return o02.futureUnaryCall(getChannel().newCall(vp5.getGetDocumentMethod(), getCallOptions()), zr6Var);
        }

        public lx8<sv8> listCollectionIds(qv8 qv8Var) {
            return o02.futureUnaryCall(getChannel().newCall(vp5.getListCollectionIdsMethod(), getCallOptions()), qv8Var);
        }

        public lx8<yv8> listDocuments(wv8 wv8Var) {
            return o02.futureUnaryCall(getChannel().newCall(vp5.getListDocumentsMethod(), getCallOptions()), wv8Var);
        }

        public lx8<jr4> rollback(csd csdVar) {
            return o02.futureUnaryCall(getChannel().newCall(vp5.getRollbackMethod(), getCallOptions()), csdVar);
        }

        public lx8<qa4> updateDocument(y4h y4hVar) {
            return o02.futureUnaryCall(getChannel().newCall(vp5.getUpdateDocumentMethod(), getCallOptions()), y4hVar);
        }

        private f(as1 as1Var, bm1 bm1Var) {
            super(as1Var, bm1Var);
        }
    }

    public static abstract class g implements j01, d {
        @Override // defpackage.j01
        public final rke bindService() {
            return vp5.bindService(this);
        }
    }

    public static final class h extends y<h> {
        public /* synthetic */ h(as1 as1Var, bm1 bm1Var, a aVar) {
            this(as1Var, bm1Var);
        }

        @Override // defpackage.i5
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public h a(as1 as1Var, bm1 bm1Var) {
            return new h(as1Var, bm1Var);
        }

        public void batchGetDocuments(lu0 lu0Var, sif<nu0> sifVar) {
            o02.asyncServerStreamingCall(getChannel().newCall(vp5.getBatchGetDocumentsMethod(), getCallOptions()), lu0Var, sifVar);
        }

        public void beginTransaction(hy0 hy0Var, sif<jy0> sifVar) {
            o02.asyncUnaryCall(getChannel().newCall(vp5.getBeginTransactionMethod(), getCallOptions()), hy0Var, sifVar);
        }

        public void commit(ac2 ac2Var, sif<cc2> sifVar) {
            o02.asyncUnaryCall(getChannel().newCall(vp5.getCommitMethod(), getCallOptions()), ac2Var, sifVar);
        }

        public void createDocument(p53 p53Var, sif<qa4> sifVar) {
            o02.asyncUnaryCall(getChannel().newCall(vp5.getCreateDocumentMethod(), getCallOptions()), p53Var, sifVar);
        }

        public void deleteDocument(by3 by3Var, sif<jr4> sifVar) {
            o02.asyncUnaryCall(getChannel().newCall(vp5.getDeleteDocumentMethod(), getCallOptions()), by3Var, sifVar);
        }

        public void getDocument(zr6 zr6Var, sif<qa4> sifVar) {
            o02.asyncUnaryCall(getChannel().newCall(vp5.getGetDocumentMethod(), getCallOptions()), zr6Var, sifVar);
        }

        public void listCollectionIds(qv8 qv8Var, sif<sv8> sifVar) {
            o02.asyncUnaryCall(getChannel().newCall(vp5.getListCollectionIdsMethod(), getCallOptions()), qv8Var, sifVar);
        }

        public void listDocuments(wv8 wv8Var, sif<yv8> sifVar) {
            o02.asyncUnaryCall(getChannel().newCall(vp5.getListDocumentsMethod(), getCallOptions()), wv8Var, sifVar);
        }

        public sif<fx8> listen(sif<hx8> sifVar) {
            return o02.asyncBidiStreamingCall(getChannel().newCall(vp5.getListenMethod(), getCallOptions()), sifVar);
        }

        public void rollback(csd csdVar, sif<jr4> sifVar) {
            o02.asyncUnaryCall(getChannel().newCall(vp5.getRollbackMethod(), getCallOptions()), csdVar, sifVar);
        }

        public void runAggregationQuery(kud kudVar, sif<mud> sifVar) {
            o02.asyncServerStreamingCall(getChannel().newCall(vp5.getRunAggregationQueryMethod(), getCallOptions()), kudVar, sifVar);
        }

        public void runQuery(tud tudVar, sif<vud> sifVar) {
            o02.asyncServerStreamingCall(getChannel().newCall(vp5.getRunQueryMethod(), getCallOptions()), tudVar, sifVar);
        }

        public void updateDocument(y4h y4hVar, sif<qa4> sifVar) {
            o02.asyncUnaryCall(getChannel().newCall(vp5.getUpdateDocumentMethod(), getCallOptions()), y4hVar, sifVar);
        }

        public sif<hzh> write(sif<jzh> sifVar) {
            return o02.asyncBidiStreamingCall(getChannel().newCall(vp5.getWriteMethod(), getCallOptions()), sifVar);
        }

        private h(as1 as1Var, bm1 bm1Var) {
            super(as1Var, bm1Var);
        }
    }

    private vp5() {
    }

    public static final rke bindService(d dVar) {
        return rke.builder(getServiceDescriptor()).addMethod(getGetDocumentMethod(), eke.asyncUnaryCall(new i(dVar, 0))).addMethod(getListDocumentsMethod(), eke.asyncUnaryCall(new i(dVar, 1))).addMethod(getUpdateDocumentMethod(), eke.asyncUnaryCall(new i(dVar, 2))).addMethod(getDeleteDocumentMethod(), eke.asyncUnaryCall(new i(dVar, 3))).addMethod(getBatchGetDocumentsMethod(), eke.asyncServerStreamingCall(new i(dVar, 4))).addMethod(getBeginTransactionMethod(), eke.asyncUnaryCall(new i(dVar, 5))).addMethod(getCommitMethod(), eke.asyncUnaryCall(new i(dVar, 6))).addMethod(getRollbackMethod(), eke.asyncUnaryCall(new i(dVar, 7))).addMethod(getRunQueryMethod(), eke.asyncServerStreamingCall(new i(dVar, 8))).addMethod(getRunAggregationQueryMethod(), eke.asyncServerStreamingCall(new i(dVar, 9))).addMethod(getWriteMethod(), eke.asyncBidiStreamingCall(new i(dVar, 12))).addMethod(getListenMethod(), eke.asyncBidiStreamingCall(new i(dVar, 13))).addMethod(getListCollectionIdsMethod(), eke.asyncUnaryCall(new i(dVar, 10))).addMethod(getCreateDocumentMethod(), eke.asyncUnaryCall(new i(dVar, 11))).build();
    }

    @aud(fullMethodName = "google.firestore.v1.Firestore/BatchGetDocuments", methodType = hea.d.SERVER_STREAMING, requestType = lu0.class, responseType = nu0.class)
    public static hea<lu0, nu0> getBatchGetDocumentsMethod() {
        hea<lu0, nu0> heaVarBuild = f;
        if (heaVarBuild == null) {
            synchronized (vp5.class) {
                try {
                    heaVarBuild = f;
                    if (heaVarBuild == null) {
                        heaVarBuild = hea.newBuilder().setType(hea.d.SERVER_STREAMING).setFullMethodName(hea.generateFullMethodName(a, "BatchGetDocuments")).setSampledToLocalTracing(true).setRequestMarshaller(zyc.marshaller(lu0.getDefaultInstance())).setResponseMarshaller(zyc.marshaller(nu0.getDefaultInstance())).build();
                        f = heaVarBuild;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return heaVarBuild;
    }

    @aud(fullMethodName = "google.firestore.v1.Firestore/BeginTransaction", methodType = hea.d.UNARY, requestType = hy0.class, responseType = jy0.class)
    public static hea<hy0, jy0> getBeginTransactionMethod() {
        hea<hy0, jy0> heaVarBuild = g;
        if (heaVarBuild == null) {
            synchronized (vp5.class) {
                try {
                    heaVarBuild = g;
                    if (heaVarBuild == null) {
                        heaVarBuild = hea.newBuilder().setType(hea.d.UNARY).setFullMethodName(hea.generateFullMethodName(a, "BeginTransaction")).setSampledToLocalTracing(true).setRequestMarshaller(zyc.marshaller(hy0.getDefaultInstance())).setResponseMarshaller(zyc.marshaller(jy0.getDefaultInstance())).build();
                        g = heaVarBuild;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return heaVarBuild;
    }

    @aud(fullMethodName = "google.firestore.v1.Firestore/Commit", methodType = hea.d.UNARY, requestType = ac2.class, responseType = cc2.class)
    public static hea<ac2, cc2> getCommitMethod() {
        hea<ac2, cc2> heaVarBuild = h;
        if (heaVarBuild == null) {
            synchronized (vp5.class) {
                try {
                    heaVarBuild = h;
                    if (heaVarBuild == null) {
                        heaVarBuild = hea.newBuilder().setType(hea.d.UNARY).setFullMethodName(hea.generateFullMethodName(a, "Commit")).setSampledToLocalTracing(true).setRequestMarshaller(zyc.marshaller(ac2.getDefaultInstance())).setResponseMarshaller(zyc.marshaller(cc2.getDefaultInstance())).build();
                        h = heaVarBuild;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return heaVarBuild;
    }

    @aud(fullMethodName = "google.firestore.v1.Firestore/CreateDocument", methodType = hea.d.UNARY, requestType = p53.class, responseType = qa4.class)
    public static hea<p53, qa4> getCreateDocumentMethod() {
        hea<p53, qa4> heaVarBuild = o;
        if (heaVarBuild == null) {
            synchronized (vp5.class) {
                try {
                    heaVarBuild = o;
                    if (heaVarBuild == null) {
                        heaVarBuild = hea.newBuilder().setType(hea.d.UNARY).setFullMethodName(hea.generateFullMethodName(a, "CreateDocument")).setSampledToLocalTracing(true).setRequestMarshaller(zyc.marshaller(p53.getDefaultInstance())).setResponseMarshaller(zyc.marshaller(qa4.getDefaultInstance())).build();
                        o = heaVarBuild;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return heaVarBuild;
    }

    @aud(fullMethodName = "google.firestore.v1.Firestore/DeleteDocument", methodType = hea.d.UNARY, requestType = by3.class, responseType = jr4.class)
    public static hea<by3, jr4> getDeleteDocumentMethod() {
        hea<by3, jr4> heaVarBuild = e;
        if (heaVarBuild == null) {
            synchronized (vp5.class) {
                try {
                    heaVarBuild = e;
                    if (heaVarBuild == null) {
                        heaVarBuild = hea.newBuilder().setType(hea.d.UNARY).setFullMethodName(hea.generateFullMethodName(a, "DeleteDocument")).setSampledToLocalTracing(true).setRequestMarshaller(zyc.marshaller(by3.getDefaultInstance())).setResponseMarshaller(zyc.marshaller(jr4.getDefaultInstance())).build();
                        e = heaVarBuild;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return heaVarBuild;
    }

    @aud(fullMethodName = "google.firestore.v1.Firestore/GetDocument", methodType = hea.d.UNARY, requestType = zr6.class, responseType = qa4.class)
    public static hea<zr6, qa4> getGetDocumentMethod() {
        hea<zr6, qa4> heaVarBuild = b;
        if (heaVarBuild == null) {
            synchronized (vp5.class) {
                try {
                    heaVarBuild = b;
                    if (heaVarBuild == null) {
                        heaVarBuild = hea.newBuilder().setType(hea.d.UNARY).setFullMethodName(hea.generateFullMethodName(a, "GetDocument")).setSampledToLocalTracing(true).setRequestMarshaller(zyc.marshaller(zr6.getDefaultInstance())).setResponseMarshaller(zyc.marshaller(qa4.getDefaultInstance())).build();
                        b = heaVarBuild;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return heaVarBuild;
    }

    @aud(fullMethodName = "google.firestore.v1.Firestore/ListCollectionIds", methodType = hea.d.UNARY, requestType = qv8.class, responseType = sv8.class)
    public static hea<qv8, sv8> getListCollectionIdsMethod() {
        hea<qv8, sv8> heaVarBuild = n;
        if (heaVarBuild == null) {
            synchronized (vp5.class) {
                try {
                    heaVarBuild = n;
                    if (heaVarBuild == null) {
                        heaVarBuild = hea.newBuilder().setType(hea.d.UNARY).setFullMethodName(hea.generateFullMethodName(a, "ListCollectionIds")).setSampledToLocalTracing(true).setRequestMarshaller(zyc.marshaller(qv8.getDefaultInstance())).setResponseMarshaller(zyc.marshaller(sv8.getDefaultInstance())).build();
                        n = heaVarBuild;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return heaVarBuild;
    }

    @aud(fullMethodName = "google.firestore.v1.Firestore/ListDocuments", methodType = hea.d.UNARY, requestType = wv8.class, responseType = yv8.class)
    public static hea<wv8, yv8> getListDocumentsMethod() {
        hea<wv8, yv8> heaVarBuild = c;
        if (heaVarBuild == null) {
            synchronized (vp5.class) {
                try {
                    heaVarBuild = c;
                    if (heaVarBuild == null) {
                        heaVarBuild = hea.newBuilder().setType(hea.d.UNARY).setFullMethodName(hea.generateFullMethodName(a, "ListDocuments")).setSampledToLocalTracing(true).setRequestMarshaller(zyc.marshaller(wv8.getDefaultInstance())).setResponseMarshaller(zyc.marshaller(yv8.getDefaultInstance())).build();
                        c = heaVarBuild;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return heaVarBuild;
    }

    @aud(fullMethodName = "google.firestore.v1.Firestore/Listen", methodType = hea.d.BIDI_STREAMING, requestType = fx8.class, responseType = hx8.class)
    public static hea<fx8, hx8> getListenMethod() {
        hea<fx8, hx8> heaVarBuild = m;
        if (heaVarBuild == null) {
            synchronized (vp5.class) {
                try {
                    heaVarBuild = m;
                    if (heaVarBuild == null) {
                        heaVarBuild = hea.newBuilder().setType(hea.d.BIDI_STREAMING).setFullMethodName(hea.generateFullMethodName(a, "Listen")).setSampledToLocalTracing(true).setRequestMarshaller(zyc.marshaller(fx8.getDefaultInstance())).setResponseMarshaller(zyc.marshaller(hx8.getDefaultInstance())).build();
                        m = heaVarBuild;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return heaVarBuild;
    }

    @aud(fullMethodName = "google.firestore.v1.Firestore/Rollback", methodType = hea.d.UNARY, requestType = csd.class, responseType = jr4.class)
    public static hea<csd, jr4> getRollbackMethod() {
        hea<csd, jr4> heaVarBuild = i;
        if (heaVarBuild == null) {
            synchronized (vp5.class) {
                try {
                    heaVarBuild = i;
                    if (heaVarBuild == null) {
                        heaVarBuild = hea.newBuilder().setType(hea.d.UNARY).setFullMethodName(hea.generateFullMethodName(a, "Rollback")).setSampledToLocalTracing(true).setRequestMarshaller(zyc.marshaller(csd.getDefaultInstance())).setResponseMarshaller(zyc.marshaller(jr4.getDefaultInstance())).build();
                        i = heaVarBuild;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return heaVarBuild;
    }

    @aud(fullMethodName = "google.firestore.v1.Firestore/RunAggregationQuery", methodType = hea.d.SERVER_STREAMING, requestType = kud.class, responseType = mud.class)
    public static hea<kud, mud> getRunAggregationQueryMethod() {
        hea<kud, mud> heaVarBuild = k;
        if (heaVarBuild == null) {
            synchronized (vp5.class) {
                try {
                    heaVarBuild = k;
                    if (heaVarBuild == null) {
                        heaVarBuild = hea.newBuilder().setType(hea.d.SERVER_STREAMING).setFullMethodName(hea.generateFullMethodName(a, "RunAggregationQuery")).setSampledToLocalTracing(true).setRequestMarshaller(zyc.marshaller(kud.getDefaultInstance())).setResponseMarshaller(zyc.marshaller(mud.getDefaultInstance())).build();
                        k = heaVarBuild;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return heaVarBuild;
    }

    @aud(fullMethodName = "google.firestore.v1.Firestore/RunQuery", methodType = hea.d.SERVER_STREAMING, requestType = tud.class, responseType = vud.class)
    public static hea<tud, vud> getRunQueryMethod() {
        hea<tud, vud> heaVarBuild = j;
        if (heaVarBuild == null) {
            synchronized (vp5.class) {
                try {
                    heaVarBuild = j;
                    if (heaVarBuild == null) {
                        heaVarBuild = hea.newBuilder().setType(hea.d.SERVER_STREAMING).setFullMethodName(hea.generateFullMethodName(a, "RunQuery")).setSampledToLocalTracing(true).setRequestMarshaller(zyc.marshaller(tud.getDefaultInstance())).setResponseMarshaller(zyc.marshaller(vud.getDefaultInstance())).build();
                        j = heaVarBuild;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return heaVarBuild;
    }

    public static jle getServiceDescriptor() {
        jle jleVarBuild = D;
        if (jleVarBuild == null) {
            synchronized (vp5.class) {
                try {
                    jleVarBuild = D;
                    if (jleVarBuild == null) {
                        jleVarBuild = jle.newBuilder(a).addMethod(getGetDocumentMethod()).addMethod(getListDocumentsMethod()).addMethod(getUpdateDocumentMethod()).addMethod(getDeleteDocumentMethod()).addMethod(getBatchGetDocumentsMethod()).addMethod(getBeginTransactionMethod()).addMethod(getCommitMethod()).addMethod(getRollbackMethod()).addMethod(getRunQueryMethod()).addMethod(getRunAggregationQueryMethod()).addMethod(getWriteMethod()).addMethod(getListenMethod()).addMethod(getListCollectionIdsMethod()).addMethod(getCreateDocumentMethod()).build();
                        D = jleVarBuild;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return jleVarBuild;
    }

    @aud(fullMethodName = "google.firestore.v1.Firestore/UpdateDocument", methodType = hea.d.UNARY, requestType = y4h.class, responseType = qa4.class)
    public static hea<y4h, qa4> getUpdateDocumentMethod() {
        hea<y4h, qa4> heaVarBuild = d;
        if (heaVarBuild == null) {
            synchronized (vp5.class) {
                try {
                    heaVarBuild = d;
                    if (heaVarBuild == null) {
                        heaVarBuild = hea.newBuilder().setType(hea.d.UNARY).setFullMethodName(hea.generateFullMethodName(a, "UpdateDocument")).setSampledToLocalTracing(true).setRequestMarshaller(zyc.marshaller(y4h.getDefaultInstance())).setResponseMarshaller(zyc.marshaller(qa4.getDefaultInstance())).build();
                        d = heaVarBuild;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return heaVarBuild;
    }

    @aud(fullMethodName = "google.firestore.v1.Firestore/Write", methodType = hea.d.BIDI_STREAMING, requestType = hzh.class, responseType = jzh.class)
    public static hea<hzh, jzh> getWriteMethod() {
        hea<hzh, jzh> heaVarBuild = l;
        if (heaVarBuild == null) {
            synchronized (vp5.class) {
                try {
                    heaVarBuild = l;
                    if (heaVarBuild == null) {
                        heaVarBuild = hea.newBuilder().setType(hea.d.BIDI_STREAMING).setFullMethodName(hea.generateFullMethodName(a, "Write")).setSampledToLocalTracing(true).setRequestMarshaller(zyc.marshaller(hzh.getDefaultInstance())).setResponseMarshaller(zyc.marshaller(jzh.getDefaultInstance())).build();
                        l = heaVarBuild;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return heaVarBuild;
    }

    public static e newBlockingStub(as1 as1Var) {
        return (e) l0.newStub(new b(), as1Var);
    }

    public static f newFutureStub(as1 as1Var) {
        return (f) r1.newStub(new c(), as1Var);
    }

    public static h newStub(as1 as1Var) {
        return (h) y.newStub(new a(), as1Var);
    }

    public static final class i<Req, Resp> implements eke.h<Req, Resp>, eke.e<Req, Resp>, eke.b<Req, Resp>, eke.a<Req, Resp> {
        public final d a;
        public final int b;

        public i(d dVar, int i) {
            this.a = dVar;
            this.b = i;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // eke.h, eke.i
        public void invoke(Req req, sif<Resp> sifVar) {
            switch (this.b) {
                case 0:
                    this.a.getDocument((zr6) req, sifVar);
                    return;
                case 1:
                    this.a.listDocuments((wv8) req, sifVar);
                    return;
                case 2:
                    this.a.updateDocument((y4h) req, sifVar);
                    return;
                case 3:
                    this.a.deleteDocument((by3) req, sifVar);
                    return;
                case 4:
                    this.a.batchGetDocuments((lu0) req, sifVar);
                    return;
                case 5:
                    this.a.beginTransaction((hy0) req, sifVar);
                    return;
                case 6:
                    this.a.commit((ac2) req, sifVar);
                    return;
                case 7:
                    this.a.rollback((csd) req, sifVar);
                    return;
                case 8:
                    this.a.runQuery((tud) req, sifVar);
                    return;
                case 9:
                    this.a.runAggregationQuery((kud) req, sifVar);
                    return;
                case 10:
                    this.a.listCollectionIds((qv8) req, sifVar);
                    return;
                case 11:
                    this.a.createDocument((p53) req, sifVar);
                    return;
                default:
                    throw new AssertionError();
            }
        }

        @Override // eke.b, eke.f
        public sif<Req> invoke(sif<Resp> sifVar) {
            int i = this.b;
            if (i == 12) {
                return (sif<Req>) this.a.write(sifVar);
            }
            if (i == 13) {
                return (sif<Req>) this.a.listen(sifVar);
            }
            throw new AssertionError();
        }
    }
}
