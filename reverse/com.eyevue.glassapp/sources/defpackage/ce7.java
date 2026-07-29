package defpackage;

import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class ce7 implements ada.a {
    public static final String g = "Icy-MetaData";
    public static final String h = "1";
    public static final String i = "IcyHeaders";
    public static final String j = "icy-br";
    public static final String k = "icy-genre";
    public static final String l = "icy-name";
    public static final String m = "icy-url";
    public static final String n = "icy-pub";
    public static final String o = "icy-metaint";
    public final int a;

    @l1b
    public final String b;

    @l1b
    public final String c;

    @l1b
    public final String d;
    public final boolean e;
    public final int f;

    public ce7(int i2, @l1b String str, @l1b String str2, @l1b String str3, boolean z, int i3) {
        r80.checkArgument(i3 == -1 || i3 > 0);
        this.a = i2;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = z;
        this.f = i3;
    }

    @l1b
    public static ce7 parse(Map<String, List<String>> map) {
        boolean z;
        int i2;
        String str;
        String str2;
        String str3;
        boolean zEquals;
        int i3;
        List<String> list = map.get(j);
        boolean z2 = true;
        int i4 = -1;
        if (list != null) {
            String str4 = list.get(0);
            try {
                i3 = Integer.parseInt(str4) * 1000;
                if (i3 > 0) {
                    z = true;
                } else {
                    try {
                        q49.w(i, "Invalid bitrate: " + str4);
                        z = false;
                        i3 = -1;
                    } catch (NumberFormatException unused) {
                        q49.w(i, "Invalid bitrate header: " + str4);
                        z = false;
                    }
                }
            } catch (NumberFormatException unused2) {
                i3 = -1;
            }
            i2 = i3;
        } else {
            z = false;
            i2 = -1;
        }
        List<String> list2 = map.get(k);
        if (list2 != null) {
            str = list2.get(0);
            z = true;
        } else {
            str = null;
        }
        List<String> list3 = map.get(l);
        if (list3 != null) {
            str2 = list3.get(0);
            z = true;
        } else {
            str2 = null;
        }
        List<String> list4 = map.get(m);
        if (list4 != null) {
            str3 = list4.get(0);
            z = true;
        } else {
            str3 = null;
        }
        List<String> list5 = map.get(n);
        if (list5 != null) {
            zEquals = list5.get(0).equals("1");
            z = true;
        } else {
            zEquals = false;
        }
        List<String> list6 = map.get(o);
        if (list6 != null) {
            String str5 = list6.get(0);
            try {
                int i5 = Integer.parseInt(str5);
                if (i5 > 0) {
                    i4 = i5;
                } else {
                    try {
                        q49.w(i, "Invalid metadata interval: " + str5);
                        z2 = z;
                    } catch (NumberFormatException unused3) {
                        i4 = i5;
                        q49.w(i, "Invalid metadata interval: " + str5);
                    }
                }
                z = z2;
            } catch (NumberFormatException unused4) {
            }
        }
        if (z) {
            return new ce7(i2, str, str2, str3, zEquals, i4);
        }
        return null;
    }

    public boolean equals(@l1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ce7.class != obj.getClass()) {
            return false;
        }
        ce7 ce7Var = (ce7) obj;
        return this.a == ce7Var.a && Objects.equals(this.b, ce7Var.b) && Objects.equals(this.c, ce7Var.c) && Objects.equals(this.d, ce7Var.d) && this.e == ce7Var.e && this.f == ce7Var.f;
    }

    public int hashCode() {
        int i2 = (527 + this.a) * 31;
        String str = this.b;
        int iHashCode = (i2 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.c;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.d;
        return ((((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + (this.e ? 1 : 0)) * 31) + this.f;
    }

    @Override // ada.a
    public void populateMediaMetadata(q1a.b bVar) {
        String str = this.c;
        if (str != null) {
            bVar.setStation(str);
        }
        String str2 = this.b;
        if (str2 != null) {
            bVar.setGenre(str2);
        }
    }

    public String toString() {
        return "IcyHeaders: name=\"" + this.c + "\", genre=\"" + this.b + "\", bitrate=" + this.a + ", metadataInterval=" + this.f;
    }
}
