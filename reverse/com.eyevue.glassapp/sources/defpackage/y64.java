package defpackage;

import java.lang.management.ManagementFactory;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class y64 implements e0g {
    public final e0g a;
    public final boolean b;

    public y64(e0g e0gVar) {
        this(e0gVar, ManagementFactory.getRuntimeMXBean().getInputArguments());
    }

    private static boolean isDebugging(List<String> list) {
        for (String str : list) {
            if ("-Xdebug".equals(str) || str.startsWith("-agentlib:jdwp")) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.e0g
    public yff apply(yff yffVar, j04 j04Var) {
        return this.b ? yffVar : this.a.apply(yffVar, j04Var);
    }

    public y64(e0g e0gVar, List<String> list) {
        this.a = e0gVar;
        this.b = isDebugging(list);
    }

    public boolean isDebugging() {
        return this.b;
    }
}
