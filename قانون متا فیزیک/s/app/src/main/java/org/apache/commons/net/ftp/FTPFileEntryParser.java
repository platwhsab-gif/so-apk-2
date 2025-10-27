package org.apache.commons.net.ftp;

import anywheresoftware.b4a.BA;
import java.io.BufferedReader;
import java.io.IOException;
import java.util.List;

@BA.Hide
/* loaded from: classes.dex */
public interface FTPFileEntryParser {
    FTPFile parseFTPEntry(String str);

    List<String> preParse(List<String> list);

    String readNextEntry(BufferedReader bufferedReader) throws IOException;
}
