package defpackage;

import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.firestore.f;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.net.ssl.SSLHandshakeException;

/* JADX INFO: loaded from: classes5.dex */
public class ph3 {
    public static final String d = "The Cloud Firestore client failed to establish a secure connection. This is likely a problem with your app, rather than with Cloud Firestore itself. See https://bit.ly/2XFpdma for instructions on how to enable TLS on Android 4.x devices.";
    public static final Set<String> e = new HashSet(Arrays.asList("date", "x-google-backends", "x-google-netmon-label", "x-google-service", "x-google-gfe-request-trace"));
    public final lgd a;
    public final ba0 b;
    public final ro5 c;

    public class a extends ro5.e<nu0> {
        public final /* synthetic */ List a;
        public final /* synthetic */ List b;
        public final /* synthetic */ TaskCompletionSource c;

        public a(List list, List list2, TaskCompletionSource taskCompletionSource) {
            this.a = list;
            this.b = list2;
            this.c = taskCompletionSource;
        }

        @Override // ro5.e
        public void onClose(fhf fhfVar) {
            if (fhfVar.isOk()) {
                this.c.trySetResult(Collections.emptyList());
                return;
            }
            f fVarExceptionFromStatus = v8h.exceptionFromStatus(fhfVar);
            if (fVarExceptionFromStatus.getCode() == f.a.UNAUTHENTICATED) {
                ph3.this.c.invalidateToken();
            }
            this.c.trySetException(fVarExceptionFromStatus);
        }

        @Override // ro5.e
        public void onMessage(nu0 nu0Var) {
            this.a.add(nu0Var);
            if (this.a.size() == this.b.size()) {
                HashMap map = new HashMap();
                Iterator it = this.a.iterator();
                while (it.hasNext()) {
                    doa doaVarDecodeMaybeDocument = ph3.this.a.decodeMaybeDocument((nu0) it.next());
                    map.put(doaVarDecodeMaybeDocument.getKey(), doaVarDecodeMaybeDocument);
                }
                ArrayList arrayList = new ArrayList();
                Iterator it2 = this.b.iterator();
                while (it2.hasNext()) {
                    arrayList.add((doa) map.get((fb4) it2.next()));
                }
                this.c.trySetResult(arrayList);
            }
        }
    }

