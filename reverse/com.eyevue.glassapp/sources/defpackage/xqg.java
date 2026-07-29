package defpackage;

import android.content.Context;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes4.dex */
@p3f
public class xqg implements sqg {
    public static volatile yqg e;
    public final t22 a;
    public final t22 b;
    public final b6e c;
    public final w5h d;

    @ip7
    public xqg(@joh t22 t22Var, @dia t22 t22Var2, b6e b6eVar, w5h w5hVar, zwh zwhVar) {
        this.a = t22Var;
        this.b = t22Var2;
        this.c = b6eVar;
        this.d = w5hVar;
        zwhVar.ensureContextsScheduled();
    }

    @fpd({fpd.a.TESTS})
    @mkh
    public static void a(yqg yqgVar, Callable<Void> callable) throws Throwable {
        yqg yqgVar2;
        synchronized (xqg.class) {
            yqgVar2 = e;
            e = yqgVar;
        }
        try {
            callable.call();
            synchronized (xqg.class) {
                e = yqgVar2;
            }
        } catch (Throwable th) {
            synchronized (xqg.class) {
                e = yqgVar2;
                throw th;
            }
        }
    }

    private ux4 convert(rfe rfeVar) {
        ux4.a code = ux4.builder().setEventMillis(this.a.getTime()).setUptimeMillis(this.b.getTime()).setTransportName(rfeVar.getTransportName()).setEncodedPayload(new ct4(rfeVar.getEncoding(), rfeVar.getPayload())).setCode(rfeVar.a().getCode());
        if (rfeVar.a().getProductData() != null && rfeVar.a().getProductData().getProductId() != null) {
            code.setProductId(rfeVar.a().getProductData().getProductId());
        }
        if (rfeVar.a().getEventContext() != null) {
            ox4 eventContext = rfeVar.a().getEventContext();
            if (eventContext.getPseudonymousId() != null) {
                code.setPseudonymousId(eventContext.getPseudonymousId());
            }
            if (eventContext.getExperimentIdsClear() != null) {
                code.setExperimentIdsClear(eventContext.getExperimentIdsClear());
            }
            if (eventContext.getExperimentIdsEncrypted() != null) {
                code.setExperimentIdsEncrypted(eventContext.getExperimentIdsEncrypted());
            }
        }
        return code.build();
    }

    public static xqg getInstance() {
        yqg yqgVar = e;
        if (yqgVar != null) {
            return yqgVar.b();
        }
        throw new IllegalStateException("Not initialized!");
    }

    private static Set<it4> getSupportedEncodings(w04 w04Var) {
        return w04Var instanceof at4 ? Collections.unmodifiableSet(((at4) w04Var).getSupportedEncodings()) : Collections.singleton(it4.of("proto"));
    }

    public static void initialize(Context context) {
        if (e == null) {
            synchronized (xqg.class) {
                try {
                    if (e == null) {
                        e = fe3.builder().setApplicationContext(context).build();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public w5h getUploader() {
        return this.d;
    }

    @Deprecated
    public nqg newFactory(String str) {
        return new oqg(getSupportedEncodings(null), mqg.builder().setBackendName(str).build(), this);
    }

    @Override // defpackage.sqg
    public void send(rfe rfeVar, arg argVar) {
        this.c.schedule(rfeVar.getTransportContext().withPriority(rfeVar.a().getPriority()), convert(rfeVar), argVar);
    }

    public nqg newFactory(w04 w04Var) {
        return new oqg(getSupportedEncodings(w04Var), mqg.builder().setBackendName(w04Var.getName()).setExtras(w04Var.getExtras()).build(), this);
    }
}
