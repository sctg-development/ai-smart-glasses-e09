package defpackage;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes6.dex */
@Target({ElementType.METHOD})
@Retention(RetentionPolicy.CLASS)
public @interface aud {
    String fullMethodName();

    hea.d methodType();

    Class<?> requestType();

    Class<?> responseType();
}
