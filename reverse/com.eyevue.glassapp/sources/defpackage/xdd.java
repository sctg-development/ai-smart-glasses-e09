package defpackage;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes7.dex */
public abstract class xdd {
    public abstract Object a() throws Throwable;

    public Object run() throws Throwable {
        try {
            return a();
        } catch (InvocationTargetException e) {
            throw e.getTargetException();
        }
    }
}
