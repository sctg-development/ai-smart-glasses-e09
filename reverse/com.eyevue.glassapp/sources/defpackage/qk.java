package defpackage;

import android.content.Context;
import com.watchfun.transcommon.bean.TransLanguageData;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class qk {
    public static String getValue(Context context, List<TransLanguageData> list) {
        int iLastIndexOf;
        StringBuilder sb = new StringBuilder();
        if (list != null) {
            Iterator<TransLanguageData> it = list.iterator();
            while (it.hasNext()) {
                int identifier = context.getResources().getIdentifier(it.next().getKeyName(), svg.b.e, context.getPackageName());
                sb.append(identifier != 0 ? context.getString(identifier) : "");
                sb.append(" & ");
            }
            if (sb.length() > 0 && (iLastIndexOf = sb.lastIndexOf(" & ")) != -1) {
                sb.delete(iLastIndexOf, sb.length());
            }
        }
        return sb.toString();
    }
}
