package com.adcolony.sdk;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Insets;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.provider.Settings;
import android.security.NetworkSecurityPolicy;
import android.telephony.TelephonyManager;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Display;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.WindowMetrics;
import com.adcolony.sdk.C0666e0;
import com.amazon.device.ads.DtbConstants;
import com.applovin.sdk.AppLovinEventTypes;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.appset.AppSetIdInfo;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.ironsource.environment.C6905n;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.Callable;

/* renamed from: com.adcolony.sdk.q */
/* loaded from: classes.dex */
class C0692q {

    /* renamed from: d */
    private boolean f721d;

    /* renamed from: a */
    private final C0668f f718a = new C0668f();

    /* renamed from: b */
    private final C0668f f719b = new C0668f();

    /* renamed from: c */
    private String f720c = "";

    /* renamed from: e */
    private String f722e = "";

    /* renamed from: f */
    private C0670f1 f723f = C0660c0.m323b();

    /* renamed from: g */
    private String f724g = "";

    /* renamed from: com.adcolony.sdk.q$a */
    class a implements InterfaceC0679j0 {

        /* renamed from: com.adcolony.sdk.q$a$a, reason: collision with other inner class name */
        class RunnableC9405a implements Runnable {

            /* renamed from: a */
            final /* synthetic */ C0675h0 f725a;

            /* renamed from: com.adcolony.sdk.q$a$a$a, reason: collision with other inner class name */
            class RunnableC9406a implements Runnable {

                /* renamed from: a */
                final /* synthetic */ C0670f1 f726a;

                RunnableC9406a(C0670f1 c0670f1) {
                    this.f726a = c0670f1;
                }

                @Override // java.lang.Runnable
                public void run() {
                    RunnableC9405a.this.f725a.m538a(this.f726a).m541c();
                }
            }

            RunnableC9405a(a aVar, C0675h0 c0675h0) {
                this.f725a = c0675h0;
            }

            @Override // java.lang.Runnable
            public void run() {
                C0711z0.m1071b(new RunnableC9406a(C0653a.m159b().m663n().m828c(2000L)));
            }
        }

        a(C0692q c0692q) {
        }

        @Override // com.adcolony.sdk.InterfaceC0679j0
        /* renamed from: a */
        public void mo174a(C0675h0 c0675h0) {
            if (C0711z0.m1055a(new RunnableC9405a(this, c0675h0))) {
                return;
            }
            new C0666e0.a().m427a("Error retrieving device info, disabling AdColony.").m428a(C0666e0.f464i);
            AdColony.disable();
        }
    }

    /* renamed from: com.adcolony.sdk.q$b */
    class b implements Callable<C0670f1> {

        /* renamed from: a */
        final /* synthetic */ long f728a;

        b(long j2) {
            this.f728a = j2;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public C0670f1 call() {
            if (!C0692q.this.m811N() && this.f728a > 0) {
                C0692q.this.f718a.m442a(this.f728a);
            }
            return C0692q.this.m821b();
        }
    }

    /* renamed from: com.adcolony.sdk.q$c */
    class c implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Context f730a;

        /* renamed from: b */
        final /* synthetic */ InterfaceC0708y f731b;

        c(Context context, InterfaceC0708y interfaceC0708y) {
            this.f730a = context;
            this.f731b = interfaceC0708y;
        }

