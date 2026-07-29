package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface jea extends nca {
    String getName();

    ui1 getNameBytes();

    zpb getOptions(int index);

    int getOptionsCount();

    List<zpb> getOptionsList();

    boolean getRequestStreaming();

    String getRequestTypeUrl();

    ui1 getRequestTypeUrlBytes();

    boolean getResponseStreaming();

    String getResponseTypeUrl();

    ui1 getResponseTypeUrlBytes();

    stf getSyntax();

    int getSyntaxValue();
}
