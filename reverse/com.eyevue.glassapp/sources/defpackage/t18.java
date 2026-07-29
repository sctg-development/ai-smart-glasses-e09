package defpackage;

import java.lang.annotation.ElementType;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes3.dex */
@Target({ElementType.METHOD, ElementType.ANNOTATION_TYPE})
public @interface t18 {
    String attribute();

    String event() default "";
}
