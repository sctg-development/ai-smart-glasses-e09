package defpackage;

import com.google.auto.value.AutoValue;
import java.io.File;

/* JADX INFO: loaded from: classes5.dex */
@AutoValue
public abstract class k43 {
    @kya
    public static k43 create(t33 t33Var, String str, File file) {
        return new yh0(t33Var, str, file);
    }

    public abstract t33 getReport();

    public abstract File getReportFile();

    public abstract String getSessionId();
}
