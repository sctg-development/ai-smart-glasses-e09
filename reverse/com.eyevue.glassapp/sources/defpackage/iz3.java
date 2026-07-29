package defpackage;

import com.google.android.gms.fido.fido2.api.common.DevicePublicKeyStringDef;
import im.zego.zegoexpress.ZegoExpressErrorCode;

/* JADX INFO: loaded from: classes5.dex */
public final class iz3 {
    public final f2d<?> a;
    public final int b;
    public final int c;

    private iz3(Class<?> cls, int i, int i2) {
        this((f2d<?>) f2d.unqualified(cls), i, i2);
    }

    public static iz3 deferred(Class<?> cls) {
        return new iz3(cls, 0, 2);
    }

    private static String describeInjection(int i) {
        if (i == 0) {
            return DevicePublicKeyStringDef.DIRECT;
        }
        if (i == 1) {
            return "provider";
        }
        if (i == 2) {
            return "deferred";
        }
        throw new AssertionError("Unsupported injection: " + i);
    }

    @Deprecated
    public static iz3 optional(Class<?> cls) {
        return new iz3(cls, 0, 0);
    }

    public static iz3 optionalProvider(Class<?> cls) {
        return new iz3(cls, 0, 1);
    }

    public static iz3 required(Class<?> cls) {
        return new iz3(cls, 1, 0);
    }

    public static iz3 requiredProvider(Class<?> cls) {
        return new iz3(cls, 1, 1);
    }

    public static iz3 setOf(Class<?> cls) {
        return new iz3(cls, 2, 0);
    }

    public static iz3 setOfProvider(Class<?> cls) {
        return new iz3(cls, 2, 1);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof iz3)) {
            return false;
        }
        iz3 iz3Var = (iz3) obj;
        return this.a.equals(iz3Var.a) && this.b == iz3Var.b && this.c == iz3Var.c;
    }

    public f2d<?> getInterface() {
        return this.a;
    }

    public int hashCode() {
        return ((((this.a.hashCode() ^ ZegoExpressErrorCode.CommonEngineNotStarted) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ this.b) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ this.c;
    }

    public boolean isDeferred() {
        return this.c == 2;
    }

    public boolean isDirectInjection() {
        return this.c == 0;
    }

    public boolean isRequired() {
        return this.b == 1;
    }

    public boolean isSet() {
        return this.b == 2;
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Dependency{anInterface=");
        sb.append(this.a);
        sb.append(", type=");
        int i = this.b;
        if (i == 1) {
            str = "required";
        } else {
            str = i == 0 ? "optional" : "set";
        }
        sb.append(str);
        sb.append(", injection=");
        sb.append(describeInjection(this.c));
        sb.append(qqh.e);
        return sb.toString();
    }

    private iz3(f2d<?> f2dVar, int i, int i2) {
        this.a = (f2d) cqc.checkNotNull(f2dVar, "Null dependency anInterface.");
        this.b = i;
        this.c = i2;
    }

    public static iz3 deferred(f2d<?> f2dVar) {
        return new iz3(f2dVar, 0, 2);
    }

    public static iz3 optionalProvider(f2d<?> f2dVar) {
        return new iz3(f2dVar, 0, 1);
    }

    public static iz3 required(f2d<?> f2dVar) {
        return new iz3(f2dVar, 1, 0);
    }

    public static iz3 requiredProvider(f2d<?> f2dVar) {
        return new iz3(f2dVar, 1, 1);
    }

    public static iz3 setOf(f2d<?> f2dVar) {
        return new iz3(f2dVar, 2, 0);
    }

    public static iz3 setOfProvider(f2d<?> f2dVar) {
        return new iz3(f2dVar, 2, 1);
    }
}
