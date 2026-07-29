package defpackage;

import java.io.File;

/* JADX INFO: loaded from: classes5.dex */
public abstract class oe7 {
    public static final String a = "";
    public static final File b = new File("");

    @kya
    public abstract File a();

    public boolean compareIgnoreId(oe7 oe7Var) {
        if (!getUrl().equals(oe7Var.getUrl()) || getUrl().equals("") || getParentFile().equals(b)) {
            return false;
        }
        if (a().equals(oe7Var.a())) {
            return true;
        }
        if (!getParentFile().equals(oe7Var.getParentFile())) {
            return false;
        }
        String filename = getFilename();
        String filename2 = oe7Var.getFilename();
        return (filename2 == null || filename == null || !filename2.equals(filename)) ? false : true;
    }

    @l1b
    public abstract String getFilename();

    public abstract int getId();

    @kya
    public abstract File getParentFile();

    @kya
    public abstract String getUrl();
}
