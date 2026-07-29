package defpackage;

import android.app.PendingIntent;
import android.content.Intent;
import com.polidea.rxandroidble3.scan.ScanFilter;
import com.polidea.rxandroidble3.scan.ScanSettings;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@smd(26)
public interface lm0 {
    List<a5e> onScanResultReceived(@kya Intent intent);

    @smd(26)
    void scanBleDeviceInBackground(@kya PendingIntent pendingIntent, ScanSettings scanSettings, ScanFilter... scanFilterArr);

    @smd(26)
    void stopBackgroundBleScan(@kya PendingIntent pendingIntent);
}
