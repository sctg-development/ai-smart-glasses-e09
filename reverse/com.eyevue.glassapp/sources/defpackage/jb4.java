package defpackage;

import java.util.Map;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes5.dex */
public interface jb4 {
    @l1b
    usb getOverlay(fb4 fb4Var);

    Map<fb4, usb> getOverlays(iod iodVar, int i);

    Map<fb4, usb> getOverlays(String str, int i, int i2);

    Map<fb4, usb> getOverlays(SortedSet<fb4> sortedSet);

    void removeOverlaysForBatchId(int i);

    void saveOverlays(int i, Map<fb4, wqa> map);
}
