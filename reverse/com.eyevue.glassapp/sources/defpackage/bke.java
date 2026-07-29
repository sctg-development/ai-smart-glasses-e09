package defpackage;

import androidx.core.app.NotificationCompat;
import java.io.InputStream;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes6.dex */
public final class bke<ReqT, RespT> extends yje<ReqT, RespT> {
    public static final Logger n = Logger.getLogger(bke.class.getName());

    @nkh
    public static final String o = "Too many responses";

    @nkh
    public static final String p = "Completed without a response";
    public final vke a;
    public final hea<ReqT, RespT> b;
    public final rwf c;
    public final ax2.e d;
    public final byte[] e;
    public final gk3 f;
    public final no2 g;
    public fm1 h;
    public volatile boolean i;
    public boolean j;
    public boolean k;
    public mo2 l;
    public boolean m;

    @nkh
    public static final class a<ReqT> implements wke {
        public final bke<ReqT, ?> a;
        public final yje.a<ReqT> b;
        public final ax2.e c;

        /* JADX INFO: renamed from: bke$a$a, reason: collision with other inner class name */
        public class C0204a implements ax2.g {
            public C0204a() {
            }

            @Override // ax2.g
            public void cancelled(ax2 ax2Var) {
                if (ax2Var.cancellationCause() != null) {
                    a.this.a.i = true;
                }
            }
        }

        public a(bke<ReqT, ?> bkeVar, yje.a<ReqT> aVar, ax2.e eVar) {
            this.a = (bke) bqc.checkNotNull(bkeVar, NotificationCompat.CATEGORY_CALL);
            this.b = (yje.a) bqc.checkNotNull(aVar, "listener must not be null");
            ax2.e eVar2 = (ax2.e) bqc.checkNotNull(eVar, "context");
            this.c = eVar2;
            eVar2.addListener(new C0204a(), sia.directExecutor());
        }

        private void closedInternal(fhf fhfVar) {
            nhf nhfVarAsRuntimeException = null;
            try {
                if (fhfVar.isOk()) {
                    this.b.onComplete();
                } else {
                    this.a.i = true;
                    this.b.onCancel();
                    nhfVarAsRuntimeException = az7.asRuntimeException(fhf.f.withDescription("RPC cancelled"), null, false);
                }
            } finally {
                this.c.cancel(null);
            }
        }

        private void messagesAvailableInternal(pif.a aVar) {
            if (this.a.i) {
                b07.b(aVar);
                return;
            }
            while (true) {
                try {
                    InputStream next = aVar.next();
                    if (next == null) {
                        return;
                    }
                    try {
                        this.b.onMessage((ReqT) this.a.b.parseRequest(next));
                        next.close();
                    } catch (Throwable th) {
                        b07.closeQuietly(next);
                        throw th;
                    }
                } catch (Throwable th2) {
                    b07.b(aVar);
                    w9g.throwIfUnchecked(th2);
                    throw new RuntimeException(th2);
                }
            }
        }