    public static /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[f.a.values().length];
            a = iArr;
            try {
                iArr[f.a.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[f.a.CANCELLED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[f.a.UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[f.a.DEADLINE_EXCEEDED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[f.a.RESOURCE_EXHAUSTED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[f.a.INTERNAL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[f.a.UNAVAILABLE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[f.a.UNAUTHENTICATED.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[f.a.INVALID_ARGUMENT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[f.a.NOT_FOUND.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[f.a.ALREADY_EXISTS.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[f.a.PERMISSION_DENIED.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                a[f.a.FAILED_PRECONDITION.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                a[f.a.ABORTED.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                a[f.a.OUT_OF_RANGE.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                a[f.a.UNIMPLEMENTED.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                a[f.a.DATA_LOSS.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    public ph3(ba0 ba0Var, lgd lgdVar, ro5 ro5Var) {
        this.b = ba0Var;
        this.a = lgdVar;
        this.c = ro5Var;
    }

    public static boolean isMissingSslCiphers(fhf fhfVar) {
        fhfVar.getCode();
        Throwable cause = fhfVar.getCause();
        if (!(cause instanceof SSLHandshakeException)) {
            return false;
        }
        cause.getMessage().contains("no ciphers available");
        return false;
    }

    public static boolean isPermanentError(fhf fhfVar) {
        return isPermanentError(f.a.fromValue(fhfVar.getCode().value()));
    }

    public static boolean isPermanentWriteError(fhf fhfVar) {
        return isPermanentError(fhfVar) && !fhfVar.getCode().equals(fhf.b.ABORTED);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$commit$0(Task task) throws Exception {
        if (!task.isSuccessful()) {
            if ((task.getException() instanceof f) && ((f) task.getException()).getCode() == f.a.UNAUTHENTICATED) {
                this.c.invalidateToken();
            }
            throw task.getException();
        }
        cc2 cc2Var = (cc2) task.getResult();
        v7f v7fVarDecodeVersion = this.a.decodeVersion(cc2Var.getCommitTime());
        int writeResultsCount = cc2Var.getWriteResultsCount();
        ArrayList arrayList = new ArrayList(writeResultsCount);
        for (int i = 0; i < writeResultsCount; i++) {
            arrayList.add(this.a.decodeMutationResult(cc2Var.getWriteResults(i), v7fVarDecodeVersion));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Map lambda$runAggregateQuery$1(HashMap map, Task task) throws Exception {
        if (!task.isSuccessful()) {
            if ((task.getException() instanceof f) && ((f) task.getException()).getCode() == f.a.UNAUTHENTICATED) {
                this.c.invalidateToken();
            }
            throw task.getException();
        }
        HashMap map2 = new HashMap();
        for (Map.Entry<String, fah> entry : ((mud) task.getResult()).getResult().getAggregateFieldsMap().entrySet()) {
            n80.hardAssert(map.containsKey(entry.getKey()), "%s not present in aliasMap", entry.getKey());
            map2.put((String) map.get(entry.getKey()), entry.getValue());
        }
        return map2;
    }

    public Task<List<era>> commit(List<wqa> list) {
        ac2.b bVarNewBuilder = ac2.newBuilder();
        bVarNewBuilder.setDatabase(this.a.databaseName());
        Iterator<wqa> it = list.iterator();
        while (it.hasNext()) {
            bVarNewBuilder.addWrites(this.a.encodeMutation(it.next()));
        }
        return this.c.g(vp5.getCommitMethod(), bVarNewBuilder.build()).continueWith(this.b.getExecutor(), new Continuation() { // from class: oh3
            @Override // com.google.android.gms.tasks.Continuation
            public final Object then(Task task) {
                return this.a.lambda$commit$0(task);
            }
        });
    }

    public qoh d(qoh.a aVar) {
        return new qoh(this.c, this.b, this.a, aVar);
    }

    public ozh e(ozh.a aVar) {
        return new ozh(this.c, this.b, this.a, aVar);
    }

    @mkh(otherwise = 5)
    public ba0 f() {
        return this.b;
    }

    public void g() {
        this.c.shutdown();
    }

    public Task<List<doa>> lookup(List<fb4> list) {
        lu0.b bVarNewBuilder = lu0.newBuilder();
        bVarNewBuilder.setDatabase(this.a.databaseName());
        Iterator<fb4> it = list.iterator();
        while (it.hasNext()) {
            bVarNewBuilder.addDocuments(this.a.encodeKey(it.next()));
        }
        ArrayList arrayList = new ArrayList();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.c.h(vp5.getBatchGetDocumentsMethod(), bVarNewBuilder.build(), new a(arrayList, list, taskCompletionSource));
        return taskCompletionSource.getTask();
    }

    public Task<Map<String, fah>> runAggregateQuery(d3d d3dVar, List<com.google.firebase.firestore.a> list) {
        nxf.e eVarEncodeQueryTarget = this.a.encodeQueryTarget(d3dVar.toAggregateTarget());
        final HashMap<String, String> map = new HashMap<>();
        lnf lnfVarH = this.a.h(eVarEncodeQueryTarget, list, map);
        kud.b bVarNewBuilder = kud.newBuilder();
        bVarNewBuilder.setParent(eVarEncodeQueryTarget.getParent());
        bVarNewBuilder.setStructuredAggregationQuery(lnfVarH);
        return this.c.g(vp5.getRunAggregationQueryMethod(), bVarNewBuilder.build()).continueWith(this.b.getExecutor(), new Continuation() { // from class: nh3
            @Override // com.google.android.gms.tasks.Continuation
            public final Object then(Task task) {
                return this.a.lambda$runAggregateQuery$1(map, task);
            }
        });
    }

    public static boolean isPermanentError(f.a aVar) {
        switch (b.a[aVar.ordinal()]) {
            case 1:
                throw new IllegalArgumentException("Treated status OK as error");
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                return false;
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
                return true;
            default:
                throw new IllegalArgumentException("Unknown gRPC status code: " + aVar);
        }
    }
}
