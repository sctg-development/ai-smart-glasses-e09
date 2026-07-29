package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@cof(modules = {wr2.class})
@ks2
public interface tr2 {

    @cof.a
    public interface a {
        @y01
        a autoConnect(@esa(b.a) boolean z);

        tr2 build();

        @y01
        a operationTimeout(jcg jcgVar);

        @y01
        a suppressOperationChecks(@esa(b.b) boolean z);
    }

    public static class b {
        public static final String a = "autoConnect";
        public static final String b = "suppressOperationChecks";

        private b() {
        }
    }

    public static class c {
        public static final String a = "GATT_WRITE_MTU_OVERHEAD";
        public static final String b = "GATT_MTU_MINIMUM";

        private c() {
        }
    }

    @ks2
    lr2 connectOperation();

    @ks2
    Set<ss2> connectionSubscriptionWatchers();

    @ks2
    vwd gattCallback();

    @ks2
    jwd rxBleConnection();
}
