package com.eyevue.glassapp.bluetooth.ota;

import com.arthenica.ffmpegkit.MediaInformation;
import com.blankj.utilcode.util.f;
import defpackage.ddf;
import defpackage.dza;
import defpackage.oo3;
import defpackage.t08;
import defpackage.yjf;
import java.util.Arrays;
import java.util.Locale;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
@ddf(parameters = 1)
public final class OtaConstant {
    public static final int $stable = 0;
    public static final boolean AUTO_FAULT_TOLERANT = false;
    public static final int AUTO_FAULT_TOLERANT_COUNT = 1;
    public static final int AUTO_TEST_COUNT = 30;
    public static final boolean AUTO_TEST_OTA = false;
    public static final int CURRENT_PROTOCOL = 0;

    @dza
    public static final Companion Companion = new Companion(null);

    @dza
    public static final String DIR_LOGCAT = "logcat";

    @dza
    public static final String DIR_ROOT = "JieLiOTA";

    @dza
    public static final String DIR_UPGRADE = "upgrade";
    public static final boolean HID_DEVICE_WAY = false;
    public static final boolean IS_NEED_DEVICE_AUTH = true;
    public static final boolean NEED_CUSTOM_RECONNECT_WAY = false;
    public static final int PROTOCOL_BLE = 0;
    public static final int PROTOCOL_SPP = 1;
    public static final long SCAN_TIMEOUT = 30000;
    public static final boolean USE_SPP_MULTIPLE_CHANNEL = false;

    @dza
    private static final UUID UUID_A2DP;

    @dza
    private static final UUID UUID_SPP;

    public static final class Companion {
        public /* synthetic */ Companion(oo3 oo3Var) {
            this();
        }

        @dza
        public final String formatString(@dza String str, @dza Object... objArr) {
            t08.checkNotNullParameter(str, MediaInformation.KEY_FORMAT_PROPERTIES);
            t08.checkNotNullParameter(objArr, f.y);
            yjf yjfVar = yjf.a;
            Locale locale = Locale.ENGLISH;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
            String str2 = String.format(locale, str, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
            t08.checkNotNullExpressionValue(str2, "format(...)");
            return str2;
        }

        @dza
        public final UUID getUUID_A2DP() {
            return OtaConstant.UUID_A2DP;
        }

        @dza
        public final UUID getUUID_SPP() {
            return OtaConstant.UUID_SPP;
        }

        private Companion() {
        }
    }

    static {
        UUID uuidFromString = UUID.fromString("0000110b-0000-1000-8000-00805f9b34fb");
        t08.checkNotNullExpressionValue(uuidFromString, "fromString(...)");
        UUID_A2DP = uuidFromString;
        UUID uuidFromString2 = UUID.fromString("00001101-0000-1000-8000-00805f9b34fb");
        t08.checkNotNullExpressionValue(uuidFromString2, "fromString(...)");
        UUID_SPP = uuidFromString2;
    }
}
