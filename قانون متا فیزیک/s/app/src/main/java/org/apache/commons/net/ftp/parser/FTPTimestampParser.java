package org.apache.commons.net.ftp.parser;

import anywheresoftware.b4a.BA;
import java.text.ParseException;
import java.util.Calendar;

@BA.Hide
/* loaded from: classes.dex */
public interface FTPTimestampParser {
    public static final String DEFAULT_RECENT_SDF = "MMM d HH:mm";
    public static final String DEFAULT_SDF = "MMM d yyyy";

    Calendar parseTimestamp(String str) throws ParseException;
}
