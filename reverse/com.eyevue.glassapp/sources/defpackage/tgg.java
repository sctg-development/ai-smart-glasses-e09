package defpackage;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public interface tgg {
    public static final int a = 0;
    public static final int b = 10000;

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    androidx.media3.common.a getFormat(int i);

    int getIndexInTrackGroup(int i);

    lgg getTrackGroup();

    int getType();

    int indexOf(int i);

    int indexOf(androidx.media3.common.a aVar);

    int length();
}
