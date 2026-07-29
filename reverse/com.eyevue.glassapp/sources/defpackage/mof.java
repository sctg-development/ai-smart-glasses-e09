package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes5.dex */
public interface mof {
    <T> void subscribe(Class<T> cls, Executor executor, tx4<? super T> tx4Var);

    <T> void subscribe(Class<T> cls, tx4<? super T> tx4Var);

    <T> void unsubscribe(Class<T> cls, tx4<? super T> tx4Var);
}
