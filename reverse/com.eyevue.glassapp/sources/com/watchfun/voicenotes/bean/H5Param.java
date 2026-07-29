package com.watchfun.voicenotes.bean;

/* JADX INFO: loaded from: classes6.dex */
public class H5Param {

    public static class DeleteParam {
        public String id;
    }

    public static class ExportDocumentParam extends ExportParam {
        public byte[] fileData;
    }

    public static class ExportParam {
        public String fileName;
        public String fileType;
    }

    public static class GenerateSummaryParam {
        public String id;
        public String language;
        public String templateType;
    }

    public static class RenameParam {
        public String id;
        public String name;
    }

    public static class SetLanParam {
        public String key;
        public String name;
    }
}