        @Override // java.lang.Runnable
        public void run() {
            String str;
            boolean z;
            if (C0653a.f210e) {
                str = "00000000-0000-0000-0000-000000000000";
                z = true;
            } else {
                str = null;
                z = false;
                try {
                    AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(this.f730a);
                    str = advertisingIdInfo.getId();
                    z = advertisingIdInfo.isLimitAdTrackingEnabled();
                } catch (Exception e2) {
                    new C0666e0.a().m427a("Query Advertising ID failed with: ").m427a(Log.getStackTraceString(e2)).m428a(C0666e0.f462g);
                } catch (NoClassDefFoundError unused) {
                    new C0666e0.a().m427a("Google Play Services Ads dependencies are missing.").m428a(C0666e0.f461f);
                } catch (NoSuchMethodError unused2) {
                    new C0666e0.a().m427a("Google Play Services is out of date, please update to GPS 4.0+.").m428a(C0666e0.f461f);
                }
                if (str == null && Build.MANUFACTURER.equals("Amazon")) {
                    str = C0692q.this.m834g();
                    z = C0692q.this.m835h();
                }
            }
            if (str == null) {
                new C0666e0.a().m427a("Advertising ID is not available. ").m427a("Collecting Android ID instead of Advertising ID.").m428a(C0666e0.f461f);
                InterfaceC0708y interfaceC0708y = this.f731b;
                if (interfaceC0708y != null) {
                    interfaceC0708y.mo677a(new Throwable("Advertising ID is not available."));
                }
            } else {
                C0692q.this.m819a(str);
                C0697s0 m515a = C0653a.m159b().m666q().m515a();
                if (m515a != null) {
                    m515a.f773d.put(C6905n.f14835h1, C0692q.this.m833f());
                }
                C0692q.this.m830c(z);
                InterfaceC0708y interfaceC0708y2 = this.f731b;
                if (interfaceC0708y2 != null) {
                    interfaceC0708y2.mo676a((InterfaceC0708y) C0692q.this.m833f());
                }
            }
            C0692q.this.m820a(true);
        }
    }

    /* renamed from: com.adcolony.sdk.q$d */
    class d implements Callable<C0670f1> {

        /* renamed from: a */
        final /* synthetic */ long f733a;

        d(long j2) {
            this.f733a = j2;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public C0670f1 call() {
            if (!C0692q.this.m812O() && this.f733a > 0) {
                C0692q.this.f719b.m442a(this.f733a);
            }
            return C0692q.this.m827c();
        }
    }

    /* renamed from: com.adcolony.sdk.q$e */
    class e implements OnCompleteListener<AppSetIdInfo> {

        /* renamed from: a */
        final /* synthetic */ InterfaceC0708y f735a;

        e(InterfaceC0708y interfaceC0708y) {
            this.f735a = interfaceC0708y;
        }

        @Override // com.google.android.gms.tasks.OnCompleteListener
        public void onComplete(Task<AppSetIdInfo> task) {
            if (task.isSuccessful()) {
                C0692q.this.m825b(task.getResult().getId());
                InterfaceC0708y interfaceC0708y = this.f735a;
                if (interfaceC0708y != null) {
                    interfaceC0708y.mo676a((InterfaceC0708y) C0692q.this.m838k());
                }
            } else {
                Throwable exception = task.getException() != null ? task.getException() : new Throwable("Task failed with unknown exception.");
                new C0666e0.a().m427a("App Set ID is not available. Unexpected exception occurred: ").m427a(Log.getStackTraceString(exception)).m428a(C0666e0.f462g);
                InterfaceC0708y interfaceC0708y2 = this.f735a;
                if (interfaceC0708y2 != null) {
                    interfaceC0708y2.mo677a(exception);
                }
            }
            C0692q.this.m826b(true);
        }
    }

    C0692q() {
    }

    /* renamed from: A */
    boolean m798A() {
        return this.f721d;
    }

    /* renamed from: B */
    String m799B() {
        return "";
    }

    /* renamed from: C */
    String m800C() {
        return Build.MANUFACTURER;
    }

    /* renamed from: D */
    int m801D() {
        ActivityManager activityManager;
        Context m152a = C0653a.m152a();
        if (m152a == null || (activityManager = (ActivityManager) m152a.getSystemService("activity")) == null) {
            return 0;
        }
        return activityManager.getMemoryClass();
    }

    /* renamed from: E */
    long m802E() {
        Runtime runtime = Runtime.getRuntime();
        return (runtime.totalMemory() - runtime.freeMemory()) / 1048576;
    }

    /* renamed from: F */
    String m803F() {
        return Build.MODEL;
    }

