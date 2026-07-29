package defpackage;

import com.blankj.utilcode.util.f;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes7.dex */
public class mzc implements md7 {
    public static final Pattern b = Pattern.compile(f.z);
    public static final Pattern c = Pattern.compile(",");
    public final String a;

    public mzc(String str) {
        if (str == null) {
            throw new IllegalArgumentException();
        }
        this.a = str;
    }

    @Override // defpackage.md7
    public boolean acceptProvidedProtocol(String str) {
        for (String str2 : c.split(b.matcher(str).replaceAll(""))) {
            if (this.a.equals(str2)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.md7
    public md7 copyInstance() {
        return new mzc(getProvidedProtocol());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.a.equals(((mzc) obj).a);
    }

    @Override // defpackage.md7
    public String getProvidedProtocol() {
        return this.a;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @Override // defpackage.md7
    public String toString() {
        return getProvidedProtocol();
    }
}
