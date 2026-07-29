package defpackage;

import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class p15 extends hhc {

    @f4h
    public static final int i2 = 0;

    @f4h
    public static final int j2 = 1;

    @f4h
    public static final int k2 = 2;

    @f4h
    public static final int l2 = 3;

    @f4h
    public final int b2;

    @l1b
    @f4h
    public final String c2;

    @f4h
    public final int d2;

    @l1b
    @f4h
    public final androidx.media3.common.a e2;

    @f4h
    public final int f2;

    @l1b
    @f4h
    public final q8a.b g2;
    public final boolean h2;

    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @f4h
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    private p15(int i, Throwable th, int i3) {
        this(i, th, null, i3, null, -1, null, 4, null, false);
    }

    @f4h
    public static p15 createForRemote(String str) {
        return new p15(3, null, str, 1001, null, -1, null, 4, null, false);
    }

    @f4h
    @Deprecated
    public static p15 createForRenderer(Throwable th, String str, int i, @l1b androidx.media3.common.a aVar, int i3, boolean z, int i4) {
        return createForRenderer(th, str, i, aVar, i3, null, z, i4);
    }

    @f4h
    public static p15 createForSource(IOException iOException, int i) {
        return new p15(0, iOException, i);
    }

    @f4h
    @Deprecated
    public static p15 createForUnexpected(RuntimeException runtimeException) {
        return createForUnexpected(runtimeException, 1000);
    }

    private static String deriveMessage(int i, @l1b String str, @l1b String str2, int i3, @l1b androidx.media3.common.a aVar, int i4) {
        String str3;
        if (i == 0) {
            str3 = "Source error";
        } else if (i != 1) {
            str3 = i != 3 ? "Unexpected runtime error" : "Remote error";
        } else {
            str3 = str2 + " error, index=" + i3 + ", format=" + aVar + ", format_supported=" + x8h.getFormatSupportString(i4);
        }
        if (TextUtils.isEmpty(str)) {
            return str3;
        }
        return str3 + ": " + str;
    }

    @vv1
    public p15 a(@l1b q8a.b bVar) {
        return new p15((String) x8h.castNonNull(getMessage()), getCause(), this.a, this.b2, this.c2, this.d2, this.e2, this.f2, bVar, this.b, this.h2);
    }

    @Override // defpackage.hhc
    public boolean errorInfoEquals(@l1b hhc hhcVar) {
        if (!super.errorInfoEquals(hhcVar)) {
            return false;
        }
        p15 p15Var = (p15) x8h.castNonNull(hhcVar);
        return this.b2 == p15Var.b2 && Objects.equals(this.c2, p15Var.c2) && this.d2 == p15Var.d2 && Objects.equals(this.e2, p15Var.e2) && this.f2 == p15Var.f2 && Objects.equals(this.g2, p15Var.g2) && this.h2 == p15Var.h2;
    }

    @f4h
    public Exception getRendererException() {
        r80.checkState(this.b2 == 1);
        return (Exception) r80.checkNotNull(getCause());
    }

    @f4h
    public IOException getSourceException() {
        r80.checkState(this.b2 == 0);
        return (IOException) r80.checkNotNull(getCause());
    }

    @f4h
    public RuntimeException getUnexpectedException() {
        r80.checkState(this.b2 == 2);
        return (RuntimeException) r80.checkNotNull(getCause());
    }

    private p15(int i, @l1b Throwable th, @l1b String str, int i3, @l1b String str2, int i4, @l1b androidx.media3.common.a aVar, int i5, @l1b q8a.b bVar, boolean z) {
        this(deriveMessage(i, str, str2, i4, aVar, i5), th, i3, i, str2, i4, aVar, i5, bVar, SystemClock.elapsedRealtime(), z);
    }

    @f4h
    public static p15 createForRenderer(Throwable th, String str, int i, @l1b androidx.media3.common.a aVar, int i3, @l1b q8a.b bVar, boolean z, int i4) {
        return new p15(1, th, null, i4, str, i, aVar, aVar == null ? 4 : i3, bVar, z);
    }

    @f4h
    public static p15 createForUnexpected(RuntimeException runtimeException, int i) {
        return new p15(2, runtimeException, i);
    }

    private p15(String str, @l1b Throwable th, int i, int i3, @l1b String str2, int i4, @l1b androidx.media3.common.a aVar, int i5, @l1b q8a.b bVar, long j, boolean z) {
        super(str, th, i, Bundle.EMPTY, j);
        r80.checkArgument(!z || i3 == 1);
        r80.checkArgument(th != null || i3 == 3);
        this.b2 = i3;
        this.c2 = str2;
        this.d2 = i4;
        this.e2 = aVar;
        this.f2 = i5;
        this.g2 = bVar;
        this.h2 = z;
    }
}
