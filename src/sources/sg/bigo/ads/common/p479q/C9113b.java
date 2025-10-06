package sg.bigo.ads.common.p479q;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.hardware.display.DisplayManager;
import android.os.PowerManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.webkit.WebSettings;
import com.ironsource.sdk.constants.C7198a;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import sg.bigo.ads.common.p456b.C9025a;
import sg.bigo.ads.common.p470k.C9080a;
import sg.bigo.ads.common.utils.C9118c;

/* renamed from: sg.bigo.ads.common.q.b */
/* loaded from: classes4.dex */
public final class C9113b {

    /* renamed from: a */
    private static int f26481a;

    /* renamed from: b */
    private static final List<a> f26482b = new CopyOnWriteArrayList();

    /* renamed from: c */
    private static boolean f26483c = false;

    /* renamed from: d */
    private static String f26484d = "-1";

    /* renamed from: e */
    private static String f26485e = "-1";

    /* renamed from: f */
    private static int f26486f = 0;

    /* renamed from: g */
    private static final AtomicBoolean f26487g = new AtomicBoolean(false);

    /* renamed from: sg.bigo.ads.common.q.b$a */
    public interface a {
        /* renamed from: a */
        void mo30686a(int i2);
    }

    /* renamed from: a */
    public static int m30670a(Activity activity) {
        int rotation = activity.getWindowManager().getDefaultDisplay().getRotation();
        int i2 = activity.getResources().getConfiguration().orientation;
        if (1 == i2) {
            return (rotation == 1 || rotation == 2) ? 9 : 1;
        }
        if (2 == i2) {
            return (rotation == 2 || rotation == 3) ? 8 : 0;
        }
        C9080a.m30532a(0, "DeviceUtil", "Unknown orientation. return portrait by default");
        return 9;
    }

    /* renamed from: a */
    public static String m30671a(Context context) {
        Resources resources;
        Locale locale;
        if (context == null || (resources = context.getResources()) == null || (locale = resources.getConfiguration().locale) == null) {
            return Locale.US.getLanguage();
        }
        String language = locale.getLanguage();
        return language.equals("iw") ? "he" : language.equals("in") ? "id" : language.equals("ji") ? "yi" : language;
    }

