package defpackage;

import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.MultiFactorInfo;
import com.google.firebase.auth.MultiFactorSession;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public abstract class tla {
    @kya
    public abstract Task<Void> enroll(@kya ula ulaVar, @l1b String str);

    @kya
    public abstract List<MultiFactorInfo> getEnrolledFactors();

    @kya
    public abstract Task<MultiFactorSession> getSession();

    @kya
    public abstract Task<Void> unenroll(@kya MultiFactorInfo multiFactorInfo);

    @kya
    public abstract Task<Void> unenroll(@kya String str);
}
