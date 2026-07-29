package defpackage;

import android.database.Cursor;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public class k0e implements vsb {
    public final n0e a;

    public k0e(n0e n0eVar) {
        this.a = n0eVar;
    }

    private void buildOverlays() {
        this.a.j("build overlays", new Runnable() { // from class: h0e
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$buildOverlays$0();
            }
        });
    }

    private Set<String> getAllUserIds() {
        final HashSet hashSet = new HashSet();
        this.a.t("SELECT DISTINCT uid FROM mutation_queues").e(new ru2() { // from class: j0e
            @Override // defpackage.ru2
            public final void accept(Object obj) {
                k0e.lambda$getAllUserIds$1(hashSet, (Cursor) obj);
            }
        });
        return hashSet;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$buildOverlays$0() {
        if (d()) {
            Set<String> allUserIds = getAllUserIds();
            igd igdVarG = this.a.g();
            Iterator<String> it = allUserIds.iterator();
            while (it.hasNext()) {
                c7h c7hVar = new c7h(it.next());
                n0e n0eVar = this.a;
                cra craVarE = n0eVar.e(c7hVar, n0eVar.d(c7hVar));
                HashSet hashSet = new HashSet();
                Iterator<xqa> it2 = craVarE.getAllMutationBatches().iterator();
                while (it2.hasNext()) {
                    hashSet.addAll(it2.next().getKeys());
                }
                new e09(igdVarG, craVarE, this.a.b(c7hVar), this.a.d(c7hVar)).k(hashSet);
            }
            removePendingOverlayMigrations();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getAllUserIds$1(Set set, Cursor cursor) {
        set.add(cursor.getString(0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$hasPendingOverlayMigration$2(Boolean[] boolArr, Cursor cursor) {
        try {
            if (k9c.b.equals(cursor.getString(0))) {
                boolArr[0] = Boolean.TRUE;
            }
        } catch (IllegalArgumentException e) {
            throw n80.fail("SQLitePersistence.DataMigration failed to parse: %s", e);
        }
    }

    private void removePendingOverlayMigrations() {
        this.a.p("DELETE FROM data_migrations WHERE migration_name = ?", k9c.b);
    }

    @mkh
    public boolean d() {
        final Boolean[] boolArr = {Boolean.FALSE};
        this.a.t("SELECT migration_name FROM data_migrations").e(new ru2() { // from class: i0e
            @Override // defpackage.ru2
            public final void accept(Object obj) {
                k0e.lambda$hasPendingOverlayMigration$2(boolArr, (Cursor) obj);
            }
        });
        return boolArr[0].booleanValue();
    }

    @Override // defpackage.vsb
    public void run() {
        buildOverlays();
    }
}
