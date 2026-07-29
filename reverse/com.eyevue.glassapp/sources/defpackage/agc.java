package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import java.util.regex.MatchResult;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nPlatformImplementations.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlatformImplementations.kt\nkotlin/internal/PlatformImplementations\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,79:1\n1#2:80\n*E\n"})
public class agc {

    @p9f({"SMAP\nPlatformImplementations.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlatformImplementations.kt\nkotlin/internal/PlatformImplementations$ReflectThrowable\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,79:1\n1#2:80\n*E\n"})
    public static final class a {

        @dza
        public static final a a = new a();

        @cb8
        @k1b
        public static final Method b;

        @cb8
        @k1b
        public static final Method c;

        static {
            Method method;
            Method method2;
            Method[] methods = Throwable.class.getMethods();
            t08.checkNotNull(methods);
            int length = methods.length;
            int i = 0;
            while (true) {
                method = null;
                if (i >= length) {
                    method2 = null;
                    break;
                }
                method2 = methods[i];
                if (t08.areEqual(method2.getName(), "addSuppressed")) {
                    Class<?>[] parameterTypes = method2.getParameterTypes();
                    t08.checkNotNullExpressionValue(parameterTypes, "getParameterTypes(...)");
                    if (t08.areEqual(a80.singleOrNull(parameterTypes), Throwable.class)) {
                        break;
                    }
                }
                i++;
            }
            b = method2;
            for (Method method3 : methods) {
                if (t08.areEqual(method3.getName(), "getSuppressed")) {
                    method = method3;
                    break;
                }
            }
            c = method;
        }

        private a() {
        }
    }

    public void addSuppressed(@dza Throwable th, @dza Throwable th2) throws IllegalAccessException, InvocationTargetException {
        t08.checkNotNullParameter(th, "cause");
        t08.checkNotNullParameter(th2, "exception");
        Method method = a.b;
        if (method != null) {
            method.invoke(th, th2);
        }
    }

    @dza
    public j6d defaultPlatformRandom() {
        return new ke5();
    }

    @k1b
    public ji9 getMatchResultNamedGroup(@dza MatchResult matchResult, @dza String str) {
        t08.checkNotNullParameter(matchResult, "matchResult");
        t08.checkNotNullParameter(str, "name");
        throw new UnsupportedOperationException("Retrieving groups by name is not supported on this platform.");
    }

    @dza
    public List<Throwable> getSuppressed(@dza Throwable th) {
        Object objInvoke;
        List<Throwable> listAsList;
        t08.checkNotNullParameter(th, "exception");
        Method method = a.c;
        return (method == null || (objInvoke = method.invoke(th, null)) == null || (listAsList = q70.asList((Throwable[]) objInvoke)) == null) ? t82.emptyList() : listAsList;
    }
}
