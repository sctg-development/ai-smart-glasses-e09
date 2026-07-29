package retrofit2;

import androidx.core.app.NotificationCompat;
import com.google.firebase.analytics.FirebaseAnalytics;
import defpackage.cg8;
import defpackage.dza;
import defpackage.fb8;
import defpackage.g84;
import defpackage.jo7;
import defpackage.k1b;
import defpackage.ko1;
import defpackage.lpd;
import defpackage.mo1;
import defpackage.opd;
import defpackage.si3;
import defpackage.t08;
import defpackage.u1h;
import defpackage.uy2;
import defpackage.v08;
import defpackage.w08;
import defpackage.xy2;
import defpackage.zi3;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes7.dex */
@fb8(name = "KotlinExtensions")
public final class KotlinExtensions {

    /* JADX INFO: renamed from: retrofit2.KotlinExtensions$suspendAndThrow$1, reason: invalid class name */
    @si3(c = "retrofit2.KotlinExtensions", f = "KotlinExtensions.kt", i = {0}, l = {113}, m = "suspendAndThrow", n = {"$this$suspendAndThrow"}, s = {"L$0"})
    public static final class AnonymousClass1 extends xy2 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(uy2 uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return KotlinExtensions.suspendAndThrow(null, this);
        }
    }

    @k1b
    public static final <T> Object await(@dza Call<T> call, @dza uy2<? super T> uy2Var) {
        final mo1 mo1Var = new mo1(v08.intercepted(uy2Var), 1);
        mo1Var.invokeOnCancellation(new KotlinExtensions$await$$inlined$suspendCancellableCoroutine$lambda$1(call));
        call.enqueue(new Callback<T>() { // from class: retrofit2.KotlinExtensions$await$2$2
            @Override // retrofit2.Callback
            public void onFailure(@dza Call<T> call2, @dza Throwable th) {
                t08.checkParameterIsNotNull(call2, NotificationCompat.CATEGORY_CALL);
                t08.checkParameterIsNotNull(th, "t");
                ko1 ko1Var = mo1Var;
                lpd.a aVar = lpd.b;
                ko1Var.resumeWith(lpd.m3125constructorimpl(opd.createFailure(th)));
            }

            @Override // retrofit2.Callback
            public void onResponse(@dza Call<T> call2, @dza Response<T> response) {
                t08.checkParameterIsNotNull(call2, NotificationCompat.CATEGORY_CALL);
                t08.checkParameterIsNotNull(response, "response");
                if (!response.isSuccessful()) {
                    ko1 ko1Var = mo1Var;
                    HttpException httpException = new HttpException(response);
                    lpd.a aVar = lpd.b;
                    ko1Var.resumeWith(lpd.m3125constructorimpl(opd.createFailure(httpException)));
                    return;
                }
                T tBody = response.body();
                if (tBody != null) {
                    ko1 ko1Var2 = mo1Var;
                    lpd.a aVar2 = lpd.b;
                    ko1Var2.resumeWith(lpd.m3125constructorimpl(tBody));
                    return;
                }
                Object objTag = call2.request().tag(Invocation.class);
                if (objTag == null) {
                    t08.throwNpe();
                }
                t08.checkExpressionValueIsNotNull(objTag, "call.request().tag(Invocation::class.java)!!");
                Method method = ((Invocation) objTag).method();
                StringBuilder sb = new StringBuilder();
                sb.append("Response from ");
                t08.checkExpressionValueIsNotNull(method, FirebaseAnalytics.d.v);
                Class<?> declaringClass = method.getDeclaringClass();
                t08.checkExpressionValueIsNotNull(declaringClass, "method.declaringClass");
                sb.append(declaringClass.getName());
                sb.append(jo7.c);
                sb.append(method.getName());
                sb.append(" was null but response body type was declared as non-null");
                cg8 cg8Var = new cg8(sb.toString());
                ko1 ko1Var3 = mo1Var;
                lpd.a aVar3 = lpd.b;
                ko1Var3.resumeWith(lpd.m3125constructorimpl(opd.createFailure(cg8Var)));
            }
        });
        Object result = mo1Var.getResult();
        if (result == w08.getCOROUTINE_SUSPENDED()) {
            zi3.probeCoroutineSuspended(uy2Var);
        }
        return result;
    }

    @fb8(name = "awaitNullable")
    @k1b
    public static final <T> Object awaitNullable(@dza Call<T> call, @dza uy2<? super T> uy2Var) {
        final mo1 mo1Var = new mo1(v08.intercepted(uy2Var), 1);
        mo1Var.invokeOnCancellation(new KotlinExtensions$await$$inlined$suspendCancellableCoroutine$lambda$2(call));
        call.enqueue(new Callback<T>() { // from class: retrofit2.KotlinExtensions$await$4$2
            @Override // retrofit2.Callback
            public void onFailure(@dza Call<T> call2, @dza Throwable th) {
                t08.checkParameterIsNotNull(call2, NotificationCompat.CATEGORY_CALL);
                t08.checkParameterIsNotNull(th, "t");
                ko1 ko1Var = mo1Var;
                lpd.a aVar = lpd.b;
                ko1Var.resumeWith(lpd.m3125constructorimpl(opd.createFailure(th)));
            }

            @Override // retrofit2.Callback
            public void onResponse(@dza Call<T> call2, @dza Response<T> response) {
                t08.checkParameterIsNotNull(call2, NotificationCompat.CATEGORY_CALL);
                t08.checkParameterIsNotNull(response, "response");
                if (response.isSuccessful()) {
                    ko1 ko1Var = mo1Var;
                    T tBody = response.body();
                    lpd.a aVar = lpd.b;
                    ko1Var.resumeWith(lpd.m3125constructorimpl(tBody));
                    return;
                }
                ko1 ko1Var2 = mo1Var;
                HttpException httpException = new HttpException(response);
                lpd.a aVar2 = lpd.b;
                ko1Var2.resumeWith(lpd.m3125constructorimpl(opd.createFailure(httpException)));
            }
        });
        Object result = mo1Var.getResult();
        if (result == w08.getCOROUTINE_SUSPENDED()) {
            zi3.probeCoroutineSuspended(uy2Var);
        }
        return result;
    }

    @k1b
    public static final <T> Object awaitResponse(@dza Call<T> call, @dza uy2<? super Response<T>> uy2Var) {
        final mo1 mo1Var = new mo1(v08.intercepted(uy2Var), 1);
        mo1Var.invokeOnCancellation(new KotlinExtensions$awaitResponse$$inlined$suspendCancellableCoroutine$lambda$1(call));
        call.enqueue(new Callback<T>() { // from class: retrofit2.KotlinExtensions$awaitResponse$2$2
            @Override // retrofit2.Callback
            public void onFailure(@dza Call<T> call2, @dza Throwable th) {
                t08.checkParameterIsNotNull(call2, NotificationCompat.CATEGORY_CALL);
                t08.checkParameterIsNotNull(th, "t");
                ko1 ko1Var = mo1Var;
                lpd.a aVar = lpd.b;
                ko1Var.resumeWith(lpd.m3125constructorimpl(opd.createFailure(th)));
            }

            @Override // retrofit2.Callback
            public void onResponse(@dza Call<T> call2, @dza Response<T> response) {
                t08.checkParameterIsNotNull(call2, NotificationCompat.CATEGORY_CALL);
                t08.checkParameterIsNotNull(response, "response");
                ko1 ko1Var = mo1Var;
                lpd.a aVar = lpd.b;
                ko1Var.resumeWith(lpd.m3125constructorimpl(response));
            }
        });
        Object result = mo1Var.getResult();
        if (result == w08.getCOROUTINE_SUSPENDED()) {
            zi3.probeCoroutineSuspended(uy2Var);
        }
        return result;
    }

    public static final /* synthetic */ <T> T create(@dza Retrofit retrofit) {
        t08.checkParameterIsNotNull(retrofit, "$this$create");
        t08.reifiedOperationMarker(4, "T");
        return (T) retrofit.create(Object.class);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @k1b
    public static final Object suspendAndThrow(@dza final Exception exc, @dza uy2<?> uy2Var) {
        final AnonymousClass1 anonymousClass1;
        if (uy2Var instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) uy2Var;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(uy2Var);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(uy2Var);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            opd.throwOnFailure(obj);
            anonymousClass1.L$0 = exc;
            anonymousClass1.label = 1;
            g84.getDefault().mo4859dispatch(anonymousClass1.getContext(), new Runnable() { // from class: retrofit2.KotlinExtensions$suspendAndThrow$$inlined$suspendCoroutineUninterceptedOrReturn$lambda$1
                @Override // java.lang.Runnable
                public final void run() {
                    uy2 uy2VarIntercepted = v08.intercepted(anonymousClass1);
                    Exception exc2 = exc;
                    lpd.a aVar = lpd.b;
                    uy2VarIntercepted.resumeWith(lpd.m3125constructorimpl(opd.createFailure(exc2)));
                }
            });
            Object coroutine_suspended2 = w08.getCOROUTINE_SUSPENDED();
            if (coroutine_suspended2 == w08.getCOROUTINE_SUSPENDED()) {
                zi3.probeCoroutineSuspended(anonymousClass1);
            }
            if (coroutine_suspended2 == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            opd.throwOnFailure(obj);
        }
        return u1h.a;
    }
}