        @Override // defpackage.wke
        public void closed(fhf fhfVar) {
            oyf oyfVarTraceTask = u6c.traceTask("ServerStreamListener.closed");
            try {
                u6c.attachTag(this.a.c);
                closedInternal(fhfVar);
                if (oyfVarTraceTask != null) {
                    oyfVarTraceTask.close();
                }
            } catch (Throwable th) {
                if (oyfVarTraceTask != null) {
                    try {
                        oyfVarTraceTask.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }

        @Override // defpackage.wke
        public void halfClosed() {
            oyf oyfVarTraceTask = u6c.traceTask("ServerStreamListener.halfClosed");
            try {
                u6c.attachTag(this.a.c);
                if (this.a.i) {
                    if (oyfVarTraceTask != null) {
                        oyfVarTraceTask.close();
                    }
                } else {
                    this.b.onHalfClose();
                    if (oyfVarTraceTask != null) {
                        oyfVarTraceTask.close();
                    }
                }
            } catch (Throwable th) {
                if (oyfVarTraceTask != null) {
                    try {
                        oyfVarTraceTask.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }

        @Override // defpackage.pif
        public void messagesAvailable(pif.a aVar) {
            oyf oyfVarTraceTask = u6c.traceTask("ServerStreamListener.messagesAvailable");
            try {
                u6c.attachTag(this.a.c);
                messagesAvailableInternal(aVar);
                if (oyfVarTraceTask != null) {
                    oyfVarTraceTask.close();
                }
            } catch (Throwable th) {
                if (oyfVarTraceTask != null) {
                    try {
                        oyfVarTraceTask.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }

        @Override // defpackage.pif
        public void onReady() {
            oyf oyfVarTraceTask = u6c.traceTask("ServerStreamListener.onReady");
            try {
                u6c.attachTag(this.a.c);
                if (this.a.i) {
                    if (oyfVarTraceTask != null) {
                        oyfVarTraceTask.close();
                    }
                } else {
                    this.b.onReady();
                    if (oyfVarTraceTask != null) {
                        oyfVarTraceTask.close();
                    }
                }
            } catch (Throwable th) {
                if (oyfVarTraceTask != null) {
                    try {
                        oyfVarTraceTask.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }
    }

    public bke(vke vkeVar, hea<ReqT, RespT> heaVar, bda bdaVar, ax2.e eVar, gk3 gk3Var, no2 no2Var, fm1 fm1Var, rwf rwfVar) {
        this.a = vkeVar;
        this.b = heaVar;
        this.d = eVar;
        this.e = (byte[]) bdaVar.get(b07.f);
        this.f = gk3Var;
        this.g = no2Var;
        this.h = fm1Var;
        fm1Var.reportCallStarted();
        this.c = rwfVar;
    }

    private void closeInternal(fhf fhfVar, bda bdaVar) {
        bqc.checkState(!this.k, "call already closed");
        try {
            this.k = true;
            if (fhfVar.isOk() && this.b.getType().serverSendsOneMessage() && !this.m) {
                handleInternalError(fhf.s.withDescription(p).asRuntimeException());
            } else {
                this.a.close(fhfVar, bdaVar);
            }
        } finally {
            this.h.reportCallEnded(fhfVar.isOk());
        }
    }

    private void handleInternalError(Throwable th) {
        n.log(Level.WARNING, "Cancelling the stream because of internal error", th);
        this.a.cancel(th instanceof nhf ? ((nhf) th).getStatus() : fhf.s.withCause(th).withDescription("Internal error so cancelling stream."));
        this.h.reportCallEnded(false);
    }

    private void sendHeadersInternal(bda bdaVar) {
        byte[] bArr;
        bqc.checkState(!this.j, "sendHeaders has already been called");
        bqc.checkState(!this.k, "call is closed");
        bdaVar.discardAll(b07.i);
        bda.i<String> iVar = b07.e;
        bdaVar.discardAll(iVar);
        if (this.l == null || (bArr = this.e) == null || !b07.d(b07.y.split(new String(bArr, b07.c)), this.l.getMessageEncoding())) {
            this.l = l42.b.a;
        }
        bdaVar.put(iVar, this.l.getMessageEncoding());
        this.a.setCompressor(this.l);
        bda.i<byte[]> iVar2 = b07.f;
        bdaVar.discardAll(iVar2);
        byte[] rawAdvertisedMessageEncodings = tx7.getRawAdvertisedMessageEncodings(this.f);
        if (rawAdvertisedMessageEncodings.length != 0) {
            bdaVar.put(iVar2, rawAdvertisedMessageEncodings);
        }
        this.j = true;
        this.a.writeHeaders(bdaVar, true ^ getMethodDescriptor().getType().serverSendsOneMessage());
    }

    private void sendMessageInternal(RespT respt) {
        bqc.checkState(this.j, "sendHeaders has not been called");
        bqc.checkState(!this.k, "call is closed");
        if (this.b.getType().serverSendsOneMessage() && this.m) {
            handleInternalError(fhf.s.withDescription(o).asRuntimeException());
            return;
        }
        this.m = true;
        try {
            this.a.writeMessage(this.b.streamResponse(respt));
            if (getMethodDescriptor().getType().serverSendsOneMessage()) {
                return;
            }
            this.a.flush();
        } catch (Error e) {
            close(fhf.f.withDescription("Server sendMessage() failed with Error"), new bda());
            throw e;
        } catch (RuntimeException e2) {
            handleInternalError(e2);
        }
    }

    @Override // defpackage.yje
    public void close(fhf fhfVar, bda bdaVar) {
        oyf oyfVarTraceTask = u6c.traceTask("ServerCall.close");
        try {
            u6c.attachTag(this.c);
            closeInternal(fhfVar, bdaVar);
            if (oyfVarTraceTask != null) {
                oyfVarTraceTask.close();
            }
        } catch (Throwable th) {
            if (oyfVarTraceTask != null) {
                try {
                    oyfVarTraceTask.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public wke e(yje.a<ReqT> aVar) {
        return new a(this, aVar, this.d);
    }

    @Override // defpackage.yje
    public cc0 getAttributes() {
        return this.a.getAttributes();
    }

    @Override // defpackage.yje
    public String getAuthority() {
        return this.a.getAuthority();
    }

    @Override // defpackage.yje
    public hea<ReqT, RespT> getMethodDescriptor() {
        return this.b;
    }

    @Override // defpackage.yje
    public jbe getSecurityLevel() {
        jbe jbeVar;
        cc0 attributes = getAttributes();
        return (attributes == null || (jbeVar = (jbe) attributes.get(qz6.a)) == null) ? super.getSecurityLevel() : jbeVar;
    }

    @Override // defpackage.yje
    public boolean isCancelled() {
        return this.i;
    }

    @Override // defpackage.yje
    public boolean isReady() {
        if (this.k) {
            return false;
        }
        return this.a.isReady();
    }

    @Override // defpackage.yje
    public void request(int i) {
        oyf oyfVarTraceTask = u6c.traceTask("ServerCall.request");
        try {
            u6c.attachTag(this.c);
            this.a.request(i);
            if (oyfVarTraceTask != null) {
                oyfVarTraceTask.close();
            }
        } catch (Throwable th) {
            if (oyfVarTraceTask != null) {
                try {
                    oyfVarTraceTask.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // defpackage.yje
    public void sendHeaders(bda bdaVar) {
        oyf oyfVarTraceTask = u6c.traceTask("ServerCall.sendHeaders");
        try {
            u6c.attachTag(this.c);
            sendHeadersInternal(bdaVar);
            if (oyfVarTraceTask != null) {
                oyfVarTraceTask.close();
            }
        } catch (Throwable th) {
            if (oyfVarTraceTask != null) {
                try {
                    oyfVarTraceTask.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // defpackage.yje
    public void sendMessage(RespT respt) {
        oyf oyfVarTraceTask = u6c.traceTask("ServerCall.sendMessage");
        try {
            u6c.attachTag(this.c);
            sendMessageInternal(respt);
            if (oyfVarTraceTask != null) {
                oyfVarTraceTask.close();
            }
        } catch (Throwable th) {
            if (oyfVarTraceTask != null) {
                try {
                    oyfVarTraceTask.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // defpackage.yje
    public void setCompression(String str) {
        bqc.checkState(!this.j, "sendHeaders has been called");
        mo2 mo2VarLookupCompressor = this.g.lookupCompressor(str);
        this.l = mo2VarLookupCompressor;
        bqc.checkArgument(mo2VarLookupCompressor != null, "Unable to find compressor by name %s", str);
    }

    @Override // defpackage.yje
    public void setMessageCompression(boolean z) {
        this.a.setMessageCompression(z);
    }
}
