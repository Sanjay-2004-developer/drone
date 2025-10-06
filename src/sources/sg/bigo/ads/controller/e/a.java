package sg.bigo.ads.controller.e;

import android.text.TextUtils;
import android.webkit.ValueCallback;
import sg.bigo.ads.common.utils.o;

/* loaded from: classes4.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private static final String f19061a = "a";

    public static String a(String str, String str2) {
        String str3;
        String str4;
        if (TextUtils.isEmpty(str)) {
            str3 = f19061a;
            str4 = "data error with empty.";
        } else {
            if (!TextUtils.isEmpty(str2)) {
                String a2 = o.a(str, str2);
                sg.bigo.ads.common.k.a.a(0, 3, f19061a, "data=" + str + ", hexStringSecKey=" + str2 + ", cryptStr=" + a2);
                return a2;
            }
            str3 = f19061a;
            str4 = "cip error with empty.";
        }
        sg.bigo.ads.common.k.a.a(0, str3, str4);
        return null;
    }

    public static String a(String str, String str2, ValueCallback<Exception> valueCallback) {
        String str3;
        String str4;
        if (TextUtils.isEmpty(str)) {
            str3 = f19061a;
            str4 = "cip error with empty.";
        } else if (TextUtils.isEmpty(str2)) {
            str3 = f19061a;
            str4 = "string error with empty.";
        } else {
            String a2 = o.a(str, str2, valueCallback);
            if (!TextUtils.isEmpty(a2)) {
                return a2;
            }
            str3 = f19061a;
            str4 = "cip error with empty content.";
        }
        sg.bigo.ads.common.k.a.a(0, str3, str4);
        return null;
    }

    public static byte[] b(String str, String str2) {
        String str3;
        String str4;
        if (TextUtils.isEmpty(str)) {
            str3 = f19061a;
            str4 = "cip error with empty.";
        } else if (TextUtils.isEmpty(str2)) {
            str3 = f19061a;
            str4 = "string error with empty.";
        } else {
            byte[] b2 = o.b(str, str2, null);
            if (b2 != null) {
                return b2;
            }
            str3 = f19061a;
            str4 = "cip error with empty content.";
        }
        sg.bigo.ads.common.k.a.a(0, str3, str4);
        return null;
    }
}
