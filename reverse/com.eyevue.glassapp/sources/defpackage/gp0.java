package defpackage;

import android.text.TextUtils;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public abstract class gp0<Model> implements jga<Model, InputStream> {
    public final jga<yu6, InputStream> a;

    @l1b
    public final iga<Model, yu6> b;

    public gp0(jga<yu6, InputStream> jgaVar) {
        this(jgaVar, null);
    }

    private static List<md8> getAlternateKeys(Collection<String> collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        Iterator<String> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(new yu6(it.next()));
        }
        return arrayList;
    }

    public List<String> a(Model model, int i, int i2, oqb oqbVar) {
        return Collections.emptyList();
    }

    @l1b
    public a67 b(Model model, int i, int i2, oqb oqbVar) {
        return a67.b;
    }

    @Override // defpackage.jga
    @l1b
    public jga.a<InputStream> buildLoadData(@kya Model model, int i, int i2, @kya oqb oqbVar) {
        iga<Model, yu6> igaVar = this.b;
        yu6 yu6Var = igaVar != null ? igaVar.get(model, i, i2) : null;
        if (yu6Var == null) {
            String strC = c(model, i, i2, oqbVar);
            if (TextUtils.isEmpty(strC)) {
                return null;
            }
            yu6 yu6Var2 = new yu6(strC, b(model, i, i2, oqbVar));
            iga<Model, yu6> igaVar2 = this.b;
            if (igaVar2 != null) {
                igaVar2.put(model, i, i2, yu6Var2);
            }
            yu6Var = yu6Var2;
        }
        List<String> listA = a(model, i, i2, oqbVar);
        jga.a<InputStream> aVarBuildLoadData = this.a.buildLoadData(yu6Var, i, i2, oqbVar);
        return (aVarBuildLoadData == null || listA.isEmpty()) ? aVarBuildLoadData : new jga.a<>(aVarBuildLoadData.a, getAlternateKeys(listA), aVarBuildLoadData.c);
    }

    public abstract String c(Model model, int i, int i2, oqb oqbVar);

    public gp0(jga<yu6, InputStream> jgaVar, @l1b iga<Model, yu6> igaVar) {
        this.a = jgaVar;
        this.b = igaVar;
    }
}
