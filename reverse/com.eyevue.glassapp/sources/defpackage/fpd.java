package defpackage;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes.dex */
@Target({ElementType.ANNOTATION_TYPE, ElementType.TYPE, ElementType.METHOD, ElementType.CONSTRUCTOR, ElementType.FIELD, ElementType.PACKAGE})
@oxf(allowedTargets = {oz.ANNOTATION_CLASS, oz.CLASS, oz.FUNCTION, oz.PROPERTY_GETTER, oz.PROPERTY_SETTER, oz.CONSTRUCTOR, oz.FIELD, oz.FILE})
@tna
@Documented
@Retention(RetentionPolicy.CLASS)
@aqd(mz.BINARY)
public @interface fpd {

    public enum a {
        LIBRARY,
        LIBRARY_GROUP,
        LIBRARY_GROUP_PREFIX,
        GROUP_ID,
        TESTS,
        SUBCLASSES;

        public static final /* synthetic */ qv4 C = sv4.enumEntries(values());

        @dza
        public static qv4<a> getEntries() {
            return C;
        }
    }

    a[] value();
}
