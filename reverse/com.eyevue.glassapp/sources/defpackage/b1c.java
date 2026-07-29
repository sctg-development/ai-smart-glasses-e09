package defpackage;

import com.blankj.utilcode.util.f;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public class b1c extends IOException {
    public final boolean a;
    public final int b;

    public b1c(@l1b String str, @l1b Throwable th, boolean z, int i) {
        super(str, th);
        this.a = z;
        this.b = i;
    }

    public static b1c createForMalformedContainer(@l1b String str, @l1b Throwable th) {
        return new b1c(str, th, true, 1);
    }

    public static b1c createForMalformedDataOfUnknownType(@l1b String str, @l1b Throwable th) {
        return new b1c(str, th, true, 0);
    }

    public static b1c createForMalformedManifest(@l1b String str, @l1b Throwable th) {
        return new b1c(str, th, true, 4);
    }

    public static b1c createForManifestWithUnsupportedFeature(@l1b String str, @l1b Throwable th) {
        return new b1c(str, th, false, 4);
    }

    public static b1c createForUnsupportedContainerFeature(@l1b String str) {
        return new b1c(str, null, false, 1);
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String str;
        String message = super.getMessage();
        StringBuilder sb = new StringBuilder();
        if (message != null) {
            str = message + f.z;
        } else {
            str = "";
        }
        sb.append(str);
        sb.append("{contentIsMalformed=");
        sb.append(this.a);
        sb.append(", dataType=");
        sb.append(this.b);
        sb.append(qqh.e);
        return sb.toString();
    }
}
