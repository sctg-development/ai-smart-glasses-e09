package com.google.firebase.sessions;

import android.content.Context;
import android.util.Log;
import com.google.firebase.sessions.b;
import defpackage.a51;
import defpackage.akd;
import defpackage.ame;
import defpackage.bo5;
import defpackage.boe;
import defpackage.dm6;
import defpackage.doe;
import defpackage.dza;
import defpackage.eme;
import defpackage.ene;
import defpackage.fm0;
import defpackage.g40;
import defpackage.gm6;
import defpackage.gre;
import defpackage.hme;
import defpackage.hre;
import defpackage.ime;
import defpackage.j09;
import defpackage.j0d;
import defpackage.jha;
import defpackage.jl5;
import defpackage.k09;
import defpackage.kbg;
import defpackage.kme;
import defpackage.l43;
import defpackage.lbg;
import defpackage.mgd;
import defpackage.mma;
import defpackage.ngd;
import defpackage.nqg;
import defpackage.ooe;
import defpackage.p3f;
import defpackage.pgd;
import defpackage.pj2;
import defpackage.q9h;
import defpackage.qx4;
import defpackage.r13;
import defpackage.r9h;
import defpackage.rx4;
import defpackage.s13;
import defpackage.sg3;
import defpackage.sn5;
import defpackage.t08;
import defpackage.t82;
import defpackage.u01;
import defpackage.vg3;
import defpackage.vuc;
import defpackage.wg3;
import defpackage.x01;
import defpackage.x13;
import defpackage.xle;
import defpackage.y03;
import defpackage.yf3;
import defpackage.yie;
import defpackage.yle;
import defpackage.zle;
import defpackage.zuc;
import defpackage.zzc;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.attribute.FileAttribute;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@pj2(modules = {InterfaceC0265b.class})
@p3f
public interface b {

    @pj2.a
    public interface a {
        @x01
        @dza
        a appContext(@dza Context context);

        @x01
        @dza
        a backgroundDispatcher(@fm0 @dza y03 y03Var);

        @x01
        @dza
        a blockingDispatcher(@a51 @dza y03 y03Var);

        @dza
        b build();

        @x01
        @dza
        a firebaseApp(@dza jl5 jl5Var);

        @x01
        @dza
        a firebaseInstallationsApi(@dza sn5 sn5Var);

        @x01
        @dza
        a transportFactoryProvider(@dza zzc<nqg> zzcVar);
    }

    /* JADX INFO: renamed from: com.google.firebase.sessions.b$b, reason: collision with other inner class name */
    @jha
    public interface InterfaceC0265b {

        @dza
        public static final a a = a.a;

        /* JADX INFO: renamed from: com.google.firebase.sessions.b$b$a */
        public static final class a {
            public static final /* synthetic */ a a = new a();

            private a() {
            }

            private final <T> sg3<T> createDataStore(yie<T> yieVar, akd<T> akdVar, List<? extends yf3<T>> list, r13 r13Var, dm6<? extends File> dm6Var) {
                return loadDataStoreSharedCounter() ? mma.a.create(yieVar, akdVar, list, r13Var, dm6Var) : vg3.a.create(yieVar, akdVar, list, r13Var, dm6Var);
            }

            public static /* synthetic */ sg3 e(a aVar, yie yieVar, akd akdVar, List list, r13 r13Var, dm6 dm6Var, int i, Object obj) {
                if ((i & 4) != 0) {
                    list = t82.emptyList();
                }
                return aVar.createDataStore(yieVar, akdVar, list, r13Var, dm6Var);
            }

            private final boolean loadDataStoreSharedCounter() {
                try {
                    System.loadLibrary("datastore_shared_counter");
                    return true;
                } catch (SecurityException | UnsatisfiedLinkError unused) {
                    return false;
                }
            }

