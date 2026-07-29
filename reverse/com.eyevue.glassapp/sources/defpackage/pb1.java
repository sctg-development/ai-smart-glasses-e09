package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public interface pb1 {
    @kya
    kb1 createAndInsert(@kya rf4 rf4Var) throws IOException;

    @l1b
    kb1 findAnotherInfoFromCompare(@kya rf4 rf4Var, @kya kb1 kb1Var);

    int findOrCreateId(@kya rf4 rf4Var);

    @l1b
    kb1 get(int i);

    @l1b
    String getResponseFilename(String str);

    boolean isFileDirty(int i);

    boolean isOnlyMemoryCache();

    void remove(int i);

    boolean update(@kya kb1 kb1Var) throws IOException;
}
