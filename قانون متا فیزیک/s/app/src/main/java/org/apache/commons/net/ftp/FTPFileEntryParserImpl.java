package org.apache.commons.net.ftp;

import anywheresoftware.b4a.BA;
import java.io.BufferedReader;
import java.io.IOException;
import java.util.List;

@BA.Hide
/* loaded from: classes.dex */
public abstract class FTPFileEntryParserImpl implements FTPFileEntryParser {
    @Override // org.apache.commons.net.ftp.FTPFileEntryParser
    public String readNextEntry(BufferedReader reader) throws IOException {
        return reader.readLine();
    }

    @Override // org.apache.commons.net.ftp.FTPFileEntryParser
    public List<String> preParse(List<String> original) {
        return original;
    }
}
