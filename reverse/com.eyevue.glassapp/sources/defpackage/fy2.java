package defpackage;

import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes6.dex */
public final class fy2 {

    public static class a<ReqT> extends kh6.a<ReqT> {
        public final ax2 b;

        public a(yje.a<ReqT> aVar, ax2 ax2Var) {
            super(aVar);
            this.b = ax2Var;
        }

        @Override // kh6.a, defpackage.kh6, defpackage.j1c, yje.a
        public void onCancel() {
            ax2 ax2VarAttach = this.b.attach();
            try {
                super.onCancel();
            } finally {
                this.b.detach(ax2VarAttach);
            }
        }

        @Override // kh6.a, defpackage.kh6, defpackage.j1c, yje.a
        public void onComplete() {
            ax2 ax2VarAttach = this.b.attach();
            try {
                super.onComplete();
            } finally {
                this.b.detach(ax2VarAttach);
            }
        }

        @Override // kh6.a, defpackage.kh6, defpackage.j1c, yje.a
        public void onHalfClose() {
            ax2 ax2VarAttach = this.b.attach();
            try {
                super.onHalfClose();
            } finally {
                this.b.detach(ax2VarAttach);
            }
        }

        @Override // defpackage.kh6, yje.a
        public void onMessage(ReqT reqt) {
            ax2 ax2VarAttach = this.b.attach();
            try {
                super.onMessage(reqt);
            } finally {
                this.b.detach(ax2VarAttach);
            }
        }

        @Override // kh6.a, defpackage.kh6, defpackage.j1c, yje.a
        public void onReady() {
            ax2 ax2VarAttach = this.b.attach();
            try {
                super.onReady();
            } finally {
                this.b.detach(ax2VarAttach);
            }
        }
    }

    private fy2() {
    }

    public static <ReqT, RespT> yje.a<ReqT> interceptCall(ax2 ax2Var, yje<ReqT, RespT> yjeVar, bda bdaVar, ake<ReqT, RespT> akeVar) {
        ax2 ax2VarAttach = ax2Var.attach();
        try {
            return new a(akeVar.startCall(yjeVar, bdaVar), ax2Var);
        } finally {
            ax2Var.detach(ax2VarAttach);
        }
    }

    @h55("https://github.com/grpc/grpc-java/issues/1975")
    public static fhf statusFromCancelled(ax2 ax2Var) {
        bqc.checkNotNull(ax2Var, "context must not be null");
        if (!ax2Var.isCancelled()) {
            return null;
        }
        Throwable thCancellationCause = ax2Var.cancellationCause();
        if (thCancellationCause == null) {
            return fhf.f.withDescription("io.grpc.Context was cancelled without error");
        }
        if (thCancellationCause instanceof TimeoutException) {
            return fhf.i.withDescription(thCancellationCause.getMessage()).withCause(thCancellationCause);
        }
        fhf fhfVarFromThrowable = fhf.fromThrowable(thCancellationCause);
        return (fhf.b.UNKNOWN.equals(fhfVarFromThrowable.getCode()) && fhfVarFromThrowable.getCause() == thCancellationCause) ? fhf.f.withDescription("Context cancelled").withCause(thCancellationCause) : fhfVarFromThrowable.withCause(thCancellationCause);
    }
}
