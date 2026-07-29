package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public interface w97 {
    public static final int a = -1;

    public interface a extends w97 {
        @kya
        List<a> children();

        boolean isRoot();

        @l1b
        a parent();
    }

    public interface b extends w97 {
    }

    @kya
    Map<String, String> attributes();

    int end();

    @kya
    a getAsBlock();

    @kya
    b getAsInline();

    boolean isBlock();

    boolean isClosed();

    boolean isEmpty();

    boolean isInline();

    @kya
    String name();

    int start();
}
