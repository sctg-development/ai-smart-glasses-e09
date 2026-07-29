package defpackage;

import android.content.res.AssetManager;
import java.io.File;
import java.io.IOException;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public class y2i {
    public AssetManager a;
    public String b;
    public String c;

    public y2i(AssetManager assetManager, String str, String str2) {
        this.a = assetManager;
        this.b = str2;
        this.c = str;
    }

    private Set<String> a(String str) {
        HashSet hashSet = new HashSet();
        try {
            String[] list = this.a.list(str);
            if (list != null) {
                for (String str2 : list) {
                    if (!str.isEmpty()) {
                        str2 = str + rc4.b + str2;
                    }
                    hashSet.add(str2);
                    hashSet.addAll(a(str2));
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return hashSet;
    }

    public void a() {
        a(new File(this.b), this.c, a(this.c));
    }

    private void a(File file) {
        if (file.isDirectory()) {
            for (File file2 : file.listFiles()) {
                a(file2);
            }
        }
        file.delete();
    }

    private void a(File file, String str, Set<String> set) {
        if (file.isDirectory()) {
            for (File file2 : file.listFiles()) {
                String name = str.isEmpty() ? file2.getName() : str + rc4.b + file2.getName();
                if (!set.contains(name)) {
                    a(file2);
                } else if (file2.isDirectory()) {
                    a(file2, name, set);
                }
            }
        }
    }
}
