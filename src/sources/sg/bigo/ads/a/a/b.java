package sg.bigo.ads.a.a;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.text.TextUtils;

/* loaded from: classes4.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    private static String f17474a;

    /* renamed from: b, reason: collision with root package name */
    private static a f17475b;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public final boolean f17476a;

        /* renamed from: b, reason: collision with root package name */
        public final String f17477b;

        /* renamed from: c, reason: collision with root package name */
        public final String f17478c;

        /* renamed from: d, reason: collision with root package name */
        public final String f17479d;

        /* renamed from: e, reason: collision with root package name */
        public final String f17480e;

        public a(boolean z, String str, String str2, String str3, String str4) {
            this.f17476a = z;
            this.f17480e = str;
            this.f17479d = str2;
            this.f17478c = str3;
            this.f17477b = str4;
        }
    }

    public static a a(Context context) {
        String exc;
        String str;
        String str2;
        boolean z;
        PackageInfo packageInfo;
        String substring;
        String str3;
        String valueOf;
        int indexOf;
        a aVar = f17475b;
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
            a aVar2 = new a(z, f17474a, str2, str5, str);
            f17475b = aVar2;
            return aVar2;
        }
        f17474a = "com.android.chrome";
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
            a aVar22 = new a(z, f17474a, str2, str5, str);
            f17475b = aVar22;
            return aVar22;
        } catch (Exception e5) {
            e = e5;
            str4 = str6;
            exc = e.toString();
            str = exc;
            str2 = str4;
            z = false;
            a aVar222 = new a(z, f17474a, str2, str5, str);
            f17475b = aVar222;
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
                a aVar2222 = new a(z, f17474a, str2, str5, str);
                f17475b = aVar2222;
                return aVar2222;
            }
            str3 = "Chrome version is low: ";
            valueOf = String.valueOf(str6);
        }
        str2 = str6;
        str = str3.concat(valueOf);
        z = false;
        a aVar22222 = new a(z, f17474a, str2, str5, str);
        f17475b = aVar22222;
        return aVar22222;
    }
}
