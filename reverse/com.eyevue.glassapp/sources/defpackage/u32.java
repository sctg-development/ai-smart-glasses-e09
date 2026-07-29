package defpackage;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class u32 {
    public static final String A = "nor";
    public static final String B = "nrr";
    public static final int C = 0;
    public static final int D = 1;
    public static final int e = 64;
    public static final String f = "CMCD-Object";
    public static final String g = "CMCD-Request";
    public static final String h = "CMCD-Session";
    public static final String i = "CMCD-Status";
    public static final String j = "CMCD";
    public static final String k = "br";
    public static final String l = "bl";
    public static final String m = "cid";
    public static final String n = "sid";
    public static final String o = "rtp";
    public static final String p = "sf";
    public static final String q = "st";
    public static final String r = "v";
    public static final String s = "tb";
    public static final String t = "d";
    public static final String u = "mtp";
    public static final String v = "ot";
    public static final String w = "bs";
    public static final String x = "dl";
    public static final String y = "pr";
    public static final String z = "su";

    @l1b
    public final String a;

    @l1b
    public final String b;
    public final e c;
    public final int d;

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    public interface c {
        public static final c a = new c() { // from class: v32
            @Override // u32.c
            public final u32 createCmcdConfiguration(h1a h1aVar) {
                return u32.c.lambda$static$0(h1aVar);
            }
        };

        public class a implements e {
        }

        /* JADX INFO: Access modifiers changed from: private */
        static /* synthetic */ u32 lambda$static$0(h1a h1aVar) {
            String string = UUID.randomUUID().toString();
            String str = h1aVar.a;
            if (str == null) {
                str = "";
            }
            return new u32(string, str, new a());
        }

        @l1b
        u32 createCmcdConfiguration(h1a h1aVar);
    }

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface d {
    }

    public interface e {
        default sk7<String, String> getCustomData() {
            return sk7.of();
        }

        default int getRequestedMaximumThroughputKbps(int i) {
            return ij1.f;
        }

        default boolean isKeyAllowed(String str) {
            return true;
        }
    }

    public u32(@l1b String str, @l1b String str2, e eVar) {
        this(str, str2, eVar, 0);
    }

    public boolean isBitrateLoggingAllowed() {
        return this.c.isKeyAllowed("br");
    }

    public boolean isBufferLengthLoggingAllowed() {
        return this.c.isKeyAllowed(l);
    }

    public boolean isBufferStarvationLoggingAllowed() {
        return this.c.isKeyAllowed(w);
    }

    public boolean isContentIdLoggingAllowed() {
        return this.c.isKeyAllowed(m);
    }

    public boolean isDeadlineLoggingAllowed() {
        return this.c.isKeyAllowed(x);
    }

    public boolean isMaximumRequestThroughputLoggingAllowed() {
        return this.c.isKeyAllowed(o);
    }

    public boolean isMeasuredThroughputLoggingAllowed() {
        return this.c.isKeyAllowed(u);
    }

    public boolean isNextObjectRequestLoggingAllowed() {
        return this.c.isKeyAllowed(A);
    }

    public boolean isNextRangeRequestLoggingAllowed() {
        return this.c.isKeyAllowed(B);
    }

    public boolean isObjectDurationLoggingAllowed() {
        return this.c.isKeyAllowed("d");
    }

    public boolean isObjectTypeLoggingAllowed() {
        return this.c.isKeyAllowed(v);
    }

    public boolean isPlaybackRateLoggingAllowed() {
        return this.c.isKeyAllowed(y);
    }

    public boolean isSessionIdLoggingAllowed() {
        return this.c.isKeyAllowed(n);
    }

    public boolean isStartupLoggingAllowed() {
        return this.c.isKeyAllowed(z);
    }

    public boolean isStreamTypeLoggingAllowed() {
        return this.c.isKeyAllowed(q);
    }

    public boolean isStreamingFormatLoggingAllowed() {
        return this.c.isKeyAllowed(p);
    }

    public boolean isTopBitrateLoggingAllowed() {
        return this.c.isKeyAllowed("tb");
    }

    public u32(@l1b String str, @l1b String str2, e eVar, int i2) {
        boolean z2 = true;
        r80.checkArgument(str == null || str.length() <= 64);
        if (str2 != null && str2.length() > 64) {
            z2 = false;
        }
        r80.checkArgument(z2);
        r80.checkNotNull(eVar);
        this.a = str;
        this.b = str2;
        this.c = eVar;
        this.d = i2;
    }
}
