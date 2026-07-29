package defpackage;

import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
public interface o74 {

    public interface a {
        public static final int a = 262144000;
        public static final String b = "image_manager_disk_cache";

        @l1b
        o74 build();
    }

    public interface b {
        boolean write(@kya File file);
    }

    void clear();

    void delete(md8 md8Var);

    @l1b
    File get(md8 md8Var);

    void put(md8 md8Var, b bVar);
}
