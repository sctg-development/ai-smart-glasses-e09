package defpackage;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.database.CharArrayBuffer;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.database.SQLException;
import android.database.sqlite.SQLiteTransactionListener;
import android.net.Uri;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.util.Pair;
import androidx.core.graphics.drawable.IconCompat;
import com.google.android.gms.actions.SearchIntents;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public final class dh0 implements crf, fx3 {

    @dza
    public final crf a;

    @dza
    @cb8
    public final ch0 b;

    @dza
    public final a c;

    public static final class a implements brf {

        @dza
        public final ch0 a;

        /* JADX INFO: renamed from: dh0$a$a, reason: collision with other inner class name */
        public static final class C0321a extends ah8 implements gm6<brf, List<? extends Pair<String, String>>> {
            public static final C0321a a = new C0321a();

            public C0321a() {
                super(1);
            }

            @Override // defpackage.gm6
            @k1b
            public final List<Pair<String, String>> invoke(@dza brf brfVar) {
                t08.checkNotNullParameter(brfVar, IconCompat.A);
                return brfVar.getAttachedDbs();
            }
        }

        public static final class b extends ah8 implements gm6<brf, Integer> {
            public final /* synthetic */ String a;
            public final /* synthetic */ String b;
            public final /* synthetic */ Object[] c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(String str, String str2, Object[] objArr) {
                super(1);
                this.a = str;
                this.b = str2;
                this.c = objArr;
            }

            @Override // defpackage.gm6
            @dza
            public final Integer invoke(@dza brf brfVar) {
                t08.checkNotNullParameter(brfVar, "db");
                return Integer.valueOf(brfVar.delete(this.a, this.b, this.c));
            }
        }

        public static final class c extends ah8 implements gm6<brf, Object> {
            public final /* synthetic */ String a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(String str) {
                super(1);
                this.a = str;
            }

            @Override // defpackage.gm6
            @k1b
            public final Object invoke(@dza brf brfVar) {
                t08.checkNotNullParameter(brfVar, "db");
                brfVar.execSQL(this.a);
                return null;
            }
        }

        public static final class d extends ah8 implements gm6<brf, Object> {
            public final /* synthetic */ String a;
            public final /* synthetic */ Object[] b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(String str, Object[] objArr) {
                super(1);
                this.a = str;
                this.b = objArr;
            }

            @Override // defpackage.gm6
            @k1b
            public final Object invoke(@dza brf brfVar) {
                t08.checkNotNullParameter(brfVar, "db");
                brfVar.execSQL(this.a, this.b);
                return null;
            }
        }

        public /* synthetic */ class e extends eo6 implements gm6<brf, Boolean> {
            public static final e a = new e();

            public e() {
                super(1, brf.class, "inTransaction", "inTransaction()Z", 0);
            }

            @Override // defpackage.gm6
            @dza
            public final Boolean invoke(@dza brf brfVar) {
                t08.checkNotNullParameter(brfVar, "p0");
                return Boolean.valueOf(brfVar.inTransaction());
            }
        }

        public static final class f extends ah8 implements gm6<brf, Long> {
            public final /* synthetic */ String a;
            public final /* synthetic */ int b;
            public final /* synthetic */ ContentValues c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public f(String str, int i, ContentValues contentValues) {
                super(1);
                this.a = str;
                this.b = i;
                this.c = contentValues;
            }

            @Override // defpackage.gm6
            @dza
            public final Long invoke(@dza brf brfVar) {
                t08.checkNotNullParameter(brfVar, "db");
                return Long.valueOf(brfVar.insert(this.a, this.b, this.c));
            }
        }

        public static final class g extends ah8 implements gm6<brf, Boolean> {
            public static final g a = new g();

            public g() {
                super(1);
            }

            @Override // defpackage.gm6
            @dza
            public final Boolean invoke(@dza brf brfVar) {
                t08.checkNotNullParameter(brfVar, IconCompat.A);
                return Boolean.valueOf(brfVar.isDatabaseIntegrityOk());
            }
        }

        public static final class i extends ah8 implements gm6<brf, Boolean> {
            public static final i a = new i();

            public i() {
                super(1);
            }

            @Override // defpackage.gm6
            @dza
            public final Boolean invoke(@dza brf brfVar) {
                t08.checkNotNullParameter(brfVar, IconCompat.A);
                return Boolean.valueOf(brfVar.isReadOnly());
            }
        }

        public static final class j extends ah8 implements gm6<brf, Boolean> {
            public static final j a = new j();

            public j() {
                super(1);
            }

            @Override // defpackage.gm6
            @dza
            public final Boolean invoke(@dza brf brfVar) {
                t08.checkNotNullParameter(brfVar, "db");
                return Boolean.valueOf(brfVar.isWriteAheadLoggingEnabled());
            }
        }

        public static final class l extends ah8 implements gm6<brf, Boolean> {
            public final /* synthetic */ int a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public l(int i) {
                super(1);
                this.a = i;
            }

            @Override // defpackage.gm6
            @dza
            public final Boolean invoke(@dza brf brfVar) {
                t08.checkNotNullParameter(brfVar, "db");
                return Boolean.valueOf(brfVar.needUpgrade(this.a));
            }
        }

        public static final class n extends ah8 implements gm6<brf, Object> {
            public final /* synthetic */ long a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public n(long j) {
                super(1);
                this.a = j;
            }

            @Override // defpackage.gm6
            @k1b
            public final Object invoke(@dza brf brfVar) {
                t08.checkNotNullParameter(brfVar, "db");
                brfVar.setPageSize(this.a);
                return null;
            }
        }

        public static final class o extends ah8 implements gm6<brf, String> {
            public static final o a = new o();

            public o() {
                super(1);
            }

            @Override // defpackage.gm6
            @k1b
            public final String invoke(@dza brf brfVar) {
                t08.checkNotNullParameter(brfVar, IconCompat.A);
                return brfVar.getPath();
            }
        }

        public static final class p extends ah8 implements gm6<brf, Object> {
            public static final p a = new p();

            public p() {
                super(1);
            }

            @Override // defpackage.gm6
            @k1b
            public final Object invoke(@dza brf brfVar) {
                t08.checkNotNullParameter(brfVar, "it");
                return null;
            }
        }

        public static final class q extends ah8 implements gm6<brf, Object> {
            public final /* synthetic */ boolean a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public q(boolean z) {
                super(1);
                this.a = z;
            }

            @Override // defpackage.gm6
            @k1b
            public final Object invoke(@dza brf brfVar) {
                t08.checkNotNullParameter(brfVar, "db");
                brfVar.setForeignKeyConstraintsEnabled(this.a);
                return null;
            }
        }

        public static final class r extends ah8 implements gm6<brf, Object> {
            public final /* synthetic */ Locale a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public r(Locale locale) {
                super(1);
                this.a = locale;
            }

            @Override // defpackage.gm6
            @k1b
            public final Object invoke(@dza brf brfVar) {
                t08.checkNotNullParameter(brfVar, "db");
                brfVar.setLocale(this.a);
                return null;
            }
        }

        public static final class s extends ah8 implements gm6<brf, Object> {
            public final /* synthetic */ int a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public s(int i) {
                super(1);
                this.a = i;
            }

            @Override // defpackage.gm6
            @k1b
            public final Object invoke(@dza brf brfVar) {
                t08.checkNotNullParameter(brfVar, "db");
                brfVar.setMaxSqlCacheSize(this.a);
                return null;
            }
        }

        public static final class t extends ah8 implements gm6<brf, Long> {
            public final /* synthetic */ long a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public t(long j) {
                super(1);
                this.a = j;
            }

            @Override // defpackage.gm6
            @dza
            public final Long invoke(@dza brf brfVar) {
                t08.checkNotNullParameter(brfVar, "db");
                return Long.valueOf(brfVar.setMaximumSize(this.a));
            }
        }

        public static final class u extends ah8 implements gm6<brf, Integer> {
            public final /* synthetic */ String a;
            public final /* synthetic */ int b;
            public final /* synthetic */ ContentValues c;
            public final /* synthetic */ String d;
            public final /* synthetic */ Object[] e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public u(String str, int i, ContentValues contentValues, String str2, Object[] objArr) {
                super(1);
                this.a = str;
                this.b = i;
                this.c = contentValues;
                this.d = str2;
                this.e = objArr;
            }

            @Override // defpackage.gm6
            @dza
            public final Integer invoke(@dza brf brfVar) {
                t08.checkNotNullParameter(brfVar, "db");
                return Integer.valueOf(brfVar.update(this.a, this.b, this.c, this.d, this.e));
            }
        }

        public static final class w extends ah8 implements gm6<brf, Object> {
            public final /* synthetic */ int a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public w(int i) {
                super(1);
                this.a = i;
            }

            @Override // defpackage.gm6
            @k1b
            public final Object invoke(@dza brf brfVar) {
                t08.checkNotNullParameter(brfVar, "db");
                brfVar.setVersion(this.a);
                return null;
            }
        }

        public /* synthetic */ class x extends eo6 implements gm6<brf, Boolean> {
            public static final x a = new x();

            public x() {
                super(1, brf.class, "yieldIfContendedSafely", "yieldIfContendedSafely()Z", 0);
            }

            @Override // defpackage.gm6
            @dza
            public final Boolean invoke(@dza brf brfVar) {
                t08.checkNotNullParameter(brfVar, "p0");
                return Boolean.valueOf(brfVar.yieldIfContendedSafely());
            }
        }

        public /* synthetic */ class y extends eo6 implements gm6<brf, Boolean> {
            public static final y a = new y();

            public y() {
                super(1, brf.class, "yieldIfContendedSafely", "yieldIfContendedSafely()Z", 0);
            }

            @Override // defpackage.gm6
            @dza
            public final Boolean invoke(@dza brf brfVar) {
                t08.checkNotNullParameter(brfVar, "p0");
                return Boolean.valueOf(brfVar.yieldIfContendedSafely());
            }
        }

        public a(@dza ch0 ch0Var) {
            t08.checkNotNullParameter(ch0Var, "autoCloser");
            this.a = ch0Var;
        }

        @Override // defpackage.brf
        public void beginTransaction() {
            try {
                this.a.incrementCountAndEnsureDbIsOpen().beginTransaction();
            } catch (Throwable th) {
                this.a.decrementCountAndScheduleClose();
                throw th;
            }
        }

        @Override // defpackage.brf
        public void beginTransactionNonExclusive() {
            try {
                this.a.incrementCountAndEnsureDbIsOpen().beginTransactionNonExclusive();
            } catch (Throwable th) {
                this.a.decrementCountAndScheduleClose();
                throw th;
            }
        }

        @Override // defpackage.brf
        public void beginTransactionWithListener(@dza SQLiteTransactionListener sQLiteTransactionListener) {
            t08.checkNotNullParameter(sQLiteTransactionListener, "transactionListener");
            try {
                this.a.incrementCountAndEnsureDbIsOpen().beginTransactionWithListener(sQLiteTransactionListener);
            } catch (Throwable th) {
                this.a.decrementCountAndScheduleClose();
                throw th;
            }
        }

        @Override // defpackage.brf
        public void beginTransactionWithListenerNonExclusive(@dza SQLiteTransactionListener sQLiteTransactionListener) {
            t08.checkNotNullParameter(sQLiteTransactionListener, "transactionListener");
            try {
                this.a.incrementCountAndEnsureDbIsOpen().beginTransactionWithListenerNonExclusive(sQLiteTransactionListener);
            } catch (Throwable th) {
                this.a.decrementCountAndScheduleClose();
                throw th;
            }
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.a.closeDatabaseIfOpen();
        }

        @Override // defpackage.brf
        @dza
        public grf compileStatement(@dza String str) {
            t08.checkNotNullParameter(str, "sql");
            return new b(str, this.a);
        }

        @Override // defpackage.brf
        public int delete(@dza String str, @k1b String str2, @k1b Object[] objArr) {
            t08.checkNotNullParameter(str, "table");
            return ((Number) this.a.executeRefCountingFunction(new b(str, str2, objArr))).intValue();
        }

        @Override // defpackage.brf
        public void disableWriteAheadLogging() {
            throw new UnsupportedOperationException("Enable/disable write ahead logging on the OpenHelper instead of on the database directly.");
        }

        @Override // defpackage.brf
        public boolean enableWriteAheadLogging() {
            throw new UnsupportedOperationException("Enable/disable write ahead logging on the OpenHelper instead of on the database directly.");
        }

        @Override // defpackage.brf
        public void endTransaction() {
            if (this.a.getDelegateDatabase$room_runtime_release() == null) {
                throw new IllegalStateException("End transaction called but delegateDb is null");
            }
            try {
                brf delegateDatabase$room_runtime_release = this.a.getDelegateDatabase$room_runtime_release();
                t08.checkNotNull(delegateDatabase$room_runtime_release);
                delegateDatabase$room_runtime_release.endTransaction();
            } finally {
                this.a.decrementCountAndScheduleClose();
            }
        }

        @Override // defpackage.brf
        public void execSQL(@dza String str) throws SQLException {
            t08.checkNotNullParameter(str, "sql");
            this.a.executeRefCountingFunction(new c(str));
        }

        @Override // defpackage.brf
        @k1b
        public List<Pair<String, String>> getAttachedDbs() {
            return (List) this.a.executeRefCountingFunction(C0321a.a);
        }

        @Override // defpackage.brf
        public long getMaximumSize() {
            return ((Number) this.a.executeRefCountingFunction(new hyc() { // from class: dh0.a.k
                @Override // defpackage.hyc, defpackage.rc8
                @k1b
                public Object get(@k1b Object obj) {
                    return Long.valueOf(((brf) obj).getMaximumSize());
                }
            })).longValue();
        }

        @Override // defpackage.brf
        public long getPageSize() {
            return ((Number) this.a.executeRefCountingFunction(new wpa() { // from class: dh0.a.m
                @Override // defpackage.wpa, defpackage.rc8
                @k1b
                public Object get(@k1b Object obj) {
                    return Long.valueOf(((brf) obj).getPageSize());
                }

                @Override // defpackage.wpa, defpackage.lc8
                public void set(@k1b Object obj, @k1b Object obj2) {
                    ((brf) obj).setPageSize(((Number) obj2).longValue());
                }
            })).longValue();
        }

        @Override // defpackage.brf
        @k1b
        public String getPath() {
            return (String) this.a.executeRefCountingFunction(o.a);
        }

        @Override // defpackage.brf
        public int getVersion() {
            return ((Number) this.a.executeRefCountingFunction(new wpa() { // from class: dh0.a.v
                @Override // defpackage.wpa, defpackage.rc8
                @k1b
                public Object get(@k1b Object obj) {
                    return Integer.valueOf(((brf) obj).getVersion());
                }

                @Override // defpackage.wpa, defpackage.lc8
                public void set(@k1b Object obj, @k1b Object obj2) {
                    ((brf) obj).setVersion(((Number) obj2).intValue());
                }
            })).intValue();
        }

        @Override // defpackage.brf
        public boolean inTransaction() {
            if (this.a.getDelegateDatabase$room_runtime_release() == null) {
                return false;
            }
            return ((Boolean) this.a.executeRefCountingFunction(e.a)).booleanValue();
        }

        @Override // defpackage.brf
        public long insert(@dza String str, int i2, @dza ContentValues contentValues) throws SQLException {
            t08.checkNotNullParameter(str, "table");
            t08.checkNotNullParameter(contentValues, androidx.lifecycle.x.g);
            return ((Number) this.a.executeRefCountingFunction(new f(str, i2, contentValues))).longValue();
        }

        @Override // defpackage.brf
        public boolean isDatabaseIntegrityOk() {
            return ((Boolean) this.a.executeRefCountingFunction(g.a)).booleanValue();
        }

        @Override // defpackage.brf
        public boolean isDbLockedByCurrentThread() {
            if (this.a.getDelegateDatabase$room_runtime_release() == null) {
                return false;
            }
            return ((Boolean) this.a.executeRefCountingFunction(new hyc() { // from class: dh0.a.h
                @Override // defpackage.hyc, defpackage.rc8
                @k1b
                public Object get(@k1b Object obj) {
                    return Boolean.valueOf(((brf) obj).isDbLockedByCurrentThread());
                }
            })).booleanValue();
        }

        @Override // defpackage.brf
        public boolean isOpen() {
            brf delegateDatabase$room_runtime_release = this.a.getDelegateDatabase$room_runtime_release();
            if (delegateDatabase$room_runtime_release == null) {
                return false;
            }
            return delegateDatabase$room_runtime_release.isOpen();
        }

        @Override // defpackage.brf
        public boolean isReadOnly() {
            return ((Boolean) this.a.executeRefCountingFunction(i.a)).booleanValue();
        }

        @Override // defpackage.brf
        @smd(api = 16)
        public boolean isWriteAheadLoggingEnabled() {
            return ((Boolean) this.a.executeRefCountingFunction(j.a)).booleanValue();
        }

        @Override // defpackage.brf
        public boolean needUpgrade(int i2) {
            return ((Boolean) this.a.executeRefCountingFunction(new l(i2))).booleanValue();
        }

        public final void pokeOpen() {
            this.a.executeRefCountingFunction(p.a);
        }

        @Override // defpackage.brf
        @dza
        public Cursor query(@dza String str) {
            t08.checkNotNullParameter(str, SearchIntents.EXTRA_QUERY);
            try {
                return new c(this.a.incrementCountAndEnsureDbIsOpen().query(str), this.a);
            } catch (Throwable th) {
                this.a.decrementCountAndScheduleClose();
                throw th;
            }
        }

        @Override // defpackage.brf
        @smd(api = 16)
        public void setForeignKeyConstraintsEnabled(boolean z) {
            this.a.executeRefCountingFunction(new q(z));
        }

        @Override // defpackage.brf
        public void setLocale(@dza Locale locale) {
            t08.checkNotNullParameter(locale, dr1.B);
            this.a.executeRefCountingFunction(new r(locale));
        }

        @Override // defpackage.brf
        public void setMaxSqlCacheSize(int i2) {
            this.a.executeRefCountingFunction(new s(i2));
        }

        @Override // defpackage.brf
        public long setMaximumSize(long j2) {
            return ((Number) this.a.executeRefCountingFunction(new t(j2))).longValue();
        }

        @Override // defpackage.brf
        public void setPageSize(long j2) {
            this.a.executeRefCountingFunction(new n(j2));
        }

        @Override // defpackage.brf
        public void setTransactionSuccessful() {
            u1h u1hVar;
            brf delegateDatabase$room_runtime_release = this.a.getDelegateDatabase$room_runtime_release();
            if (delegateDatabase$room_runtime_release != null) {
                delegateDatabase$room_runtime_release.setTransactionSuccessful();
                u1hVar = u1h.a;
            } else {
                u1hVar = null;
            }
            if (u1hVar == null) {
                throw new IllegalStateException("setTransactionSuccessful called but delegateDb is null");
            }
        }

        @Override // defpackage.brf
        public void setVersion(int i2) {
            this.a.executeRefCountingFunction(new w(i2));
        }

        @Override // defpackage.brf
        public int update(@dza String str, int i2, @dza ContentValues contentValues, @k1b String str2, @k1b Object[] objArr) {
            t08.checkNotNullParameter(str, "table");
            t08.checkNotNullParameter(contentValues, androidx.lifecycle.x.g);
            return ((Number) this.a.executeRefCountingFunction(new u(str, i2, contentValues, str2, objArr))).intValue();
        }

        @Override // defpackage.brf
        public boolean yieldIfContendedSafely() {
            return ((Boolean) this.a.executeRefCountingFunction(x.a)).booleanValue();
        }

        @Override // defpackage.brf
        public void execSQL(@dza String str, @dza Object[] objArr) throws SQLException {
            t08.checkNotNullParameter(str, "sql");
            t08.checkNotNullParameter(objArr, "bindArgs");
            this.a.executeRefCountingFunction(new d(str, objArr));
        }

        @Override // defpackage.brf
        public boolean yieldIfContendedSafely(long j2) {
            return ((Boolean) this.a.executeRefCountingFunction(y.a)).booleanValue();
        }

        @Override // defpackage.brf
        @dza
        public Cursor query(@dza String str, @dza Object[] objArr) {
            t08.checkNotNullParameter(str, SearchIntents.EXTRA_QUERY);
            t08.checkNotNullParameter(objArr, "bindArgs");
            try {
                return new c(this.a.incrementCountAndEnsureDbIsOpen().query(str, objArr), this.a);
            } catch (Throwable th) {
                this.a.decrementCountAndScheduleClose();
                throw th;
            }
        }

        @Override // defpackage.brf
        @dza
        public Cursor query(@dza erf erfVar) {
            t08.checkNotNullParameter(erfVar, SearchIntents.EXTRA_QUERY);
            try {
                return new c(this.a.incrementCountAndEnsureDbIsOpen().query(erfVar), this.a);
            } catch (Throwable th) {
                this.a.decrementCountAndScheduleClose();
                throw th;
            }
        }

        @Override // defpackage.brf
        @smd(api = 24)
        @dza
        public Cursor query(@dza erf erfVar, @k1b CancellationSignal cancellationSignal) {
            t08.checkNotNullParameter(erfVar, SearchIntents.EXTRA_QUERY);
            try {
                return new c(this.a.incrementCountAndEnsureDbIsOpen().query(erfVar, cancellationSignal), this.a);
            } catch (Throwable th) {
                this.a.decrementCountAndScheduleClose();
                throw th;
            }
        }
    }

    public static final class b implements grf {

        @dza
        public final String a;

        @dza
        public final ch0 b;

        @dza
        public final ArrayList<Object> c;

        public static final class a extends ah8 implements gm6<grf, Object> {
            public static final a a = new a();

            public a() {
                super(1);
            }

            @Override // defpackage.gm6
            @k1b
            public final Object invoke(@dza grf grfVar) {
                t08.checkNotNullParameter(grfVar, "statement");
                grfVar.execute();
                return null;
            }
        }

        /* JADX INFO: renamed from: dh0$b$b, reason: collision with other inner class name */
        public static final class C0322b extends ah8 implements gm6<grf, Long> {
            public static final C0322b a = new C0322b();

            public C0322b() {
                super(1);
            }

            @Override // defpackage.gm6
            @dza
            public final Long invoke(@dza grf grfVar) {
                t08.checkNotNullParameter(grfVar, IconCompat.A);
                return Long.valueOf(grfVar.executeInsert());
            }
        }

        /* JADX INFO: Add missing generic type declarations: [T] */
        public static final class c<T> extends ah8 implements gm6<brf, T> {
            public final /* synthetic */ gm6<grf, T> b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public c(gm6<? super grf, ? extends T> gm6Var) {
                super(1);
                this.b = gm6Var;
            }

            @Override // defpackage.gm6
            public final T invoke(@dza brf brfVar) {
                t08.checkNotNullParameter(brfVar, "db");
                grf grfVarCompileStatement = brfVar.compileStatement(b.this.a);
                b.this.doBinds(grfVarCompileStatement);
                return this.b.invoke(grfVarCompileStatement);
            }
        }

        public static final class d extends ah8 implements gm6<grf, Integer> {
            public static final d a = new d();

            public d() {
                super(1);
            }

            @Override // defpackage.gm6
            @dza
            public final Integer invoke(@dza grf grfVar) {
                t08.checkNotNullParameter(grfVar, IconCompat.A);
                return Integer.valueOf(grfVar.executeUpdateDelete());
            }
        }

        public static final class e extends ah8 implements gm6<grf, Long> {
            public static final e a = new e();

            public e() {
                super(1);
            }

            @Override // defpackage.gm6
            @dza
            public final Long invoke(@dza grf grfVar) {
                t08.checkNotNullParameter(grfVar, IconCompat.A);
                return Long.valueOf(grfVar.simpleQueryForLong());
            }
        }

        public static final class f extends ah8 implements gm6<grf, String> {
            public static final f a = new f();

            public f() {
                super(1);
            }

            @Override // defpackage.gm6
            @k1b
            public final String invoke(@dza grf grfVar) {
                t08.checkNotNullParameter(grfVar, IconCompat.A);
                return grfVar.simpleQueryForString();
            }
        }

        public b(@dza String str, @dza ch0 ch0Var) {
            t08.checkNotNullParameter(str, "sql");
            t08.checkNotNullParameter(ch0Var, "autoCloser");
            this.a = str;
            this.b = ch0Var;
            this.c = new ArrayList<>();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void doBinds(grf grfVar) {
            Iterator<T> it = this.c.iterator();
            int i = 0;
            while (it.hasNext()) {
                it.next();
                int i2 = i + 1;
                if (i < 0) {
                    t82.throwIndexOverflow();
                }
                Object obj = this.c.get(i);
                if (obj == null) {
                    grfVar.bindNull(i2);
                } else if (obj instanceof Long) {
                    grfVar.bindLong(i2, ((Number) obj).longValue());
                } else if (obj instanceof Double) {
                    grfVar.bindDouble(i2, ((Number) obj).doubleValue());
                } else if (obj instanceof String) {
                    grfVar.bindString(i2, (String) obj);
                } else if (obj instanceof byte[]) {
                    grfVar.bindBlob(i2, (byte[]) obj);
                }
                i = i2;
            }
        }

        private final <T> T executeSqliteStatementWithRefCount(gm6<? super grf, ? extends T> gm6Var) {
            return (T) this.b.executeRefCountingFunction(new c(gm6Var));
        }

        private final void saveBinds(int i, Object obj) {
            int size;
            int i2 = i - 1;
            if (i2 >= this.c.size() && (size = this.c.size()) <= i2) {
                while (true) {
                    this.c.add(null);
                    if (size == i2) {
                        break;
                    } else {
                        size++;
                    }
                }
            }
            this.c.set(i2, obj);
        }

        @Override // defpackage.drf
        public void bindBlob(int i, @dza byte[] bArr) {
            t08.checkNotNullParameter(bArr, "value");
            saveBinds(i, bArr);
        }

        @Override // defpackage.drf
        public void bindDouble(int i, double d2) {
            saveBinds(i, Double.valueOf(d2));
        }

        @Override // defpackage.drf
        public void bindLong(int i, long j) {
            saveBinds(i, Long.valueOf(j));
        }

        @Override // defpackage.drf
        public void bindNull(int i) {
            saveBinds(i, null);
        }

        @Override // defpackage.drf
        public void bindString(int i, @dza String str) {
            t08.checkNotNullParameter(str, "value");
            saveBinds(i, str);
        }

        @Override // defpackage.drf
        public void clearBindings() {
            this.c.clear();
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
        }

        @Override // defpackage.grf
        public void execute() {
            executeSqliteStatementWithRefCount(a.a);
        }

        @Override // defpackage.grf
        public long executeInsert() {
            return ((Number) executeSqliteStatementWithRefCount(C0322b.a)).longValue();
        }

        @Override // defpackage.grf
        public int executeUpdateDelete() {
            return ((Number) executeSqliteStatementWithRefCount(d.a)).intValue();
        }

        @Override // defpackage.grf
        public long simpleQueryForLong() {
            return ((Number) executeSqliteStatementWithRefCount(e.a)).longValue();
        }

        @Override // defpackage.grf
        @k1b
        public String simpleQueryForString() {
            return (String) executeSqliteStatementWithRefCount(f.a);
        }
    }

    public static final class c implements Cursor {

        @dza
        public final Cursor a;

        @dza
        public final ch0 b;

        public c(@dza Cursor cursor, @dza ch0 ch0Var) {
            t08.checkNotNullParameter(cursor, "delegate");
            t08.checkNotNullParameter(ch0Var, "autoCloser");
            this.a = cursor;
            this.b = ch0Var;
        }

        @Override // android.database.Cursor, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.a.close();
            this.b.decrementCountAndScheduleClose();
        }

        @Override // android.database.Cursor
        public void copyStringToBuffer(int i, CharArrayBuffer charArrayBuffer) {
            this.a.copyStringToBuffer(i, charArrayBuffer);
        }

        @Override // android.database.Cursor
        @qz3(message = "Deprecated in Java")
        public void deactivate() {
            this.a.deactivate();
        }

        @Override // android.database.Cursor
        public byte[] getBlob(int i) {
            return this.a.getBlob(i);
        }

        @Override // android.database.Cursor
        public int getColumnCount() {
            return this.a.getColumnCount();
        }

        @Override // android.database.Cursor
        public int getColumnIndex(String str) {
            return this.a.getColumnIndex(str);
        }

        @Override // android.database.Cursor
        public int getColumnIndexOrThrow(String str) {
            return this.a.getColumnIndexOrThrow(str);
        }

        @Override // android.database.Cursor
        public String getColumnName(int i) {
            return this.a.getColumnName(i);
        }

        @Override // android.database.Cursor
        public String[] getColumnNames() {
            return this.a.getColumnNames();
        }

        @Override // android.database.Cursor
        public int getCount() {
            return this.a.getCount();
        }

        @Override // android.database.Cursor
        public double getDouble(int i) {
            return this.a.getDouble(i);
        }

        @Override // android.database.Cursor
        public Bundle getExtras() {
            return this.a.getExtras();
        }

        @Override // android.database.Cursor
        public float getFloat(int i) {
            return this.a.getFloat(i);
        }

        @Override // android.database.Cursor
        public int getInt(int i) {
            return this.a.getInt(i);
        }

        @Override // android.database.Cursor
        public long getLong(int i) {
            return this.a.getLong(i);
        }

        @Override // android.database.Cursor
        @smd(api = 19)
        @dza
        public Uri getNotificationUri() {
            return arf.b.getNotificationUri(this.a);
        }

        @Override // android.database.Cursor
        @smd(api = 29)
        @dza
        public List<Uri> getNotificationUris() {
            return arf.e.getNotificationUris(this.a);
        }

        @Override // android.database.Cursor
        public int getPosition() {
            return this.a.getPosition();
        }

        @Override // android.database.Cursor
        public short getShort(int i) {
            return this.a.getShort(i);
        }

        @Override // android.database.Cursor
        public String getString(int i) {
            return this.a.getString(i);
        }

        @Override // android.database.Cursor
        public int getType(int i) {
            return this.a.getType(i);
        }

        @Override // android.database.Cursor
        public boolean getWantsAllOnMoveCalls() {
            return this.a.getWantsAllOnMoveCalls();
        }

        @Override // android.database.Cursor
        public boolean isAfterLast() {
            return this.a.isAfterLast();
        }

        @Override // android.database.Cursor
        public boolean isBeforeFirst() {
            return this.a.isBeforeFirst();
        }

        @Override // android.database.Cursor
        public boolean isClosed() {
            return this.a.isClosed();
        }

        @Override // android.database.Cursor
        public boolean isFirst() {
            return this.a.isFirst();
        }

        @Override // android.database.Cursor
        public boolean isLast() {
            return this.a.isLast();
        }

        @Override // android.database.Cursor
        public boolean isNull(int i) {
            return this.a.isNull(i);
        }

        @Override // android.database.Cursor
        public boolean move(int i) {
            return this.a.move(i);
        }

        @Override // android.database.Cursor
        public boolean moveToFirst() {
            return this.a.moveToFirst();
        }

        @Override // android.database.Cursor
        public boolean moveToLast() {
            return this.a.moveToLast();
        }

        @Override // android.database.Cursor
        public boolean moveToNext() {
            return this.a.moveToNext();
        }

        @Override // android.database.Cursor
        public boolean moveToPosition(int i) {
            return this.a.moveToPosition(i);
        }

        @Override // android.database.Cursor
        public boolean moveToPrevious() {
            return this.a.moveToPrevious();
        }

        @Override // android.database.Cursor
        public void registerContentObserver(ContentObserver contentObserver) {
            this.a.registerContentObserver(contentObserver);
        }

        @Override // android.database.Cursor
        public void registerDataSetObserver(DataSetObserver dataSetObserver) {
            this.a.registerDataSetObserver(dataSetObserver);
        }

        @Override // android.database.Cursor
        @qz3(message = "Deprecated in Java")
        public boolean requery() {
            return this.a.requery();
        }

        @Override // android.database.Cursor
        public Bundle respond(Bundle bundle) {
            return this.a.respond(bundle);
        }

        @Override // android.database.Cursor
        @smd(api = 23)
        public void setExtras(@dza Bundle bundle) {
            t08.checkNotNullParameter(bundle, "extras");
            arf.d.setExtras(this.a, bundle);
        }

        @Override // android.database.Cursor
        public void setNotificationUri(ContentResolver contentResolver, Uri uri) {
            this.a.setNotificationUri(contentResolver, uri);
        }

        @Override // android.database.Cursor
        @smd(api = 29)
        public void setNotificationUris(@dza ContentResolver contentResolver, @dza List<? extends Uri> list) {
            t08.checkNotNullParameter(contentResolver, "cr");
            t08.checkNotNullParameter(list, "uris");
            arf.e.setNotificationUris(this.a, contentResolver, list);
        }

        @Override // android.database.Cursor
        public void unregisterContentObserver(ContentObserver contentObserver) {
            this.a.unregisterContentObserver(contentObserver);
        }

        @Override // android.database.Cursor
        public void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
            this.a.unregisterDataSetObserver(dataSetObserver);
        }
    }

    public dh0(@dza crf crfVar, @dza ch0 ch0Var) {
        t08.checkNotNullParameter(crfVar, "delegate");
        t08.checkNotNullParameter(ch0Var, "autoCloser");
        this.a = crfVar;
        this.b = ch0Var;
        ch0Var.init(getDelegate());
        this.c = new a(ch0Var);
    }

    @Override // defpackage.crf, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.c.close();
    }

    @Override // defpackage.crf
    @k1b
    public String getDatabaseName() {
        return this.a.getDatabaseName();
    }

    @Override // defpackage.fx3
    @dza
    public crf getDelegate() {
        return this.a;
    }

    @Override // defpackage.crf
    @smd(api = 24)
    @dza
    public brf getReadableDatabase() {
        this.c.pokeOpen();
        return this.c;
    }

    @Override // defpackage.crf
    @smd(api = 24)
    @dza
    public brf getWritableDatabase() {
        this.c.pokeOpen();
        return this.c;
    }

    @Override // defpackage.crf
    @smd(api = 16)
    public void setWriteAheadLoggingEnabled(boolean z) {
        this.a.setWriteAheadLoggingEnabled(z);
    }
}
