package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes6.dex */
@e9g
public final class chf {
    public static final chf c = new chf(new vif[0]);
    public final vif[] a;
    public final AtomicBoolean b = new AtomicBoolean(false);

    @nkh
    public chf(vif[] vifVarArr) {
        this.a = vifVarArr;
    }

    public static chf newClientContext(f22[] f22VarArr, cc0 cc0Var, bda bdaVar) {
        chf chfVar = new chf(f22VarArr);
        for (f22 f22Var : f22VarArr) {
            f22Var.streamCreated(cc0Var, bdaVar);
        }
        return chfVar;
    }

    public static chf newServerContext(List<? extends xke.a> list, String str, bda bdaVar) {
        if (list.isEmpty()) {
            return c;
        }
        int size = list.size();
        vif[] vifVarArr = new vif[size];
        for (int i = 0; i < size; i++) {
            vifVarArr[i] = list.get(i).newServerStreamTracer(str, bdaVar);
        }
        return new chf(vifVarArr);
    }

    public void clientInboundHeaders() {
        for (vif vifVar : this.a) {
            ((f22) vifVar).inboundHeaders();
        }
    }

    public void clientInboundTrailers(bda bdaVar) {
        for (vif vifVar : this.a) {
            ((f22) vifVar).inboundTrailers(bdaVar);
        }
    }

    public void clientOutboundHeaders() {
        for (vif vifVar : this.a) {
            ((f22) vifVar).outboundHeaders();
        }
    }

    @nkh
    public List<vif> getTracersForTest() {
        return new ArrayList(Arrays.asList(this.a));
    }

    public void inboundMessage(int i) {
        for (vif vifVar : this.a) {
            vifVar.inboundMessage(i);
        }
    }

    public void inboundMessageRead(int i, long j, long j2) {
        for (vif vifVar : this.a) {
            vifVar.inboundMessageRead(i, j, j2);
        }
    }

    public void inboundUncompressedSize(long j) {
        for (vif vifVar : this.a) {
            vifVar.inboundUncompressedSize(j);
        }
    }

    public void inboundWireSize(long j) {
        for (vif vifVar : this.a) {
            vifVar.inboundWireSize(j);
        }
    }

    public void outboundMessage(int i) {
        for (vif vifVar : this.a) {
            vifVar.outboundMessage(i);
        }
    }

    public void outboundMessageSent(int i, long j, long j2) {
        for (vif vifVar : this.a) {
            vifVar.outboundMessageSent(i, j, j2);
        }
    }

    public void outboundUncompressedSize(long j) {
        for (vif vifVar : this.a) {
            vifVar.outboundUncompressedSize(j);
        }
    }

    public void outboundWireSize(long j) {
        for (vif vifVar : this.a) {
            vifVar.outboundWireSize(j);
        }
    }

    public void serverCallStarted(xke.c<?, ?> cVar) {
        for (vif vifVar : this.a) {
            ((xke) vifVar).serverCallStarted(cVar);
        }
    }

    public <ReqT, RespT> ax2 serverFilterContext(ax2 ax2Var) {
        ax2 ax2VarFilterContext = (ax2) bqc.checkNotNull(ax2Var, "context");
        for (vif vifVar : this.a) {
            ax2VarFilterContext = ((xke) vifVar).filterContext(ax2VarFilterContext);
            bqc.checkNotNull(ax2VarFilterContext, "%s returns null context", vifVar);
        }
        return ax2VarFilterContext;
    }

    public void streamClosed(fhf fhfVar) {
        if (this.b.compareAndSet(false, true)) {
            for (vif vifVar : this.a) {
                vifVar.streamClosed(fhfVar);
            }
        }
    }
}
