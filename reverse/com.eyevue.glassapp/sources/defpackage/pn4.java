package defpackage;

import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public interface pn4 {
    public static final int a = 0;
    public static final int b = 1;
    public static final int c = 2;
    public static final int d = 3;
    public static final int e = 4;
    public static final int f = 5;

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    void binaryElement(int i, int i2, q85 q85Var) throws IOException;

    void endMasterElement(int i) throws b1c;

    void floatElement(int i, double d2) throws b1c;

    int getElementType(int i);

    void integerElement(int i, long j) throws b1c;

    boolean isLevel1Element(int i);

    void startMasterElement(int i, long j, long j2) throws b1c;

    void stringElement(int i, String str) throws b1c;
}
