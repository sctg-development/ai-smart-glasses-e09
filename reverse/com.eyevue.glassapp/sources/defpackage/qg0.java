package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface qg0 extends nca {
    boolean getAllowWithoutCredential();

    o2b getOauth();

    ig0 getRequirements(int i);

    int getRequirementsCount();

    List<ig0> getRequirementsList();

    String getSelector();

    ui1 getSelectorBytes();

    boolean hasOauth();
}
