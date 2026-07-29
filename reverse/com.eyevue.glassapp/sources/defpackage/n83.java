package defpackage;

import com.google.android.gms.tasks.Task;

/* JADX INFO: loaded from: classes5.dex */
public abstract class n83<T> {
    public abstract Task<String> getToken();

    public abstract void invalidateToken();

    public abstract void removeChangeListener();

    public abstract void setChangeListener(rx8<T> rx8Var);
}
