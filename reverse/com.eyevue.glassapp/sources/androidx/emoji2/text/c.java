package androidx.emoji2.text;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.view.KeyEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import defpackage.c00;
import defpackage.c70;
import defpackage.fpd;
import defpackage.fqc;
import defpackage.fwg;
import defpackage.gwg;
import defpackage.k07;
import defpackage.kya;
import defpackage.l1b;
import defpackage.m92;
import defpackage.nu7;
import defpackage.smd;
import defpackage.tq4;
import defpackage.vv1;
import defpackage.yq4;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: classes3.dex */
@c00
public class c {
    public static final int A = 1;
    public static final int B = 2;

    @fpd({fpd.a.LIBRARY})
    public static final int C = Integer.MAX_VALUE;
    public static final Object D = new Object();
    public static final Object E = new Object();

    @k07("INSTANCE_LOCK")
    @l1b
    public static volatile c F = null;

    @k07("CONFIG_LOCK")
    public static volatile boolean G = false;
    public static final String H = "EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.";
    public static final String o = "android.support.text.emoji.emojiCompat_metadataVersion";
    public static final String p = "android.support.text.emoji.emojiCompat_replaceAll";
    public static final int q = 3;
    public static final int r = 0;
    public static final int s = 1;
    public static final int t = 2;
    public static final int u = 0;
    public static final int v = 1;
    public static final int w = 2;
    public static final int x = 0;
    public static final int y = 1;
    public static final int z = 0;

    @k07("mInitLock")
    @kya
    public final Set<g> b;

    @kya
    public final C0126c e;

    @kya
    public final j f;

    @kya
    public final m g;
    public final boolean h;
    public final boolean i;

    @l1b
    public final int[] j;
    public final boolean k;
    public final int l;
    public final int m;
    public final f n;

    @kya
    public final ReadWriteLock a = new ReentrantReadWriteLock();

    @k07("mInitLock")
    public volatile int c = 3;

    @kya
    public final Handler d = new Handler(Looper.getMainLooper());

    @fpd({fpd.a.LIBRARY})
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    @smd(19)
    public static final class b extends C0126c {
        public volatile androidx.emoji2.text.d b;
        public volatile androidx.emoji2.text.f c;

        public class a extends k {
            public a() {
            }

            @Override // androidx.emoji2.text.c.k
            public void onFailed(@l1b Throwable th) {
                b.this.a.c(th);
            }

            @Override // androidx.emoji2.text.c.k
            public void onLoaded(@kya androidx.emoji2.text.f fVar) {
                b.this.i(fVar);
            }
        }

        public b(c cVar) {
            super(cVar);
        }

        @Override // androidx.emoji2.text.c.C0126c
        public String a() {
            String strSourceSha = this.c.getMetadataList().sourceSha();
            return strSourceSha == null ? "" : strSourceSha;
        }

        @Override // androidx.emoji2.text.c.C0126c
        public int b(@kya CharSequence charSequence, int i) {
            return this.b.a(charSequence, i);
        }

        @Override // androidx.emoji2.text.c.C0126c
        public int c(@kya CharSequence charSequence, int i) {
            return this.b.d(charSequence, i);
        }

        @Override // androidx.emoji2.text.c.C0126c
        public boolean d(@kya CharSequence charSequence) {
            return this.b.b(charSequence) == 1;
        }

        @Override // androidx.emoji2.text.c.C0126c
        public boolean e(@kya CharSequence charSequence, int i) {
            return this.b.c(charSequence, i) == 1;
        }

        @Override // androidx.emoji2.text.c.C0126c
        public void f() {
            try {
                this.a.f.load(new a());
            } catch (Throwable th) {
                this.a.c(th);
            }
        }

        @Override // androidx.emoji2.text.c.C0126c
        public CharSequence g(@kya CharSequence charSequence, int i, int i2, int i3, boolean z) {
            return this.b.g(charSequence, i, i2, i3, z);
        }

