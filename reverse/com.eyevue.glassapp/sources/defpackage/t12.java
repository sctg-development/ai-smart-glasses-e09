package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class t12 {
    public static final l02<Object, Object> a = new b();

    public class a implements s12 {
        public final /* synthetic */ hea.c a;
        public final /* synthetic */ hea.c b;
        public final /* synthetic */ s12 c;

        /* JADX INFO: Add missing generic type declarations: [ReqT, RespT] */
        /* JADX INFO: renamed from: t12$a$a, reason: collision with other inner class name */
        public class C0662a<ReqT, RespT> extends g1c<ReqT, RespT> {
            public final /* synthetic */ l02 a;
            public final /* synthetic */ hea b;

            /* JADX INFO: Add missing generic type declarations: [WRespT] */
            /* JADX INFO: renamed from: t12$a$a$a, reason: collision with other inner class name */
            public class C0663a<WRespT> extends h1c<WRespT> {
                public final /* synthetic */ l02.a a;

                public C0663a(l02.a aVar) {
                    this.a = aVar;
                }

                @Override // defpackage.h1c
                public l02.a<?> a() {
                    return this.a;
                }

                @Override // l02.a
                public void onMessage(WRespT wrespt) {
                    this.a.onMessage(C0662a.this.b.getResponseMarshaller().parse(a.this.b.stream(wrespt)));
                }
            }

            public C0662a(l02 l02Var, hea heaVar) {
                this.a = l02Var;
                this.b = heaVar;
            }

            @Override // defpackage.g1c
            public l02<?, ?> a() {
                return this.a;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // defpackage.l02
            public void sendMessage(ReqT reqt) {
                this.a.sendMessage(a.this.a.parse(this.b.getRequestMarshaller().stream(reqt)));
            }

            @Override // defpackage.l02
            public void start(l02.a<RespT> aVar, bda bdaVar) {
                this.a.start(new C0663a(aVar), bdaVar);
            }
        }

        public a(hea.c cVar, hea.c cVar2, s12 s12Var) {
            this.a = cVar;
            this.b = cVar2;
            this.c = s12Var;
        }

        @Override // defpackage.s12
        public <ReqT, RespT> l02<ReqT, RespT> interceptCall(hea<ReqT, RespT> heaVar, bm1 bm1Var, as1 as1Var) {
            return new C0662a(this.c.interceptCall(heaVar.toBuilder(this.a, this.b).build(), bm1Var, as1Var), heaVar);
        }
    }

    public class b extends l02<Object, Object> {
        @Override // defpackage.l02
        public void cancel(String str, Throwable th) {
        }

        @Override // defpackage.l02
        public void halfClose() {
        }

        @Override // defpackage.l02
        public boolean isReady() {
            return false;
        }

        @Override // defpackage.l02
        public void request(int i) {
        }

        @Override // defpackage.l02
        public void sendMessage(Object obj) {
        }

        @Override // defpackage.l02
        public void start(l02.a<Object> aVar, bda bdaVar) {
        }
    }

    public static abstract class c<ReqT, RespT> extends jf6<ReqT, RespT> {
        public l02<ReqT, RespT> a;

        public c(l02<ReqT, RespT> l02Var) {
            this.a = l02Var;
        }

        @Override // defpackage.jf6, defpackage.g1c
        public final l02<ReqT, RespT> a() {
            return this.a;
        }

        public abstract void b(l02.a<RespT> aVar, bda bdaVar) throws Exception;

        @Override // defpackage.jf6, defpackage.l02
        public final void start(l02.a<RespT> aVar, bda bdaVar) {
            try {
                b(aVar, bdaVar);
            } catch (Exception e) {
                this.a = t12.a;
                bda bdaVarTrailersFromThrowable = fhf.trailersFromThrowable(e);
                fhf fhfVarFromThrowable = fhf.fromThrowable(e);
                if (bdaVarTrailersFromThrowable == null) {
                    bdaVarTrailersFromThrowable = new bda();
                }
                aVar.onClose(fhfVarFromThrowable, bdaVarTrailersFromThrowable);
            }
        }
    }

    public static class d extends as1 {
        public final as1 a;
        public final s12 b;

        public /* synthetic */ d(as1 as1Var, s12 s12Var, a aVar) {
            this(as1Var, s12Var);
        }

        @Override // defpackage.as1
        public String authority() {
            return this.a.authority();
        }

        @Override // defpackage.as1
        public <ReqT, RespT> l02<ReqT, RespT> newCall(hea<ReqT, RespT> heaVar, bm1 bm1Var) {
            return this.b.interceptCall(heaVar, bm1Var, this.a);
        }

        private d(as1 as1Var, s12 s12Var) {
            this.a = as1Var;
            this.b = (s12) bqc.checkNotNull(s12Var, "interceptor");
        }
    }

    private t12() {
    }

    public static <WReqT, WRespT> s12 b(s12 s12Var, hea.c<WReqT> cVar, hea.c<WRespT> cVar2) {
        return new a(cVar, cVar2, s12Var);
    }

    public static as1 intercept(as1 as1Var, s12... s12VarArr) {
        return intercept(as1Var, (List<? extends s12>) Arrays.asList(s12VarArr));
    }

    public static as1 interceptForward(as1 as1Var, s12... s12VarArr) {
        return interceptForward(as1Var, (List<? extends s12>) Arrays.asList(s12VarArr));
    }

    public static as1 intercept(as1 as1Var, List<? extends s12> list) {
        bqc.checkNotNull(as1Var, "channel");
        Iterator<? extends s12> it = list.iterator();
        while (it.hasNext()) {
            as1Var = new d(as1Var, it.next(), null);
        }
        return as1Var;
    }

    public static as1 interceptForward(as1 as1Var, List<? extends s12> list) {
        ArrayList arrayList = new ArrayList(list);
        Collections.reverse(arrayList);
        return intercept(as1Var, arrayList);
    }
}
