package defpackage;

import java.util.UUID;

/* JADX INFO: loaded from: classes5.dex */
public class q21 extends d31 {
    public final UUID a;
    public final boolean b;

    public q21(UUID uuid, boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append("Characteristic ");
        sb.append(uuid);
        sb.append(" notification already set to ");
        sb.append(z ? "indication" : "notification");
        super(sb.toString());
        this.a = uuid;
        this.b = z;
    }

    public UUID getCharacteristicUuid() {
        return this.a;
    }

    public boolean indicationAlreadySet() {
        return this.b;
    }

    public boolean notificationAlreadySet() {
        return !this.b;
    }
}
