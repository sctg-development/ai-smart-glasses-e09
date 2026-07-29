package defpackage;

import com.bumptech.glide.load.data.a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class kz8<Data, ResourceType, Transcode> {
    public final Class<Data> a;
    public final wmc.a<List<Throwable>> b;
    public final List<? extends tj3<Data, ResourceType, Transcode>> c;
    public final String d;

    public kz8(Class<Data> cls, Class<ResourceType> cls2, Class<Transcode> cls3, List<tj3<Data, ResourceType, Transcode>> list, wmc.a<List<Throwable>> aVar) {
        this.a = cls;
        this.b = aVar;
        this.c = (List) zpc.checkNotEmpty(list);
        this.d = "Failed LoadPath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + qqh.e;
    }

    private jnd<Transcode> loadWithExceptionList(a<Data> aVar, @kya oqb oqbVar, int i, int i2, tj3.a<ResourceType> aVar2, List<Throwable> list) throws ou6 {
        int size = this.c.size();
        jnd<Transcode> jndVarDecode = null;
        for (int i3 = 0; i3 < size; i3++) {
            try {
                jndVarDecode = this.c.get(i3).decode(aVar, i, i2, oqbVar, aVar2);
            } catch (ou6 e) {
                list.add(e);
            }
            if (jndVarDecode != null) {
                break;
            }
        }
        if (jndVarDecode != null) {
            return jndVarDecode;
        }
        throw new ou6(this.d, new ArrayList(list));
    }

    public Class<Data> getDataClass() {
        return this.a;
    }

    public jnd<Transcode> load(a<Data> aVar, @kya oqb oqbVar, int i, int i2, tj3.a<ResourceType> aVar2) throws ou6 {
        List<Throwable> list = (List) zpc.checkNotNull(this.b.acquire());
        try {
            return loadWithExceptionList(aVar, oqbVar, i, i2, aVar2, list);
        } finally {
            this.b.release(list);
        }
    }

    public String toString() {
        return "LoadPath{decodePaths=" + Arrays.toString(this.c.toArray()) + '}';
    }
}