    /* renamed from: G */
    int m804G() {
        Context m152a = C0653a.m152a();
        if (m152a == null) {
            return 2;
        }
        int i2 = m152a.getResources().getConfiguration().orientation;
        if (i2 != 1) {
            return i2 != 2 ? 2 : 1;
        }
        return 0;
    }

    /* renamed from: H */
    String m805H() {
        return Build.VERSION.RELEASE;
    }

    /* renamed from: I */
    String m806I() {
        return "4.8.0";
    }

    /* renamed from: J */
    String m807J() {
        TelephonyManager telephonyManager;
        Context m152a = C0653a.m152a();
        return (m152a == null || (telephonyManager = (TelephonyManager) m152a.getSystemService("phone")) == null) ? "" : telephonyManager.getSimCountryIso();
    }

    /* renamed from: K */
    int m808K() {
        return TimeZone.getDefault().getOffset(15L) / 60000;
    }

    /* renamed from: L */
    String m809L() {
        return TimeZone.getDefault().getID();
    }

    /* renamed from: M */
    void m810M() {
        m820a(false);
        m826b(false);
        C0653a.m158a("Device.get_info", new a(this));
    }

    /* renamed from: N */
    boolean m811N() {
        return this.f718a.m444a();
    }

    /* renamed from: O */
    boolean m812O() {
        return this.f719b.m444a();
    }

    /* renamed from: P */
    boolean m813P() {
        Context m152a = C0653a.m152a();
        if (m152a == null) {
            return false;
        }
        DisplayMetrics displayMetrics = m152a.getResources().getDisplayMetrics();
        float f2 = displayMetrics.widthPixels / displayMetrics.xdpi;
        float f3 = displayMetrics.heightPixels / displayMetrics.ydpi;
        return Math.sqrt((double) ((f2 * f2) + (f3 * f3))) >= 6.0d;
    }

    /* renamed from: c */
    void m830c(boolean z) {
        this.f721d = z;
    }

    /* renamed from: d */
    C0670f1 m831d() {
        C0670f1 m323b = C0660c0.m323b();
        C0680k m159b = C0653a.m159b();
        C0660c0.m320a(m323b, "carrier_name", m840m());
        C0660c0.m320a(m323b, "data_path", m159b.m675z().m958b());
        C0660c0.m327b(m323b, "device_api", m837j());
        Rect m850w = m850w();
        C0660c0.m327b(m323b, "screen_width", m850w.width());
        C0660c0.m327b(m323b, "screen_height", m850w.height());
        C0660c0.m327b(m323b, "display_dpi", m849v());
        C0660c0.m320a(m323b, "device_type", m848u());
        C0660c0.m320a(m323b, "locale_language_code", m852y());
        C0660c0.m320a(m323b, BidResponsed.KEY_LN, m852y());
        C0660c0.m320a(m323b, "locale_country_code", m843p());
        C0660c0.m320a(m323b, "locale", m843p());
        C0660c0.m320a(m323b, "mac_address", m799B());
        C0660c0.m320a(m323b, "manufacturer", m800C());
        C0660c0.m320a(m323b, "device_brand", m800C());
        C0660c0.m320a(m323b, "media_path", m159b.m675z().m959c());
        C0660c0.m320a(m323b, "temp_storage_path", m159b.m675z().m960d());
        C0660c0.m327b(m323b, "memory_class", m801D());
        C0660c0.m328b(m323b, "memory_used_mb", m802E());
        C0660c0.m320a(m323b, "model", m803F());
        C0660c0.m320a(m323b, "device_model", m803F());
        C0660c0.m320a(m323b, "sdk_type", "android_native");
        C0660c0.m320a(m323b, "sdk_version", m806I());
        C0660c0.m320a(m323b, "network_type", m159b.m668s().m697e());
        C0660c0.m320a(m323b, "os_version", m805H());
        C0660c0.m320a(m323b, "os_name", DtbConstants.NATIVE_OS_NAME);
        C0660c0.m320a(m323b, "platform", DtbConstants.NATIVE_OS_NAME);
        C0660c0.m320a(m323b, "arch", m814a());
        C0660c0.m320a(m323b, "user_id", C0660c0.m337h(m159b.m670u().m91b(), "user_id"));
        C0660c0.m320a(m323b, "app_id", m159b.m670u().m90a());
        C0660c0.m320a(m323b, "app_bundle_name", C0711z0.m1064b());
        C0660c0.m320a(m323b, "app_bundle_version", C0711z0.m1074c());
        C0660c0.m317a(m323b, "battery_level", m839l());
        C0660c0.m320a(m323b, "cell_service_country_code", m807J());
        C0660c0.m320a(m323b, "timezone_ietf", m809L());
        C0660c0.m327b(m323b, "timezone_gmt_m", m808K());
        C0660c0.m327b(m323b, "timezone_dst_m", m844q());
        C0660c0.m319a(m323b, "launch_metadata", m853z());
        C0660c0.m320a(m323b, "controller_version", m159b.m655f());
        C0660c0.m327b(m323b, "current_orientation", m804G());
        C0660c0.m329b(m323b, "cleartext_permitted", m841n());
        C0660c0.m317a(m323b, "density", m846s());
        C0660c0.m329b(m323b, "dark_mode", m845r());
        C0660c0.m320a(m323b, "adc_alt_id", m832e());
        C0667e1 m309a = C0660c0.m309a();
        if (C0711z0.m1076c("com.android.vending")) {
            m309a.m435b("google");
        }
        if (C0711z0.m1076c("com.amazon.venezia")) {
            m309a.m435b("amazon");
        }
        if (C0711z0.m1076c("com.huawei.appmarket")) {
            m309a.m435b("huawei");
        }
        if (C0711z0.m1076c("com.sec.android.app.samsungapps")) {
            m309a.m435b("samsung");
        }
        C0660c0.m318a(m323b, "available_stores", m309a);
        return m323b;
    }

