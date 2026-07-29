package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public abstract class sr8 {
    public static final String d = "LibraryLoader";
    public String[] a;
    public boolean b;
    public boolean c;

    public sr8(String... strArr) {
        this.a = strArr;
    }

    public abstract void a(String str);

    public synchronized boolean isAvailable() {
        if (this.b) {
            return this.c;
        }
        this.b = true;
        try {
            for (String str : this.a) {
                a(str);
            }
            this.c = true;
        } catch (UnsatisfiedLinkError unused) {
            q49.w(d, "Failed to load " + Arrays.toString(this.a));
        }
        return this.c;
    }

    public synchronized void setLibraries(String... strArr) {
        r80.checkState(!this.b, "Cannot set libraries after loading");
        this.a = strArr;
    }
}
