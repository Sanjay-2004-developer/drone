package sg.bigo.ads.common.utils;

import android.graphics.Color;
import com.ironsource.sdk.constants.C7199b;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Locale;
import sg.bigo.ads.common.p470k.C9080a;

/* renamed from: sg.bigo.ads.common.utils.q */
/* loaded from: classes4.dex */
public final class C9132q {

    /* renamed from: a */
    public static final SecureRandom f26512a = new SecureRandom();

    /* renamed from: a */
    public static float m30781a() {
        try {
            return Float.parseFloat(null);
        } catch (Throwable unused) {
            return 5.0f;
        }
    }

    /* renamed from: a */
    public static int m30782a(String str, int i2) {
        try {
            return Integer.parseInt(str);
        } catch (Throwable unused) {
            return i2;
        }
    }

    /* renamed from: a */
    public static long m30783a(String str, long j2) {
        try {
            return Long.parseLong(str);
        } catch (Throwable unused) {
            return j2;
        }
    }

    /* renamed from: a */
    public static String m30784a(String str) {
        return str == null ? "" : str;
    }

    /* renamed from: a */
    public static String m30785a(String str, String str2) {
        if (m30789a((CharSequence) str) || m30789a((CharSequence) str2)) {
            return !m30789a((CharSequence) str) ? str : !m30789a((CharSequence) str2) ? str2 : "";
        }
        return str + "," + str2;
    }

    /* renamed from: a */
    public static String m30786a(String str, String str2, String str3, boolean z) {
        if (m30789a((CharSequence) str) || m30789a((CharSequence) str2) || m30789a((CharSequence) str3)) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        int length = str.length() - 1;
        while (true) {
            int indexOf = (m30789a((CharSequence) str) || m30789a((CharSequence) str2)) ? -1 : z ? str.toLowerCase().indexOf(str2.toLowerCase()) : str.indexOf(str2);
            if (indexOf == -1) {
                sb.append(str);
                return sb.toString();
            }
            sb.append(str.substring(0, indexOf));
            sb.append(str3);
            str = indexOf < length ? str.substring(indexOf + str2.length()) : "";
        }
    }

    /* renamed from: a */
    public static String m30787a(String str, Object... objArr) {
        return String.format(Locale.ENGLISH, str, objArr);
    }

    /* renamed from: a */
    public static String m30788a(byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (byte b2 : bArr) {
            String upperCase = Integer.toHexString(b2 & 255).toUpperCase();
            if (upperCase.length() < 2) {
                sb.append(0);
            }
            sb.append(upperCase);
        }
        return sb.toString();
    }

    /* renamed from: a */
    public static boolean m30789a(CharSequence charSequence) {
        return charSequence == null || charSequence.length() == 0;
    }

    /* renamed from: a */
    public static boolean m30790a(String[] strArr, String str) {
        if (strArr == null) {
            return false;
        }
        return Arrays.asList(strArr).contains(str);
    }

    /* renamed from: b */
    public static int m30791b(String str, int i2) {
        try {
            return Color.parseColor(str);
        } catch (Exception unused) {
            return i2;
        }
    }

    /* renamed from: b */
    public static boolean m30792b(String str) {
        return !m30789a((CharSequence) str);
    }

    /* renamed from: c */
    public static boolean m30793c(String str) {
        if (m30789a((CharSequence) str)) {
            return true;
        }
        return m30789a((CharSequence) str.replaceAll("\\s*", ""));
    }

    /* renamed from: d */
    public static byte[] m30794d(String str) {
        if (m30789a((CharSequence) str)) {
            return new byte[0];
        }
        String upperCase = str.toUpperCase();
        int length = upperCase.length() / 2;
        char[] charArray = upperCase.toCharArray();
        byte[] bArr = new byte[length];
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = i2 * 2;
            bArr[i2] = (byte) (((byte) "0123456789ABCDEF".indexOf(charArray[i3 + 1])) | (((byte) "0123456789ABCDEF".indexOf(charArray[i3])) << 4));
        }
        return bArr;
    }

    /* renamed from: e */
    public static String m30795e(String str) {
        return m30789a((CharSequence) str) ? str : str.toLowerCase();
    }

    /* renamed from: f */
    public static String m30796f(String str) {
        try {
            return URLEncoder.encode(str, C7199b.f17716L);
        } catch (UnsupportedEncodingException e2) {
            C9080a.m30532a(0, "StringUtils", "Error encoding url, error message is : " + e2.toString());
            return str;
        }
    }

    /* renamed from: g */
    public static String m30797g(String str) {
        try {
            return URLDecoder.decode(str, C7199b.f17716L);
        } catch (UnsupportedEncodingException e2) {
            C9080a.m30532a(0, "StringUtils", "Error decoding url, error message is : " + e2.toString());
            return str;
        }
    }
}
