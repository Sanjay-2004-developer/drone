package sg.bigo.ads.common.p479q;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.text.TextUtils;
import android.webkit.WebSettings;
import java.util.concurrent.TimeUnit;
import sg.bigo.ads.common.p470k.C9080a;
import sg.bigo.ads.common.p477o.C9108a;

/* renamed from: sg.bigo.ads.common.q.c */
/* loaded from: classes4.dex */
public final class C9114c {
    /* renamed from: a */
    public static int m30687a(Context context) {
        if (context == null) {
            return 0;
        }
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getApplicationContext().getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo == null) {
                return 0;
            }
            int type = activeNetworkInfo.getType();
            if (type == 1) {
                return 3;
            }
            if (type != 0) {
                return 0;
            }
            switch (activeNetworkInfo.getSubtype()) {
            }
            return 0;
        } catch (Throwable th) {
            C9080a.m30532a(0, "NetworkUtil", "exception on get network info:" + th.getMessage());
            return 0;
        }
    }

    /* renamed from: b */
    public static boolean m30688b(Context context) {
        if (context == null) {
            return true;
        }
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getApplicationContext().getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo != null) {
                return activeNetworkInfo.isConnected();
            }
            return false;
        } catch (Exception unused) {
            return true;
        }
    }

    /* renamed from: c */
    public static String m30689c(Context context) {
        String property;
        String m30630c = C9108a.m30630c();
        long currentTimeMillis = System.currentTimeMillis();
        long m30634d = currentTimeMillis - C9108a.m30634d();
        if (!TextUtils.isEmpty(m30630c) && m30634d > 0 && m30634d < TimeUnit.DAYS.toMillis(1L) * 7) {
            return m30630c;
        }
        try {
            property = WebSettings.getDefaultUserAgent(context);
        } catch (Exception unused) {
            property = System.getProperty("http.agent");
        }
        StringBuilder sb = new StringBuilder();
        int length = property.length();
        for (int i2 = 0; i2 < length; i2++) {
            char charAt = property.charAt(i2);
            if (charAt <= 31 || charAt >= 127) {
                sb.append(String.format("\\u%04x", Integer.valueOf(charAt)));
            } else {
                sb.append(charAt);
            }
        }
        String sb2 = sb.toString();
        C9108a.m30623a(sb2);
        C9108a.m30628b(currentTimeMillis);
        return sb2;
    }
}
