package com.google.android.recaptcha.internal;

import defpackage.dza;
import defpackage.k1b;
import defpackage.t08;
import defpackage.u1h;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes4.dex */
public abstract class zzfx implements InvocationHandler {

    @k1b
    private final Object zza;

    public zzfx(@k1b Object obj) {
        this.zza = obj;
    }

    @Override // java.lang.reflect.InvocationHandler
    @dza
    public final Object invoke(@dza Object obj, @dza Method method, @k1b Object[] objArr) {
        Object obj2;
        if (t08.areEqual(method.getName(), "toString") && method.getParameterTypes().length == 0) {
            return "Proxy@".concat(String.valueOf(Integer.toHexString(obj.hashCode())));
        }
        if (t08.areEqual(method.getName(), "hashCode") && method.getParameterTypes().length == 0) {
            return Integer.valueOf(System.identityHashCode(obj));
        }
        if (t08.areEqual(method.getName(), "equals") && method.getParameterTypes().length != 0) {
            boolean z = false;
            if (objArr != null && objArr.length != 0) {
                Object obj3 = objArr[0];
                if ((obj3 != null ? obj3.hashCode() : 0) == obj.hashCode()) {
                    z = true;
                }
            }
            return Boolean.valueOf(z);
        }
        if (!zza(obj, method, objArr)) {
            return u1h.a;
        }
        if ((this.zza == null && t08.areEqual(method.getReturnType(), Void.TYPE)) || ((obj2 = this.zza) != null && t08.areEqual(zzkm.zza(obj2.getClass()), zzkm.zza(method.getReturnType())))) {
            Object obj4 = this.zza;
            return obj4 == null ? u1h.a : obj4;
        }
        throw new IllegalArgumentException(this.zza + " cannot be returned from method with return type " + method.getReturnType());
    }

    public abstract boolean zza(@dza Object obj, @dza Method method, @k1b Object[] objArr);
}