        @Override // androidx.emoji2.text.c.C0126c
        public int getEmojiMatch(CharSequence charSequence, int i) {
            return this.b.c(charSequence, i);
        }

        @Override // androidx.emoji2.text.c.C0126c
        public void h(@kya EditorInfo editorInfo) {
            editorInfo.extras.putInt(c.o, this.c.a());
            editorInfo.extras.putBoolean(c.p, this.a.h);
        }

        public void i(@kya androidx.emoji2.text.f fVar) {
            if (fVar == null) {
                this.a.c(new IllegalArgumentException("metadataRepo cannot be null"));
                return;
            }
            this.c = fVar;
            androidx.emoji2.text.f fVar2 = this.c;
            m mVar = this.a.g;
            f fVar3 = this.a.n;
            c cVar = this.a;
            this.b = new androidx.emoji2.text.d(fVar2, mVar, fVar3, cVar.i, cVar.j, tq4.a());
            this.a.d();
        }
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.c$c, reason: collision with other inner class name */
    public static class C0126c {
        public final c a;

        public C0126c(c cVar) {
            this.a = cVar;
        }

        public String a() {
            return "";
        }

        public int b(@kya CharSequence charSequence, @nu7(from = 0) int i) {
            return -1;
        }

        public int c(@kya CharSequence charSequence, @nu7(from = 0) int i) {
            return -1;
        }

        public boolean d(@kya CharSequence charSequence) {
            return false;
        }

        public boolean e(@kya CharSequence charSequence, int i) {
            return false;
        }

        public void f() {
            this.a.d();
        }

        public CharSequence g(@kya CharSequence charSequence, @nu7(from = 0) int i, @nu7(from = 0) int i2, @nu7(from = 0) int i3, boolean z) {
            return charSequence;
        }

        public int getEmojiMatch(CharSequence charSequence, int i) {
            return 0;
        }

        public void h(@kya EditorInfo editorInfo) {
        }
    }

    public static abstract class d {

        @kya
        public final j a;
        public m b;
        public boolean c;
        public boolean d;

        @l1b
        public int[] e;

        @l1b
        public Set<g> f;
        public boolean g;
        public int h = -16711936;
        public int i = 0;

        @kya
        public f j = new androidx.emoji2.text.b();

        public d(@kya j jVar) {
            fqc.checkNotNull(jVar, "metadataLoader cannot be null.");
            this.a = jVar;
        }

        @kya
        public final j a() {
            return this.a;
        }

        @kya
        public d registerInitCallback(@kya g gVar) {
            fqc.checkNotNull(gVar, "initCallback cannot be null");
            if (this.f == null) {
                this.f = new c70();
            }
            this.f.add(gVar);
            return this;
        }

        @kya
        public d setEmojiSpanIndicatorColor(@m92 int i) {
            this.h = i;
            return this;
        }

        @kya
        public d setEmojiSpanIndicatorEnabled(boolean z) {
            this.g = z;
            return this;
        }

        @kya
        public d setGlyphChecker(@kya f fVar) {
            fqc.checkNotNull(fVar, "GlyphChecker cannot be null");
            this.j = fVar;
            return this;
        }

        @kya
        public d setMetadataLoadStrategy(int i) {
            this.i = i;
            return this;
        }

        @kya
        public d setReplaceAll(boolean z) {
            this.c = z;
            return this;
        }

        @kya
        public d setSpanFactory(@kya m mVar) {
            this.b = mVar;
            return this;
        }

        @kya
        public d setUseEmojiAsDefaultStyle(boolean z) {
            return setUseEmojiAsDefaultStyle(z, null);
        }

        @kya
        public d unregisterInitCallback(@kya g gVar) {
            fqc.checkNotNull(gVar, "initCallback cannot be null");
            Set<g> set = this.f;
            if (set != null) {
                set.remove(gVar);
            }
            return this;
        }

