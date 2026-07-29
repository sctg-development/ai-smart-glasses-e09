package defpackage;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes3.dex */
@p9f({"SMAP\nLocalLifecycleOwner.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocalLifecycleOwner.android.kt\nandroidx/lifecycle/compose/LocalLifecycleOwnerKt\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,66:1\n18987#2,2:67\n*S KotlinDebug\n*F\n+ 1 LocalLifecycleOwner.android.kt\nandroidx/lifecycle/compose/LocalLifecycleOwnerKt\n*L\n49#1:67,2\n*E\n"})
@fb8(name = "LocalLifecycleOwnerKt")
public final class g09 {

    @dza
    public static final uzc<js8> a;

    public static final class a extends ah8 implements dm6<js8> {
        public static final a a = new a();

        public a() {
            super(0);
        }

        @Override // defpackage.dm6
        @dza
        public final js8 invoke() {
            throw new IllegalStateException("CompositionLocal LocalLifecycleOwner not present");
        }
    }

    static {
        Object objM3125constructorimpl;
        uzc uzcVar;
        try {
            lpd.a aVar = lpd.b;
            ClassLoader classLoader = js8.class.getClassLoader();
            t08.checkNotNull(classLoader);
            Method method = classLoader.loadClass("androidx.compose.ui.platform.AndroidCompositionLocals_androidKt").getMethod("getLocalLifecycleOwner", null);
            Annotation[] annotations = method.getAnnotations();
            int length = annotations.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    Object objInvoke = method.invoke(null, null);
                    if (objInvoke instanceof uzc) {
                        uzcVar = (uzc) objInvoke;
                        break;
                    }
                } else if (!(annotations[i] instanceof qz3)) {
                    i++;
                }
                uzcVar = null;
                break;
            }
            objM3125constructorimpl = lpd.m3125constructorimpl(uzcVar);
        } catch (Throwable th) {
            lpd.a aVar2 = lpd.b;
            objM3125constructorimpl = lpd.m3125constructorimpl(opd.createFailure(th));
        }
        uzc<js8> uzcVarStaticCompositionLocalOf = (uzc) (lpd.m3131isFailureimpl(objM3125constructorimpl) ? null : objM3125constructorimpl);
        if (uzcVarStaticCompositionLocalOf == null) {
            uzcVarStaticCompositionLocalOf = vn2.staticCompositionLocalOf(a.a);
        }
        a = uzcVarStaticCompositionLocalOf;
    }

    @dza
    public static final uzc<js8> getLocalLifecycleOwner() {
        return a;
    }

    public static /* synthetic */ void getLocalLifecycleOwner$annotations() {
    }
}
