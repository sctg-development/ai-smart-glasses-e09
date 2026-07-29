package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class tpd extends IOException {
    public final spd a;

    public tpd(spd spdVar) {
        super("Resume failed because of " + spdVar);
        this.a = spdVar;
    }

    public spd getResumeFailedCause() {
        return this.a;
    }
}
