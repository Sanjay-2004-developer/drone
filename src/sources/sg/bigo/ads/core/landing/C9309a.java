package sg.bigo.ads.core.landing;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.net.Uri;
import android.text.TextUtils;
import com.amazon.aps.ads.util.adview.ApsAdWebViewSupportClient;
import com.ironsource.sdk.constants.C7198a;
import java.util.Map;
import java.util.Set;
import sg.bigo.ads.api.core.C9009e;
import sg.bigo.ads.common.p470k.C9080a;
import sg.bigo.ads.common.utils.C9118c;
import sg.bigo.ads.common.utils.C9132q;

/* renamed from: sg.bigo.ads.core.landing.a */
/* loaded from: classes4.dex */
public final class C9309a {
    /* renamed from: a */
    public static Intent m31375a(Uri uri) {
        return new Intent("android.intent.action.VIEW", uri).addFlags(268435456);
    }

    /* renamed from: a */
    public static String m31376a(String str, Map<String, String> map, String str2) {
        StringBuilder sb;
        String host = Uri.parse(str2).getHost();
        if (C9132q.m30789a((CharSequence) str) || map.isEmpty() || C9132q.m30789a((CharSequence) host)) {
            return str2;
        }
        try {
            Set<String> queryParameterNames = Uri.parse(str2).getQueryParameterNames();
            if (!str.equals("all") && !str.contains(host)) {
                return str2;
            }
            StringBuilder sb2 = new StringBuilder();
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (!queryParameterNames.contains(entry.getKey())) {
                    sb2.append(entry.getValue());
                    sb2.append(C7198a.i.f17665c);
                }
            }
            String sb3 = sb2.toString();
            if (TextUtils.isEmpty(sb3)) {
                return str2;
            }
            String substring = sb3.substring(0, sb3.length() - 1);
            if (str2.contains("?")) {
                sb = new StringBuilder();
                sb.append(str2);
                sb.append(C7198a.i.f17665c);
                sb.append(substring);
            } else {
                sb = new StringBuilder();
                sb.append(str2);
                sb.append("?");
                sb.append(substring);
            }
            str2 = sb.toString();
            return str2;
        } catch (Throwable th) {
            C9080a.m30532a(0, "LinkUtils", "appendPixel error =" + th.getMessage());
            return str2;
        }
    }

    /* renamed from: a */
    public static boolean m31377a(Context context, String str) {
        try {
            context.startActivity(context.getPackageManager().getLaunchIntentForPackage(str));
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: a */
    public static boolean m31378a(Uri uri, Context context, C9009e c9009e) {
        int i2;
        Intent m31375a = m31375a(uri);
        m31375a.setPackage("com.android.vending");
        try {
            context.startActivity(m31375a);
            c9009e.f26058b = 1;
            return true;
        } catch (ActivityNotFoundException unused) {
            i2 = 2;
            c9009e.f26058b = i2;
            try {
                context.startActivity(m31375a(uri));
                return true;
            } catch (Exception e2) {
                C9080a.m30532a(0, "LinkUtils", e2.toString());
                return false;
            }
        } catch (Exception e3) {
            C9080a.m30532a(0, "LinkUtils", e3.toString());
            i2 = 4;
            c9009e.f26058b = i2;
            context.startActivity(m31375a(uri));
            return true;
        }
    }

    /* renamed from: a */
    public static boolean m31379a(Uri uri, Context context, C9009e c9009e, String str) {
        PackageInfo packageInfo;
        if (uri == null || uri.getScheme() == null || uri.getScheme().startsWith("http")) {
            return false;
        }
        c9009e.f26060d = uri.toString();
        if (uri.getScheme().startsWith(ApsAdWebViewSupportClient.MARKET_SCHEME)) {
            Intent m31375a = m31375a(uri);
            m31375a.setPackage("com.android.vending");
            try {
                context.startActivity(m31375a);
                c9009e.f26058b = 1;
                return true;
            } catch (ActivityNotFoundException unused) {
                c9009e.f26058b = 2;
            } catch (Exception e2) {
                C9080a.m30532a(0, "LinkUtils", e2.toString());
                c9009e.f26058b = 4;
            }
        }
        if (TextUtils.isEmpty(str)) {
            packageInfo = null;
        } else {
            packageInfo = C9118c.m30715g(context, str);
            if (packageInfo != null) {
                c9009e.f26061e = new C9009e.a();
                c9009e.f26061e.f26062a = packageInfo.packageName;
                c9009e.f26061e.f26063b = packageInfo.versionName;
                c9009e.f26061e.f26064c = packageInfo.firstInstallTime;
            }
        }
        try {
            context.startActivity(m31375a(uri));
            c9009e.f26059c = 1;
            return true;
        } catch (ActivityNotFoundException unused2) {
            c9009e.f26058b = 2;
            if (!TextUtils.isEmpty(str) && packageInfo == null) {
                c9009e.f26059c = 3;
            }
            return false;
        } catch (Exception e3) {
            C9080a.m30532a(0, "LinkUtils", e3.toString());
            c9009e.f26059c = 4;
            if (!TextUtils.isEmpty(str)) {
                c9009e.f26059c = 3;
            }
            return false;
        }
    }

    /* renamed from: a */
    public static boolean m31380a(String str) {
        return str.startsWith("market://") || str.startsWith("http://play.google.com") || str.startsWith("https://play.google.com");
    }
}