    /* renamed from: a */
    public static synchronized void m30672a(a aVar) {
        synchronized (C9113b.class) {
            List<a> list = f26482b;
            if (!list.contains(aVar)) {
                list.add(aVar);
            }
            if (!f26483c) {
                f26483c = true;
                C9080a.m30531a(0, 3, "DeviceUtil", "registerScreenListener");
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.intent.action.USER_PRESENT");
                intentFilter.addAction("android.intent.action.SCREEN_ON");
                intentFilter.addAction("android.intent.action.SCREEN_OFF");
                C9025a.f26104a.registerReceiver(new BroadcastReceiver() { // from class: sg.bigo.ads.common.q.b.1
                    /* JADX WARN: Removed duplicated region for block: B:13:0x0041  */
                    /* JADX WARN: Removed duplicated region for block: B:19:0x005d A[ORIG_RETURN, RETURN] */
                    @Override // android.content.BroadcastReceiver
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void onReceive(android.content.Context r5, android.content.Intent r6) {
                        /*
                            r4 = this;
                            java.lang.String r5 = r6.getAction()
                            boolean r6 = sg.bigo.ads.common.utils.C9132q.m30789a(r5)
                            if (r6 == 0) goto Lb
                            return
                        Lb:
                            int r6 = sg.bigo.ads.common.p479q.C9113b.m30679d()
                            java.lang.String r0 = "action = "
                            java.lang.String r1 = java.lang.String.valueOf(r5)
                            java.lang.String r0 = r0.concat(r1)
                            r1 = 0
                            r2 = 3
                            java.lang.String r3 = "DeviceUtil"
                            sg.bigo.ads.common.p470k.C9080a.m30531a(r1, r2, r3, r0)
                            r5.hashCode()
                            java.lang.String r0 = "android.intent.action.SCREEN_OFF"
                            boolean r0 = r5.equals(r0)
                            if (r0 != 0) goto L39
                            java.lang.String r0 = "android.intent.action.USER_PRESENT"
                            boolean r5 = r5.equals(r0)
                            if (r5 != 0) goto L34
                            goto L3b
                        L34:
                            r5 = 1
                        L35:
                            sg.bigo.ads.common.p479q.C9113b.m30669a(r5)
                            goto L3b
                        L39:
                            r5 = 2
                            goto L35
                        L3b:
                            int r5 = sg.bigo.ads.common.p479q.C9113b.m30679d()
                            if (r6 == r5) goto L5d
                            java.util.List r5 = sg.bigo.ads.common.p479q.C9113b.m30682e()
                            java.util.Iterator r5 = r5.iterator()
                        L49:
                            boolean r6 = r5.hasNext()
                            if (r6 == 0) goto L5d
                            java.lang.Object r6 = r5.next()
                            sg.bigo.ads.common.q.b$a r6 = (sg.bigo.ads.common.p479q.C9113b.a) r6
                            int r0 = sg.bigo.ads.common.p479q.C9113b.m30679d()
                            r6.mo30686a(r0)
                            goto L49
                        L5d:
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: sg.bigo.ads.common.p479q.C9113b.AnonymousClass1.onReceive(android.content.Context, android.content.Intent):void");
                    }
                }, intentFilter);
            }
        }
    }

    /* renamed from: a */
    public static boolean m30673a() {
        if (f26481a == 0) {
            PowerManager powerManager = (PowerManager) C9025a.f26104a.getSystemService("power");
            f26481a = powerManager == null || powerManager.isScreenOn() ? 1 : 2;
        }
        return f26481a == 1;
    }

    /* renamed from: b */
    public static String m30675b(Context context) {
        Resources resources;
        Locale locale;
        return (context == null || (resources = context.getResources()) == null || (locale = resources.getConfiguration().locale) == null) ? "zz" : locale.getCountry();
    }

    /* renamed from: b */
    public static void m30676b() {
        f26484d = "-1";
        f26485e = "-1";
    }

    /* renamed from: c */
    public static String m30677c(Context context) {
        if ("-1".equals(f26484d)) {
            f26484d = "";
            if (!C9118c.m30711c(context, "android.permission.READ_PHONE_STATE")) {
                return f26484d;
            }
            try {
                f26484d = ((TelephonyManager) context.getSystemService("phone")).getSimOperatorName();
            } catch (Exception unused) {
            }
        }
        return f26484d;
    }

    /* renamed from: c */
    public static boolean m30678c() {
        return m30685g() && f26486f == 1;
    }

    /* renamed from: d */
    public static String m30680d(Context context) {
        if ("-1".equals(f26485e)) {
            f26485e = "";
            if (!C9118c.m30711c(context, "android.permission.READ_PHONE_STATE")) {
                return f26485e;
            }
            try {
                TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                String networkCountryIso = telephonyManager.getNetworkCountryIso();
                f26485e = networkCountryIso;
                if (TextUtils.isEmpty(networkCountryIso)) {
                    f26485e = telephonyManager.getSimCountryIso();
                }
            } catch (Exception unused) {
            }
        }
        return f26485e;
    }

    /* renamed from: e */
    public static String m30681e(Context context) {
        String str;
        try {
            str = context.getPackageManager().getPackageInfo("com.google.android.webview", 0).versionName;
        } catch (Exception unused) {
            str = "";
        }
        try {
            if (!TextUtils.isEmpty(str)) {
                return str;
            }
            String defaultUserAgent = WebSettings.getDefaultUserAgent(context);
            return !TextUtils.isEmpty(defaultUserAgent) ? defaultUserAgent.substring(defaultUserAgent.indexOf("Chrome/") + 7, defaultUserAgent.indexOf("Mobile")).trim() : defaultUserAgent;
        } catch (Exception unused2) {
            return str;
        }
    }

    /* renamed from: f */
    public static void m30684f(Context context) {
        if (!f26487g.getAndSet(true) && m30685g()) {
            C9080a.m30531a(0, 3, "DeviceUtil", "Register display listener");
            final DisplayManager displayManager = (DisplayManager) context.getSystemService(C7198a.h.f17589d);
            displayManager.registerDisplayListener(new DisplayManager.DisplayListener() { // from class: sg.bigo.ads.common.q.b.2
                @Override // android.hardware.display.DisplayManager.DisplayListener
                public final void onDisplayAdded(int i2) {
                }

                @Override // android.hardware.display.DisplayManager.DisplayListener
                public final void onDisplayChanged(int i2) {
                    if (i2 == 0) {
                        try {
                            int unused = C9113b.f26486f = displayManager.getDisplay(i2).getState();
                        } catch (Exception unused2) {
                        }
                    }
                    C9080a.m30531a(0, 3, "DeviceUtil", "onDisplayChanged: " + i2 + ", sDefaultDisplayState: " + C9113b.f26486f);
                }

                @Override // android.hardware.display.DisplayManager.DisplayListener
                public final void onDisplayRemoved(int i2) {
                }
            }, null);
        }
    }

    /* renamed from: g */
    private static boolean m30685g() {
        return true;
    }
}