    /* renamed from: e */
    String m832e() {
        return C0711z0.m1049a(C0653a.m159b().m675z());
    }

    /* renamed from: f */
    String m833f() {
        return this.f720c;
    }

    /* renamed from: g */
    String m834g() {
        Context m152a = C0653a.m152a();
        if (m152a == null) {
            return null;
        }
        return Settings.Secure.getString(m152a.getContentResolver(), "advertising_id");
    }

    /* renamed from: h */
    boolean m835h() {
        Context m152a = C0653a.m152a();
        if (m152a == null) {
            return false;
        }
        try {
            return Settings.Secure.getInt(m152a.getContentResolver(), "limit_ad_tracking") != 0;
        } catch (Settings.SettingNotFoundException unused) {
            return false;
        }
    }

    /* renamed from: i */
    String m836i() {
        Context m152a = C0653a.m152a();
        return m152a == null ? "" : Settings.Secure.getString(m152a.getContentResolver(), "android_id");
    }

    /* renamed from: j */
    int m837j() {
        return Build.VERSION.SDK_INT;
    }

    /* renamed from: k */
    public String m838k() {
        return this.f722e;
    }

    /* renamed from: l */
    double m839l() {
        Context m152a = C0653a.m152a();
        if (m152a == null) {
            return 0.0d;
        }
        try {
            Intent registerReceiver = m152a.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            if (registerReceiver == null) {
                return 0.0d;
            }
            int intExtra = registerReceiver.getIntExtra(AppLovinEventTypes.USER_COMPLETED_LEVEL, -1);
            int intExtra2 = registerReceiver.getIntExtra("scale", -1);
            if (intExtra < 0 || intExtra2 < 0) {
                return 0.0d;
            }
            return intExtra / intExtra2;
        } catch (RuntimeException unused) {
            return 0.0d;
        }
    }

    /* renamed from: m */
    String m840m() {
        Context m152a = C0653a.m152a();
        if (m152a == null) {
            return "";
        }
        TelephonyManager telephonyManager = (TelephonyManager) m152a.getSystemService("phone");
        String networkOperatorName = telephonyManager != null ? telephonyManager.getNetworkOperatorName() : "";
        return networkOperatorName.length() == 0 ? "unknown" : networkOperatorName;
    }

