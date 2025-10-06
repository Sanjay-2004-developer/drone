package sg.bigo.ads.common.q;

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
import com.ironsource.sdk.constants.a;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes4.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    private static int f18709a;

    /* renamed from: b, reason: collision with root package name */
    private static final List<a> f18710b = new CopyOnWriteArrayList();

    /* renamed from: c, reason: collision with root package name */
    private static boolean f18711c = false;

    /* renamed from: d, reason: collision with root package name */
    private static String f18712d = "-1";

    /* renamed from: e, reason: collision with root package name */
    private static String f18713e = "-1";

    /* renamed from: f, reason: collision with root package name */
    private static int f18714f = 0;

    /* renamed from: g, reason: collision with root package name */
    private static final AtomicBoolean f18715g = new AtomicBoolean(false);

    public interface a {
        void a(int i2);
    }

    public static int a(Activity activity) {
        int rotation = activity.getWindowManager().getDefaultDisplay().getRotation();
        int i2 = activity.getResources().getConfiguration().orientation;
        if (1 == i2) {
            return (rotation == 1 || rotation == 2) ? 9 : 1;
        }
        if (2 == i2) {
            return (rotation == 2 || rotation == 3) ? 8 : 0;
        }
        sg.bigo.ads.common.k.a.a(0, "DeviceUtil", "Unknown orientation. return portrait by default");
        return 9;
    }

    public static String a(Context context) {
        Resources resources;
        Locale locale;
        if (context == null || (resources = context.getResources()) == null || (locale = resources.getConfiguration().locale) == null) {
            return Locale.US.getLanguage();
        }
        String language = locale.getLanguage();
        return language.equals("iw") ? "he" : language.equals("in") ? "id" : language.equals("ji") ? "yi" : language;
    }

    public static synchronized void a(a aVar) {
        synchronized (b.class) {
            List<a> list = f18710b;
            if (!list.contains(aVar)) {
                list.add(aVar);
            }
            if (!f18711c) {
                f18711c = true;
                sg.bigo.ads.common.k.a.a(0, 3, "DeviceUtil", "registerScreenListener");
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.intent.action.USER_PRESENT");
                intentFilter.addAction("android.intent.action.SCREEN_ON");
                intentFilter.addAction("android.intent.action.SCREEN_OFF");
                sg.bigo.ads.common.b.a.f18332a.registerReceiver(new BroadcastReceiver() { // from class: sg.bigo.ads.common.q.b.1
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
                            boolean r6 = sg.bigo.ads.common.utils.q.a(r5)
                            if (r6 == 0) goto Lb
                            return
                        Lb:
                            int r6 = sg.bigo.ads.common.q.b.d()
                            java.lang.String r0 = "action = "
                            java.lang.String r1 = java.lang.String.valueOf(r5)
                            java.lang.String r0 = r0.concat(r1)
                            r1 = 0
                            r2 = 3
                            java.lang.String r3 = "DeviceUtil"
                            sg.bigo.ads.common.k.a.a(r1, r2, r3, r0)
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
                            sg.bigo.ads.common.q.b.a(r5)
                            goto L3b
                        L39:
                            r5 = 2
                            goto L35
                        L3b:
                            int r5 = sg.bigo.ads.common.q.b.d()
                            if (r6 == r5) goto L5d
                            java.util.List r5 = sg.bigo.ads.common.q.b.e()
                            java.util.Iterator r5 = r5.iterator()
                        L49:
                            boolean r6 = r5.hasNext()
                            if (r6 == 0) goto L5d
                            java.lang.Object r6 = r5.next()
                            sg.bigo.ads.common.q.b$a r6 = (sg.bigo.ads.common.q.b.a) r6
                            int r0 = sg.bigo.ads.common.q.b.d()
                            r6.a(r0)
                            goto L49
                        L5d:
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: sg.bigo.ads.common.q.b.AnonymousClass1.onReceive(android.content.Context, android.content.Intent):void");
                    }
                }, intentFilter);
            }
        }
    }

    public static boolean a() {
        if (f18709a == 0) {
            PowerManager powerManager = (PowerManager) sg.bigo.ads.common.b.a.f18332a.getSystemService("power");
            f18709a = powerManager == null || powerManager.isScreenOn() ? 1 : 2;
        }
        return f18709a == 1;
    }

    public static String b(Context context) {
        Resources resources;
        Locale locale;
        return (context == null || (resources = context.getResources()) == null || (locale = resources.getConfiguration().locale) == null) ? "zz" : locale.getCountry();
    }

    public static void b() {
        f18712d = "-1";
        f18713e = "-1";
    }

    public static String c(Context context) {
        if ("-1".equals(f18712d)) {
            f18712d = "";
            if (!sg.bigo.ads.common.utils.c.c(context, "android.permission.READ_PHONE_STATE")) {
                return f18712d;
            }
            try {
                f18712d = ((TelephonyManager) context.getSystemService("phone")).getSimOperatorName();
            } catch (Exception unused) {
            }
        }
        return f18712d;
    }

    public static boolean c() {
        return g() && f18714f == 1;
    }

    public static String d(Context context) {
        if ("-1".equals(f18713e)) {
            f18713e = "";
            if (!sg.bigo.ads.common.utils.c.c(context, "android.permission.READ_PHONE_STATE")) {
                return f18713e;
            }
            try {
                TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                String networkCountryIso = telephonyManager.getNetworkCountryIso();
                f18713e = networkCountryIso;
                if (TextUtils.isEmpty(networkCountryIso)) {
                    f18713e = telephonyManager.getSimCountryIso();
                }
            } catch (Exception unused) {
            }
        }
        return f18713e;
    }

    public static String e(Context context) {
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

    public static void f(Context context) {
        if (!f18715g.getAndSet(true) && g()) {
            sg.bigo.ads.common.k.a.a(0, 3, "DeviceUtil", "Register display listener");
            final DisplayManager displayManager = (DisplayManager) context.getSystemService(a.h.f11156d);
            displayManager.registerDisplayListener(new DisplayManager.DisplayListener() { // from class: sg.bigo.ads.common.q.b.2
                @Override // android.hardware.display.DisplayManager.DisplayListener
                public final void onDisplayAdded(int i2) {
                }

                @Override // android.hardware.display.DisplayManager.DisplayListener
                public final void onDisplayChanged(int i2) {
                    if (i2 == 0) {
                        try {
                            int unused = b.f18714f = displayManager.getDisplay(i2).getState();
                        } catch (Exception unused2) {
                        }
                    }
                    sg.bigo.ads.common.k.a.a(0, 3, "DeviceUtil", "onDisplayChanged: " + i2 + ", sDefaultDisplayState: " + b.f18714f);
                }

                @Override // android.hardware.display.DisplayManager.DisplayListener
                public final void onDisplayRemoved(int i2) {
                }
            }, null);
        }
    }

    private static boolean g() {
        return true;
    }
}
