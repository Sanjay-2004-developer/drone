package sg.bigo.ads.controller.p486e;

import android.text.TextUtils;
import android.webkit.ValueCallback;
import sg.bigo.ads.common.p470k.C9080a;
import sg.bigo.ads.common.utils.C9130o;

/* renamed from: sg.bigo.ads.controller.e.a */
/* loaded from: classes4.dex */
public class C9192a {

    /* renamed from: a */
    private static final String f26923a = "a";

    /* renamed from: a */
    public static String m30902a(String str, String str2) {
        String str3;
        String str4;
        if (TextUtils.isEmpty(str)) {
            str3 = f26923a;
            str4 = "data error with empty.";
        } else {
            if (!TextUtils.isEmpty(str2)) {
                String m30760a = C9130o.m30760a(str, str2);
                C9080a.m30531a(0, 3, f26923a, "data=" + str + ", hexStringSecKey=" + str2 + ", cryptStr=" + m30760a);
                return m30760a;
            }
            str3 = f26923a;
            str4 = "cip error with empty.";
        }
        C9080a.m30532a(0, str3, str4);
        return null;
    }

    /* renamed from: a */
    public static String m30903a(String str, String str2, ValueCallback<Exception> valueCallback) {
        String str3;
        String str4;
        if (TextUtils.isEmpty(str)) {
            str3 = f26923a;
            str4 = "cip error with empty.";
        } else if (TextUtils.isEmpty(str2)) {
            str3 = f26923a;
            str4 = "string error with empty.";
        } else {
            String m30761a = C9130o.m30761a(str, str2, valueCallback);
            if (!TextUtils.isEmpty(m30761a)) {
                return m30761a;
            }
            str3 = f26923a;
            str4 = "cip error with empty content.";
        }
        C9080a.m30532a(0, str3, str4);
        return null;
    }

    /* renamed from: b */
    public static byte[] m30904b(String str, String str2) {
        String str3;
        String str4;
        if (TextUtils.isEmpty(str)) {
            str3 = f26923a;
            str4 = "cip error with empty.";
        } else if (TextUtils.isEmpty(str2)) {
            str3 = f26923a;
            str4 = "string error with empty.";
        } else {
            byte[] m30767b = C9130o.m30767b(str, str2, null);
            if (m30767b != null) {
                return m30767b;
            }
            str3 = f26923a;
            str4 = "cip error with empty content.";
        }
        C9080a.m30532a(0, str3, str4);
        return null;
    }
}
