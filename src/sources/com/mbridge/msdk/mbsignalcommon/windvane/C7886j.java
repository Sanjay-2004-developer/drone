package com.mbridge.msdk.mbsignalcommon.windvane;

import android.net.Uri;
import android.text.TextUtils;
import com.cooingdv.rcufo.tools.IConstants;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* compiled from: WindVaneUtil.java */
/* renamed from: com.mbridge.msdk.mbsignalcommon.windvane.j */
/* loaded from: classes3.dex */
public final class C7886j {

    /* renamed from: a */
    private static final String[] f21951a = {"wv_hybrid:", "mraid:", "ssp:", "mvb_hybrid:"};

    /* renamed from: b */
    private static final Pattern f21952b = Pattern.compile("hybrid://(.+?):(.+?)/(.+?)(\\?(.*?))?");

    /* renamed from: c */
    private static final Pattern f21953c = Pattern.compile("mraid://(.+?):(.+?)/(.+?)(\\?(.*?))?");

    /* renamed from: d */
    private static final Pattern f21954d = Pattern.compile("ssp://(.+?):(.+?)/(.+?)(\\?(.*?))?");

    /* renamed from: e */
    private static final Pattern f21955e = Pattern.compile("mv://(.+?):(.+?)/(.+?)(\\?(.*?))?");

    /* renamed from: f */
    private static Map<String, String> f21956f = new HashMap();

    static {
        for (EnumC7881e enumC7881e : EnumC7881e.values()) {
            f21956f.put(enumC7881e.m27071a(), enumC7881e.m27072b());
        }
    }

    /* renamed from: a */
    public static boolean m27084a(String str) {
        for (String str2 : f21951a) {
            if (str2.equals(str)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    public static Pattern m27085b(String str) {
        if ("wv_hybrid:".equals(str)) {
            return f21955e;
        }
        if ("mraid:".equals(str)) {
            return f21953c;
        }
        if ("ssp:".equals(str)) {
            return f21954d;
        }
        if ("mvb_hybrid:".equals(str)) {
            return f21955e;
        }
        return null;
    }

    /* renamed from: c */
    public static String m27086c(String str) {
        char[] cArr = {'\'', AbstractJsonLexerKt.STRING_ESC};
        StringBuffer stringBuffer = new StringBuffer(1000);
        stringBuffer.setLength(0);
        for (int i2 = 0; i2 < str.length(); i2++) {
            char charAt = str.charAt(i2);
            boolean z = true;
            if (charAt > 255) {
                stringBuffer.append("\\u");
                String upperCase = Integer.toHexString(charAt >>> '\b').toUpperCase();
                if (upperCase.length() == 1) {
                    stringBuffer.append("0");
                }
                stringBuffer.append(upperCase);
                String upperCase2 = Integer.toHexString(charAt & 255).toUpperCase();
                if (upperCase2.length() == 1) {
                    stringBuffer.append("0");
                }
                stringBuffer.append(upperCase2);
            } else {
                int i3 = 0;
                while (true) {
                    if (i3 >= 2) {
                        z = false;
                        break;
                    }
                    if (cArr[i3] == charAt) {
                        stringBuffer.append("\\" + charAt);
                        break;
                    }
                    i3++;
                }
                if (!z) {
                    stringBuffer.append(charAt);
                }
            }
        }
        return new String(stringBuffer);
    }

    /* renamed from: d */
    public static boolean m27087d(String str) {
        return m27088e(str).startsWith(IConstants.IMAGE);
    }

    /* renamed from: e */
    public static String m27088e(String str) {
        String str2 = f21956f.get(m27089f(str));
        return str2 == null ? "" : str2;
    }

    /* renamed from: f */
    private static String m27089f(String str) {
        String path;
        int lastIndexOf;
        return (TextUtils.isEmpty(str) || (path = Uri.parse(str).getPath()) == null || (lastIndexOf = path.lastIndexOf(".")) == -1) ? "" : path.substring(lastIndexOf + 1);
    }
}
