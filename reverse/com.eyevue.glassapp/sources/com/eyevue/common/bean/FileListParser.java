package com.eyevue.common.bean;

import android.util.Xml;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes4.dex */
public class FileListParser {

    public static class FileItem {
        private int attr;
        private String fpath;
        private String name;
        private long size;
        private String time;
        private long timecode;

        public FileItem() {
        }

        public int getAttr() {
            return this.attr;
        }

        public String getFpath() {
            return this.fpath;
        }

        public String getName() {
            return this.name;
        }

        public long getSize() {
            return this.size;
        }

        public String getTime() {
            return this.time;
        }

        public long getTimecode() {
            return this.timecode;
        }

        public void setAttr(int attr) {
            this.attr = attr;
        }

        public void setFpath(String fpath) {
            this.fpath = fpath;
        }

        public void setName(String name) {
            this.name = name;
        }

        public void setSize(long size) {
            this.size = size;
        }

        public void setTime(String time) {
            this.time = time;
        }

        public void setTimecode(long timecode) {
            this.timecode = timecode;
        }

        public String toString() {
            return "FileItem{name='" + this.name + "', fpath='" + this.fpath + "', size=" + this.size + ", timecode=" + this.timecode + ", time='" + this.time + "', attr=" + this.attr + '}';
        }

        public FileItem(String name, String fpath, long size, long timecode, String time) {
            this.name = name;
            this.fpath = fpath;
            this.size = size;
            this.timecode = timecode;
            this.time = time;
        }
    }

    public static List<FileItem> parseXml(String xmlString) throws XmlPullParserException, IOException {
        return parseXml(new ByteArrayInputStream(xmlString.getBytes(StandardCharsets.UTF_8)));
    }

    private static String readText(XmlPullParser parser) throws XmlPullParserException, IOException {
        if (parser.next() != 4) {
            return "";
        }
        String text = parser.getText();
        parser.nextTag();
        return text;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0093  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static List<FileItem> parseXml(InputStream inputStream) throws XmlPullParserException, IOException {
        byte b;
        ArrayList arrayList = new ArrayList();
        try {
            XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
            xmlPullParserNewPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", false);
            xmlPullParserNewPullParser.setInput(inputStream, null);
            FileItem fileItem = null;
            for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.next()) {
                if (eventType != 2) {
                    if (eventType == 3 && "File".equals(xmlPullParserNewPullParser.getName()) && fileItem != null) {
                        arrayList.add(0, fileItem);
                        fileItem = null;
                    }
                } else {
                    String name = xmlPullParserNewPullParser.getName();
                    if ("File".equals(name)) {
                        fileItem = new FileItem();
                    } else if (fileItem != null) {
                        switch (name.hashCode()) {
                            case -1294286278:
                                if (name.equals("TIMECODE")) {
                                    b = 3;
                                } else {
                                    b = -1;
                                }
                                break;
                            case 2019825:
                                if (name.equals("ATTR")) {
                                    b = 5;
                                } else {
                                    b = -1;
                                }
                                break;
                            case 2388619:
                                if (name.equals("NAME")) {
                                    b = 0;
                                } else {
                                    b = -1;
                                }
                                break;
                            case 2545665:
                                if (name.equals("SIZE")) {
                                    b = 2;
                                } else {
                                    b = -1;
                                }
                                break;
                            case 2575053:
                                if (name.equals("TIME")) {
                                    b = 4;
                                } else {
                                    b = -1;
                                }
                                break;
                            case 67094891:
                                if (name.equals("FPATH")) {
                                    b = 1;
                                } else {
                                    b = -1;
                                }
                                break;
                            default:
                                b = -1;
                                break;
                        }
                        if (b == 0) {
                            fileItem.setName(readText(xmlPullParserNewPullParser));
                        } else if (b == 1) {
                            fileItem.setFpath(readText(xmlPullParserNewPullParser));
                        } else if (b == 2) {
                            fileItem.setSize(Long.parseLong(readText(xmlPullParserNewPullParser)));
                        } else if (b == 3) {
                            fileItem.setTimecode(Long.parseLong(readText(xmlPullParserNewPullParser)));
                        } else if (b == 4) {
                            fileItem.setTime(readText(xmlPullParserNewPullParser));
                        } else if (b == 5) {
                            fileItem.setAttr(Integer.parseInt(readText(xmlPullParserNewPullParser)));
                        }
                    }
                }
            }
            return arrayList;
        } finally {
            inputStream.close();
        }
    }
}