    /* renamed from: n */
    boolean m841n() {
        return Build.VERSION.SDK_INT < 23 || NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted();
    }

    /* renamed from: o */
    String m842o() {
        return this.f724g;
    }

    /* renamed from: p */
    String m843p() {
        return Locale.getDefault().getCountry();
    }

    /* renamed from: q */
    int m844q() {
        TimeZone timeZone = TimeZone.getDefault();
        if (timeZone.inDaylightTime(new Date())) {
            return timeZone.getDSTSavings() / 60000;
        }
        return 0;
    }

    /* renamed from: r */
    boolean m845r() {
        int i2;
        Context m152a = C0653a.m152a();
        return m152a != null && Build.VERSION.SDK_INT >= 29 && (i2 = m152a.getResources().getConfiguration().uiMode & 48) != 16 && i2 == 32;
    }

    /* renamed from: s */
    float m846s() {
        Context m152a = C0653a.m152a();
        if (m152a == null) {
            return 0.0f;
        }
        return m152a.getResources().getDisplayMetrics().density;
    }

    /* renamed from: t */
    C0670f1 m847t() {
        if (!m811N()) {
            try {
                return C0711z0.m1063b(C0660c0.m314a(m831d(), m815a(2000L).call()));
            } catch (Exception unused) {
            }
        }
        return C0711z0.m1063b(C0660c0.m314a(m831d(), m821b()));
    }

    /* renamed from: u */
    String m848u() {
        return m813P() ? "tablet" : "phone";
    }

    /* renamed from: v */
    int m849v() {
        Context m152a = C0653a.m152a();
        if (m152a != null) {
            return m152a.getResources().getConfiguration().densityDpi;
        }
        return 0;
    }

    /* renamed from: w */
    Rect m850w() {
        Rect rect = new Rect();
        Context m152a = C0653a.m152a();
        if (m152a == null) {
            return rect;
        }
        try {
            WindowManager windowManager = (WindowManager) m152a.getSystemService("window");
            if (windowManager == null) {
                return rect;
            }
            DisplayMetrics displayMetrics = new DisplayMetrics();
            windowManager.getDefaultDisplay().getMetrics(displayMetrics);
            return new Rect(0, 0, displayMetrics.widthPixels, displayMetrics.heightPixels);
        } catch (RuntimeException unused) {
            return rect;
        }
    }

    /* renamed from: x */
    Rect m851x() {
        Rect rect;
        Rect rect2 = new Rect();
        Context m152a = C0653a.m152a();
        if (m152a == null) {
            return rect2;
        }
        try {
            WindowManager windowManager = (WindowManager) m152a.getSystemService("window");
            if (windowManager == null) {
                return rect2;
            }
            if (Build.VERSION.SDK_INT < 30) {
                DisplayMetrics displayMetrics = new DisplayMetrics();
                DisplayMetrics displayMetrics2 = new DisplayMetrics();
                Display defaultDisplay = windowManager.getDefaultDisplay();
                defaultDisplay.getMetrics(displayMetrics);
                defaultDisplay.getRealMetrics(displayMetrics2);
                int m1083f = C0711z0.m1083f(m152a);
                int m1060b = C0711z0.m1060b(m152a);
                int i2 = displayMetrics2.heightPixels - displayMetrics.heightPixels;
                if (i2 <= 0) {
                    rect = new Rect(0, 0, displayMetrics.widthPixels, displayMetrics.heightPixels - m1083f);
                } else {
                    if (m1060b > 0 && (i2 > m1083f || m1060b <= m1083f)) {
                        return new Rect(0, 0, displayMetrics.widthPixels, displayMetrics2.heightPixels - (m1060b + m1083f));
                    }
                    rect = new Rect(0, 0, displayMetrics.widthPixels, displayMetrics2.heightPixels - m1083f);
                }
            } else {
                WindowMetrics currentWindowMetrics = windowManager.getCurrentWindowMetrics();
                try {
                    Point point = new Point();
                    Point point2 = new Point();
                    m152a.getDisplay().getCurrentSizeRange(point, point2);
                    Point point3 = (currentWindowMetrics.getBounds().width() > currentWindowMetrics.getBounds().height() ? (char) 2 : (char) 1) == 2 ? new Point(point2.x, point.y) : new Point(point.x, point2.y);
                    return new Rect(0, 0, point3.x, point3.y);
                } catch (UnsupportedOperationException unused) {
                    Insets insetsIgnoringVisibility = currentWindowMetrics.getWindowInsets().getInsetsIgnoringVisibility(WindowInsets.Type.navigationBars() | WindowInsets.Type.displayCutout() | WindowInsets.Type.statusBars());
                    rect = new Rect(0, 0, currentWindowMetrics.getBounds().width() - (insetsIgnoringVisibility.right + insetsIgnoringVisibility.left), currentWindowMetrics.getBounds().height() - (insetsIgnoringVisibility.top + insetsIgnoringVisibility.bottom));
                }
            }
            return rect;
        } catch (RuntimeException unused2) {
            return rect2;
        }
    }