        @kya
        public d setUseEmojiAsDefaultStyle(boolean z, @l1b List<Integer> list) {
            this.d = z;
            if (!z || list == null) {
                this.e = null;
            } else {
                this.e = new int[list.size()];
                Iterator<Integer> it = list.iterator();
                int i = 0;
                while (it.hasNext()) {
                    this.e[i] = it.next().intValue();
                    i++;
                }
                Arrays.sort(this.e);
            }
            return this;
        }
    }

    @fpd({fpd.a.LIBRARY})
    public static class e implements m {
        @Override // androidx.emoji2.text.c.m
        @kya
        @smd(19)
        public yq4 createSpan(@kya fwg fwgVar) {
            return new gwg(fwgVar);
        }
    }

    public interface f {
        boolean hasGlyph(@kya CharSequence charSequence, @nu7(from = 0) int i, @nu7(from = 0) int i2, @nu7(from = 0) int i3);
    }

    public static abstract class g {
        public void onFailed(@l1b Throwable th) {
        }

        public void onInitialized() {
        }
    }

    public static class h implements Runnable {
        public final List<g> a;
        public final Throwable b;
        public final int c;

        public h(@kya g gVar, int i) {
            this(Arrays.asList((g) fqc.checkNotNull(gVar, "initCallback cannot be null")), i, null);
        }

        @Override // java.lang.Runnable
        public void run() {
            int size = this.a.size();
            int i = 0;
            if (this.c != 1) {
                while (i < size) {
                    this.a.get(i).onFailed(this.b);
                    i++;
                }
            } else {
                while (i < size) {
                    this.a.get(i).onInitialized();
                    i++;
                }
            }
        }

        public h(@kya Collection<g> collection, int i) {
            this(collection, i, null);
        }

        public h(@kya Collection<g> collection, int i, @l1b Throwable th) {
            fqc.checkNotNull(collection, "initCallbacks cannot be null");
            this.a = new ArrayList(collection);
            this.c = i;
            this.b = th;
        }
    }

    @fpd({fpd.a.LIBRARY})
    @Retention(RetentionPolicy.SOURCE)
    public @interface i {
    }

    public interface j {
        void load(@kya k kVar);
    }

    public static abstract class k {
        public abstract void onFailed(@l1b Throwable th);

        public abstract void onLoaded(@kya androidx.emoji2.text.f fVar);
    }

    @fpd({fpd.a.LIBRARY})
    @Retention(RetentionPolicy.SOURCE)
    public @interface l {
    }

    public interface m {
        @kya
        @smd(19)
        yq4 createSpan(@kya fwg fwgVar);
    }

    private c(@kya d dVar) {
        this.h = dVar.c;
        this.i = dVar.d;
        this.j = dVar.e;
        this.k = dVar.g;
        this.l = dVar.h;
        this.f = dVar.a;
        this.m = dVar.i;
        this.n = dVar.j;
        c70 c70Var = new c70();
        this.b = c70Var;
        m mVar = dVar.b;
        this.g = mVar == null ? new e() : mVar;
        Set<g> set = dVar.f;
        if (set != null && !set.isEmpty()) {
            c70Var.addAll(dVar.f);
        }
        this.e = new b(this);
        loadMetadata();
    }

    @kya
    public static c get() {
        c cVar;
        synchronized (D) {
            cVar = F;
            fqc.checkState(cVar != null, H);
        }
        return cVar;
    }

    public static boolean handleDeleteSurroundingText(@kya InputConnection inputConnection, @kya Editable editable, @nu7(from = 0) int i2, @nu7(from = 0) int i3, boolean z2) {
        return androidx.emoji2.text.d.e(inputConnection, editable, i2, i3, z2);
    }

    public static boolean handleOnKeyDown(@kya Editable editable, int i2, @kya KeyEvent keyEvent) {
        return androidx.emoji2.text.d.f(editable, i2, keyEvent);
    }

