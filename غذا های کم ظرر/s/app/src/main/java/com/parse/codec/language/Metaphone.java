package com.parse.codec.language;

import anywheresoftware.b4a.keywords.constants.KeyCodes;
import com.parse.codec.EncoderException;
import com.parse.codec.StringEncoder;
import java.util.Locale;

/* loaded from: classes.dex */
public class Metaphone implements StringEncoder {
    private static final String FRONTV = "EIY";
    private static final String VARSON = "CSPTG";
    private static final String VOWELS = "AEIOU";
    private int maxCodeLen = 4;

    public String metaphone(String txt) {
        boolean hard;
        if (txt == null || txt.length() == 0) {
            return "";
        }
        if (txt.length() == 1) {
            return txt.toUpperCase(Locale.ENGLISH);
        }
        char[] inwd = txt.toUpperCase(Locale.ENGLISH).toCharArray();
        StringBuffer local = new StringBuffer(40);
        StringBuffer code = new StringBuffer(10);
        switch (inwd[0]) {
            case KeyCodes.KEYCODE_ENVELOPE /* 65 */:
                if (inwd[1] == 'E') {
                    local.append(inwd, 1, inwd.length - 1);
                    break;
                } else {
                    local.append(inwd);
                    break;
                }
            case KeyCodes.KEYCODE_LEFT_BRACKET /* 71 */:
            case KeyCodes.KEYCODE_APOSTROPHE /* 75 */:
            case 'P':
                if (inwd[1] == 'N') {
                    local.append(inwd, 1, inwd.length - 1);
                    break;
                } else {
                    local.append(inwd);
                    break;
                }
            case KeyCodes.KEYCODE_MEDIA_NEXT /* 87 */:
                if (inwd[1] == 'R') {
                    local.append(inwd, 1, inwd.length - 1);
                    break;
                } else if (inwd[1] == 'H') {
                    local.append(inwd, 1, inwd.length - 1);
                    local.setCharAt(0, 'W');
                    break;
                } else {
                    local.append(inwd);
                    break;
                }
            case KeyCodes.KEYCODE_MEDIA_PREVIOUS /* 88 */:
                inwd[0] = 'S';
                local.append(inwd);
                break;
            default:
                local.append(inwd);
                break;
        }
        int wdsz = local.length();
        int n = 0;
        while (code.length() < getMaxCodeLen() && n < wdsz) {
            char symb = local.charAt(n);
            if (symb != 'C' && isPreviousChar(local, n, symb)) {
                n++;
            } else {
                switch (symb) {
                    case KeyCodes.KEYCODE_ENVELOPE /* 65 */:
                    case KeyCodes.KEYCODE_MINUS /* 69 */:
                    case KeyCodes.KEYCODE_BACKSLASH /* 73 */:
                    case KeyCodes.KEYCODE_HEADSETHOOK /* 79 */:
                    case KeyCodes.KEYCODE_MEDIA_PLAY_PAUSE /* 85 */:
                        if (n == 0) {
                            code.append(symb);
                            break;
                        }
                        break;
                    case KeyCodes.KEYCODE_ENTER /* 66 */:
                        if (!isPreviousChar(local, n, 'M') || !isLastChar(wdsz, n)) {
                            code.append(symb);
                            break;
                        }
                        break;
                    case KeyCodes.KEYCODE_DEL /* 67 */:
                        if (!isPreviousChar(local, n, 'S') || isLastChar(wdsz, n) || FRONTV.indexOf(local.charAt(n + 1)) < 0) {
                            if (regionMatch(local, n, "CIA")) {
                                code.append('X');
                                break;
                            } else if (!isLastChar(wdsz, n) && FRONTV.indexOf(local.charAt(n + 1)) >= 0) {
                                code.append('S');
                                break;
                            } else if ((!isPreviousChar(local, n, 'S') || !isNextChar(local, n, 'H')) && isNextChar(local, n, 'H')) {
                                if (n == 0 && wdsz >= 3 && isVowel(local, 2)) {
                                    code.append('K');
                                    break;
                                } else {
                                    code.append('X');
                                    break;
                                }
                            } else {
                                code.append('K');
                                break;
                            }
                        }
                        break;
                    case KeyCodes.KEYCODE_GRAVE /* 68 */:
                        if (!isLastChar(wdsz, n + 1) && isNextChar(local, n, 'G') && FRONTV.indexOf(local.charAt(n + 2)) >= 0) {
                            code.append('J');
                            n += 2;
                            break;
                        } else {
                            code.append('T');
                            break;
                        }
                        break;
                    case KeyCodes.KEYCODE_EQUALS /* 70 */:
                    case KeyCodes.KEYCODE_SEMICOLON /* 74 */:
                    case 'L':
                    case KeyCodes.KEYCODE_AT /* 77 */:
                    case KeyCodes.KEYCODE_NUM /* 78 */:
                    case KeyCodes.KEYCODE_MENU /* 82 */:
                        code.append(symb);
                        break;
                    case KeyCodes.KEYCODE_LEFT_BRACKET /* 71 */:
                        if ((!isLastChar(wdsz, n + 1) || !isNextChar(local, n, 'H')) && ((isLastChar(wdsz, n + 1) || !isNextChar(local, n, 'H') || isVowel(local, n + 2)) && (n <= 0 || (!regionMatch(local, n, "GN") && !regionMatch(local, n, "GNED"))))) {
                            if (isPreviousChar(local, n, 'G')) {
                                hard = true;
                            } else {
                                hard = false;
                            }
                            if (!isLastChar(wdsz, n) && FRONTV.indexOf(local.charAt(n + 1)) >= 0 && !hard) {
                                code.append('J');
                                break;
                            } else {
                                code.append('K');
                                break;
                            }
                        }
                        break;
                    case KeyCodes.KEYCODE_RIGHT_BRACKET /* 72 */:
                        if (!isLastChar(wdsz, n) && ((n <= 0 || VARSON.indexOf(local.charAt(n - 1)) < 0) && isVowel(local, n + 1))) {
                            code.append('H');
                            break;
                        }
                        break;
                    case KeyCodes.KEYCODE_APOSTROPHE /* 75 */:
                        if (n <= 0 || !isPreviousChar(local, n, 'C')) {
                            code.append(symb);
                            break;
                        }
                        break;
                    case 'P':
                        if (isNextChar(local, n, 'H')) {
                            code.append('F');
                            break;
                        } else {
                            code.append(symb);
                            break;
                        }
                    case KeyCodes.KEYCODE_PLUS /* 81 */:
                        code.append('K');
                        break;
                    case KeyCodes.KEYCODE_NOTIFICATION /* 83 */:
                        if (regionMatch(local, n, "SH") || regionMatch(local, n, "SIO") || regionMatch(local, n, "SIA")) {
                            code.append('X');
                            break;
                        } else {
                            code.append('S');
                            break;
                        }
                        break;
                    case KeyCodes.KEYCODE_SEARCH /* 84 */:
                        if (regionMatch(local, n, "TIA") || regionMatch(local, n, "TIO")) {
                            code.append('X');
                            break;
                        } else if (!regionMatch(local, n, "TCH")) {
                            if (regionMatch(local, n, "TH")) {
                                code.append('0');
                                break;
                            } else {
                                code.append('T');
                                break;
                            }
                        }
                        break;
                    case KeyCodes.KEYCODE_MEDIA_STOP /* 86 */:
                        code.append('F');
                        break;
                    case KeyCodes.KEYCODE_MEDIA_NEXT /* 87 */:
                    case KeyCodes.KEYCODE_MEDIA_REWIND /* 89 */:
                        if (!isLastChar(wdsz, n) && isVowel(local, n + 1)) {
                            code.append(symb);
                            break;
                        }
                        break;
                    case KeyCodes.KEYCODE_MEDIA_PREVIOUS /* 88 */:
                        code.append('K');
                        code.append('S');
                        break;
                    case KeyCodes.KEYCODE_MEDIA_FAST_FORWARD /* 90 */:
                        code.append('S');
                        break;
                }
                n++;
            }
            if (code.length() > getMaxCodeLen()) {
                code.setLength(getMaxCodeLen());
            }
        }
        return code.toString();
    }

