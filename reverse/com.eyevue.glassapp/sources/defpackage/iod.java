package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class iod extends br0<iod> {
    public static final iod b = new iod(Collections.emptyList());

    private iod(List<String> list) {
        super(list);
    }

    public static iod fromSegments(List<String> list) {
        return list.isEmpty() ? b : new iod(list);
    }

    public static iod fromString(String str) {
        if (str.contains("//")) {
            throw new IllegalArgumentException("Invalid path (" + str + "). Paths must not contain // in them.");
        }
        String[] strArrSplit = str.split(rc4.b);
        ArrayList arrayList = new ArrayList(strArrSplit.length);
        for (String str2 : strArrSplit) {
            if (!str2.isEmpty()) {
                arrayList.add(str2);
            }
        }
        return new iod(arrayList);
    }

    @Override // defpackage.br0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public iod a(List<String> list) {
        return new iod(list);
    }

    @Override // defpackage.br0
    public String canonicalString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < this.a.size(); i++) {
            if (i > 0) {
                sb.append(rc4.b);
            }
            sb.append(this.a.get(i));
        }
        return sb.toString();
    }
}
