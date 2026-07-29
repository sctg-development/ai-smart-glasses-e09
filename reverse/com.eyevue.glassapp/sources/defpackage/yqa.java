package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class yqa {
    public final xqa a;
    public final v7f b;
    public final List<era> c;
    public final ui1 d;
    public final tl7<fb4, v7f> e;

    private yqa(xqa xqaVar, v7f v7fVar, List<era> list, ui1 ui1Var, tl7<fb4, v7f> tl7Var) {
        this.a = xqaVar;
        this.b = v7fVar;
        this.c = list;
        this.d = ui1Var;
        this.e = tl7Var;
    }

    public static yqa create(xqa xqaVar, v7f v7fVar, List<era> list, ui1 ui1Var) {
        n80.hardAssert(xqaVar.getMutations().size() == list.size(), "Mutations sent %d must equal results received %d", Integer.valueOf(xqaVar.getMutations().size()), Integer.valueOf(list.size()));
        tl7<fb4, v7f> tl7VarEmptyVersionMap = xa4.emptyVersionMap();
        List<wqa> mutations = xqaVar.getMutations();
        tl7<fb4, v7f> tl7VarInsert = tl7VarEmptyVersionMap;
        for (int i = 0; i < mutations.size(); i++) {
            tl7VarInsert = tl7VarInsert.insert(mutations.get(i).getKey(), list.get(i).getVersion());
        }
        return new yqa(xqaVar, v7fVar, list, ui1Var, tl7VarInsert);
    }

    public xqa getBatch() {
        return this.a;
    }

    public v7f getCommitVersion() {
        return this.b;
    }

    public tl7<fb4, v7f> getDocVersions() {
        return this.e;
    }

    public List<era> getMutationResults() {
        return this.c;
    }

    public ui1 getStreamToken() {
        return this.d;
    }
}
