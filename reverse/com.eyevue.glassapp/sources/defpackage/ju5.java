package defpackage;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes7.dex */
@Target({ElementType.PARAMETER, ElementType.METHOD})
@Retention(RetentionPolicy.CLASS)
public @interface ju5 {
    public static final String A = "The method argument (if parameter was annotated) or this container (if instance method was annotated)";
    public static final String B = "this";
    public static final String C = "This container (if the parameter was annotated) or the return value (if instance method was annotated)";
    public static final String D = "The return value of this method";
    public static final String E = "this";

    String source() default "The method argument (if parameter was annotated) or this container (if instance method was annotated)";

    boolean sourceIsContainer() default false;

    String target() default "This container (if the parameter was annotated) or the return value (if instance method was annotated)";

    boolean targetIsContainer() default false;
}
