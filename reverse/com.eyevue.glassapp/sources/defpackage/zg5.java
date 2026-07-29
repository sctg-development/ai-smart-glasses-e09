package defpackage;

import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes5.dex */
public final class zg5 {
    public static final Pattern b = Pattern.compile("[~*/\\[\\]]");
    public static final zg5 c = new zg5(yg5.b);
    public final yg5 a;

    private zg5(List<String> list) {
        this.a = yg5.fromSegments(list);
    }

    public static zg5 a(@kya String str) {
        dqc.checkNotNull(str, "Provided field path must not be null.");
        dqc.checkArgument(!b.matcher(str).find(), "Use FieldPath.of() for field names containing '~*/[]'.", new Object[0]);
        try {
            return of(str.split("\\.", -1));
        } catch (IllegalArgumentException unused) {
            throw new IllegalArgumentException("Invalid field path (" + str + "). Paths must not be empty, begin with '.', end with '.', or contain '..'");
        }
    }

    @kya
    public static zg5 documentId() {
        return c;
    }

    @kya
    public static zg5 of(String... strArr) {
        dqc.checkArgument(strArr.length > 0, "Invalid field path. Provided path must not be empty.", new Object[0]);
        int i = 0;
        while (i < strArr.length) {
            String str = strArr[i];
            boolean z = (str == null || str.isEmpty()) ? false : true;
            StringBuilder sb = new StringBuilder();
            sb.append("Invalid field name at argument ");
            i++;
            sb.append(i);
            sb.append(". Field names must not be null or empty.");
            dqc.checkArgument(z, sb.toString(), new Object[0]);
        }
        return new zg5((List<String>) Arrays.asList(strArr));
    }

    public yg5 b() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || zg5.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((zg5) obj).a);
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        return this.a.toString();
    }

    private zg5(yg5 yg5Var) {
        this.a = yg5Var;
    }
}
