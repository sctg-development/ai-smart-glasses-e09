package defpackage;

import android.os.Bundle;
import com.google.android.gms.common.annotation.KeepForSdk;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public interface qn {

    @KeepForSdk
    public interface a {
        @KeepForSdk
        void registerEventNames(@kya Set<String> set);

        @KeepForSdk
        void unregister();

        @KeepForSdk
        void unregisterEventNames();
    }

    @KeepForSdk
    public interface b {
        @KeepForSdk
        void onMessageTriggered(int i, @l1b Bundle bundle);
    }

    @KeepForSdk
    public static class c {

        @kya
        @KeepForSdk
        public String a;

        @kya
        @KeepForSdk
        public String b;

        @KeepForSdk
        @l1b
        public Object c;

        @KeepForSdk
        @l1b
        public String d;

        @KeepForSdk
        public long e;

        @KeepForSdk
        @l1b
        public String f;

        @KeepForSdk
        @l1b
        public Bundle g;

        @KeepForSdk
        @l1b
        public String h;

        @KeepForSdk
        @l1b
        public Bundle i;

        @KeepForSdk
        public long j;

        @KeepForSdk
        @l1b
        public String k;

        @KeepForSdk
        @l1b
        public Bundle l;

        @KeepForSdk
        public long m;

        @KeepForSdk
        public boolean n;

        @KeepForSdk
        public long o;
    }

    @KeepForSdk
    void clearConditionalUserProperty(@kya @x3f(max = 24, min = 1) String str, @l1b String str2, @l1b Bundle bundle);

    @kya
    @KeepForSdk
    @ayh
    List<c> getConditionalUserProperties(@kya String str, @l1b @x3f(max = 23, min = 1) String str2);

    @KeepForSdk
    @ayh
    int getMaxUserProperties(@kya @x3f(min = 1) String str);

    @kya
    @KeepForSdk
    @ayh
    Map<String, Object> getUserProperties(boolean z);

    @KeepForSdk
    void logEvent(@kya String str, @kya String str2, @l1b Bundle bundle);

    @cw3
    @KeepForSdk
    @l1b
    a registerAnalyticsConnectorListener(@kya String str, @kya b bVar);

    @KeepForSdk
    void setConditionalUserProperty(@kya c cVar);

    @KeepForSdk
    void setUserProperty(@kya String str, @kya String str2, @kya Object obj);
}
