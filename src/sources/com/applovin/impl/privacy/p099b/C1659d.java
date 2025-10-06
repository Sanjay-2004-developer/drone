package com.applovin.impl.privacy.p099b;

import android.text.TextUtils;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;

/* renamed from: com.applovin.impl.privacy.b.d */
/* loaded from: classes.dex */
public class C1659d {
    /* renamed from: e */
    public static boolean m8349e(String str, int i2) {
        return str != null && i2 >= 0 && str.length() > i2 && str.charAt(i2) == '1';
    }

    /* renamed from: cr */
    public static boolean m8346cr(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        for (String str2 : str.split("\\.")) {
            if (!m8347cs(str2)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: cs */
    private static boolean m8347cs(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.matches("^[a-zA-Z\\d_-]*$");
    }

    /* renamed from: ct */
    public static boolean m8348ct(String str) {
        if (str == null || str.length() < 2) {
            return false;
        }
        String[] split = str.split("~", -1);
        if (split.length == 2 && "1".equals(split[0])) {
            return Pattern.matches("(\\d+(\\.\\d+)*)?", split[1]);
        }
        return split.length == 3 && "2".equals(split[0]) && Pattern.matches("(\\d+(\\.\\d+)*)?", split[1]) && split[2].length() >= 3 && split[2].startsWith("dv.") && Pattern.matches("(\\d+(\\.\\d+)*)?", split[2].substring(3));
    }

    /* renamed from: f */
    public static Boolean m8350f(int i2, String str) {
        if (!m8348ct(str)) {
            return null;
        }
        String[] split = str.split("~", -1);
        List asList = Arrays.asList(split[1].split("\\."));
        String valueOf = String.valueOf(i2);
        boolean contains = asList.contains(valueOf);
        if (split[0].equals("1")) {
            return Boolean.valueOf(contains);
        }
        if (contains) {
            return true;
        }
        return Arrays.asList(split[2].split("\\.")).contains(valueOf) ? false : null;
    }
}
