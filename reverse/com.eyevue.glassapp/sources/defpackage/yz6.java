package defpackage;

import android.content.Context;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import com.google.android.gms.security.ProviderInstaller;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public class yz6 {
    public static final String h = "GrpcCallProvider";
    public static rqf<ie9<?>> i = null;
    public static final int j = 15000;
    public Task<he9> a;
    public final ba0 b;
    public bm1 c;
    public ba0.b d;
    public final Context e;
    public final ih3 f;
    public final zl1 g;

    public yz6(ba0 ba0Var, Context context, ih3 ih3Var, zl1 zl1Var) {
        this.b = ba0Var;
        this.e = context;
        this.f = ih3Var;
        this.g = zl1Var;
        initChannelTask();
    }

    private void clearConnectivityAttemptTimer() {
        if (this.d != null) {
            x59.debug(h, "Clearing the connectivityAttemptTimer", new Object[0]);
            this.d.cancel();
            this.d = null;
        }
    }

    private he9 initChannel(Context context, ih3 ih3Var) {
        ie9<?> ie9Var;
        try {
            ProviderInstaller.installIfNeeded(context);
        } catch (GooglePlayServicesNotAvailableException | GooglePlayServicesRepairableException | IllegalStateException e) {
            x59.warn(h, "Failed to update ssl context: %s", e);
        }
        rqf<ie9<?>> rqfVar = i;
        if (rqfVar != null) {
            ie9Var = rqfVar.get();
        } else {
            ie9<?> ie9VarForTarget = ie9.forTarget(ih3Var.getHost());
            if (!ih3Var.isSslEnabled()) {
                ie9VarForTarget.usePlaintext();
            }
            ie9Var = ie9VarForTarget;
        }
        ie9Var.keepAliveTime(30L, TimeUnit.SECONDS);
        return cq.usingBuilder(ie9Var).context(context).build();
    }

    private void initChannelTask() {
        this.a = Tasks.call(q05.d, new Callable() { // from class: vz6
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.lambda$initChannelTask$6();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Task lambda$createClientCall$0(hea heaVar, Task task) throws Exception {
        return Tasks.forResult(((he9) task.getResult()).newCall(heaVar, this.c));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ he9 lambda$initChannelTask$6() throws Exception {
        final he9 he9VarInitChannel = initChannel(this.e, this.f);
        this.b.enqueueAndForget(new Runnable() { // from class: xz6
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$initChannelTask$5(he9VarInitChannel);
            }
        });
        this.c = ((vp5.h) ((vp5.h) vp5.newStub(he9VarInitChannel).withCallCredentials(this.g)).withExecutor(this.b.getExecutor())).getCallOptions();
        x59.debug(h, "Channel successfully reset.", new Object[0]);
        return he9VarInitChannel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onConnectivityStateChange$1(he9 he9Var) {
        x59.debug(h, "connectivityAttemptTimer elapsed. Resetting the channel.", new Object[0]);
        clearConnectivityAttemptTimer();
        resetChannel(he9Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onConnectivityStateChange$3(final he9 he9Var) {
        this.b.enqueueAndForget(new Runnable() { // from class: tz6
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$onConnectivityStateChange$2(he9Var);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$resetChannel$4(he9 he9Var) {
        he9Var.shutdownNow();
        initChannelTask();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onConnectivityStateChange, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void lambda$onConnectivityStateChange$2(final he9 he9Var) {
        ys2 state = he9Var.getState(true);
        x59.debug(h, "Current gRPC connectivity state: " + state, new Object[0]);
        clearConnectivityAttemptTimer();
        if (state == ys2.CONNECTING) {
            x59.debug(h, "Setting the connectivityAttemptTimer", new Object[0]);
            this.d = this.b.enqueueAfterDelay(ba0.d.CONNECTIVITY_ATTEMPT_TIMER, 15000L, new Runnable() { // from class: rz6
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$onConnectivityStateChange$1(he9Var);
                }
            });
        }
        he9Var.notifyWhenStateChanged(state, new Runnable() { // from class: sz6
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$onConnectivityStateChange$3(he9Var);
            }
        });
    }

    private void resetChannel(final he9 he9Var) {
        this.b.enqueueAndForget(new Runnable() { // from class: wz6
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$resetChannel$4(he9Var);
            }
        });
    }

    public <ReqT, RespT> Task<l02<ReqT, RespT>> createClientCall(final hea<ReqT, RespT> heaVar) {
        return (Task<l02<ReqT, RespT>>) this.a.continueWithTask(this.b.getExecutor(), new Continuation() { // from class: uz6
            @Override // com.google.android.gms.tasks.Continuation
            public final Object then(Task task) {
                return this.a.lambda$createClientCall$0(heaVar, task);
            }
        });
    }

    public void shutdown() {
        try {
            he9 he9Var = (he9) Tasks.await(this.a);
            he9Var.shutdown();
            try {
                TimeUnit timeUnit = TimeUnit.SECONDS;
                if (he9Var.awaitTermination(1L, timeUnit)) {
                    return;
                }
                x59.debug(ro5.class.getSimpleName(), "Unable to gracefully shutdown the gRPC ManagedChannel. Will attempt an immediate shutdown.", new Object[0]);
                he9Var.shutdownNow();
                if (he9Var.awaitTermination(60L, timeUnit)) {
                    return;
                }
                x59.warn(ro5.class.getSimpleName(), "Unable to forcefully shutdown the gRPC ManagedChannel.", new Object[0]);
            } catch (InterruptedException unused) {
                he9Var.shutdownNow();
                x59.warn(ro5.class.getSimpleName(), "Interrupted while shutting down the gRPC Managed Channel", new Object[0]);
                Thread.currentThread().interrupt();
            }
        } catch (InterruptedException unused2) {
            x59.warn(ro5.class.getSimpleName(), "Interrupted while retrieving the gRPC Managed Channel", new Object[0]);
            Thread.currentThread().interrupt();
        } catch (ExecutionException e) {
            x59.warn(ro5.class.getSimpleName(), "Channel is not initialized, shutdown will just do nothing. Channel initializing run into exception: %s", e);
        }
    }
}
