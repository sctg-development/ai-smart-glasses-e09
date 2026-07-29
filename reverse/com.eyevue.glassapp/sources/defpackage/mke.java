package defpackage;

import java.io.BufferedInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class mke {

    public class a implements hea.c<InputStream> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // hea.c
        public InputStream parse(InputStream inputStream) {
            if (inputStream.markSupported()) {
                return inputStream;
            }
            return inputStream instanceof zf8 ? new d(inputStream) : new BufferedInputStream(inputStream);
        }

        @Override // hea.c
        public InputStream stream(InputStream inputStream) {
            return inputStream;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [WRespT, WReqT] */
    public class b<WReqT, WRespT> implements ake<WReqT, WRespT> {
        public final /* synthetic */ hea a;
        public final /* synthetic */ hea b;
        public final /* synthetic */ ake c;

        /* JADX INFO: Add missing generic type declarations: [OReqT, ORespT] */
        public class a<OReqT, ORespT> extends i1c<OReqT, ORespT> {
            public final /* synthetic */ yje a;

            public a(yje yjeVar) {
                this.a = yjeVar;
            }

            @Override // defpackage.i1c
            public yje<WReqT, WRespT> a() {
                return this.a;
            }

            @Override // defpackage.yje
            public hea<OReqT, ORespT> getMethodDescriptor() {
                return b.this.a;
            }

            @Override // defpackage.yje
            public void sendMessage(ORespT orespt) {
                a().sendMessage(b.this.b.parseResponse(b.this.a.streamResponse(orespt)));
            }
        }

        /* JADX INFO: renamed from: mke$b$b, reason: collision with other inner class name */
        public class C0543b extends j1c<WReqT> {
            public final /* synthetic */ yje.a a;

            public C0543b(yje.a aVar) {
                this.a = aVar;
            }

            @Override // defpackage.j1c
            public yje.a<OReqT> a() {
                return this.a;
            }

            @Override // yje.a
            public void onMessage(WReqT wreqt) {
                a().onMessage(b.this.a.parseRequest(b.this.b.streamRequest(wreqt)));
            }
        }

        public b(hea heaVar, hea heaVar2, ake akeVar) {
            this.a = heaVar;
            this.b = heaVar2;
            this.c = akeVar;
        }

        @Override // defpackage.ake
        public yje.a<WReqT> startCall(yje<WReqT, WRespT> yjeVar, bda bdaVar) {
            return new C0543b(this.c.startCall(new a(yjeVar), bdaVar));
        }
    }

    public static final class c<ReqT, RespT> implements ake<ReqT, RespT> {
        public final lke a;
        public final ake<ReqT, RespT> b;

        private c(lke lkeVar, ake<ReqT, RespT> akeVar) {
            this.a = (lke) bqc.checkNotNull(lkeVar, "interceptor");
            this.b = akeVar;
        }

        public static <ReqT, RespT> c<ReqT, RespT> create(lke lkeVar, ake<ReqT, RespT> akeVar) {
            return new c<>(lkeVar, akeVar);
        }

        @Override // defpackage.ake
        public yje.a<ReqT> startCall(yje<ReqT, RespT> yjeVar, bda bdaVar) {
            return this.a.interceptCall(yjeVar, bdaVar, this.b);
        }
    }

    public static final class d extends BufferedInputStream implements zf8 {
        public d(InputStream inputStream) {
            super(inputStream);
        }
    }

    private mke() {
    }

    public static <OReqT, ORespT, WReqT, WRespT> oke<WReqT, WRespT> a(oke<OReqT, ORespT> okeVar, hea<WReqT, WRespT> heaVar) {
        return oke.create(heaVar, wrapHandler(okeVar.getServerCallHandler(), okeVar.getMethodDescriptor(), heaVar));
    }

    public static rke intercept(rke rkeVar, lke... lkeVarArr) {
        return intercept(rkeVar, (List<? extends lke>) Arrays.asList(lkeVarArr));
    }

    public static rke interceptForward(rke rkeVar, lke... lkeVarArr) {
        return interceptForward(rkeVar, (List<? extends lke>) Arrays.asList(lkeVarArr));
    }

    @h55("https://github.com/grpc/grpc-java/issues/1712")
    public static rke useInputStreamMessages(rke rkeVar) {
        return useMarshalledMessages(rkeVar, new a());
    }

    @h55("https://github.com/grpc/grpc-java/issues/1712")
    public static <T> rke useMarshalledMessages(rke rkeVar, hea.c<T> cVar) {
        return useMarshalledMessages(rkeVar, cVar, cVar);
    }

    private static <ReqT, RespT> void wrapAndAddMethod(rke.b bVar, oke<ReqT, RespT> okeVar, List<? extends lke> list) {
        ake<ReqT, RespT> serverCallHandler = okeVar.getServerCallHandler();
        Iterator<? extends lke> it = list.iterator();
        while (it.hasNext()) {
            serverCallHandler = c.create(it.next(), serverCallHandler);
        }
        bVar.addMethod(okeVar.withServerCallHandler(serverCallHandler));
    }

    private static <OReqT, ORespT, WReqT, WRespT> ake<WReqT, WRespT> wrapHandler(ake<OReqT, ORespT> akeVar, hea<OReqT, ORespT> heaVar, hea<WReqT, WRespT> heaVar2) {
        return new b(heaVar, heaVar2, akeVar);
    }

    public static rke intercept(j01 j01Var, lke... lkeVarArr) {
        bqc.checkNotNull(j01Var, "bindableService");
        return intercept(j01Var.bindService(), (List<? extends lke>) Arrays.asList(lkeVarArr));
    }

    public static rke interceptForward(j01 j01Var, lke... lkeVarArr) {
        return interceptForward(j01Var.bindService(), (List<? extends lke>) Arrays.asList(lkeVarArr));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @h55("https://github.com/grpc/grpc-java/issues/9870")
    public static <ReqT, RespT> rke useMarshalledMessages(rke rkeVar, hea.c<ReqT> cVar, hea.c<RespT> cVar2) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (oke<?, ?> okeVar : rkeVar.getMethods()) {
            hea heaVarBuild = okeVar.getMethodDescriptor().toBuilder(cVar, cVar2).build();
            arrayList2.add(heaVarBuild);
            arrayList.add(a(okeVar, heaVarBuild));
        }
        jle.b schemaDescriptor = jle.newBuilder(rkeVar.getServiceDescriptor().getName()).setSchemaDescriptor(rkeVar.getServiceDescriptor().getSchemaDescriptor());
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            schemaDescriptor.addMethod((hea) it.next());
        }
        rke.b bVarBuilder = rke.builder(schemaDescriptor.build());
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            bVarBuilder.addMethod((oke) it2.next());
        }
        return bVarBuilder.build();
    }

    public static rke interceptForward(rke rkeVar, List<? extends lke> list) {
        ArrayList arrayList = new ArrayList(list);
        Collections.reverse(arrayList);
        return intercept(rkeVar, arrayList);
    }

    public static rke intercept(rke rkeVar, List<? extends lke> list) {
        bqc.checkNotNull(rkeVar, "serviceDef");
        if (list.isEmpty()) {
            return rkeVar;
        }
        rke.b bVarBuilder = rke.builder(rkeVar.getServiceDescriptor());
        Iterator<oke<?, ?>> it = rkeVar.getMethods().iterator();
        while (it.hasNext()) {
            wrapAndAddMethod(bVarBuilder, it.next(), list);
        }
        return bVarBuilder.build();
    }

    public static rke interceptForward(j01 j01Var, List<? extends lke> list) {
        return interceptForward(j01Var.bindService(), list);
    }

    public static rke intercept(j01 j01Var, List<? extends lke> list) {
        bqc.checkNotNull(j01Var, "bindableService");
        return intercept(j01Var.bindService(), list);
    }
}
