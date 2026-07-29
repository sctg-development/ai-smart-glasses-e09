package defpackage;

import android.content.Context;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.firestore.BuildConfig;
import com.google.firebase.firestore.f;

/* JADX INFO: loaded from: classes5.dex */
public class ro5 {
    public static final bda.i<String> g;
    public static final bda.i<String> h;
    public static final bda.i<String> i;
    public static volatile String j;
    public final ba0 a;
    public final n83<c7h> b;
    public final n83<String> c;
    public final yz6 d;
    public final String e;
    public final a07 f;

    /* JADX INFO: Add missing generic type declarations: [RespT] */
    public class a<RespT> extends l02.a<RespT> {
        public final /* synthetic */ rm7 a;
        public final /* synthetic */ l02[] b;

        public a(rm7 rm7Var, l02[] l02VarArr) {
            this.a = rm7Var;
            this.b = l02VarArr;
        }

        @Override // l02.a
        public void onClose(fhf fhfVar, bda bdaVar) {
            try {
                this.a.onClose(fhfVar);
            } catch (Throwable th) {
                ro5.this.a.panic(th);
            }
        }

        @Override // l02.a
        public void onHeaders(bda bdaVar) {
            try {
                this.a.onHeaders(bdaVar);
            } catch (Throwable th) {
                ro5.this.a.panic(th);
            }
        }

        @Override // l02.a
        public void onMessage(RespT respt) {
            try {
                this.a.onNext(respt);
                this.b[0].request(1);
            } catch (Throwable th) {
                ro5.this.a.panic(th);
            }
        }

        @Override // l02.a
        public void onReady() {
        }
    }

    /* JADX INFO: Add missing generic type declarations: [ReqT, RespT] */
    public class b<ReqT, RespT> extends jf6<ReqT, RespT> {
        public final /* synthetic */ l02[] a;
        public final /* synthetic */ Task b;

        public b(l02[] l02VarArr, Task task) {
            this.a = l02VarArr;
            this.b = task;
        }

        @Override // defpackage.jf6, defpackage.g1c
        public l02<ReqT, RespT> a() {
            n80.hardAssert(this.a[0] != null, "ClientCall used before onOpen() callback", new Object[0]);
            return this.a[0];
        }

        @Override // defpackage.jf6, defpackage.g1c, defpackage.l02
        public void halfClose() {
            if (this.a[0] == null) {
                this.b.addOnSuccessListener(ro5.this.a.getExecutor(), new OnSuccessListener() { // from class: so5
                    @Override // com.google.android.gms.tasks.OnSuccessListener
                    public final void onSuccess(Object obj) {
                        ((l02) obj).halfClose();
                    }
                });
            } else {
                super.halfClose();
            }
        }
    }

    /* JADX INFO: Add missing generic type declarations: [RespT] */
    public class c<RespT> extends l02.a<RespT> {
        public final /* synthetic */ e a;
        public final /* synthetic */ l02 b;

        public c(e eVar, l02 l02Var) {
            this.a = eVar;
            this.b = l02Var;
        }

        @Override // l02.a
        public void onClose(fhf fhfVar, bda bdaVar) {
            this.a.onClose(fhfVar);
        }

