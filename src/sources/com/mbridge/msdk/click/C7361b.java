package com.mbridge.msdk.click;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.ContextThemeWrapper;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.same.p344f.C7630b;
import com.mbridge.msdk.foundation.same.report.C7700p;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7746u;
import com.mbridge.msdk.foundation.tools.C7748w;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import com.mbridge.msdk.p312c.C7353e;
import com.mbridge.msdk.p312c.C7354f;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: CommonClickUtil.java */
/* renamed from: com.mbridge.msdk.click.b */
/* loaded from: classes3.dex */
public final class C7361b {

    /* renamed from: a */
    static Handler f19183a = new Handler(Looper.getMainLooper()) { // from class: com.mbridge.msdk.click.b.1
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            String str;
            String str2;
            String str3;
            super.handleMessage(message);
            try {
                if (message.what == 1000) {
                    int i2 = message.arg1;
                    int i3 = message.arg2;
                    Bundle data = message.getData();
                    if (data != null) {
                        String string = data.getString("rid");
                        String string2 = data.getString("cid_n");
                        str3 = data.getString(BidResponsedEx.KEY_CID);
                        str = string;
                        str2 = string2;
                    } else {
                        str = "";
                        str2 = str;
                        str3 = str2;
                    }
                    new C7700p(C7535b.m25216d().m25238g()).m26113a(i2, i3, str, str2, str3);
                }
            } catch (Throwable th) {
                if (MBridgeConstans.DEBUG) {
                    th.printStackTrace();
                }
            }
        }
    };

    /* renamed from: a */
    public static void m24532a(Context context, String str) {
        if (str == null || context == null) {
            return;
        }
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
            intent.addFlags(268435456);
            ResolveInfo resolveActivity = context.getPackageManager().resolveActivity(intent, 65536);
            if (resolveActivity != null) {
                intent.setClassName(resolveActivity.activityInfo.packageName, resolveActivity.activityInfo.name);
            }
            context.startActivity(intent);
        } catch (Exception e2) {
            e2.printStackTrace();
            try {
                Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str));
                intent2.addFlags(268435456);
                context.startActivity(intent2);
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
    }

    /* renamed from: b */
    public static void m24534b(Context context, String str) {
        if (context == null || str == null) {
            return;
        }
        try {
            Class.forName("com.mbridge.msdk.activity.MBCommonActivity");
            Intent intent = new Intent(context, Class.forName("com.mbridge.msdk.activity.MBCommonActivity"));
            intent.putExtra("url", str);
            if (!(context instanceof ContextThemeWrapper)) {
                intent.setFlags(268435456);
            }
            context.startActivity(intent);
        } catch (ClassNotFoundException e2) {
            C7712aa.m26198d("CommonClickUtil", e2.getMessage());
        } catch (Throwable th) {
            C7712aa.m26198d("CommonClickUtil", th.getMessage());
        }
    }

    /* renamed from: c */
    public static boolean m24535c(Context context, String str) {
        if (str != null && !"".equals(str)) {
            try {
                PackageInfo packageInfo = context.getPackageManager().getPackageInfo(str, 8192);
                if (packageInfo != null) {
                    return str.equals(packageInfo.packageName);
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    /* renamed from: d */
    public static boolean m24536d(Context context, String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            Uri parse = Uri.parse(str);
            Intent intent = new Intent("android.intent.action.VIEW", parse);
            intent.setData(parse);
            if (parse.getScheme().startsWith(C7746u.m26415b("L7QthdSsLkP8")) && m24533a(context, intent)) {
                return true;
            }
            intent.setFlags(268435456);
            context.startActivity(intent);
            return true;
        } catch (Throwable th) {
            C7712aa.m26196b("CommonClickUtil", th.getMessage(), th);
            return false;
        }
    }

    /* renamed from: a */
    private static boolean m24533a(Context context, Intent intent) {
        try {
        } catch (Throwable th) {
            C7712aa.m26196b("CommonClickUtil", th.getMessage(), th);
        }
        if (context instanceof Activity) {
            context.startActivity(intent);
            return true;
        }
        if (C7535b.m25216d().m25231c() != null) {
            Context m25231c = C7535b.m25216d().m25231c();
            if (!(m25231c instanceof Activity)) {
                return false;
            }
            m25231c.startActivity(intent);
            return true;
        }
        return false;
    }

    /* renamed from: e */
    public static void m24537e(Context context, String str) {
        Intent launchIntentForPackage;
        ResolveInfo next;
        try {
            if (TextUtils.isEmpty(str) || !m24535c(context, str) || (launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(str)) == null) {
                return;
            }
            List<ResolveInfo> queryIntentActivities = context.getPackageManager().queryIntentActivities(launchIntentForPackage, 0);
            if (queryIntentActivities.size() <= 0 || (next = queryIntentActivities.iterator().next()) == null) {
                return;
            }
            ComponentName componentName = new ComponentName(next.activityInfo.packageName, next.activityInfo.name);
            Intent intent = new Intent();
            intent.setComponent(componentName);
            intent.addFlags(268435456);
            context.startActivity(intent);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: a */
    private static String m24530a(String str, List<String> list, String str2) {
        if (list != null) {
            for (String str3 : list) {
                if (!TextUtils.isEmpty(str3)) {
                    str = str.replaceAll(str3, str2);
                }
            }
        }
        return str;
    }

    /* renamed from: a */
    public static String m24529a(String str, String str2, String str3) {
        Map<String, C7353e.a> m24297am;
        try {
            if (TextUtils.isEmpty(str)) {
                return str;
            }
            String host = Uri.parse(str).getHost();
            C7353e m24393b = C7354f.m24384a().m24393b(C7535b.m25216d().m25239h());
            if (m24393b == null || (m24297am = m24393b.m24297am()) == null || TextUtils.isEmpty(host)) {
                return str;
            }
            Iterator<Map.Entry<String, C7353e.a>> it = m24297am.entrySet().iterator();
            while (it.hasNext()) {
                String key = it.next().getKey();
                if (!TextUtils.isEmpty(key) && host.contains(key)) {
                    C7353e.a aVar = m24297am.get(key);
                    return aVar != null ? m24530a(m24530a(m24530a(m24530a(str, aVar.m24376d(), String.valueOf(C7748w.m26446m(C7535b.m25216d().m25238g()))), aVar.m24375c(), String.valueOf(C7748w.m26444l(C7535b.m25216d().m25238g()))), aVar.m24372a(), str2), aVar.m24374b(), str3) : str;
                }
            }
            return str;
        } catch (Exception e2) {
            e2.printStackTrace();
            return str;
        }
    }

    /* renamed from: a */
    public static void m24531a(final Context context, int i2, final String str) {
        if (i2 == 0) {
            return;
        }
        try {
            C7630b.m25751a().execute(new Runnable() { // from class: com.mbridge.msdk.click.b.2
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        Method method = Class.forName("com.mbridge.msdk.foundation.tools.r").getMethod("mia", Context.class, String.class);
                        Context context2 = context;
                        if (context2 != null) {
                            method.invoke(null, context2, str);
                        } else {
                            C7712aa.m26198d("CommonClickUtil", "Context is null");
                        }
                    } catch (Throwable th) {
                        C7712aa.m26198d("CommonClickUtil", th.getMessage());
                    }
                }
            });
        } catch (Throwable th) {
            C7712aa.m26198d("CommonClickUtil", th.getMessage());
        }
    }
}
