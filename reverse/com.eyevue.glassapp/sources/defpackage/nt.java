package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class nt {
    public String a;

    @l1b
    public e b;

    @l1b
    public b d;

    @kya
    public final List<c> c = new ArrayList();

    @kya
    public final List<a> e = new ArrayList();

    @kya
    public final List<d> f = new ArrayList();

    public static final class a {
        public String a;
        public boolean b;
    }

    public static final class b {
        public String a;
        public boolean b;
    }

    public static final class c {
        public static final int d;
        public String a;
        public int b;
        public int c;

        static {
            if (bw.e()) {
                d = 65536;
            } else {
                d = 65536;
            }
        }

        public boolean a() {
            return (this.c & d) != 0;
        }
    }

    public static final class d {
        public String a;
        public String b;
    }

    public static final class e {
        public int a;
    }
}
