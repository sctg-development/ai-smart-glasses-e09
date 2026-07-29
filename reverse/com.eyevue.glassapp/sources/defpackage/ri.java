package defpackage;

import java.lang.instrument.ClassFileTransformer;
import java.lang.instrument.Instrumentation;
import java.security.ProtectionDomain;
import sun.misc.Signal;
import sun.misc.SignalHandler;

/* JADX INFO: loaded from: classes7.dex */
@cf7
@nrf({"all"})
public final class ri {

    @dza
    public static final ri a = new ri();
    public static final boolean b;

    public static final class a implements ClassFileTransformer {

        @dza
        public static final a a = new a();

        private a() {
        }

        @k1b
        public byte[] transform(@k1b ClassLoader classLoader, @dza String str, @k1b Class<?> cls, @dza ProtectionDomain protectionDomain, @k1b byte[] bArr) {
            if (classLoader == null || !t08.areEqual(str, "kotlin/coroutines/jvm/internal/DebugProbesKt")) {
                return null;
            }
            pi.a.setInstalledStatically$kotlinx_coroutines_core(true);
            return ti1.readBytes(classLoader.getResourceAsStream("DebugProbesKt.bin"));
        }
    }

    static {
        Object objM3125constructorimpl;
        try {
            lpd.a aVar = lpd.b;
            String property = System.getProperty("kotlinx.coroutines.debug.enable.creation.stack.trace");
            objM3125constructorimpl = lpd.m3125constructorimpl(property != null ? Boolean.valueOf(Boolean.parseBoolean(property)) : null);
        } catch (Throwable th) {
            lpd.a aVar2 = lpd.b;
            objM3125constructorimpl = lpd.m3125constructorimpl(opd.createFailure(th));
        }
        Boolean bool = (Boolean) (lpd.m3131isFailureimpl(objM3125constructorimpl) ? null : objM3125constructorimpl);
        b = bool != null ? bool.booleanValue() : wi3.a.getEnableCreationStackTraces$kotlinx_coroutines_core();
    }

    private ri() {
    }

    private final void installSignalHandler() {
        try {
            Signal.handle(new Signal("TRAP"), new SignalHandler() { // from class: qi
                public final void a(Signal signal) {
                    ri.installSignalHandler$lambda$1(signal);
                }
            });
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void installSignalHandler$lambda$1(Signal signal) {
        wi3 wi3Var = wi3.a;
        if (wi3Var.isInstalled$kotlinx_coroutines_debug()) {
            wi3Var.dumpCoroutines(System.out);
        } else {
            System.out.println((Object) "Cannot perform coroutines dump, debug probes are disabled");
        }
    }

    @lb8
    public static final void premain(@k1b String str, @dza Instrumentation instrumentation) {
        pi.a.setInstalledStatically$kotlinx_coroutines_core(true);
        instrumentation.addTransformer(a.a);
        wi3 wi3Var = wi3.a;
        wi3Var.setEnableCreationStackTraces$kotlinx_coroutines_core(b);
        wi3Var.install$kotlinx_coroutines_core();
        a.installSignalHandler();
    }
}
