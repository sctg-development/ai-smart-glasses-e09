package defpackage;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes.dex */
@Target({ElementType.METHOD})
@oxf(allowedTargets = {oz.FUNCTION, oz.PROPERTY_GETTER, oz.PROPERTY_SETTER})
@qz3(message = "Replaced by the androidx.resourceinpsection package.")
@Retention(RetentionPolicy.SOURCE)
@aqd(mz.SOURCE)
public @interface hs7 {

    @Target({ElementType.TYPE, ElementType.ANNOTATION_TYPE})
    @oxf(allowedTargets = {oz.ANNOTATION_CLASS, oz.CLASS})
    @Retention(RetentionPolicy.SOURCE)
    @aqd(mz.SOURCE)
    public @interface a {
        String name();

        int value();
    }

    @Target({ElementType.TYPE, ElementType.ANNOTATION_TYPE})
    @oxf(allowedTargets = {oz.ANNOTATION_CLASS, oz.CLASS})
    @Retention(RetentionPolicy.SOURCE)
    @aqd(mz.SOURCE)
    public @interface b {
        int mask() default 0;

        String name();

        int target();
    }

    public enum c {
        NONE,
        INFERRED,
        INT_ENUM,
        INT_FLAG,
        COLOR,
        GRAVITY,
        RESOURCE_ID;

        public static final /* synthetic */ qv4 F = sv4.enumEntries(values());

        @dza
        public static qv4<c> getEntries() {
            return F;
        }
    }

    int attributeId() default 0;

    a[] enumMapping() default {};

    b[] flagMapping() default {};

    boolean hasAttributeId() default true;

    String name() default "";

    c valueType() default c.INFERRED;
}
