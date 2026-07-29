package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public interface zp4 {

    public static abstract class a {
        public static final int c = 0;
        public static final int d = 1;
        public static final int e = 5;
        public long a;
        public long b;
    }

    public static abstract class b {
        public static final int j = 1;
        public static final int k = 2;
        public static final int l = 2;
        public boolean a;
        public int b;
        public long c;
        public long d;
        public int e;
        public int f;
        public int g;
        public int h;
        public int i;

        public abstract a getDynamicStructure(long baseOffset, int index) throws IOException;

        public abstract c getProgramHeader(long index) throws IOException;

        public abstract d getSectionHeader(int index) throws IOException;
    }

    public static abstract class c {
        public static final int e = 1;
        public static final int f = 2;
        public long a;
        public long b;
        public long c;
        public long d;
    }

    public static abstract class d {
        public long a;
    }
}