    @l1b
    public static c init(@kya Context context) {
        return init(context, null);
    }

    public static boolean isConfigured() {
        return F != null;
    }

    private boolean isInitialized() {
        return getLoadState() == 1;
    }

    private void loadMetadata() {
        this.a.writeLock().lock();
        try {
            if (this.m == 0) {
                this.c = 0;
            }
            this.a.writeLock().unlock();
            if (getLoadState() == 0) {
                this.e.f();
            }
        } catch (Throwable th) {
            this.a.writeLock().unlock();
            throw th;
        }
    }

    @kya
    public static c reset(@kya d dVar) {
        c cVar;
        synchronized (D) {
            cVar = new c(dVar);
            F = cVar;
        }
        return cVar;
    }

    @fpd({fpd.a.TESTS})
    public static void skipDefaultConfigurationLookup(boolean z2) {
        synchronized (E) {
            G = z2;
        }
    }

    public void c(@l1b Throwable th) {
        ArrayList arrayList = new ArrayList();
        this.a.writeLock().lock();
        try {
            this.c = 2;
            arrayList.addAll(this.b);
            this.b.clear();
            this.a.writeLock().unlock();
            this.d.post(new h(arrayList, this.c, th));
        } catch (Throwable th2) {
            this.a.writeLock().unlock();
            throw th2;
        }
    }

    public void d() {
        ArrayList arrayList = new ArrayList();
        this.a.writeLock().lock();
        try {
            this.c = 1;
            arrayList.addAll(this.b);
            this.b.clear();
            this.a.writeLock().unlock();
            this.d.post(new h(arrayList, this.c));
        } catch (Throwable th) {
            this.a.writeLock().unlock();
            throw th;
        }
    }

    @kya
    public String getAssetSignature() {
        fqc.checkState(isInitialized(), "Not initialized yet");
        return this.e.a();
    }

    public int getEmojiEnd(@kya CharSequence charSequence, @nu7(from = 0) int i2) {
        return this.e.b(charSequence, i2);
    }

    public int getEmojiMatch(@kya CharSequence charSequence, @nu7(from = 0) int i2) {
        fqc.checkState(isInitialized(), "Not initialized yet");
        fqc.checkNotNull(charSequence, "sequence cannot be null");
        return this.e.getEmojiMatch(charSequence, i2);
    }

    @m92
    @fpd({fpd.a.LIBRARY_GROUP})
    public int getEmojiSpanIndicatorColor() {
        return this.l;
    }

    public int getEmojiStart(@kya CharSequence charSequence, @nu7(from = 0) int i2) {
        return this.e.c(charSequence, i2);
    }

    public int getLoadState() {
        this.a.readLock().lock();
        try {
            return this.c;
        } finally {
            this.a.readLock().unlock();
        }
    }

