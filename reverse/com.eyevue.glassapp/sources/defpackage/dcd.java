package defpackage;

import android.app.Application;
import androidx.lifecycle.q;
import com.watchfun.trans.database.transmachine.TransMachineDatabase;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class dcd extends jw {
    public ekg b;
    public q<List<tkg>> c;

    public dcd(@kya Application application) {
        super(application);
        ekg ekgVarMessageDao = TransMachineDatabase.getDatabase(application).messageDao();
        this.b = ekgVarMessageDao;
        this.c = ekgVarMessageDao.getAllRecordLiveData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$deleteItem$0(tkg tkgVar) {
        this.b.deleteRecordById(tkgVar.getId());
    }

    public void deleteItem(final tkg record) {
        TransMachineDatabase.getDatabaseWriteExecutor().execute(new Runnable() { // from class: ccd
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$deleteItem$0(record);
            }
        });
    }

    public q<List<tkg>> getAllItems() {
        return this.c;
    }
}