    /* renamed from: y */
    String m852y() {
        return Locale.getDefault().getLanguage();
    }

    /* renamed from: z */
    C0670f1 m853z() {
        return this.f723f;
    }

    /* renamed from: a */
    void m818a(C0670f1 c0670f1) {
        this.f723f = c0670f1;
    }

    /* renamed from: b */
    public void m825b(String str) {
        this.f722e = str;
    }

    /* renamed from: c */
    void m829c(String str) {
        this.f724g = str;
    }

    /* renamed from: a */
    void m819a(String str) {
        this.f720c = str;
    }

    /* renamed from: b */
    void m826b(boolean z) {
        this.f719b.m443a(z);
    }

    /* renamed from: a */
    void m820a(boolean z) {
        this.f718a.m443a(z);
    }

    /* renamed from: b */
    C0670f1 m821b() {
        C0670f1 m323b = C0660c0.m323b();
        String m833f = m833f();
        C0660c0.m320a(m323b, "advertiser_id", m833f);
        C0660c0.m329b(m323b, "limit_tracking", m798A());
        if (m833f == null || m833f.isEmpty()) {
            C0660c0.m320a(m323b, "android_id_sha1", C0711z0.m1068b(m836i()));
        }
        return m323b;
    }

    /* renamed from: c */
    C0670f1 m828c(long j2) {
        if (j2 <= 0) {
            return C0660c0.m314a(m831d(), m821b(), m827c());
        }
        ArrayList arrayList = new ArrayList(Collections.singletonList(m831d()));
        C0693q0 c0693q0 = new C0693q0();
        if (m811N()) {
            arrayList.add(m821b());
        } else {
            c0693q0.m858a(m815a(j2));
        }
        if (m812O()) {
            arrayList.add(m827c());
        } else {
            c0693q0.m858a(m822b(j2));
        }
        if (!c0693q0.m859b()) {
            arrayList.addAll(c0693q0.m856a());
        }
        return C0660c0.m314a((C0670f1[]) arrayList.toArray(new C0670f1[0]));
    }

    /* renamed from: a */
    String m814a() {
        return System.getProperty("os.arch").toLowerCase(Locale.ENGLISH);
    }

    /* renamed from: a */
    Callable<C0670f1> m815a(long j2) {
        return new b(j2);
    }

    /* renamed from: a */
    void m816a(Context context) {
        m817a(context, null);
    }

    /* renamed from: a */
    void m817a(Context context, InterfaceC0708y<String> interfaceC0708y) {
        if (context != null) {
            if (m833f().isEmpty()) {
                m820a(false);
            }
            if (C0711z0.m1055a(new c(context, interfaceC0708y))) {
                return;
            }
            new C0666e0.a().m427a("Executing Query Advertising ID failed.").m428a(C0666e0.f464i);
            if (interfaceC0708y != null) {
                interfaceC0708y.mo677a(new Throwable("Query Advertising ID failed on execute."));
            }
        } else if (interfaceC0708y != null) {
            interfaceC0708y.mo677a(new Throwable("Context cannot be null."));
        }
        m820a(true);
    }

