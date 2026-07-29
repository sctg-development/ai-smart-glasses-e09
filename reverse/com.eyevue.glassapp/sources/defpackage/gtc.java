package defpackage;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes.dex */
@Retention(RetentionPolicy.RUNTIME)
public @interface gtc {
    int limit() default Integer.MAX_VALUE;

    Class<? extends htc<?>> provider();
}
