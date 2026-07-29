package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class d09 {
    public final int a;
    public final tl7<fb4, sa4> b;

    public d09(int i, tl7<fb4, sa4> tl7Var) {
        this.a = i;
        this.b = tl7Var;
    }

    public static d09 fromOverlayedDocuments(int i, Map<fb4, xsb> map) {
        tl7<fb4, sa4> tl7VarEmptyDocumentMap = xa4.emptyDocumentMap();
        for (Map.Entry<fb4, xsb> entry : map.entrySet()) {
            tl7VarEmptyDocumentMap = tl7VarEmptyDocumentMap.insert(entry.getKey(), entry.getValue().getDocument());
        }
        return new d09(i, tl7VarEmptyDocumentMap);
    }

    public int getBatchId() {
        return this.a;
    }

    public tl7<fb4, sa4> getDocuments() {
        return this.b;
    }
}
