package defpackage;

import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public interface p85 {
    public static final int a = 0;
    public static final int b = 1;
    public static final int c = -1;

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    default List<y7f> getSniffFailureDetails() {
        return qk7.of();
    }

    @xse
    default p85 getUnderlyingImplementation() {
        return this;
    }

    void init(r85 r85Var);

    int read(q85 q85Var, jnc jncVar) throws IOException;

    void release();

    void seek(long j, long j2);

    boolean sniff(q85 q85Var) throws IOException;
}
