package defpackage;

import android.content.ClipData;
import android.content.ClipDescription;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nTransferableContent.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TransferableContent.android.kt\nandroidx/compose/foundation/content/TransferableContent_androidKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,139:1\n1#2:140\n*E\n"})
public final class cng {
    @u55
    @k1b
    public static final bng consume(@dza bng bngVar, @dza gm6<? super ClipData.Item, Boolean> gm6Var) {
        ClipData clipData = bngVar.getClipEntry().getClipData();
        if (clipData.getItemCount() == 1) {
            if (gm6Var.invoke(clipData.getItemAt(0)).booleanValue()) {
                return null;
            }
            return bngVar;
        }
        int itemCount = clipData.getItemCount();
        ArrayList arrayList = null;
        for (int i = 0; i < itemCount; i++) {
            ClipData.Item itemAt = clipData.getItemAt(i);
            if (!gm6Var.invoke(itemAt).booleanValue()) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(itemAt);
            }
        }
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        if (arrayList.size() == clipData.getItemCount()) {
            return bngVar;
        }
        ClipDescription clipDescription = new ClipDescription(bngVar.getClipMetadata().getClipDescription());
        ClipData clipData2 = new ClipData(clipDescription, (ClipData.Item) d92.first((List) arrayList));
        int size = arrayList.size();
        for (int i2 = 1; i2 < size; i2++) {
            clipData2.addItem((ClipData.Item) arrayList.get(i2));
        }
        return new bng(fq.toClipEntry(clipData2), fq.toClipMetadata(clipDescription), bngVar.m911getSourcekB6V9T0(), bngVar.getPlatformTransferableContent(), null);
    }

    @u55
    public static final boolean hasMediaType(@dza bng bngVar, @dza v9a v9aVar) {
        return bngVar.getClipMetadata().getClipDescription().hasMimeType(v9aVar.getRepresentation());
    }

    @k1b
    public static final String readPlainText(@dza j22 j22Var) {
        int itemCount = j22Var.getClipData().getItemCount();
        boolean z = false;
        for (int i = 0; i < itemCount; i++) {
            z = z || j22Var.getClipData().getItemAt(i).getText() != null;
        }
        if (!z) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        int itemCount2 = j22Var.getClipData().getItemCount();
        boolean z2 = false;
        for (int i2 = 0; i2 < itemCount2; i2++) {
            CharSequence text = j22Var.getClipData().getItemAt(i2).getText();
            if (text != null) {
                if (z2) {
                    sb.append("\n");
                }
                sb.append(text);
                z2 = true;
            }
        }
        String string = sb.toString();
        t08.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}
