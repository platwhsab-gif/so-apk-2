package anywheresoftware.b4a.objects;

import android.text.Layout;
import android.text.StaticLayout;
import android.widget.TextView;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.keywords.Common;
import anywheresoftware.b4a.objects.collections.List;
import anywheresoftware.b4a.objects.streams.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.regex.Pattern;

@BA.Version(1.11f)
@BA.ShortName("StringUtils")
/* loaded from: classes.dex */
public class StringUtils {
    @BA.Hide
    public int MeasureMultilineTextHeight(TextView TextView, String Text) {
        return MeasureMultilineTextHeight(TextView, (CharSequence) Text);
    }

    public int MeasureMultilineTextHeight(TextView TextView, CharSequence Text) {
        StaticLayout sl = new StaticLayout(Text, TextView.getPaint(), (TextView.getLayoutParams().width - TextView.getPaddingLeft()) - TextView.getPaddingRight(), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
        return sl.getLineTop(sl.getLineCount());
    }

    public String EncodeBase64(byte[] Data) {
        return Base64.encodeBytes(Data);
    }

    public byte[] DecodeBase64(String Data) throws IOException {
        return Base64.decode(Data);
    }

    public String EncodeUrl(String Url, String CharSet) throws UnsupportedEncodingException {
        return URLEncoder.encode(Url, CharSet);
    }

    public String DecodeUrl(String Url, String CharSet) throws UnsupportedEncodingException {
        return URLDecoder.decode(Url, CharSet);
    }

    public static void SaveCSV(String Dir, String FileName, char SeparatorChar, List Table) throws IOException {
        SaveCSV2(Dir, FileName, SeparatorChar, Table, null);
    }

    public static void SaveCSV2(String Dir, String FileName, char SeparatorChar, List Table, List Headers) throws IOException {
        int colCount = ((String[]) Table.Get(0)).length;
        StringBuilder data = new StringBuilder();
        Pattern problemChars = Pattern.compile("[\"\\r\\n" + SeparatorChar + "]");
        if (Headers != null) {
            for (Object s : Headers.getObject()) {
                data.append(Word((String) s, problemChars, SeparatorChar));
            }
            data.setCharAt(data.length() - 1, '\n');
        }
        for (int rowI = 0; rowI < Table.getSize(); rowI++) {
            String[] row = (String[]) Table.Get(rowI);
            for (int i = 0; i < colCount; i++) {
                data.append(Word(row[i], problemChars, SeparatorChar));
            }
            data.setCharAt(data.length() - 1, '\n');
        }
        File.WriteString(Dir, FileName, data.toString());
    }

    private static String Word(String word, Pattern problemChars, char sep) {
        if (problemChars.matcher(word).find()) {
            word = Common.QUOTE + word + Common.QUOTE;
            int i = word.indexOf(34, 1);
            while (i > -1 && i < word.length() - 1) {
                word = String.valueOf(word.substring(0, i)) + Common.QUOTE + word.substring(i);
                i = word.indexOf(Common.QUOTE, i + 2);
            }
        }
        return String.valueOf(word) + sep;
    }

    public static List LoadCSV(String Dir, String FileName, char SeparatorChar) throws IOException {
        return LoadCSV2(Dir, FileName, SeparatorChar, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static anywheresoftware.b4a.objects.collections.List LoadCSV2(java.lang.String r17, java.lang.String r18, char r19, anywheresoftware.b4a.objects.collections.List r20) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 412
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: anywheresoftware.b4a.objects.StringUtils.LoadCSV2(java.lang.String, java.lang.String, char, anywheresoftware.b4a.objects.collections.List):anywheresoftware.b4a.objects.collections.List");
    }

    private static String ReadWord(String data, int[] ii, char sep) {
        if (data.charAt(ii[0]) == '\"') {
            int i2 = data.indexOf(Common.QUOTE, ii[0] + 1);
            boolean shouldReplaceQuotes = false;
            while (i2 < data.length() && i2 > -1 && i2 != data.length() - 1 && data.charAt(i2 + 1) == '\"') {
                shouldReplaceQuotes = true;
                i2 = data.indexOf(Common.QUOTE, i2 + 2);
            }
            String ret = data.substring(ii[0] + 1, i2);
            if (shouldReplaceQuotes) {
                ret = ret.replace("\"\"", Common.QUOTE);
            }
            ii[0] = i2 + 2;
            return ret;
        }
        int i22 = data.indexOf(sep, ii[0]);
        String ret2 = data.substring(ii[0], i22);
        ii[0] = i22 + 1;
        return ret2;
    }
}
