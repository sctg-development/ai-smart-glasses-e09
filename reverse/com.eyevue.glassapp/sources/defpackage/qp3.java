package defpackage;

import android.net.Uri;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class qp3 implements u85 {
    public static final int[] s = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 16, 15, 14, 17, 18, 19, 20, 21};
    public static final a t = new a(new a.InterfaceC0617a() { // from class: op3
        @Override // qp3.a.InterfaceC0617a
        public final Constructor getConstructor() {
            return qp3.getFlacExtractorConstructor();
        }
    });
    public static final a u = new a(new a.InterfaceC0617a() { // from class: pp3
        @Override // qp3.a.InterfaceC0617a
        public final Constructor getConstructor() {
            return qp3.getMidiExtractorConstructor();
        }
    });
    public boolean b;
    public boolean c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int l;

    @l1b
    public qk7<androidx.media3.common.a> m;
    public int q;
    public int r;
    public int k = 1;
    public int n = ftg.E;
    public xpf.a p = new ht3();
    public boolean o = true;

    public static final class a {
        public final InterfaceC0617a a;
        public final AtomicBoolean b = new AtomicBoolean(false);

        @k07("extensionLoaded")
        @l1b
        public Constructor<? extends p85> c;

        /* JADX INFO: renamed from: qp3$a$a, reason: collision with other inner class name */
        public interface InterfaceC0617a {
            @l1b
            Constructor<? extends p85> getConstructor() throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, InvocationTargetException;
        }

        public a(InterfaceC0617a interfaceC0617a) {
            this.a = interfaceC0617a;
        }

        @l1b
        private Constructor<? extends p85> maybeLoadExtractorConstructor() {
            synchronized (this.b) {
                if (this.b.get()) {
                    return this.c;
                }
                try {
                    return this.a.getConstructor();
                } catch (ClassNotFoundException unused) {
                    this.b.set(true);
                    return this.c;
                } catch (Exception e) {
                    throw new RuntimeException("Error instantiating extension", e);
                }
            }
        }

        @l1b
        public p85 getExtractor(Object... objArr) {
            Constructor<? extends p85> constructorMaybeLoadExtractorConstructor = maybeLoadExtractorConstructor();
            if (constructorMaybeLoadExtractorConstructor == null) {
                return null;
            }
            try {
                return constructorMaybeLoadExtractorConstructor.newInstance(objArr);
            } catch (Exception e) {
                throw new IllegalStateException("Unexpected error creating extractor", e);
            }
        }
    }

    private void addExtractorsForFileType(int i, List<p85> list) {
        switch (i) {
            case 0:
                list.add(new v5());
                break;
            case 1:
                list.add(new z5());
                break;
            case 2:
                list.add(new ai((this.c ? 2 : 0) | ((this.d | (this.b ? 1 : 0)) == true ? 1 : 0)));
                break;
            case 3:
                list.add(new on((this.c ? 2 : 0) | this.e | (this.b ? 1 : 0)));
                break;
            case 4:
                p85 extractor = t.getExtractor(Integer.valueOf(this.f));
                if (extractor == null) {
                    list.add(new lr5(this.f));
                } else {
                    list.add(extractor);
                }
                break;
            case 5:
                list.add(new sa6());
                break;
            case 6:
                list.add(new uq9(this.p, (this.o ? 0 : 2) | this.g));
                break;
            case 7:
                list.add(new jka((this.c ? 2 : 0) | this.j | (this.b ? 1 : 0)));
                break;
            case 8:
                list.add(new aj6(this.p, this.i | aj6.codecsToParseWithinGopSampleDependenciesAsFlags(this.q) | (this.o ? 0 : 32)));
                list.add(new tka(this.p, (this.o ? 0 : 16) | this.h | tka.codecsToParseWithinGopSampleDependenciesAsFlags(this.q)));
                break;
            case 9:
                list.add(new vib());
                break;
            case 10:
                list.add(new u0d());
                break;
            case 11:
                if (this.m == null) {
                    this.m = qk7.of();
                }
                list.add(new ftg(this.k, !this.o ? 1 : 0, this.p, new tcg(0L), new nv3(this.l, this.m), this.n));
                break;
            case 12:
                list.add(new soh());
                break;
            case 14:
                list.add(new h78(this.r));
                break;
            case 15:
                p85 extractor2 = u.getExtractor(new Object[0]);
                if (extractor2 != null) {
                    list.add(extractor2);
                }
                break;
            case 16:
                list.add(new dl0(!this.o ? 1 : 0, this.p));
                break;
            case 17:
                list.add(new sjc());
                break;
            case 18:
                list.add(new oqh());
                break;
            case 19:
                list.add(new j81());
                break;
            case 20:
                int i2 = this.h;
                if ((i2 & 2) == 0 && (i2 & 4) == 0) {
                    list.add(new z67());
                    break;
                }
                break;
            case 21:
                list.add(new gl0());
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @l1b
    public static Constructor<? extends p85> getFlacExtractorConstructor() throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, InvocationTargetException {
        if (Boolean.TRUE.equals(Class.forName("androidx.media3.decoder.flac.FlacLibrary").getMethod("isAvailable", null).invoke(null, null))) {
            return Class.forName("androidx.media3.decoder.flac.FlacExtractor").asSubclass(p85.class).getConstructor(Integer.TYPE);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Constructor<? extends p85> getMidiExtractorConstructor() throws NoSuchMethodException, ClassNotFoundException {
        return Class.forName("androidx.media3.decoder.midi.MidiExtractor").asSubclass(p85.class).getConstructor(null);
    }

    @Override // defpackage.u85
    public synchronized p85[] createExtractors() {
        return createExtractors(Uri.EMPTY, new HashMap());
    }

    @vn1
    public synchronized qp3 setAdtsExtractorFlags(int i) {
        this.d = i;
        return this;
    }

    @vn1
    public synchronized qp3 setAmrExtractorFlags(int i) {
        this.e = i;
        return this;
    }

    @vn1
    public synchronized qp3 setConstantBitrateSeekingAlwaysEnabled(boolean z) {
        this.c = z;
        return this;
    }

    @vn1
    public synchronized qp3 setConstantBitrateSeekingEnabled(boolean z) {
        this.b = z;
        return this;
    }

    @vn1
    public synchronized qp3 setFlacExtractorFlags(int i) {
        this.f = i;
        return this;
    }

    @vn1
    public synchronized qp3 setFragmentedMp4ExtractorFlags(int i) {
        this.i = i;
        return this;
    }

    @vn1
    public synchronized qp3 setJpegExtractorFlags(int i) {
        this.r = i;
        return this;
    }

    @vn1
    public synchronized qp3 setMatroskaExtractorFlags(int i) {
        this.g = i;
        return this;
    }

    @vn1
    public synchronized qp3 setMp3ExtractorFlags(int i) {
        this.j = i;
        return this;
    }

    @vn1
    public synchronized qp3 setMp4ExtractorFlags(int i) {
        this.h = i;
        return this;
    }

    @vn1
    @Deprecated
    public synchronized qp3 setTextTrackTranscodingEnabled(boolean z) {
        return experimentalSetTextTrackTranscodingEnabled(z);
    }

    @vn1
    public synchronized qp3 setTsExtractorFlags(int i) {
        this.l = i;
        return this;
    }

    @vn1
    public synchronized qp3 setTsExtractorMode(int i) {
        this.k = i;
        return this;
    }

    @vn1
    public synchronized qp3 setTsExtractorTimestampSearchBytes(int i) {
        this.n = i;
        return this;
    }

    @vn1
    public synchronized qp3 setTsSubtitleFormats(List<androidx.media3.common.a> list) {
        this.m = qk7.copyOf((Collection) list);
        return this;
    }

    @Override // defpackage.u85
    public synchronized p85[] createExtractors(Uri uri, Map<String, List<String>> map) {
        ArrayList arrayList;
        try {
            int[] iArr = s;
            arrayList = new ArrayList(iArr.length);
            int iInferFileTypeFromResponseHeaders = pi5.inferFileTypeFromResponseHeaders(map);
            if (iInferFileTypeFromResponseHeaders != -1) {
                addExtractorsForFileType(iInferFileTypeFromResponseHeaders, arrayList);
            }
            int iInferFileTypeFromUri = pi5.inferFileTypeFromUri(uri);
            if (iInferFileTypeFromUri != -1 && iInferFileTypeFromUri != iInferFileTypeFromResponseHeaders) {
                addExtractorsForFileType(iInferFileTypeFromUri, arrayList);
            }
            for (int i : iArr) {
                if (i != iInferFileTypeFromResponseHeaders && i != iInferFileTypeFromUri) {
                    addExtractorsForFileType(i, arrayList);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return (p85[]) arrayList.toArray(new p85[0]);
    }

    @Override // defpackage.u85
    @vn1
    public synchronized qp3 experimentalSetCodecsToParseWithinGopSampleDependencies(int i) {
        this.q = i;
        return this;
    }

    @Override // defpackage.u85
    @Deprecated
    public synchronized qp3 experimentalSetTextTrackTranscodingEnabled(boolean z) {
        this.o = z;
        return this;
    }

    @Override // defpackage.u85
    @vn1
    public synchronized qp3 setSubtitleParserFactory(xpf.a aVar) {
        this.p = aVar;
        return this;
    }
}