    @Deprecated
    public boolean hasEmojiGlyph(@kya CharSequence charSequence) {
        fqc.checkState(isInitialized(), "Not initialized yet");
        fqc.checkNotNull(charSequence, "sequence cannot be null");
        return this.e.d(charSequence);
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public boolean isEmojiSpanIndicatorEnabled() {
        return this.k;
    }

    public void load() {
        fqc.checkState(this.m == 1, "Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
        if (isInitialized()) {
            return;
        }
        this.a.writeLock().lock();
        try {
            if (this.c == 0) {
                this.a.writeLock().unlock();
                return;
            }
            this.c = 0;
            this.a.writeLock().unlock();
            this.e.f();
        } catch (Throwable th) {
            this.a.writeLock().unlock();
            throw th;
        }
    }

    @vv1
    @l1b
    public CharSequence process(@l1b CharSequence charSequence) {
        return process(charSequence, 0, charSequence == null ? 0 : charSequence.length());
    }

    public void registerInitCallback(@kya g gVar) {
        fqc.checkNotNull(gVar, "initCallback cannot be null");
        this.a.writeLock().lock();
        try {
            if (this.c == 1 || this.c == 2) {
                this.d.post(new h(gVar, this.c));
            } else {
                this.b.add(gVar);
            }
        } finally {
            this.a.writeLock().unlock();
        }
    }

    public void unregisterInitCallback(@kya g gVar) {
        fqc.checkNotNull(gVar, "initCallback cannot be null");
        this.a.writeLock().lock();
        try {
            this.b.remove(gVar);
        } finally {
            this.a.writeLock().unlock();
        }
    }

    public void updateEditorInfo(@kya EditorInfo editorInfo) {
        if (!isInitialized() || editorInfo == null) {
            return;
        }
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        this.e.h(editorInfo);
    }

    @fpd({fpd.a.LIBRARY})
    @l1b
    public static c init(@kya Context context, @l1b androidx.emoji2.text.a.C0125a c0125a) {
        c cVar;
        if (G) {
            return F;
        }
        if (c0125a == null) {
            c0125a = new androidx.emoji2.text.a.C0125a(null);
        }
        d dVarCreate = c0125a.create(context);
        synchronized (E) {
            try {
                if (!G) {
                    if (dVarCreate != null) {
                        init(dVarCreate);
                    }
                    G = true;
                }
                cVar = F;
            } catch (Throwable th) {
                throw th;
            }
        }
        return cVar;
    }

    @vv1
    @l1b
    public CharSequence process(@l1b CharSequence charSequence, @nu7(from = 0) int i2, @nu7(from = 0) int i3) {
        return process(charSequence, i2, i3, Integer.MAX_VALUE);
    }

    @Deprecated
    public boolean hasEmojiGlyph(@kya CharSequence charSequence, @nu7(from = 0) int i2) {
        fqc.checkState(isInitialized(), "Not initialized yet");
        fqc.checkNotNull(charSequence, "sequence cannot be null");
        return this.e.e(charSequence, i2);
    }

    @vv1
    @l1b
    public CharSequence process(@l1b CharSequence charSequence, @nu7(from = 0) int i2, @nu7(from = 0) int i3, @nu7(from = 0) int i4) {
        return process(charSequence, i2, i3, i4, 0);
    }

    @vv1
    @l1b
    public CharSequence process(@l1b CharSequence charSequence, @nu7(from = 0) int i2, @nu7(from = 0) int i3, @nu7(from = 0) int i4, int i5) {
        boolean z2;
        fqc.checkState(isInitialized(), "Not initialized yet");
        fqc.checkArgumentNonnegative(i2, "start cannot be negative");
        fqc.checkArgumentNonnegative(i3, "end cannot be negative");
        fqc.checkArgumentNonnegative(i4, "maxEmojiCount cannot be negative");
        fqc.checkArgument(i2 <= i3, "start should be <= than end");
        if (charSequence == null) {
            return null;
        }
        fqc.checkArgument(i2 <= charSequence.length(), "start should be < than charSequence length");
        fqc.checkArgument(i3 <= charSequence.length(), "end should be < than charSequence length");
        if (charSequence.length() == 0 || i2 == i3) {
            return charSequence;
        }
        if (i5 != 1) {
            z2 = i5 != 2 ? this.h : false;
        } else {
            z2 = true;
        }
        return this.e.g(charSequence, i2, i3, i4, z2);
    }

    @fpd({fpd.a.TESTS})
    @l1b
    public static c reset(@l1b c cVar) {
        c cVar2;
        synchronized (D) {
            F = cVar;
            cVar2 = F;
        }
        return cVar2;
    }

    @kya
    public static c init(@kya d dVar) {
        c cVar = F;
        if (cVar == null) {
            synchronized (D) {
                try {
                    cVar = F;
                    if (cVar == null) {
                        cVar = new c(dVar);
                        F = cVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return cVar;
    }
}
