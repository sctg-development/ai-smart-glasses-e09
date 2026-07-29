package defpackage;

import com.google.android.gms.tasks.Task;

/* JADX INFO: loaded from: classes5.dex */
public interface nz7 {
    void addAppCheckTokenListener(@kya t10 t10Var);

    @kya
    Task<u10> getToken(boolean z);

    void removeAppCheckTokenListener(@kya t10 t10Var);
}
