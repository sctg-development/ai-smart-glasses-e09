package defpackage;

import com.bumptech.glide.load.ImageHeaderParser;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class cfd {
    public static final String k = "Animation";

    @Deprecated
    public static final String l = "Animation";
    public static final String m = "Bitmap";
    public static final String n = "BitmapDrawable";
    public static final String o = "legacy_prepend_all";
    public static final String p = "legacy_append";
    public final lga a;
    public final ht4 b;
    public final snd c;
    public final xnd d;
    public final com.bumptech.glide.load.data.b e;
    public final ymg f;
    public final ni7 g;
    public final mga h = new mga();
    public final lz8 i = new lz8();
    public final wmc.a<List<Throwable>> j;

    public static class a extends RuntimeException {
        public a(@kya String str) {
            super(str);
        }
    }

    public static final class b extends a {
        public b() {
            super("Failed to find image header parser.");
        }
    }

    public static class c extends a {
        public c(@kya Object obj) {
            super("Failed to find any ModelLoaders registered for model class: " + obj.getClass());
        }

        public <M> c(@kya M m, @kya List<jga<M, ?>> list) {
            super("Found ModelLoaders for model class: " + list + ", but none that handle this specific model instance: " + m);
        }

        public c(@kya Class<?> cls, @kya Class<?> cls2) {
            super("Failed to find any ModelLoaders for model: " + cls + " and data: " + cls2);
        }
    }

    public static class d extends a {
        public d(@kya Class<?> cls) {
            super("Failed to find result encoder for resource class: " + cls + ", you may need to consider registering a new Encoder for the requested type or DiskCacheStrategy.DATA/DiskCacheStrategy.NONE if caching your transformed resource is unnecessary.");
        }
    }

    public static class e extends a {
        public e(@kya Class<?> cls) {
            super("Failed to find source encoder for data class: " + cls);
        }
    }

    public cfd() {
        wmc.a<List<Throwable>> aVarThreadSafeList = md5.threadSafeList();
        this.j = aVarThreadSafeList;
        this.a = new lga(aVarThreadSafeList);
        this.b = new ht4();
        this.c = new snd();
        this.d = new xnd();
        this.e = new com.bumptech.glide.load.data.b();
        this.f = new ymg();
        this.g = new ni7();
        setResourceDecoderBucketPriorityList(Arrays.asList("Animation", m, n));
    }

    @kya
    private <Data, TResource, Transcode> List<tj3<Data, TResource, Transcode>> getDecodePaths(@kya Class<Data> cls, @kya Class<TResource> cls2, @kya Class<Transcode> cls3) {
        ArrayList arrayList = new ArrayList();
        for (Class cls4 : this.c.getResourceClasses(cls, cls2)) {
            for (Class cls5 : this.f.getTranscodeClasses(cls4, cls3)) {
                arrayList.add(new tj3(cls, cls4, cls5, this.c.getDecoders(cls, cls4), this.f.get(cls4, cls5), this.j));
            }
        }
        return arrayList;
    }

    @kya
    public <Data> cfd append(@kya Class<Data> cls, @kya ft4<Data> ft4Var) {
        this.b.append(cls, ft4Var);
        return this;
    }

    @kya
    public List<ImageHeaderParser> getImageHeaderParsers() {
        List<ImageHeaderParser> parsers = this.g.getParsers();
        if (parsers.isEmpty()) {
            throw new b();
        }
        return parsers;
    }

    @l1b
    public <Data, TResource, Transcode> kz8<Data, TResource, Transcode> getLoadPath(@kya Class<Data> cls, @kya Class<TResource> cls2, @kya Class<Transcode> cls3) {
        kz8<Data, TResource, Transcode> kz8Var = this.i.get(cls, cls2, cls3);
        if (this.i.isEmptyLoadPath(kz8Var)) {
            return null;
        }
        if (kz8Var == null) {
            List<tj3<Data, TResource, Transcode>> decodePaths = getDecodePaths(cls, cls2, cls3);
            kz8Var = decodePaths.isEmpty() ? null : new kz8<>(cls, cls2, cls3, decodePaths, this.j);
            this.i.put(cls, cls2, cls3, kz8Var);
        }
        return kz8Var;
    }

    @kya
    public <Model> List<jga<Model, ?>> getModelLoaders(@kya Model model) {
        return this.a.getModelLoaders(model);
    }

    @kya
    public <Model, TResource, Transcode> List<Class<?>> getRegisteredResourceClasses(@kya Class<Model> cls, @kya Class<TResource> cls2, @kya Class<Transcode> cls3) {
        List<Class<?>> arrayList = this.h.get(cls, cls2, cls3);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            Iterator<Class<?>> it = this.a.getDataClasses(cls).iterator();
            while (it.hasNext()) {
                for (Class<?> cls4 : this.c.getResourceClasses(it.next(), cls2)) {
                    if (!this.f.getTranscodeClasses(cls4, cls3).isEmpty() && !arrayList.contains(cls4)) {
                        arrayList.add(cls4);
                    }
                }
            }
            this.h.put(cls, cls2, cls3, Collections.unmodifiableList(arrayList));
        }
        return arrayList;
    }

    @kya
    public <X> wnd<X> getResultEncoder(@kya jnd<X> jndVar) throws d {
        wnd<X> wndVar = this.d.get(jndVar.getResourceClass());
        if (wndVar != null) {
            return wndVar;
        }
        throw new d(jndVar.getResourceClass());
    }

    @kya
    public <X> com.bumptech.glide.load.data.a<X> getRewinder(@kya X x) {
        return this.e.build(x);
    }

    @kya
    public <X> ft4<X> getSourceEncoder(@kya X x) throws e {
        ft4<X> encoder = this.b.getEncoder(x.getClass());
        if (encoder != null) {
            return encoder;
        }
        throw new e(x.getClass());
    }

    public boolean isResourceEncoderAvailable(@kya jnd<?> jndVar) {
        return this.d.get(jndVar.getResourceClass()) != null;
    }

    @kya
    public <Data> cfd prepend(@kya Class<Data> cls, @kya ft4<Data> ft4Var) {
        this.b.prepend(cls, ft4Var);
        return this;
    }

    @kya
    @Deprecated
    public <Data> cfd register(@kya Class<Data> cls, @kya ft4<Data> ft4Var) {
        return append(cls, ft4Var);
    }

    @kya
    public <Model, Data> cfd replace(@kya Class<Model> cls, @kya Class<Data> cls2, @kya kga<? extends Model, ? extends Data> kgaVar) {
        this.a.replace(cls, cls2, kgaVar);
        return this;
    }

    @kya
    public final cfd setResourceDecoderBucketPriorityList(@kya List<String> list) {
        ArrayList arrayList = new ArrayList(list.size());
        arrayList.add(o);
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        arrayList.add(p);
        this.c.setBucketPriorityList(arrayList);
        return this;
    }

    @kya
    public <Data, TResource> cfd append(@kya Class<Data> cls, @kya Class<TResource> cls2, @kya rnd<Data, TResource> rndVar) {
        append(p, cls, cls2, rndVar);
        return this;
    }

    @kya
    public <Data, TResource> cfd prepend(@kya Class<Data> cls, @kya Class<TResource> cls2, @kya rnd<Data, TResource> rndVar) {
        prepend(o, cls, cls2, rndVar);
        return this;
    }

    @kya
    @Deprecated
    public <TResource> cfd register(@kya Class<TResource> cls, @kya wnd<TResource> wndVar) {
        return append((Class) cls, (wnd) wndVar);
    }

    @kya
    public <Data, TResource> cfd append(@kya String str, @kya Class<Data> cls, @kya Class<TResource> cls2, @kya rnd<Data, TResource> rndVar) {
        this.c.append(str, rndVar, cls, cls2);
        return this;
    }

    @kya
    public <Data, TResource> cfd prepend(@kya String str, @kya Class<Data> cls, @kya Class<TResource> cls2, @kya rnd<Data, TResource> rndVar) {
        this.c.prepend(str, rndVar, cls, cls2);
        return this;
    }

    @kya
    public cfd register(@kya com.bumptech.glide.load.data.a.InterfaceC0232a<?> interfaceC0232a) {
        this.e.register(interfaceC0232a);
        return this;
    }

    @kya
    public <TResource> cfd append(@kya Class<TResource> cls, @kya wnd<TResource> wndVar) {
        this.d.append(cls, wndVar);
        return this;
    }

    @kya
    public <TResource> cfd prepend(@kya Class<TResource> cls, @kya wnd<TResource> wndVar) {
        this.d.prepend(cls, wndVar);
        return this;
    }

    @kya
    public <TResource, Transcode> cfd register(@kya Class<TResource> cls, @kya Class<Transcode> cls2, @kya sod<TResource, Transcode> sodVar) {
        this.f.register(cls, cls2, sodVar);
        return this;
    }

    @kya
    public <Model, Data> cfd append(@kya Class<Model> cls, @kya Class<Data> cls2, @kya kga<Model, Data> kgaVar) {
        this.a.append(cls, cls2, kgaVar);
        return this;
    }

    @kya
    public <Model, Data> cfd prepend(@kya Class<Model> cls, @kya Class<Data> cls2, @kya kga<Model, Data> kgaVar) {
        this.a.prepend(cls, cls2, kgaVar);
        return this;
    }

    @kya
    public cfd register(@kya ImageHeaderParser imageHeaderParser) {
        this.g.add(imageHeaderParser);
        return this;
    }
}