    private boolean isVowel(StringBuffer string, int index) {
        return VOWELS.indexOf(string.charAt(index)) >= 0;
    }

    private boolean isPreviousChar(StringBuffer string, int index, char c) {
        return index > 0 && index < string.length() && string.charAt(index + (-1)) == c;
    }

    private boolean isNextChar(StringBuffer string, int index, char c) {
        return index >= 0 && index < string.length() + (-1) && string.charAt(index + 1) == c;
    }

    private boolean regionMatch(StringBuffer string, int index, String test) {
        if (index < 0 || (test.length() + index) - 1 >= string.length()) {
            return false;
        }
        String substring = string.substring(index, test.length() + index);
        boolean matches = substring.equals(test);
        return matches;
    }

    private boolean isLastChar(int wdsz, int n) {
        return n + 1 == wdsz;
    }

    @Override // com.parse.codec.Encoder
    public Object encode(Object pObject) throws EncoderException {
        if (!(pObject instanceof String)) {
            throw new EncoderException("Parameter supplied to Metaphone encode is not of type java.lang.String");
        }
        return metaphone((String) pObject);
    }

    @Override // com.parse.codec.StringEncoder
    public String encode(String pString) {
        return metaphone(pString);
    }

    public boolean isMetaphoneEqual(String str1, String str2) {
        return metaphone(str1).equals(metaphone(str2));
    }

    public int getMaxCodeLen() {
        return this.maxCodeLen;
    }

    public void setMaxCodeLen(int maxCodeLen) {
        this.maxCodeLen = maxCodeLen;
    }
}
