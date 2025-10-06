package sg.bigo.ads.p445a.p446a;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.text.TextUtils;

/* renamed from: sg.bigo.ads.a.a.b */
/* loaded from: classes4.dex */
public final class C8926b {

    /* renamed from: a */
    private static String f25174a;

    /* renamed from: b */
    private static a f25175b;

    /* renamed from: sg.bigo.ads.a.a.b$a */
    public static class a {

        /* renamed from: a */
        public final boolean f25176a;

        /* renamed from: b */
        public final String f25177b;

        /* renamed from: c */
        public final String f25178c;

        /* renamed from: d */
        public final String f25179d;

        /* renamed from: e */
        public final String f25180e;

        public a(boolean z, String str, String str2, String str3, String str4) {
            this.f25176a = z;
            this.f25180e = str;
            this.f25179d = str2;
            this.f25178c = str3;
            this.f25177b = str4;
        }
    }

    /* renamed from: a */
    public static a m29453a(Context context) {
        String exc;
        String str;
        String str2;
        boolean z;
        PackageInfo packageInfo;
        String substring;
        String str3;
        String valueOf;
        int indexOf;
        a aVar = f25175b;
        if (aVar != null) {
            return aVar;
        }
        ResolveInfo resolveActivity = context.getPackageManager().resolveActivity(new Intent("android.intent.action.VIEW", Uri.parse("http://www.example.com")), 0);
        String str4 = null;
        String str5 = resolveActivity != null ? resolveActivity.activityInfo.packageName : null;
        try {
            packageInfo = context.getPackageManager().getPackageInfo("com.android.chrome", 0);
        } catch (PackageManager.NameNotFoundException e2) {
            e = e2;
        } catch (Exception e3) {
            e = e3;
        }
        if (packageInfo == null || !"com.android.chrome".equals(packageInfo.packageName)) {
            exc = "No chrome pkg";
            str = exc;
            str2 = str4;
            z = false;
            a aVar2 = new a(z, f25174a, str2, str5, str);
            f25175b = aVar2;
            return aVar2;
        }
        f25174a = "com.android.chrome";
        String str6 = packageInfo.versionName;
        try {
            substring = (TextUtils.isEmpty(str6) || (indexOf = str6.indexOf(".")) < 0) ? null : str6.substring(0, indexOf);
        } catch (PackageManager.NameNotFoundException e4) {
            e = e4;
            str4 = str6;
            exc = e.toString();
            str = exc;
            str2 = str4;
            z = false;
            a aVar22 = new a(z, f25174a, str2, str5, str);
            f25175b = aVar22;
            return aVar22;
        } catch (Exception e5) {
            e = e5;
            str4 = str6;
            exc = e.toString();
            str = exc;
            str2 = str4;
            z = false;
            a aVar222 = new a(z, f25174a, str2, str5, str);
            f25175b = aVar222;
            return aVar222;
        }
        if (TextUtils.isEmpty(substring)) {
            str3 = "Invalid chrome version: ";
            valueOf = String.valueOf(str6);
        } else {
            if (Integer.parseInt(substring) >= 45) {
                str2 = str6;
                str = null;
                z = true;
                a aVar2222 = new a(z, f25174a, str2, str5, str);
                f25175b = aVar2222;
                return aVar2222;
            }
            str3 = "Chrome version is low: ";
            valueOf = String.valueOf(str6);
        }
        str2 = str6;
        str = str3.concat(valueOf);
        z = false;
        a aVar22222 = new a(z, f25174a, str2, str5, str);
        f25175b = aVar22222;
        return aVar22222;
    }
}
