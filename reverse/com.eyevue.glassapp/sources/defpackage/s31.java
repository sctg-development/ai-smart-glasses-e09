package defpackage;

import java.util.UUID;

/* JADX INFO: loaded from: classes5.dex */
public class s31 extends d31 {
    public final UUID a;

    public s31(UUID uuid) {
        super("BLE Service not found with UUID " + uuid);
        this.a = uuid;
    }

    public UUID getServiceUUID() {
        return this.a;
    }
}
