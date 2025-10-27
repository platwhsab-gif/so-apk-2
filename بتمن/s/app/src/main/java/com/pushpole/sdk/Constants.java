package com.pushpole.sdk;

import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class Constants {
    public static final String F_CUSTOM_CONTENT = "v\u0088\u0086\u0087\u0082\u0080rv\u0082\u0081\u0087x\u0081\u0087";

    /* renamed from: a, reason: collision with root package name */
    public static final List<Map.Entry<String, String>> f10763a;

    static {
        ArrayList arrayList = new ArrayList();
        f10763a = arrayList;
        arrayList.add(new AbstractMap.SimpleEntry("aHR0cHM6Ly9hcGkuaXBpZnkub3JnLz9mb3JtYXQ9anNvbg", "ip"));
        arrayList.add(new AbstractMap.SimpleEntry("aHR0cHM6Ly9pcC5wdXNoZS5jby9nZW9pcA", "ip"));
        arrayList.add(new AbstractMap.SimpleEntry("aHR0cHM6Ly9pcC1hbHQucHVzaGUuY28vZ2VvaXA", "ip"));
    }

    private Constants() {
    }

    public static String a(String str) {
        char[] charArray = str.toCharArray();
        String str2 = "";
        for (int i8 = 0; i8 < str.length(); i8++) {
            str2 = str2 + ((char) (charArray[i8] - 19));
        }
        return str2;
    }
}
