package defpackage;

import android.os.UserHandle;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class i7h {

    @l1b
    public static Method a;

    @l1b
    public static Constructor<UserHandle> b;

    @smd(24)
    public static class a {
        private a() {
        }

        @kya
        public static UserHandle a(int i) {
            return UserHandle.getUserHandleForUid(i);
        }
    }

    private i7h() {
    }

    private static Method getGetUserIdMethod() throws NoSuchMethodException {
        if (a == null) {
            Method declaredMethod = UserHandle.class.getDeclaredMethod("getUserId", Integer.TYPE);
            a = declaredMethod;
            declaredMethod.setAccessible(true);
        }
        return a;
    }

    private static Constructor<UserHandle> getUserHandleConstructor() throws NoSuchMethodException {
        if (b == null) {
            Constructor<UserHandle> declaredConstructor = UserHandle.class.getDeclaredConstructor(Integer.TYPE);
            b = declaredConstructor;
            declaredConstructor.setAccessible(true);
        }
        return b;
    }

    @kya
    public static UserHandle getUserHandleForUid(int i) {
        return a.a(i);
    }
}