            private final void prepDataStoreFile(File file) throws IOException {
                File parentFile = file.getParentFile();
                if (parentFile == null) {
                    return;
                }
                if (parentFile.exists() && !parentFile.isDirectory() && t08.areEqual(parentFile.getName(), "firebaseSessions") && !parentFile.delete()) {
                    throw new IOException("Failed to delete conflicting file: " + parentFile);
                }
                if (parentFile.isDirectory()) {
                    return;
                }
                try {
                    Files.createDirectories(parentFile.toPath(), new FileAttribute[0]);
                } catch (Exception e) {
                    throw new IOException("Failed to create directory: " + parentFile, e);
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final xle sessionConfigsDataStore$lambda$0(x13 x13Var) {
                t08.checkNotNullParameter(x13Var, "ex");
                Log.w(bo5.d, "CorruptionException in session configs DataStore", x13Var);
                return yle.a.getDefaultValue();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final File sessionConfigsDataStore$lambda$2(Context context) throws IOException {
                File fileDataStoreFile = wg3.dataStoreFile(context, "firebaseSessions/sessionConfigsDataStore.data");
                a.prepDataStoreFile(fileDataStoreFile);
                return fileDataStoreFile;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final zle sessionDataStore$lambda$3(ame ameVar, x13 x13Var) {
                t08.checkNotNullParameter(x13Var, "ex");
                Log.w(bo5.d, "CorruptionException in session data DataStore", x13Var);
                return ameVar.getDefaultValue();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final File sessionDataStore$lambda$5(Context context) throws IOException {
                File fileDataStoreFile = wg3.dataStoreFile(context, "firebaseSessions/sessionDataStore.data");
                a.prepDataStoreFile(fileDataStoreFile);
                return fileDataStoreFile;
            }

            @dza
            @j0d
            @p3f
            public final g40 applicationInfo(@dza jl5 jl5Var) {
                t08.checkNotNullParameter(jl5Var, "firebaseApp");
                return eme.a.getApplicationInfo(jl5Var);
            }

            @dza
            @j0d
            @p3f
            public final sg3<xle> sessionConfigsDataStore(@dza final Context context, @a51 @dza y03 y03Var) {
                t08.checkNotNullParameter(context, "appContext");
                t08.checkNotNullParameter(y03Var, "blockingDispatcher");
                return e(this, yle.a, new akd(new gm6() { // from class: co5
                    @Override // defpackage.gm6
                    public final Object invoke(Object obj) {
                        return b.InterfaceC0265b.a.sessionConfigsDataStore$lambda$0((x13) obj);
                    }
                }), null, s13.CoroutineScope(y03Var), new dm6() { // from class: do5
                    @Override // defpackage.dm6
                    public final Object invoke() {
                        return b.InterfaceC0265b.a.sessionConfigsDataStore$lambda$2(context);
                    }
                }, 4, null);
            }

            @dza
            @j0d
            @p3f
            public final sg3<zle> sessionDataStore(@dza final Context context, @a51 @dza y03 y03Var, @dza final ame ameVar) {
                t08.checkNotNullParameter(context, "appContext");
                t08.checkNotNullParameter(y03Var, "blockingDispatcher");
                t08.checkNotNullParameter(ameVar, "sessionDataSerializer");
                return e(this, ameVar, new akd(new gm6() { // from class: eo5
                    @Override // defpackage.gm6
                    public final Object invoke(Object obj) {
                        return b.InterfaceC0265b.a.sessionDataStore$lambda$3(ameVar, (x13) obj);
                    }
                }), null, s13.CoroutineScope(y03Var), new dm6() { // from class: fo5
                    @Override // defpackage.dm6
                    public final Object invoke() {
                        return b.InterfaceC0265b.a.sessionDataStore$lambda$5(context);
                    }
                }, 4, null);
            }

            @dza
            @j0d
            @p3f
            public final kbg timeProvider() {
                return lbg.a;
            }

            @dza
            @j0d
            @p3f
            public final q9h uuidGenerator() {
                return r9h.a;
            }
        }

        @u01
        @dza
        @p3f
        l43 crashlyticsSettingsFetcher(@dza ngd ngdVar);

        @u01
        @dza
        @p3f
        rx4 eventGDTLoggerInterface(@dza qx4 qx4Var);

        @dza
        @k09
        @u01
        @p3f
        ooe localOverrideSettings(@dza j09 j09Var);

        @u01
        @dza
        @p3f
        vuc processDataManager(@dza zuc zucVar);

        @pgd
        @dza
        @u01
        @p3f
        ooe remoteSettings(@dza mgd mgdVar);

        @u01
        @dza
        @p3f
        hme sessionFirelogPublisher(@dza ime imeVar);

        @u01
        @dza
        @p3f
        boe settingsCache(@dza doe doeVar);

        @u01
        @dza
        @p3f
        gre sharedSessionRepository(@dza hre hreVar);
    }

    @dza
    bo5 getFirebaseSessions();

    @dza
    hme getSessionFirelogPublisher();

    @dza
    kme getSessionGenerator();

    @dza
    ene getSessionsSettings();

    @dza
    gre getSharedSessionRepository();
}
