package defpackage;

import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
public class ye3<DataType> implements o74.b {
    public final ft4<DataType> a;
    public final DataType b;
    public final oqb c;

    public ye3(ft4<DataType> ft4Var, DataType datatype, oqb oqbVar) {
        this.a = ft4Var;
        this.b = datatype;
        this.c = oqbVar;
    }

    @Override // o74.b
    public boolean write(@kya File file) {
        return this.a.encode(this.b, file, this.c);
    }
}
