package defpackage;

import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
public class ym extends jvd {
    public final boolean b;

    public ym(boolean z) {
        this.b = z;
    }

    public gz c() {
        return new gz(this);
    }

    public ef7 d() {
        return new ef7();
    }

    public h58 e() {
        return new h58();
    }

    public j58 f() {
        return new j58();
    }

    public jvd g() {
        return this.b ? new kqf() : new a1b();
    }

    @Override // defpackage.jvd
    public ivd runnerForClass(Class<?> cls) throws Throwable {
        Iterator it = Arrays.asList(d(), c(), g(), e(), f()).iterator();
        while (it.hasNext()) {
            ivd ivdVarSafeRunnerForClass = ((jvd) it.next()).safeRunnerForClass(cls);
            if (ivdVarSafeRunnerForClass != null) {
                return ivdVarSafeRunnerForClass;
            }
        }
        return null;
    }
}