        @Override // l02.a
        public void onMessage(RespT respt) {
            this.a.onMessage(respt);
            this.b.request(1);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [RespT] */
    public class d<RespT> extends l02.a<RespT> {
        public final /* synthetic */ TaskCompletionSource a;

        public d(TaskCompletionSource taskCompletionSource) {
            this.a = taskCompletionSource;
        }

        @Override // l02.a
        public void onClose(fhf fhfVar, bda bdaVar) {
            if (!fhfVar.isOk()) {
                this.a.setException(ro5.this.exceptionFromStatus(fhfVar));
            } else {
                if (this.a.getTask().isComplete()) {
                    return;
                }
                this.a.setException(new f("Received onClose with status OK, but no message.", f.a.INTERNAL));
            }
        }

        @Override // l02.a
        public void onMessage(RespT respt) {
            this.a.setResult(respt);
        }
    }

    public static abstract class e<T> {
        public void onClose(fhf fhfVar) {
        }

        public void onMessage(T t) {
        }
    }

    static {
        bda.e<String> eVar = bda.f;
        g = bda.i.of("x-goog-api-client", eVar);
        h = bda.i.of("google-cloud-resource-prefix", eVar);
        i = bda.i.of("x-goog-request-params", eVar);
        j = "gl-java/";
    }

    public ro5(ba0 ba0Var, Context context, n83<c7h> n83Var, n83<String> n83Var2, ih3 ih3Var, a07 a07Var) {
        this(ba0Var, n83Var, n83Var2, ih3Var.getDatabaseId(), a07Var, getGrpcCallProvider(ba0Var, context, n83Var, n83Var2, ih3Var));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public f exceptionFromStatus(fhf fhfVar) {
        return ph3.isMissingSslCiphers(fhfVar) ? new f(ph3.d, f.a.fromValue(fhfVar.getCode().value()), fhfVar.getCause()) : v8h.exceptionFromStatus(fhfVar);
    }

    private String getGoogApiClientValue() {
        return String.format("%s fire/%s grpc/", j, BuildConfig.VERSION_NAME);
    }

    private static yz6 getGrpcCallProvider(ba0 ba0Var, Context context, n83<c7h> n83Var, n83<String> n83Var2, ih3 ih3Var) {
        return new yz6(ba0Var, context, ih3Var, new no5(n83Var, n83Var2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$runBidiStreamingRpc$0(l02[] l02VarArr, rm7 rm7Var, Task task) {
        l02 l02Var = (l02) task.getResult();
        l02VarArr[0] = l02Var;
        l02Var.start(new a(rm7Var, l02VarArr), requestHeaders());
        rm7Var.onOpen();
        l02VarArr[0].request(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$runRpc$2(TaskCompletionSource taskCompletionSource, Object obj, Task task) {
        l02 l02Var = (l02) task.getResult();
        l02Var.start(new d(taskCompletionSource), requestHeaders());
        l02Var.request(2);
        l02Var.sendMessage(obj);
        l02Var.halfClose();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$runStreamingResponseRpc$1(e eVar, Object obj, Task task) {
        l02 l02Var = (l02) task.getResult();
        l02Var.start(new c(eVar, l02Var), requestHeaders());
        l02Var.request(1);
        l02Var.sendMessage(obj);
        l02Var.halfClose();
    }

    private bda requestHeaders() {
        bda bdaVar = new bda();
        bdaVar.put(g, getGoogApiClientValue());
        bdaVar.put(h, this.e);
        bdaVar.put(i, this.e);
        a07 a07Var = this.f;
        if (a07Var != null) {
            a07Var.updateMetadata(bdaVar);
        }
        return bdaVar;
    }

    public static void setClientLanguage(String str) {
        j = str;
    }

    public <ReqT, RespT> l02<ReqT, RespT> f(hea<ReqT, RespT> heaVar, final rm7<RespT> rm7Var) {
        final l02[] l02VarArr = {null};
        Task<l02<ReqT, RespT>> taskCreateClientCall = this.d.createClientCall(heaVar);
        taskCreateClientCall.addOnCompleteListener(this.a.getExecutor(), new OnCompleteListener() { // from class: oo5
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                this.a.lambda$runBidiStreamingRpc$0(l02VarArr, rm7Var, task);
            }
        });
        return new b(l02VarArr, taskCreateClientCall);
    }

    public <ReqT, RespT> Task<RespT> g(hea<ReqT, RespT> heaVar, final ReqT reqt) {
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.d.createClientCall(heaVar).addOnCompleteListener(this.a.getExecutor(), new OnCompleteListener() { // from class: po5
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                this.a.lambda$runRpc$2(taskCompletionSource, reqt, task);
            }
        });
        return taskCompletionSource.getTask();
    }

    public <ReqT, RespT> void h(hea<ReqT, RespT> heaVar, final ReqT reqt, final e<RespT> eVar) {
        this.d.createClientCall(heaVar).addOnCompleteListener(this.a.getExecutor(), new OnCompleteListener() { // from class: qo5
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                this.a.lambda$runStreamingResponseRpc$1(eVar, reqt, task);
            }
        });
    }

    public void invalidateToken() {
        this.b.invalidateToken();
        this.c.invalidateToken();
    }

    public void shutdown() {
        this.d.shutdown();
    }

    public ro5(ba0 ba0Var, n83<c7h> n83Var, n83<String> n83Var2, hh3 hh3Var, a07 a07Var, yz6 yz6Var) {
        this.a = ba0Var;
        this.f = a07Var;
        this.b = n83Var;
        this.c = n83Var2;
        this.d = yz6Var;
        this.e = String.format("projects/%s/databases/%s", hh3Var.getProjectId(), hh3Var.getDatabaseId());
    }
}
