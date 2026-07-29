package defpackage;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.EnumMap;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import okio.Buffer;
import okio.ByteString;

/* JADX INFO: loaded from: classes6.dex */
public class gjb {
    public static final int c = 64;
    public final Logger a;
    public final Level b;

    public enum a {
        INBOUND,
        OUTBOUND
    }

    public enum b {
        HEADER_TABLE_SIZE(1),
        ENABLE_PUSH(2),
        MAX_CONCURRENT_STREAMS(4),
        MAX_FRAME_SIZE(5),
        MAX_HEADER_LIST_SIZE(6),
        INITIAL_WINDOW_SIZE(7);

        public final int a;

        b(int i) {
            this.a = i;
        }

        public int getBit() {
            return this.a;
        }
    }

    public gjb(Level level, Class<?> cls) {
        this(level, Logger.getLogger(cls.getName()));
    }

    private boolean isEnabled() {
        return this.a.isLoggable(this.b);
    }

    private static String toString(aoe aoeVar) {
        EnumMap enumMap = new EnumMap(b.class);
        for (b bVar : b.values()) {
            if (aoeVar.isSet(bVar.getBit())) {
                enumMap.put(bVar, Integer.valueOf(aoeVar.get(bVar.getBit())));
            }
        }
        return enumMap.toString();
    }

    public void a(a aVar, int i, Buffer buffer, int i2, boolean z) {
        if (isEnabled()) {
            this.a.log(this.b, aVar + " DATA: streamId=" + i + " endStream=" + z + " length=" + i2 + " bytes=" + toString(buffer));
        }
    }

    public void b(a aVar, int i, rw4 rw4Var, ByteString byteString) {
        if (isEnabled()) {
            this.a.log(this.b, aVar + " GO_AWAY: lastStreamId=" + i + " errorCode=" + rw4Var + " length=" + byteString.size() + " bytes=" + toString(new Buffer().write(byteString)));
        }
    }

    public void c(a aVar, int i, List<w57> list, boolean z) {
        if (isEnabled()) {
            this.a.log(this.b, aVar + " HEADERS: streamId=" + i + " headers=" + list + " endStream=" + z);
        }
    }

    public void d(a aVar, long j) {
        if (isEnabled()) {
            this.a.log(this.b, aVar + " PING: ack=false bytes=" + j);
        }
    }

    public void e(a aVar, long j) {
        if (isEnabled()) {
            this.a.log(this.b, aVar + " PING: ack=true bytes=" + j);
        }
    }

    public void f(a aVar, int i, int i2, List<w57> list) {
        if (isEnabled()) {
            this.a.log(this.b, aVar + " PUSH_PROMISE: streamId=" + i + " promisedStreamId=" + i2 + " headers=" + list);
        }
    }

    public void g(a aVar, int i, rw4 rw4Var) {
        if (isEnabled()) {
            this.a.log(this.b, aVar + " RST_STREAM: streamId=" + i + " errorCode=" + rw4Var);
        }
    }

    public void h(a aVar, aoe aoeVar) {
        if (isEnabled()) {
            this.a.log(this.b, aVar + " SETTINGS: ack=false settings=" + toString(aoeVar));
        }
    }

    public void i(a aVar) {
        if (isEnabled()) {
            this.a.log(this.b, aVar + " SETTINGS: ack=true");
        }
    }

    public void j(a aVar, int i, long j) {
        if (isEnabled()) {
            this.a.log(this.b, aVar + " WINDOW_UPDATE: streamId=" + i + " windowSizeIncrement=" + j);
        }
    }

    public void logPriority(a aVar, int i, int i2, int i3, boolean z) {
        if (isEnabled()) {
            this.a.log(this.b, aVar + " PRIORITY: streamId=" + i + " streamDependency=" + i2 + " weight=" + i3 + " exclusive=" + z);
        }
    }

    @nkh
    public gjb(Level level, Logger logger) {
        this.b = (Level) bqc.checkNotNull(level, FirebaseAnalytics.d.t);
        this.a = (Logger) bqc.checkNotNull(logger, "logger");
    }

    private static String toString(Buffer buffer) {
        if (buffer.size() <= 64) {
            return buffer.snapshot().hex();
        }
        return buffer.snapshot((int) Math.min(buffer.size(), 64L)).hex() + "...";
    }
}
