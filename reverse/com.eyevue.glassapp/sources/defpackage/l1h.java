package defpackage;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class l1h extends RuntimeException {
    private static final long serialVersionUID = -7466929953374883507L;
    public final List<String> a;

    public l1h(final mca message) {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
        this.a = null;
    }

    private static String buildDescription(final List<String> missingFields) {
        StringBuilder sb = new StringBuilder("Message missing required fields: ");
        boolean z = true;
        for (String str : missingFields) {
            if (z) {
                z = false;
            } else {
                sb.append(", ");
            }
            sb.append(str);
        }
        return sb.toString();
    }

    public j18 asInvalidProtocolBufferException() {
        return new j18(getMessage());
    }

    public List<String> getMissingFields() {
        return Collections.unmodifiableList(this.a);
    }

    public l1h(final List<String> missingFields) {
        super(buildDescription(missingFields));
        this.a = missingFields;
    }
}
