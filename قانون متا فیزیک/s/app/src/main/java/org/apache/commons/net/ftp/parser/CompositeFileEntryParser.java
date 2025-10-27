package org.apache.commons.net.ftp.parser;

import anywheresoftware.b4a.BA;
import org.apache.commons.net.ftp.FTPFile;
import org.apache.commons.net.ftp.FTPFileEntryParser;
import org.apache.commons.net.ftp.FTPFileEntryParserImpl;

@BA.Hide
/* loaded from: classes.dex */
public class CompositeFileEntryParser extends FTPFileEntryParserImpl {
    private FTPFileEntryParser cachedFtpFileEntryParser = null;
    private final FTPFileEntryParser[] ftpFileEntryParsers;

    public CompositeFileEntryParser(FTPFileEntryParser[] ftpFileEntryParsers) {
        this.ftpFileEntryParsers = ftpFileEntryParsers;
    }

    @Override // org.apache.commons.net.ftp.FTPFileEntryParser
    public FTPFile parseFTPEntry(String listEntry) {
        if (this.cachedFtpFileEntryParser != null) {
            FTPFile matched = this.cachedFtpFileEntryParser.parseFTPEntry(listEntry);
            if (matched != null) {
                return matched;
            }
        } else {
            for (int iterParser = 0; iterParser < this.ftpFileEntryParsers.length; iterParser++) {
                FTPFileEntryParser ftpFileEntryParser = this.ftpFileEntryParsers[iterParser];
                FTPFile matched2 = ftpFileEntryParser.parseFTPEntry(listEntry);
                if (matched2 != null) {
                    this.cachedFtpFileEntryParser = ftpFileEntryParser;
                    return matched2;
                }
            }
        }
        return null;
    }
}
