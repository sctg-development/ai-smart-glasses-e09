package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface nug extends nca {
    String getEdition();

    ui1 getEditionBytes();

    zf5 getFields(int index);

    int getFieldsCount();

    List<zf5> getFieldsList();

    String getName();

    ui1 getNameBytes();

    String getOneofs(int index);

    ui1 getOneofsBytes(int index);

    int getOneofsCount();

    List<String> getOneofsList();

    zpb getOptions(int index);

    int getOptionsCount();

    List<zpb> getOptionsList();

    k9f getSourceContext();

    stf getSyntax();

    int getSyntaxValue();

    boolean hasSourceContext();
}
