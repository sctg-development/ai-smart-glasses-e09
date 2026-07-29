package defpackage;

import android.util.Log;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class tj3<DataType, ResourceType, Transcode> {
    public static final String f = "DecodePath";
    public final Class<DataType> a;
    public final List<? extends rnd<DataType, ResourceType>> b;
    public final sod<ResourceType, Transcode> c;
    public final wmc.a<List<Throwable>> d;
    public final String e;

    public interface a<ResourceType> {
        @kya
        jnd<ResourceType> onResourceDecoded(@kya jnd<ResourceType> jndVar);
    }

    public tj3(Class<DataType> cls, Class<ResourceType> cls2, Class<Transcode> cls3, List<? extends rnd<DataType, ResourceType>> list, sod<ResourceType, Transcode> sodVar, wmc.a<List<Throwable>> aVar) {
        this.a = cls;
        this.b = list;
        this.c = sodVar;
        this.d = aVar;
        this.e = "Failed DecodePath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + qqh.e;
    }

    @kya
    private jnd<ResourceType> decodeResource(com.bumptech.glide.load.data.a<DataType> aVar, int i, int i2, @kya oqb oqbVar) throws ou6 {
        List<Throwable> list = (List) zpc.checkNotNull(this.d.acquire());
        try {
            return decodeResourceWithList(aVar, i, i2, oqbVar, list);
        } finally {
            this.d.release(list);
        }
    }

    @kya
    private jnd<ResourceType> decodeResourceWithList(com.bumptech.glide.load.data.a<DataType> aVar, int i, int i2, @kya oqb oqbVar, List<Throwable> list) throws ou6 {
        int size = this.b.size();
        jnd<ResourceType> jndVarDecode = null;
        for (int i3 = 0; i3 < size; i3++) {
            rnd<DataType, ResourceType> rndVar = this.b.get(i3);
            try {
                if (rndVar.handles(aVar.rewindAndGet(), oqbVar)) {
                    jndVarDecode = rndVar.decode(aVar.rewindAndGet(), i, i2, oqbVar);
                }
            } catch (IOException | OutOfMemoryError | RuntimeException e) {
                if (Log.isLoggable(f, 2)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Failed to decode data for ");
                    sb.append(rndVar);
                }
                list.add(e);
            }
            if (jndVarDecode != null) {
                break;
            }
        }
        if (jndVarDecode != null) {
            return jndVarDecode;
        }
        throw new ou6(this.e, new ArrayList(list));
    }

    public jnd<Transcode> decode(com.bumptech.glide.load.data.a<DataType> aVar, int i, int i2, @kya oqb oqbVar, a<ResourceType> aVar2) throws ou6 {
        return this.c.transcode(aVar2.onResourceDecoded(decodeResource(aVar, i, i2, oqbVar)), oqbVar);
    }

    public String toString() {
        return "DecodePath{ dataClass=" + this.a + ", decoders=" + this.b + ", transcoder=" + this.c + '}';
    }
}
