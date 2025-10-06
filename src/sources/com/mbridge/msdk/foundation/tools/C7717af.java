package com.mbridge.msdk.foundation.tools;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.WindowManager;
import android.webkit.WebView;
import android.widget.ImageView;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.amazon.device.ads.DtbConstants;
import com.ironsource.network.C7167b;
import com.ironsource.sdk.constants.C7198a;
import com.ironsource.sdk.constants.C7199b;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.C7593f;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p335c.C7532b;
import com.mbridge.msdk.foundation.p335c.InterfaceC7530a;
import com.mbridge.msdk.foundation.p337db.C7546h;
import com.mbridge.msdk.foundation.p337db.C7548j;
import com.mbridge.msdk.foundation.p337db.C7549k;
import com.mbridge.msdk.foundation.same.net.p351g.C7658d;
import com.mbridge.msdk.foundation.tools.C7742q;
import com.mbridge.msdk.p312c.C7353e;
import com.mbridge.msdk.p312c.C7354f;
import java.lang.reflect.InvocationTargetException;
import java.net.URLEncoder;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: SameTool.java */
/* renamed from: com.mbridge.msdk.foundation.tools.af */
/* loaded from: classes3.dex */
public final class C7717af extends C7735j {

    /* renamed from: q */
    private static Map<String, String> f21108q;

    /* renamed from: r */
    private static Map<String, String> f21109r;

    /* renamed from: a */
    private static char[] f21092a = {'A', 'p', 'p', 'l', 'i', 'c', 'a', 't', 'i', 'o', 'n', 'I', 'n', 'f', 'o'};

    /* renamed from: b */
    private static char[] f21093b = {'.', 'X'};

    /* renamed from: c */
    private static int f21094c = 0;

    /* renamed from: d */
    private static int f21095d = 1;

    /* renamed from: e */
    private static int f21096e = 2;

    /* renamed from: f */
    private static int f21097f = 3;

    /* renamed from: g */
    private static int f21098g = 0;

    /* renamed from: h */
    private static int f21099h = 7;

    /* renamed from: i */
    private static int f21100i = 14;

    /* renamed from: j */
    private static int f21101j = 19;

    /* renamed from: k */
    private static int f21102k = 16;

    /* renamed from: l */
    private static int f21103l = 26;

    /* renamed from: m */
    private static String f21104m = "[一-龥]";

    /* renamed from: n */
    private static Pattern f21105n = Pattern.compile("[一-龥]");

    /* renamed from: o */
    private static int f21106o = 1;

    /* renamed from: p */
    private static boolean f21107p = true;

    /* renamed from: s */
    private static volatile Boolean f21110s = null;

    /* renamed from: b */
    public static int m26266b(int i2) {
        if ((i2 > 100 && i2 < 199) || i2 == 2) {
            return 1;
        }
        if ((i2 <= 200 || i2 >= 299) && i2 != 4) {
            return (i2 <= 500 || i2 >= 599) ? -1 : 5;
        }
        return 2;
    }

    /* renamed from: a */
    public static <T extends String> boolean m26263a(T t) {
        return t == null || t.length() == 0;
    }

    /* renamed from: b */
    public static <T extends String> boolean m26275b(T t) {
        return t != null && t.length() > 0;
    }