    /* renamed from: b */
    Callable<C0670f1> m822b(long j2) {
        return new d(j2);
    }

    /* renamed from: b */
    void m823b(Context context) {
        m824b(context, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0078  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    void m824b(android.content.Context r3, com.adcolony.sdk.InterfaceC0708y<java.lang.String> r4) {
        /*
            r2 = this;
            if (r3 != 0) goto Lf
            if (r4 == 0) goto L80
            java.lang.Throwable r3 = new java.lang.Throwable
            java.lang.String r0 = "Context cannot be null."
            r3.<init>(r0)
            r4.mo677a(r3)
            goto L80
        Lf:
            java.lang.String r0 = r2.m838k()
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L23
            if (r4 == 0) goto L80
            java.lang.String r3 = r2.m838k()
            r4.mo676a(r3)
            goto L80
        L23:
            r0 = 0
            r2.m826b(r0)
            android.content.Context r3 = r3.getApplicationContext()     // Catch: java.lang.Exception -> L3c java.lang.Throwable -> L56
            com.google.android.gms.appset.AppSetIdClient r3 = com.google.android.gms.appset.AppSet.getClient(r3)     // Catch: java.lang.Exception -> L3c java.lang.Throwable -> L56
            com.google.android.gms.tasks.Task r3 = r3.getAppSetIdInfo()     // Catch: java.lang.Exception -> L3c java.lang.Throwable -> L56
            com.adcolony.sdk.q$e r0 = new com.adcolony.sdk.q$e     // Catch: java.lang.Exception -> L3c java.lang.Throwable -> L56
            r0.<init>(r4)     // Catch: java.lang.Exception -> L3c java.lang.Throwable -> L56
            r3.addOnCompleteListener(r0)     // Catch: java.lang.Exception -> L3c java.lang.Throwable -> L56
            return
        L3c:
            r3 = move-exception
            com.adcolony.sdk.e0$a r0 = new com.adcolony.sdk.e0$a
            r0.<init>()
            java.lang.String r1 = "Query App Set ID failed with: "
            com.adcolony.sdk.e0$a r0 = r0.m427a(r1)
            java.lang.String r3 = android.util.Log.getStackTraceString(r3)
            com.adcolony.sdk.e0$a r3 = r0.m427a(r3)
            com.adcolony.sdk.e0 r0 = com.adcolony.sdk.C0666e0.f462g
            r3.m428a(r0)
            goto L66
        L56:
            com.adcolony.sdk.e0$a r3 = new com.adcolony.sdk.e0$a
            r3.<init>()
            java.lang.String r0 = "Google Play Services App Set dependency is missing."
            com.adcolony.sdk.e0$a r3 = r3.m427a(r0)
            com.adcolony.sdk.e0 r0 = com.adcolony.sdk.C0666e0.f461f
            r3.m428a(r0)
        L66:
            com.adcolony.sdk.e0$a r3 = new com.adcolony.sdk.e0$a
            r3.<init>()
            java.lang.String r0 = "App Set ID is not available."
            com.adcolony.sdk.e0$a r3 = r3.m427a(r0)
            com.adcolony.sdk.e0 r1 = com.adcolony.sdk.C0666e0.f461f
            r3.m428a(r1)
            if (r4 == 0) goto L80
            java.lang.Throwable r3 = new java.lang.Throwable
            r3.<init>(r0)
            r4.mo677a(r3)
        L80:
            r3 = 1
            r2.m826b(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adcolony.sdk.C0692q.m824b(android.content.Context, com.adcolony.sdk.y):void");
    }

    /* renamed from: c */
    C0670f1 m827c() {
        C0670f1 m323b = C0660c0.m323b();
        C0660c0.m320a(m323b, "app_set_id", m838k());
        return m323b;
    }
}
