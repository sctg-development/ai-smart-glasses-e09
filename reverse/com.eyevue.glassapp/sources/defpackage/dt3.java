package defpackage;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class dt3 implements joe {
    public static zne a(q93 q93Var) {
        return new zne(q93Var.getCurrentTimeMillis() + ((long) 3600000), new zne.b(8, 4), new zne.a(true, false, false), 0, 3600, 10.0d, 1.2d, 60);
    }

    @Override // defpackage.joe
    public zne buildFromJson(q93 q93Var, JSONObject jSONObject) {
        return a(q93Var);
    }
}
