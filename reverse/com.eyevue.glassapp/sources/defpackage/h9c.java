package defpackage;

import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes4.dex */
@AutoValue
public abstract class h9c {
    public static h9c create(long j, mqg mqgVar, ux4 ux4Var) {
        return new vj0(j, mqgVar, ux4Var);
    }

    public abstract ux4 getEvent();

    public abstract long getId();

    public abstract mqg getTransportContext();
}