    /* renamed from: b */
    public static boolean m26273b(Context context) {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo != null) {
                return C7167b.f17126b.equals(activeNetworkInfo.getTypeName().toLowerCase(Locale.US));
            }
            return false;
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    /* renamed from: c */
    public static boolean m26281c(Context context) {
        try {
            return ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo() != null;
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    /* renamed from: d */
    public static boolean m26286d(Context context) {
        if (context == null) {
            return false;
        }
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo != null) {
                return activeNetworkInfo.isConnected();
            }
            return false;
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                C7712aa.m26196b("SameTools", "isNetworkAvailable", e2);
            }
            return false;
        }
    }

    /* renamed from: a */
    public static boolean m26262a(CampaignEx campaignEx) {
        if (campaignEx != null) {
            return !TextUtils.isEmpty(campaignEx.getDeepLinkURL());
        }
        return false;
    }

    /* renamed from: e */
    public static float m26287e(Context context) {
        if (context == null) {
            return 2.5f;
        }
        try {
            float f2 = context.getResources().getDisplayMetrics().density;
            if (f2 == 0.0f) {
                return 2.5f;
            }
            return f2;
        } catch (Exception e2) {
            e2.printStackTrace();
            return 2.5f;
        }
    }

    /* renamed from: a */
    public static int m26244a(Context context, float f2) {
        float f3 = 2.5f;
        if (context != null) {
            try {
                float f4 = context.getResources().getDisplayMetrics().density;
                if (f4 != 0.0f) {
                    f3 = f4;
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return (int) ((f2 / f3) + 0.5f);
    }

    /* renamed from: b */
    public static int m26267b(Context context, float f2) {
        Resources resources;
        if (context == null || (resources = context.getResources()) == null) {
            return 0;
        }
        return (int) ((f2 * resources.getDisplayMetrics().density) + 0.5f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x001f, code lost:
    
        r2.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x002a, code lost:
    
        if (r2 == null) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001d, code lost:
    
        if (r2 != null) goto L25;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static long m26246a(java.io.File r4) throws java.lang.Exception {
        /*
            r0 = 0
            r2 = 0
            boolean r3 = r4.exists()     // Catch: java.lang.Throwable -> L23 java.lang.Exception -> L2a
            if (r3 == 0) goto L1a
            java.io.FileInputStream r3 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L23 java.lang.Exception -> L2a
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L23 java.lang.Exception -> L2a
            int r4 = r3.available()     // Catch: java.lang.Throwable -> L15 java.lang.Exception -> L18
            long r0 = (long) r4
            r2 = r3
            goto L1d
        L15:
            r4 = move-exception
            r2 = r3
            goto L24
        L18:
            r2 = r3
            goto L2a
        L1a:
            r4.createNewFile()     // Catch: java.lang.Throwable -> L23 java.lang.Exception -> L2a
        L1d:
            if (r2 == 0) goto L2d
        L1f:
            r2.close()     // Catch: java.lang.Exception -> L2d
            goto L2d
        L23:
            r4 = move-exception
        L24:
            if (r2 == 0) goto L29
            r2.close()     // Catch: java.lang.Exception -> L29
        L29:
            throw r4
        L2a:
            if (r2 == 0) goto L2d
            goto L1f
        L2d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.tools.C7717af.m26246a(java.io.File):long");
    }

    /* renamed from: f */
    public static int m26291f(Context context) {
        try {
            Class<?> cls = Class.forName("com.android.internal.R$dimen");
            return context.getResources().getDimensionPixelSize(Integer.parseInt(cls.getField("status_bar_height").get(cls.newInstance()).toString()));
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0;
        }
    }

    /* renamed from: g */
    public static float m26293g(Context context) {
        return context.getResources().getDisplayMetrics().widthPixels;
    }

    /* renamed from: a */
    public static int m26243a() {
        int i2 = f21106o;
        f21106o = i2 + 1;
        return i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004c A[Catch: Exception -> 0x005f, LOOP:0: B:18:0x004a->B:19:0x004c, LOOP_END, TryCatch #0 {Exception -> 0x005f, blocks: (B:3:0x0002, B:5:0x0014, B:6:0x001c, B:8:0x0023, B:10:0x002a, B:12:0x0040, B:16:0x0046, B:19:0x004c, B:22:0x0054, B:24:0x005a), top: B:2:0x0002 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String m26248a(int r6) {
        /*
            java.lang.String r0 = ""
            com.mbridge.msdk.c.f r1 = com.mbridge.msdk.p312c.C7354f.m24384a()     // Catch: java.lang.Exception -> L5f
            com.mbridge.msdk.foundation.controller.b r2 = com.mbridge.msdk.foundation.controller.C7535b.m25216d()     // Catch: java.lang.Exception -> L5f
            java.lang.String r2 = r2.m25239h()     // Catch: java.lang.Exception -> L5f
            com.mbridge.msdk.c.e r1 = r1.m24393b(r2)     // Catch: java.lang.Exception -> L5f
            if (r1 != 0) goto L1c
            com.mbridge.msdk.c.f r1 = com.mbridge.msdk.p312c.C7354f.m24384a()     // Catch: java.lang.Exception -> L5f
            com.mbridge.msdk.c.e r1 = r1.m24392b()     // Catch: java.lang.Exception -> L5f
        L1c:
            org.json.JSONArray r2 = new org.json.JSONArray     // Catch: java.lang.Exception -> L5f
            r2.<init>()     // Catch: java.lang.Exception -> L5f
            if (r1 == 0) goto L54
            int r1 = r1.m24264X()     // Catch: java.lang.Exception -> L5f
            r3 = 1
            if (r1 != r3) goto L54
            com.mbridge.msdk.foundation.controller.b r1 = com.mbridge.msdk.foundation.controller.C7535b.m25216d()     // Catch: java.lang.Exception -> L5f
            android.content.Context r1 = r1.m25238g()     // Catch: java.lang.Exception -> L5f
            com.mbridge.msdk.foundation.db.h r1 = com.mbridge.msdk.foundation.p337db.C7546h.m25341a(r1)     // Catch: java.lang.Exception -> L5f
            com.mbridge.msdk.foundation.db.k r1 = com.mbridge.msdk.foundation.p337db.C7549k.m25353a(r1)     // Catch: java.lang.Exception -> L5f
            long[] r1 = r1.m25357a()     // Catch: java.lang.Exception -> L5f
            if (r1 == 0) goto L54
            int r3 = r1.length     // Catch: java.lang.Exception -> L5f
            if (r3 <= r6) goto L49
            if (r6 != 0) goto L46
            goto L49
        L46:
            int r6 = r3 - r6
            goto L4a
        L49:
            r6 = 0
        L4a:
            if (r6 >= r3) goto L54
            r4 = r1[r6]     // Catch: java.lang.Exception -> L5f
            r2.put(r4)     // Catch: java.lang.Exception -> L5f
            int r6 = r6 + 1
            goto L4a
        L54:
            int r6 = r2.length()     // Catch: java.lang.Exception -> L5f
            if (r6 <= 0) goto L63
            java.lang.String r0 = m26253a(r2)     // Catch: java.lang.Exception -> L5f
            goto L63
        L5f:
            r6 = move-exception
            r6.printStackTrace()
        L63:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.tools.C7717af.m26248a(int):java.lang.String");
    }

    /* renamed from: a */
    public static String m26253a(JSONArray jSONArray) {
        if (jSONArray == null) {
            return "";
        }
        C7353e m24393b = C7354f.m24384a().m24393b(C7535b.m25216d().m25239h());
        if (m24393b == null) {
            m24393b = C7354f.m24384a().m24392b();
        }
        int m24256P = m24393b.m24256P();
        if (jSONArray.length() > m24256P) {
            JSONArray jSONArray2 = new JSONArray();
            for (int i2 = 0; i2 < m24256P; i2++) {
                try {
                    jSONArray2.put(jSONArray.get(i2));
                } catch (JSONException e2) {
                    e2.printStackTrace();
                }
            }
            return jSONArray2.toString();
        }
        return jSONArray.toString();
    }

    /* renamed from: a */
    public static boolean m26264a(String str, Context context) {
        try {
            return context.getPackageManager().checkPermission(str, context.getPackageName()) == 0;
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: b */
    public static boolean m26274b(CampaignEx campaignEx) {
        if (campaignEx != null) {
            try {
                return campaignEx.getRetarget_offer() == 1;
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return false;
    }

    /* renamed from: c */
    public static double m26277c(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return 0.0d;
            }
            return Double.parseDouble(str);
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0.0d;
        }
    }

    /* renamed from: a */
    public static int m26245a(Object obj) {
        if (obj == null) {
            return 0;
        }
        try {
            if (obj instanceof String) {
                return Integer.parseInt((String) obj);
            }
            return 0;
        } catch (Throwable th) {
            C7712aa.m26196b("SameTools", th.getMessage(), th);
            return 0;
        }
    }

    /* renamed from: a */
    public static double m26242a(Double d2) {
        try {
            String format = new DecimalFormat("0.00", DecimalFormatSymbols.getInstance(Locale.US)).format(d2);
            if (C7722ak.m26318b(format)) {
                return Double.parseDouble(format);
            }
            return 0.0d;
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0.0d;
        }
    }

    /* renamed from: n */
    private static DisplayMetrics m26311n(Context context) {
        if (context == null) {
            return null;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        try {
            ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getRealMetrics(displayMetrics);
            return displayMetrics;
        } catch (Throwable th) {
            th.printStackTrace();
            return context.getResources().getDisplayMetrics();
        }
    }

    /* renamed from: h */
    public static int m26296h(Context context) {
        if (context == null) {
            return 0;
        }
        try {
            return m26311n(context).heightPixels;
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0;
        }
    }

    /* renamed from: i */
    public static int m26299i(Context context) {
        if (context == null) {
            return 0;
        }
        try {
            return m26311n(context).widthPixels;
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0;
        }
    }

    /* renamed from: j */
    public static int m26302j(Context context) {
        if (context == null) {
            return 0;
        }
        try {
            return context.getResources().getDisplayMetrics().widthPixels;
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0;
        }
    }

    /* renamed from: k */
    public static int m26304k(Context context) {
        if (context == null) {
            return 0;
        }
        try {
            return context.getResources().getDisplayMetrics().heightPixels;
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0;
        }
    }

    /* renamed from: a */
    public static void m26257a(View view) {
        if (view == null) {
            return;
        }
        try {
            view.setSystemUiVisibility(4102);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* renamed from: l */
    public static int m26306l(Context context) {
        if (context != null) {
            return 0;
        }
        try {
            if (context.getResources().getIdentifier("config_showNavigationBar", "bool", DtbConstants.NATIVE_OS_NAME) != 0) {
                return context.getResources().getDimensionPixelSize(context.getResources().getIdentifier("navigation_bar_height", "dimen", DtbConstants.NATIVE_OS_NAME));
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return 0;
    }

    /* renamed from: a */
    public static void m26258a(ImageView imageView) {
        if (imageView == null) {
            return;
        }
        try {
            imageView.setImageResource(0);
            imageView.setImageDrawable(null);
            imageView.setImageURI(null);
            imageView.setImageBitmap(null);
        } catch (Throwable th) {
            if (MBridgeConstans.DEBUG) {
                th.printStackTrace();
            }
        }
    }

    /* renamed from: b */
    public static List<String> m26271b(JSONArray jSONArray) {
        if (jSONArray == null) {
            return null;
        }
        try {
            if (jSONArray.length() <= 0) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                String optString = jSONArray.optString(i2);
                if (C7722ak.m26318b(optString)) {
                    arrayList.add(optString);
                }
            }
            return arrayList;
        } catch (Throwable th) {
            C7712aa.m26196b("SameTools", th.getMessage(), th);
            return null;
        }
    }

    /* renamed from: d */
    public static String m26284d(String str) {
        try {
            return C7722ak.m26318b(str) ? URLEncoder.encode(str, C7199b.f17716L) : "";
        } catch (Throwable th) {
            C7712aa.m26196b("SameTools", th.getMessage(), th);
            return "";
        }
    }

    /* renamed from: b */
    public static boolean m26272b() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    /* renamed from: c */
    public static String m26279c() {
        String str;
        try {
            str = UUID.randomUUID().toString() + System.currentTimeMillis();
        } catch (Throwable th) {
            th.printStackTrace();
            str = "";
        }
        if (!C7722ak.m26317a(str)) {
            return str;
        }
        return System.currentTimeMillis() + "";
    }

    /* renamed from: m */
    public static int m26308m(Context context) {
        PackageInfo packageInfo;
        if (context == null) {
            return 0;
        }
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                packageInfo = WebView.getCurrentWebViewPackage();
            } else {
                packageInfo = context.getPackageManager().getPackageInfo("com.google.android.webview", 1);
            }
            C7353e m24393b = C7354f.m24384a().m24393b(C7535b.m25216d().m25239h());
            if (m24393b == null) {
                m24393b = C7354f.m24384a().m24392b();
            }
            if (packageInfo == null || TextUtils.isEmpty(packageInfo.versionName) || !packageInfo.versionName.equals("77.0.3865.92")) {
                return m24393b.m24277aF();
            }
            return 5;
        } catch (Exception unused) {
            return 0;
        }
    }

    /* renamed from: a */
    public static JSONArray m26255a(Context context, String str) {
        JSONArray jSONArray = new JSONArray();
        try {
            C7353e m24393b = C7354f.m24384a().m24393b(C7535b.m25216d().m25239h());
            if (m24393b == null) {
                m24393b = C7354f.m24384a().m24392b();
            }
            if (m24393b != null && m24393b.m24264X() == 1) {
                C7712aa.m26195b("SameTools", "fqci cfc:" + m24393b.m24264X());
                long[] m25357a = C7549k.m25353a(C7546h.m25341a(context)).m25357a();
                if (m25357a != null) {
                    for (long j2 : m25357a) {
                        C7712aa.m26195b("SameTools", "cfc campaignIds:" + m25357a);
                        jSONArray.put(j2);
                    }
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return jSONArray;
    }

    /* renamed from: b */
    public static String m26269b(Context context, String str) {
        String str2;
        str2 = "";
        try {
            JSONArray m26255a = m26255a(context, str);
            str2 = m26255a.length() > 0 ? m26253a(m26255a) : "";
            C7712aa.m26195b("SameTools", "get excludes:" + str2);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return str2;
    }

    /* renamed from: a */
    public static void m26260a(String str, CampaignEx campaignEx, int i2) {
        if (TextUtils.isEmpty(str) || campaignEx == null || C7535b.m25216d().m25238g() == null) {
            return;
        }
        C7548j m25349a = C7548j.m25349a(C7546h.m25341a(C7535b.m25216d().m25238g()));
        C7593f c7593f = new C7593f();
        c7593f.m25476a(System.currentTimeMillis());
        c7593f.m25479b(str);
        c7593f.m25477a(campaignEx.getId());
        c7593f.m25475a(i2);
        m25349a.m25351a(c7593f);
    }

    /* renamed from: c */
    public static synchronized boolean m26282c(Context context, String str) {
        boolean z;
        synchronized (C7717af.class) {
            z = false;
            if (context != null) {
                if (!TextUtils.isEmpty(str)) {
                    try {
                        if (m26268b(str, context) != null) {
                            z = true;
                        }
                    } catch (Exception unused) {
                    }
                }
            }
        }
        return z;
    }

    /* renamed from: d */
    public static boolean m26285d() {
        if (TextUtils.isEmpty(C7535b.m25216d().m25240i())) {
            return false;
        }
        try {
            Class.forName("com.tencent.mm.opensdk.openapi.WXAPIFactory");
            Class.forName("com.tencent.mm.opensdk.modelbiz.WXLaunchMiniProgram");
            return true;
        } catch (ClassNotFoundException e2) {
            C7712aa.m26198d("SameTools", e2.getMessage());
            return false;
        }
    }

    /* renamed from: e */
    public static Object m26289e(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return Class.forName("com.tencent.mm.opensdk.openapi.WXAPIFactory").getMethod("createWXAPI", Context.class, String.class).invoke(null, C7535b.m25216d().m25238g(), str);
        } catch (ClassNotFoundException e2) {
            C7712aa.m26198d("SameTools", e2.getMessage());
            return null;
        } catch (IllegalAccessException e3) {
            C7712aa.m26198d("SameTools", e3.getMessage());
            return null;
        } catch (NoSuchMethodException e4) {
            C7712aa.m26198d("SameTools", e4.getMessage());
            return null;
        } catch (InvocationTargetException e5) {
            C7712aa.m26198d("SameTools", e5.getMessage());
            return null;
        }
    }

    /* renamed from: e */
    public static int m26288e() {
        try {
            return ((Integer) Class.forName("com.tencent.mm.opensdk.constants.Build").getField("SDK_INT").get(null)).intValue();
        } catch (Throwable th) {
            C7712aa.m26198d("SameTools", th.getMessage());
            return 0;
        }
    }

    /* renamed from: f */
    public static int m26292f(String str) {
        try {
            return ((Integer) Class.forName("com.tencent.mm.opensdk.openapi.IWXAPI").getMethod("getWXAppSupportAPI", new Class[0]).invoke(C7748w.m26423b(str), new Object[0])).intValue();
        } catch (Throwable th) {
            C7712aa.m26198d("SameTools", th.getMessage());
            return 0;
        }
    }

    /* renamed from: b */
    private static Object m26268b(String str, Context context) {
        try {
            return Class.forName(String.valueOf(m26283c(f21094c))).getMethod(String.valueOf(m26283c(f21096e)), String.class, Integer.TYPE).invoke(Class.forName(String.valueOf(m26283c(f21095d))).getMethod(String.valueOf(m26283c(f21097f)), new Class[0]).invoke(context, new Object[0]), str, 8192);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: c */
    private static final char[] m26283c(int i2) {
        StringBuilder sb;
        if (i2 == 0) {
            sb = new StringBuilder();
            sb.append(String.valueOf(Arrays.copyOf(C7716ae.f21090b, f21099h)));
            sb.append(f21093b[f21098g]);
            sb.append(String.valueOf(Arrays.copyOfRange(C7716ae.f21090b, f21099h, f21100i)));
            sb.append(f21093b[f21098g]);
            sb.append(String.valueOf(Arrays.copyOfRange(C7716ae.f21090b, f21100i, f21102k)));
            sb.append(f21093b[f21098g]);
            sb.append(String.valueOf(C7715ad.f21083c));
        } else if (i2 == 1) {
            sb = new StringBuilder();
            sb.append(String.valueOf(Arrays.copyOf(C7716ae.f21090b, f21099h)));
            sb.append(f21093b[f21098g]);
            sb.append(String.valueOf(Arrays.copyOfRange(C7716ae.f21090b, f21099h, f21100i)));
            sb.append(f21093b[f21098g]);
            sb.append(String.valueOf(Arrays.copyOfRange(C7716ae.f21090b, f21101j, f21103l)));
        } else if (i2 == 2) {
            sb = new StringBuilder();
            sb.append(String.valueOf(Arrays.copyOfRange(C7716ae.f21090b, f21102k, f21101j)));
            sb.append(String.valueOf(f21092a));
        } else if (i2 != 3) {
            sb = null;
        } else {
            sb = new StringBuilder();
            sb.append(String.valueOf(Arrays.copyOfRange(C7716ae.f21090b, f21102k, f21101j)));
            sb.append(String.valueOf(C7715ad.f21083c));
        }
        return sb.toString().toCharArray();
    }

    /* renamed from: a */
    private static synchronized String m26250a(String str, Context context, String str2) {
        StringBuilder sb;
        String sb2;
        synchronized (C7717af.class) {
            try {
                Set<String> queryParameterNames = Uri.parse(str).getQueryParameterNames();
                if (queryParameterNames != null && queryParameterNames.size() > 0) {
                    sb = new StringBuilder("&rtins_type=");
                } else {
                    sb = new StringBuilder("?rtins_type=");
                }
            } catch (Exception unused) {
                sb = new StringBuilder("&rtins_type=");
            }
            try {
                if (m26268b(str2, context) != null) {
                    sb.append(1);
                } else {
                    sb.append(2);
                }
            } catch (Exception unused2) {
                sb.append(0);
            }
            sb2 = sb.toString();
        }
        return sb2;
    }

    /* renamed from: a */
    public static synchronized String m26249a(Context context, String str, String str2) {
        String sb;
        synchronized (C7717af.class) {
            StringBuilder sb2 = new StringBuilder(str2);
            try {
                sb2.append(m26250a(str2, context, str));
            } catch (Exception unused) {
            }
            sb = sb2.toString();
        }
        return sb;
    }

    /* renamed from: g */
    public static final synchronized String m26295g(String str) {
        String str2;
        int i2;
        boolean z;
        int i3;
        boolean z2;
        JSONObject jSONObject;
        Map<String, String> map;
        synchronized (C7717af.class) {
            try {
                str2 = C7535b.m25216d().m25239h() + "_" + str;
                C7353e m24393b = C7354f.m24384a().m24393b(C7535b.m25216d().m25239h());
                if (m24393b != null) {
                    z = m24393b.m24304at();
                    z2 = m24393b.m24302ar();
                    i3 = Math.max(0, m24393b.m24303as());
                } else {
                    z = true;
                    i3 = 3;
                    z2 = false;
                }
            } catch (Exception e2) {
                C7712aa.m26198d("SameTools", e2.getMessage());
            }
            if (z2 && i3 != 0) {
                if (z && (map = f21108q) != null && map.containsKey(str2)) {
                    return f21108q.get(str2);
                }
                StringBuilder sb = new StringBuilder("");
                StackTraceElement[] stackTrace = new Exception().getStackTrace();
                if (stackTrace != null && stackTrace.length > 0) {
                    List<String> m26254a = m26254a(stackTrace);
                    Collections.reverse(m26254a);
                    ArrayList arrayList = new ArrayList();
                    for (String str3 : m26254a) {
                        if (!str3.startsWith(MBridgeConstans.APPLICATION_STACK_COM_ANDROID) && !str3.startsWith(MBridgeConstans.APPLICATION_STACK_ANDROID_OS) && !str3.startsWith(MBridgeConstans.APPLICATION_STACK_ANDROID_APP) && !str3.startsWith(MBridgeConstans.APPLICATION_STACK_REFLECT_METHOD) && !str3.startsWith(MBridgeConstans.APPLICATION_STACK_ANDROID_VIEW) && !arrayList.contains(str3)) {
                            arrayList.add(str3);
                        }
                    }
                    int min = Math.min(arrayList.size(), i3);
                    if (min > 0) {
                        for (i2 = 0; i2 < min; i2++) {
                            sb.append((String) arrayList.get(i2));
                            if (i2 < min - 1) {
                                sb.append("|");
                            }
                        }
                    }
                    if (TextUtils.isEmpty(sb.toString())) {
                        jSONObject = null;
                    } else {
                        jSONObject = new JSONObject();
                        jSONObject.put("1", sb.toString());
                    }
                    if (jSONObject == null || jSONObject.length() <= 0) {
                        return "";
                    }
                    String m26189a = C7711a.m26189a(jSONObject.toString());
                    if (z && !TextUtils.isEmpty(m26189a)) {
                        if (f21108q == null) {
                            f21108q = new HashMap();
                        }
                        f21108q.put(str2, m26189a);
                    }
                    return m26189a;
                }
                return "";
            }
            return "";
        }
    }

    /* renamed from: a */
    public static synchronized void m26261a(String str, String str2) {
        synchronized (C7717af.class) {
            if (f21109r == null) {
                f21109r = new HashMap();
            }
            f21109r.put(C7535b.m25216d().m25239h() + "_" + str, str2);
        }
    }

    /* renamed from: h */
    public static synchronized String m26297h(String str) {
        synchronized (C7717af.class) {
            String str2 = C7535b.m25216d().m25239h() + "_" + str;
            Map<String, String> map = f21109r;
            if (map == null || !map.containsKey(str2)) {
                return null;
            }
            return f21109r.get(str2);
        }
    }

    /* renamed from: a */
    private static List<String> m26254a(StackTraceElement[] stackTraceElementArr) {
        ArrayList arrayList = new ArrayList();
        if (stackTraceElementArr != null && stackTraceElementArr.length > 0) {
            for (StackTraceElement stackTraceElement : stackTraceElementArr) {
                arrayList.add(stackTraceElement.getClassName());
            }
        }
        return arrayList;
    }

    /* renamed from: f */
    public static final int m26290f() {
        if (f21110s == null) {
            try {
                f21110s = C7742q.a.f21216a.m26408e();
            } catch (Exception e2) {
                C7712aa.m26198d("SameTools", e2.getMessage());
            }
        }
        if (f21110s != null) {
            return f21110s.booleanValue() ? 1 : 0;
        }
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0040 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0042  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean m26301i(java.lang.String r4) {
        /*
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            r1 = 0
            if (r0 == 0) goto L8
            return r1
        L8:
            android.net.Uri r4 = android.net.Uri.parse(r4)     // Catch: java.lang.Exception -> L47 java.lang.Throwable -> L54
            if (r4 == 0) goto L46
            java.lang.String r0 = "dyview"
            java.lang.String r0 = r4.getQueryParameter(r0)     // Catch: java.lang.Exception -> L47 java.lang.Throwable -> L54
            boolean r2 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Exception -> L47 java.lang.Throwable -> L54
            if (r2 == 0) goto L20
            java.lang.String r0 = "view"
            java.lang.String r0 = r4.getQueryParameter(r0)     // Catch: java.lang.Exception -> L47 java.lang.Throwable -> L54
        L20:
            boolean r2 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Exception -> L47 java.lang.Throwable -> L54
            r3 = 1
            if (r2 != 0) goto L33
            int r0 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.Exception -> L2c java.lang.Throwable -> L54
            goto L2d
        L2c:
            r0 = -1
        L2d:
            int r0 = r0 % 2
            if (r0 != 0) goto L33
            r0 = 1
            goto L34
        L33:
            r0 = 0
        L34:
            java.lang.String r2 = "natmp"
            java.lang.String r4 = r4.getQueryParameter(r2)     // Catch: java.lang.Exception -> L44 java.lang.Throwable -> L53
            boolean r4 = android.text.TextUtils.isEmpty(r4)     // Catch: java.lang.Exception -> L44 java.lang.Throwable -> L53
            if (r4 != 0) goto L42
            r1 = 1
            goto L46
        L42:
            r1 = r0
            goto L46
        L44:
            r4 = move-exception
            goto L49
        L46:
            return r1
        L47:
            r4 = move-exception
            r0 = 0
        L49:
            java.lang.String r2 = "SameTools"
            java.lang.String r4 = r4.getMessage()     // Catch: java.lang.Throwable -> L53
            com.mbridge.msdk.foundation.tools.C7712aa.m26198d(r2, r4)     // Catch: java.lang.Throwable -> L53
            return r1
        L53:
            r1 = r0
        L54:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.tools.C7717af.m26301i(java.lang.String):boolean");
    }

    /* renamed from: b */
    public static boolean m26276b(String str, String str2) {
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
            try {
                try {
                    Uri parse = Uri.parse(str2);
                    if (parse != null) {
                        return !TextUtils.isEmpty(parse.getQueryParameter(str));
                    }
                    return false;
                } catch (Exception e2) {
                    C7712aa.m26198d("SameTools", e2.getMessage());
                }
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    /* renamed from: j */
    public static boolean m26303j(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            Uri parse = Uri.parse(str);
            if (parse == null) {
                return false;
            }
            String queryParameter = parse.getQueryParameter(MBridgeConstans.ENDCARD_URL_IS_PLAYABLE);
            if (TextUtils.isEmpty(queryParameter)) {
                return false;
            }
            return queryParameter.equals("0");
        } catch (Exception e2) {
            C7712aa.m26198d("SameTools", e2.getMessage());
            return false;
        }
    }

    /* renamed from: k */
    public static boolean m26305k(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            Uri parse = Uri.parse(str);
            if (parse == null) {
                return false;
            }
            String queryParameter = parse.getQueryParameter(MBridgeConstans.DYNAMIC_VIEW_CAN_ANIM);
            if (TextUtils.isEmpty(queryParameter)) {
                return false;
            }
            return queryParameter.equals("1");
        } catch (Exception e2) {
            C7712aa.m26198d("SameTools", e2.getMessage());
            return false;
        }
    }

    /* renamed from: l */
    public static int m26307l(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        try {
            Uri parse = Uri.parse(str);
            if (parse == null) {
                return -1;
            }
            String queryParameter = parse.getQueryParameter(MBridgeConstans.DYNAMIC_VIEW_KEY_DY_VIEW);
            if (TextUtils.isEmpty(queryParameter)) {
                queryParameter = parse.getQueryParameter(MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            }
            if (TextUtils.isEmpty(queryParameter)) {
                return -1;
            }
            try {
                return Integer.parseInt(queryParameter);
            } catch (Exception unused) {
                return -1;
            }
        } catch (Exception e2) {
            C7712aa.m26198d("SameTools", e2.getMessage());
            return -1;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x004b, code lost:
    
        if ((r6 + (r4 * 1000)) >= r8) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0074, code lost:
    
        r12 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0075, code lost:
    
        if (r12 == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0077, code lost:
    
        r3 = r3.m25425c();
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x007b, code lost:
    
        if (r3 == null) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0081, code lost:
    
        if (r3.size() <= 0) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0083, code lost:
    
        r2.addAll(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0071, code lost:
    
        if ((r6 + (r4.m24257Q() * 1000)) >= r8) goto L26;
     */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String m26309m(java.lang.String r17) {
        /*
            boolean r0 = android.text.TextUtils.isEmpty(r17)
            java.lang.String r1 = ""
            if (r0 == 0) goto L9
            return r1
        L9:
            java.util.concurrent.ConcurrentHashMap r0 = com.mbridge.msdk.foundation.same.p339a.C7608d.m25659a(r17)
            if (r0 == 0) goto L9c
            int r2 = r0.size()
            if (r2 <= 0) goto L9c
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Collection r0 = r0.values()
            java.util.Iterator r0 = r0.iterator()
        L22:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L87
            java.lang.Object r3 = r0.next()
            com.mbridge.msdk.foundation.entity.b r3 = (com.mbridge.msdk.foundation.entity.C7589b) r3
            if (r3 == 0) goto L22
            long r4 = r3.m25429d()
            long r6 = r3.m25430e()
            long r8 = java.lang.System.currentTimeMillis()
            r10 = 0
            r12 = 1
            r13 = 0
            r14 = 1000(0x3e8, double:4.94E-321)
            int r16 = (r4 > r10 ? 1 : (r4 == r10 ? 0 : -1))
            if (r16 <= 0) goto L4e
            long r4 = r4 * r14
            long r6 = r6 + r4
            int r4 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r4 < 0) goto L74
            goto L75
        L4e:
            com.mbridge.msdk.c.f r4 = com.mbridge.msdk.p312c.C7354f.m24384a()
            com.mbridge.msdk.foundation.controller.b r5 = com.mbridge.msdk.foundation.controller.C7535b.m25216d()
            java.lang.String r5 = r5.m25239h()
            com.mbridge.msdk.c.e r4 = r4.m24393b(r5)
            if (r4 != 0) goto L68
            com.mbridge.msdk.c.f r4 = com.mbridge.msdk.p312c.C7354f.m24384a()
            com.mbridge.msdk.c.e r4 = r4.m24392b()
        L68:
            long r4 = r4.m24257Q()
            long r4 = r4 * r14
            long r6 = r6 + r4
            int r4 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r4 < 0) goto L74
            goto L75
        L74:
            r12 = 0
        L75:
            if (r12 == 0) goto L22
            java.util.List r3 = r3.m25425c()
            if (r3 == 0) goto L22
            int r4 = r3.size()
            if (r4 <= 0) goto L22
            r2.addAll(r3)
            goto L22
        L87:
            int r0 = r2.size()
            if (r0 <= 0) goto L9c
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>(r2)
            r2.clear()
            r2.addAll(r0)
            java.lang.String r1 = r2.toString()
        L9c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.tools.C7717af.m26309m(java.lang.String):java.lang.String");
    }

    /* renamed from: a */
    public static boolean m26265a(JSONObject jSONObject) {
        return (jSONObject == null || jSONObject.length() == 0 || jSONObject.optInt(ApsMetricsDataMap.APSMETRICS_FIELD_VERSION, -1) != -1) ? false : true;
    }

    /* renamed from: c */
    public static int m26278c(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        try {
            Uri parse = Uri.parse(str);
            if (parse != null) {
                String queryParameter = parse.getQueryParameter(str2);
                if (TextUtils.isEmpty(queryParameter)) {
                    return 0;
                }
                return (int) Math.round(Double.valueOf(String.valueOf(queryParameter)).doubleValue());
            }
        } catch (Exception e2) {
            C7712aa.m26198d("SameTools", e2.getMessage());
        }
        return 0;
    }

    /* renamed from: h */
    public static boolean m26298h() {
        NetworkInfo networkInfo;
        try {
            ConnectivityManager m26411a = C7744s.m26411a();
            if (m26411a != null && (networkInfo = m26411a.getNetworkInfo(17)) != null) {
                return networkInfo.isConnected();
            }
            return false;
        } catch (Exception e2) {
            C7712aa.m26198d("SameTools", e2.getMessage());
            return false;
        }
    }

    /* renamed from: i */
    public static boolean m26300i() {
        try {
            if (C7535b.m25216d().m25238g() == null) {
                return false;
            }
            String property = System.getProperty("http.proxyHost");
            String property2 = System.getProperty("http.proxyPort");
            if (property2 == null) {
                property2 = "-1";
            }
            int parseInt = Integer.parseInt(property2);
            C7712aa.m26192a("address = ", property + "~");
            C7712aa.m26192a("port = ", parseInt + "~");
            return (TextUtils.isEmpty(property) || parseInt == -1) ? false : true;
        } catch (Throwable th) {
            C7712aa.m26198d("SameTools", th.getMessage());
            return false;
        }
    }

    /* renamed from: a */
    public static String m26251a(String str, String str2, String str3) {
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
                HashMap hashMap = new HashMap();
                hashMap.put(str2, str3);
                return m26252a(str, hashMap);
            }
            return str;
        } catch (Exception e2) {
            C7712aa.m26198d("SameTools", e2.getMessage());
            return str;
        }
    }

    /* renamed from: a */
    private static String m26252a(String str, Map<String, String> map) {
        try {
            if (!TextUtils.isEmpty(str) && map != null) {
                StringBuilder sb = new StringBuilder(str);
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    if (entry != null && !TextUtils.isEmpty(entry.getKey()) && !TextUtils.isEmpty(entry.getValue())) {
                        String value = entry.getValue();
                        if (str.contains(entry.getKey())) {
                            if (value.equals("0")) {
                                sb = new StringBuilder(str.replaceAll("(" + entry.getKey() + "[^&]*)", ""));
                            } else {
                                sb = new StringBuilder(str.replaceAll("(" + entry.getKey() + "[^&]*)", entry.getKey() + entry.getValue()));
                            }
                        } else if (!value.equals("0")) {
                            sb.append(entry.getKey() + entry.getValue());
                        }
                    }
                }
                return sb.toString();
            }
            return str;
        } catch (Exception e2) {
            C7712aa.m26198d("SameTools", e2.getMessage());
            return str;
        }
    }

    /* renamed from: b */
    public static String m26270b(String str, String str2, String str3) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                JSONObject jSONObject2 = jSONObject.getJSONObject(C7198a.h.f17559G);
                if (jSONObject2 == null) {
                    return str;
                }
                if (jSONObject2.has(str2)) {
                    if (str3.equals("0")) {
                        jSONObject2.remove(str2);
                    } else {
                        jSONObject2.put(str2, str3);
                    }
                } else {
                    if (str3.equals("0")) {
                        return str;
                    }
                    jSONObject2.put(str2, str3);
                }
                return jSONObject.toString();
            } catch (Exception e2) {
                C7712aa.m26198d("SameTools", e2.getMessage());
            }
        }
        return str;
    }

    /* renamed from: a */
    public static final void m26256a(final int i2, final ImageView imageView, final CampaignEx campaignEx, Context context, boolean z, final InterfaceC7530a interfaceC7530a) {
        if (imageView == null || campaignEx == null) {
            return;
        }
        C7712aa.m26192a("configPrivacyButton", "configPrivacyButton");
        boolean z2 = campaignEx.getPrivacyButtonTemplateVisibility() == 0;
        C7712aa.m26192a("configPrivacyButton", "privacyButtonVisibilityGone: " + z2 + " isIgnoreCampaignPrivacyConfig: " + z);
        if (!z && z2) {
            try {
                imageView.setVisibility(8);
                return;
            } catch (Exception e2) {
                C7712aa.m26198d("SameTools", e2.getMessage());
                return;
            }
        }
        if (TextUtils.isEmpty(m26280c(campaignEx))) {
            try {
                imageView.setVisibility(8);
                return;
            } catch (Exception e3) {
                C7712aa.m26198d("SameTools", e3.getMessage());
                return;
            }
        }
        try {
            imageView.setVisibility(0);
        } catch (Exception e4) {
            C7712aa.m26198d("SameTools", e4.getMessage());
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.foundation.tools.af.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                try {
                    C7717af.m26259a(campaignEx, interfaceC7530a, i2, (String) imageView.getTag());
                } catch (Exception e5) {
                    C7712aa.m26198d("SameTools", e5.getMessage());
                }
            }
        });
    }

    /* renamed from: a */
    public static void m26259a(CampaignEx campaignEx, InterfaceC7530a interfaceC7530a, int i2, String str) {
        if (campaignEx == null) {
            return;
        }
        try {
            String str2 = campaignEx.getCampaignUnitId() + "_" + i2;
            C7532b.m25161a().m25180c(str2);
            C7532b.m25161a().m25173a(str2, campaignEx);
            C7532b.m25161a().m25172a(str2, interfaceC7530a);
            C7532b.m25161a().m25178b(str2, i2);
            C7532b.m25161a().m25175a(str2, str);
            C7532b.m25161a().m25165a(str2).m25142a();
        } catch (Throwable th) {
            C7712aa.m26196b("SameTools", "feedback error", th);
        }
    }

    /* renamed from: c */
    public static String m26280c(CampaignEx campaignEx) {
        C7353e m24393b;
        CampaignEx.C7585a adchoice;
        String str = "";
        if (campaignEx != null) {
            try {
                str = campaignEx.getPrivacyUrl();
            } catch (Exception e2) {
                C7712aa.m26198d("SameTools", e2.getMessage());
                return "";
            }
        }
        if (TextUtils.isEmpty(str) && campaignEx != null && (adchoice = campaignEx.getAdchoice()) != null) {
            str = adchoice.m25402d();
        }
        if (TextUtils.isEmpty(str) && (m24393b = C7354f.m24384a().m24393b(C7535b.m25216d().m25239h())) != null) {
            str = m24393b.m24296al();
        }
        return TextUtils.isEmpty(str) ? C7658d.m25828a().f20769j : str;
    }

    /* renamed from: n */
    public static BitmapDrawable m26310n(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            byte[] decode = Base64.decode(str, 0);
            Bitmap decodeByteArray = BitmapFactory.decodeByteArray(decode, 0, decode.length);
            if (decodeByteArray != null) {
                BitmapDrawable bitmapDrawable = new BitmapDrawable(decodeByteArray);
                bitmapDrawable.setTileModeXY(Shader.TileMode.REPEAT, Shader.TileMode.REPEAT);
                return bitmapDrawable;
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return null;
    }

    /* renamed from: a */
    public static ImageView m26247a(ImageView imageView, BitmapDrawable bitmapDrawable, DisplayMetrics displayMetrics) {
        try {
            bitmapDrawable.setTargetDensity(displayMetrics);
            imageView.setBackground(bitmapDrawable);
            imageView.setClickable(false);
            imageView.setFocusable(false);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return imageView;
    }

    /* renamed from: g */
    public static final String m26294g() {
        return C7742q.a.f21216a.m26409f();
    }
}
