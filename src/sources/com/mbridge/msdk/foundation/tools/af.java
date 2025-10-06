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
import com.ironsource.sdk.constants.a;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.q;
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
/* loaded from: classes3.dex */
public final class af extends j {

    /* renamed from: q, reason: collision with root package name */
    private static Map<String, String> f14199q;

    /* renamed from: r, reason: collision with root package name */
    private static Map<String, String> f14200r;

    /* renamed from: a, reason: collision with root package name */
    private static char[] f14183a = {'A', 'p', 'p', 'l', 'i', 'c', 'a', 't', 'i', 'o', 'n', 'I', 'n', 'f', 'o'};

    /* renamed from: b, reason: collision with root package name */
    private static char[] f14184b = {'.', 'X'};

    /* renamed from: c, reason: collision with root package name */
    private static int f14185c = 0;

    /* renamed from: d, reason: collision with root package name */
    private static int f14186d = 1;

    /* renamed from: e, reason: collision with root package name */
    private static int f14187e = 2;

    /* renamed from: f, reason: collision with root package name */
    private static int f14188f = 3;

    /* renamed from: g, reason: collision with root package name */
    private static int f14189g = 0;

    /* renamed from: h, reason: collision with root package name */
    private static int f14190h = 7;

    /* renamed from: i, reason: collision with root package name */
    private static int f14191i = 14;

    /* renamed from: j, reason: collision with root package name */
    private static int f14192j = 19;

    /* renamed from: k, reason: collision with root package name */
    private static int f14193k = 16;

    /* renamed from: l, reason: collision with root package name */
    private static int f14194l = 26;

    /* renamed from: m, reason: collision with root package name */
    private static String f14195m = "[一-龥]";

    /* renamed from: n, reason: collision with root package name */
    private static Pattern f14196n = Pattern.compile("[一-龥]");

    /* renamed from: o, reason: collision with root package name */
    private static int f14197o = 1;

    /* renamed from: p, reason: collision with root package name */
    private static boolean f14198p = true;

    /* renamed from: s, reason: collision with root package name */
    private static volatile Boolean f14201s = null;

    public static int b(int i2) {
        if ((i2 > 100 && i2 < 199) || i2 == 2) {
            return 1;
        }
        if ((i2 <= 200 || i2 >= 299) && i2 != 4) {
            return (i2 <= 500 || i2 >= 599) ? -1 : 5;
        }
        return 2;
    }

    public static <T extends String> boolean a(T t) {
        return t == null || t.length() == 0;
    }

    public static <T extends String> boolean b(T t) {
        return t != null && t.length() > 0;
    }

    public static boolean b(Context context) {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo != null) {
                return com.ironsource.network.b.f10810b.equals(activeNetworkInfo.getTypeName().toLowerCase(Locale.US));
            }
            return false;
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    public static boolean c(Context context) {
        try {
            return ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo() != null;
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    public static boolean d(Context context) {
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
                aa.b("SameTools", "isNetworkAvailable", e2);
            }
            return false;
        }
    }

    public static boolean a(CampaignEx campaignEx) {
        if (campaignEx != null) {
            return !TextUtils.isEmpty(campaignEx.getDeepLinkURL());
        }
        return false;
    }

    public static float e(Context context) {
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

    public static int a(Context context, float f2) {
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

    public static int b(Context context, float f2) {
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
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static long a(java.io.File r4) throws java.lang.Exception {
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
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.tools.af.a(java.io.File):long");
    }

    public static int f(Context context) {
        try {
            Class<?> cls = Class.forName("com.android.internal.R$dimen");
            return context.getResources().getDimensionPixelSize(Integer.parseInt(cls.getField("status_bar_height").get(cls.newInstance()).toString()));
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0;
        }
    }

    public static float g(Context context) {
        return context.getResources().getDisplayMetrics().widthPixels;
    }

    public static int a() {
        int i2 = f14197o;
        f14197o = i2 + 1;
        return i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004c A[Catch: Exception -> 0x005f, LOOP:0: B:18:0x004a->B:19:0x004c, LOOP_END, TryCatch #0 {Exception -> 0x005f, blocks: (B:3:0x0002, B:5:0x0014, B:6:0x001c, B:8:0x0023, B:10:0x002a, B:12:0x0040, B:16:0x0046, B:19:0x004c, B:22:0x0054, B:24:0x005a), top: B:2:0x0002 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String a(int r6) {
        /*
            java.lang.String r0 = ""
            com.mbridge.msdk.c.f r1 = com.mbridge.msdk.c.f.a()     // Catch: java.lang.Exception -> L5f
            com.mbridge.msdk.foundation.controller.b r2 = com.mbridge.msdk.foundation.controller.b.d()     // Catch: java.lang.Exception -> L5f
            java.lang.String r2 = r2.h()     // Catch: java.lang.Exception -> L5f
            com.mbridge.msdk.c.e r1 = r1.b(r2)     // Catch: java.lang.Exception -> L5f
            if (r1 != 0) goto L1c
            com.mbridge.msdk.c.f r1 = com.mbridge.msdk.c.f.a()     // Catch: java.lang.Exception -> L5f
            com.mbridge.msdk.c.e r1 = r1.b()     // Catch: java.lang.Exception -> L5f
        L1c:
            org.json.JSONArray r2 = new org.json.JSONArray     // Catch: java.lang.Exception -> L5f
            r2.<init>()     // Catch: java.lang.Exception -> L5f
            if (r1 == 0) goto L54
            int r1 = r1.X()     // Catch: java.lang.Exception -> L5f
            r3 = 1
            if (r1 != r3) goto L54
            com.mbridge.msdk.foundation.controller.b r1 = com.mbridge.msdk.foundation.controller.b.d()     // Catch: java.lang.Exception -> L5f
            android.content.Context r1 = r1.g()     // Catch: java.lang.Exception -> L5f
            com.mbridge.msdk.foundation.db.h r1 = com.mbridge.msdk.foundation.db.h.a(r1)     // Catch: java.lang.Exception -> L5f
            com.mbridge.msdk.foundation.db.k r1 = com.mbridge.msdk.foundation.db.k.a(r1)     // Catch: java.lang.Exception -> L5f
            long[] r1 = r1.a()     // Catch: java.lang.Exception -> L5f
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
            java.lang.String r0 = a(r2)     // Catch: java.lang.Exception -> L5f
            goto L63
        L5f:
            r6 = move-exception
            r6.printStackTrace()
        L63:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.tools.af.a(int):java.lang.String");
    }

    public static String a(JSONArray jSONArray) {
        if (jSONArray == null) {
            return "";
        }
        com.mbridge.msdk.c.e b2 = com.mbridge.msdk.c.f.a().b(com.mbridge.msdk.foundation.controller.b.d().h());
        if (b2 == null) {
            b2 = com.mbridge.msdk.c.f.a().b();
        }
        int P = b2.P();
        if (jSONArray.length() > P) {
            JSONArray jSONArray2 = new JSONArray();
            for (int i2 = 0; i2 < P; i2++) {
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

    public static boolean a(String str, Context context) {
        try {
            return context.getPackageManager().checkPermission(str, context.getPackageName()) == 0;
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean b(CampaignEx campaignEx) {
        if (campaignEx != null) {
            try {
                return campaignEx.getRetarget_offer() == 1;
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return false;
    }

    public static double c(String str) {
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

    public static int a(Object obj) {
        if (obj == null) {
            return 0;
        }
        try {
            if (obj instanceof String) {
                return Integer.parseInt((String) obj);
            }
            return 0;
        } catch (Throwable th) {
            aa.b("SameTools", th.getMessage(), th);
            return 0;
        }
    }

    public static double a(Double d2) {
        try {
            String format = new DecimalFormat("0.00", DecimalFormatSymbols.getInstance(Locale.US)).format(d2);
            if (ak.b(format)) {
                return Double.parseDouble(format);
            }
            return 0.0d;
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0.0d;
        }
    }

    private static DisplayMetrics n(Context context) {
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

    public static int h(Context context) {
        if (context == null) {
            return 0;
        }
        try {
            return n(context).heightPixels;
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0;
        }
    }

    public static int i(Context context) {
        if (context == null) {
            return 0;
        }
        try {
            return n(context).widthPixels;
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0;
        }
    }

    public static int j(Context context) {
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

    public static int k(Context context) {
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

    public static void a(View view) {
        if (view == null) {
            return;
        }
        try {
            view.setSystemUiVisibility(4102);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static int l(Context context) {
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

    public static void a(ImageView imageView) {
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

    public static List<String> b(JSONArray jSONArray) {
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
                if (ak.b(optString)) {
                    arrayList.add(optString);
                }
            }
            return arrayList;
        } catch (Throwable th) {
            aa.b("SameTools", th.getMessage(), th);
            return null;
        }
    }

    public static String d(String str) {
        try {
            return ak.b(str) ? URLEncoder.encode(str, com.ironsource.sdk.constants.b.L) : "";
        } catch (Throwable th) {
            aa.b("SameTools", th.getMessage(), th);
            return "";
        }
    }

    public static boolean b() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    public static String c() {
        String str;
        try {
            str = UUID.randomUUID().toString() + System.currentTimeMillis();
        } catch (Throwable th) {
            th.printStackTrace();
            str = "";
        }
        if (!ak.a(str)) {
            return str;
        }
        return System.currentTimeMillis() + "";
    }

    public static int m(Context context) {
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
            com.mbridge.msdk.c.e b2 = com.mbridge.msdk.c.f.a().b(com.mbridge.msdk.foundation.controller.b.d().h());
            if (b2 == null) {
                b2 = com.mbridge.msdk.c.f.a().b();
            }
            if (packageInfo == null || TextUtils.isEmpty(packageInfo.versionName) || !packageInfo.versionName.equals("77.0.3865.92")) {
                return b2.aF();
            }
            return 5;
        } catch (Exception unused) {
            return 0;
        }
    }

    public static JSONArray a(Context context, String str) {
        JSONArray jSONArray = new JSONArray();
        try {
            com.mbridge.msdk.c.e b2 = com.mbridge.msdk.c.f.a().b(com.mbridge.msdk.foundation.controller.b.d().h());
            if (b2 == null) {
                b2 = com.mbridge.msdk.c.f.a().b();
            }
            if (b2 != null && b2.X() == 1) {
                aa.b("SameTools", "fqci cfc:" + b2.X());
                long[] a2 = com.mbridge.msdk.foundation.db.k.a(com.mbridge.msdk.foundation.db.h.a(context)).a();
                if (a2 != null) {
                    for (long j2 : a2) {
                        aa.b("SameTools", "cfc campaignIds:" + a2);
                        jSONArray.put(j2);
                    }
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return jSONArray;
    }

    public static String b(Context context, String str) {
        String str2;
        str2 = "";
        try {
            JSONArray a2 = a(context, str);
            str2 = a2.length() > 0 ? a(a2) : "";
            aa.b("SameTools", "get excludes:" + str2);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return str2;
    }

    public static void a(String str, CampaignEx campaignEx, int i2) {
        if (TextUtils.isEmpty(str) || campaignEx == null || com.mbridge.msdk.foundation.controller.b.d().g() == null) {
            return;
        }
        com.mbridge.msdk.foundation.db.j a2 = com.mbridge.msdk.foundation.db.j.a(com.mbridge.msdk.foundation.db.h.a(com.mbridge.msdk.foundation.controller.b.d().g()));
        com.mbridge.msdk.foundation.entity.f fVar = new com.mbridge.msdk.foundation.entity.f();
        fVar.a(System.currentTimeMillis());
        fVar.b(str);
        fVar.a(campaignEx.getId());
        fVar.a(i2);
        a2.a(fVar);
    }

    public static synchronized boolean c(Context context, String str) {
        boolean z;
        synchronized (af.class) {
            z = false;
            if (context != null) {
                if (!TextUtils.isEmpty(str)) {
                    try {
                        if (b(str, context) != null) {
                            z = true;
                        }
                    } catch (Exception unused) {
                    }
                }
            }
        }
        return z;
    }

    public static boolean d() {
        if (TextUtils.isEmpty(com.mbridge.msdk.foundation.controller.b.d().i())) {
            return false;
        }
        try {
            Class.forName("com.tencent.mm.opensdk.openapi.WXAPIFactory");
            Class.forName("com.tencent.mm.opensdk.modelbiz.WXLaunchMiniProgram");
            return true;
        } catch (ClassNotFoundException e2) {
            aa.d("SameTools", e2.getMessage());
            return false;
        }
    }

    public static Object e(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return Class.forName("com.tencent.mm.opensdk.openapi.WXAPIFactory").getMethod("createWXAPI", Context.class, String.class).invoke(null, com.mbridge.msdk.foundation.controller.b.d().g(), str);
        } catch (ClassNotFoundException e2) {
            aa.d("SameTools", e2.getMessage());
            return null;
        } catch (IllegalAccessException e3) {
            aa.d("SameTools", e3.getMessage());
            return null;
        } catch (NoSuchMethodException e4) {
            aa.d("SameTools", e4.getMessage());
            return null;
        } catch (InvocationTargetException e5) {
            aa.d("SameTools", e5.getMessage());
            return null;
        }
    }

    public static int e() {
        try {
            return ((Integer) Class.forName("com.tencent.mm.opensdk.constants.Build").getField("SDK_INT").get(null)).intValue();
        } catch (Throwable th) {
            aa.d("SameTools", th.getMessage());
            return 0;
        }
    }

    public static int f(String str) {
        try {
            return ((Integer) Class.forName("com.tencent.mm.opensdk.openapi.IWXAPI").getMethod("getWXAppSupportAPI", new Class[0]).invoke(w.b(str), new Object[0])).intValue();
        } catch (Throwable th) {
            aa.d("SameTools", th.getMessage());
            return 0;
        }
    }

    private static Object b(String str, Context context) {
        try {
            return Class.forName(String.valueOf(c(f14185c))).getMethod(String.valueOf(c(f14187e)), String.class, Integer.TYPE).invoke(Class.forName(String.valueOf(c(f14186d))).getMethod(String.valueOf(c(f14188f)), new Class[0]).invoke(context, new Object[0]), str, 8192);
        } catch (Throwable unused) {
            return null;
        }
    }

    private static final char[] c(int i2) {
        StringBuilder sb;
        if (i2 == 0) {
            sb = new StringBuilder();
            sb.append(String.valueOf(Arrays.copyOf(ae.f14181b, f14190h)));
            sb.append(f14184b[f14189g]);
            sb.append(String.valueOf(Arrays.copyOfRange(ae.f14181b, f14190h, f14191i)));
            sb.append(f14184b[f14189g]);
            sb.append(String.valueOf(Arrays.copyOfRange(ae.f14181b, f14191i, f14193k)));
            sb.append(f14184b[f14189g]);
            sb.append(String.valueOf(ad.f14174c));
        } else if (i2 == 1) {
            sb = new StringBuilder();
            sb.append(String.valueOf(Arrays.copyOf(ae.f14181b, f14190h)));
            sb.append(f14184b[f14189g]);
            sb.append(String.valueOf(Arrays.copyOfRange(ae.f14181b, f14190h, f14191i)));
            sb.append(f14184b[f14189g]);
            sb.append(String.valueOf(Arrays.copyOfRange(ae.f14181b, f14192j, f14194l)));
        } else if (i2 == 2) {
            sb = new StringBuilder();
            sb.append(String.valueOf(Arrays.copyOfRange(ae.f14181b, f14193k, f14192j)));
            sb.append(String.valueOf(f14183a));
        } else if (i2 != 3) {
            sb = null;
        } else {
            sb = new StringBuilder();
            sb.append(String.valueOf(Arrays.copyOfRange(ae.f14181b, f14193k, f14192j)));
            sb.append(String.valueOf(ad.f14174c));
        }
        return sb.toString().toCharArray();
    }

    private static synchronized String a(String str, Context context, String str2) {
        StringBuilder sb;
        String sb2;
        synchronized (af.class) {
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
                if (b(str2, context) != null) {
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

    public static synchronized String a(Context context, String str, String str2) {
        String sb;
        synchronized (af.class) {
            StringBuilder sb2 = new StringBuilder(str2);
            try {
                sb2.append(a(str2, context, str));
            } catch (Exception unused) {
            }
            sb = sb2.toString();
        }
        return sb;
    }

    public static final synchronized String g(String str) {
        String str2;
        int i2;
        boolean z;
        int i3;
        boolean z2;
        JSONObject jSONObject;
        Map<String, String> map;
        synchronized (af.class) {
            try {
                str2 = com.mbridge.msdk.foundation.controller.b.d().h() + "_" + str;
                com.mbridge.msdk.c.e b2 = com.mbridge.msdk.c.f.a().b(com.mbridge.msdk.foundation.controller.b.d().h());
                if (b2 != null) {
                    z = b2.at();
                    z2 = b2.ar();
                    i3 = Math.max(0, b2.as());
                } else {
                    z = true;
                    i3 = 3;
                    z2 = false;
                }
            } catch (Exception e2) {
                aa.d("SameTools", e2.getMessage());
            }
            if (z2 && i3 != 0) {
                if (z && (map = f14199q) != null && map.containsKey(str2)) {
                    return f14199q.get(str2);
                }
                StringBuilder sb = new StringBuilder("");
                StackTraceElement[] stackTrace = new Exception().getStackTrace();
                if (stackTrace != null && stackTrace.length > 0) {
                    List<String> a2 = a(stackTrace);
                    Collections.reverse(a2);
                    ArrayList arrayList = new ArrayList();
                    for (String str3 : a2) {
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
                    String a3 = a.a(jSONObject.toString());
                    if (z && !TextUtils.isEmpty(a3)) {
                        if (f14199q == null) {
                            f14199q = new HashMap();
                        }
                        f14199q.put(str2, a3);
                    }
                    return a3;
                }
                return "";
            }
            return "";
        }
    }

    public static synchronized void a(String str, String str2) {
        synchronized (af.class) {
            if (f14200r == null) {
                f14200r = new HashMap();
            }
            f14200r.put(com.mbridge.msdk.foundation.controller.b.d().h() + "_" + str, str2);
        }
    }

    public static synchronized String h(String str) {
        synchronized (af.class) {
            String str2 = com.mbridge.msdk.foundation.controller.b.d().h() + "_" + str;
            Map<String, String> map = f14200r;
            if (map == null || !map.containsKey(str2)) {
                return null;
            }
            return f14200r.get(str2);
        }
    }

    private static List<String> a(StackTraceElement[] stackTraceElementArr) {
        ArrayList arrayList = new ArrayList();
        if (stackTraceElementArr != null && stackTraceElementArr.length > 0) {
            for (StackTraceElement stackTraceElement : stackTraceElementArr) {
                arrayList.add(stackTraceElement.getClassName());
            }
        }
        return arrayList;
    }

    public static final int f() {
        if (f14201s == null) {
            try {
                f14201s = q.a.f14302a.e();
            } catch (Exception e2) {
                aa.d("SameTools", e2.getMessage());
            }
        }
        if (f14201s != null) {
            return f14201s.booleanValue() ? 1 : 0;
        }
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0040 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean i(java.lang.String r4) {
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
            com.mbridge.msdk.foundation.tools.aa.d(r2, r4)     // Catch: java.lang.Throwable -> L53
            return r1
        L53:
            r1 = r0
        L54:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.tools.af.i(java.lang.String):boolean");
    }

    public static boolean b(String str, String str2) {
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
            try {
                try {
                    Uri parse = Uri.parse(str2);
                    if (parse != null) {
                        return !TextUtils.isEmpty(parse.getQueryParameter(str));
                    }
                    return false;
                } catch (Exception e2) {
                    aa.d("SameTools", e2.getMessage());
                }
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    public static boolean j(String str) {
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
            aa.d("SameTools", e2.getMessage());
            return false;
        }
    }

    public static boolean k(String str) {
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
            aa.d("SameTools", e2.getMessage());
            return false;
        }
    }

    public static int l(String str) {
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
            aa.d("SameTools", e2.getMessage());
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
    
        r3 = r3.c();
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
    
        if ((r6 + (r4.Q() * 1000)) >= r8) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String m(java.lang.String r17) {
        /*
            boolean r0 = android.text.TextUtils.isEmpty(r17)
            java.lang.String r1 = ""
            if (r0 == 0) goto L9
            return r1
        L9:
            java.util.concurrent.ConcurrentHashMap r0 = com.mbridge.msdk.foundation.same.a.d.a(r17)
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
            com.mbridge.msdk.foundation.entity.b r3 = (com.mbridge.msdk.foundation.entity.b) r3
            if (r3 == 0) goto L22
            long r4 = r3.d()
            long r6 = r3.e()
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
            com.mbridge.msdk.c.f r4 = com.mbridge.msdk.c.f.a()
            com.mbridge.msdk.foundation.controller.b r5 = com.mbridge.msdk.foundation.controller.b.d()
            java.lang.String r5 = r5.h()
            com.mbridge.msdk.c.e r4 = r4.b(r5)
            if (r4 != 0) goto L68
            com.mbridge.msdk.c.f r4 = com.mbridge.msdk.c.f.a()
            com.mbridge.msdk.c.e r4 = r4.b()
        L68:
            long r4 = r4.Q()
            long r4 = r4 * r14
            long r6 = r6 + r4
            int r4 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r4 < 0) goto L74
            goto L75
        L74:
            r12 = 0
        L75:
            if (r12 == 0) goto L22
            java.util.List r3 = r3.c()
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
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.tools.af.m(java.lang.String):java.lang.String");
    }

    public static boolean a(JSONObject jSONObject) {
        return (jSONObject == null || jSONObject.length() == 0 || jSONObject.optInt(ApsMetricsDataMap.APSMETRICS_FIELD_VERSION, -1) != -1) ? false : true;
    }

    public static int c(String str, String str2) {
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
            aa.d("SameTools", e2.getMessage());
        }
        return 0;
    }

    public static boolean h() {
        NetworkInfo networkInfo;
        try {
            ConnectivityManager a2 = s.a();
            if (a2 != null && (networkInfo = a2.getNetworkInfo(17)) != null) {
                return networkInfo.isConnected();
            }
            return false;
        } catch (Exception e2) {
            aa.d("SameTools", e2.getMessage());
            return false;
        }
    }

    public static boolean i() {
        try {
            if (com.mbridge.msdk.foundation.controller.b.d().g() == null) {
                return false;
            }
            String property = System.getProperty("http.proxyHost");
            String property2 = System.getProperty("http.proxyPort");
            if (property2 == null) {
                property2 = "-1";
            }
            int parseInt = Integer.parseInt(property2);
            aa.a("address = ", property + "~");
            aa.a("port = ", parseInt + "~");
            return (TextUtils.isEmpty(property) || parseInt == -1) ? false : true;
        } catch (Throwable th) {
            aa.d("SameTools", th.getMessage());
            return false;
        }
    }

    public static String a(String str, String str2, String str3) {
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
                HashMap hashMap = new HashMap();
                hashMap.put(str2, str3);
                return a(str, hashMap);
            }
            return str;
        } catch (Exception e2) {
            aa.d("SameTools", e2.getMessage());
            return str;
        }
    }

    private static String a(String str, Map<String, String> map) {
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
            aa.d("SameTools", e2.getMessage());
            return str;
        }
    }

    public static String b(String str, String str2, String str3) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                JSONObject jSONObject2 = jSONObject.getJSONObject(a.h.G);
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
                aa.d("SameTools", e2.getMessage());
            }
        }
        return str;
    }

    public static final void a(final int i2, final ImageView imageView, final CampaignEx campaignEx, Context context, boolean z, final com.mbridge.msdk.foundation.c.a aVar) {
        if (imageView == null || campaignEx == null) {
            return;
        }
        aa.a("configPrivacyButton", "configPrivacyButton");
        boolean z2 = campaignEx.getPrivacyButtonTemplateVisibility() == 0;
        aa.a("configPrivacyButton", "privacyButtonVisibilityGone: " + z2 + " isIgnoreCampaignPrivacyConfig: " + z);
        if (!z && z2) {
            try {
                imageView.setVisibility(8);
                return;
            } catch (Exception e2) {
                aa.d("SameTools", e2.getMessage());
                return;
            }
        }
        if (TextUtils.isEmpty(c(campaignEx))) {
            try {
                imageView.setVisibility(8);
                return;
            } catch (Exception e3) {
                aa.d("SameTools", e3.getMessage());
                return;
            }
        }
        try {
            imageView.setVisibility(0);
        } catch (Exception e4) {
            aa.d("SameTools", e4.getMessage());
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.foundation.tools.af.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                try {
                    af.a(campaignEx, aVar, i2, (String) imageView.getTag());
                } catch (Exception e5) {
                    aa.d("SameTools", e5.getMessage());
                }
            }
        });
    }

    public static void a(CampaignEx campaignEx, com.mbridge.msdk.foundation.c.a aVar, int i2, String str) {
        if (campaignEx == null) {
            return;
        }
        try {
            String str2 = campaignEx.getCampaignUnitId() + "_" + i2;
            com.mbridge.msdk.foundation.c.b.a().c(str2);
            com.mbridge.msdk.foundation.c.b.a().a(str2, campaignEx);
            com.mbridge.msdk.foundation.c.b.a().a(str2, aVar);
            com.mbridge.msdk.foundation.c.b.a().b(str2, i2);
            com.mbridge.msdk.foundation.c.b.a().a(str2, str);
            com.mbridge.msdk.foundation.c.b.a().a(str2).a();
        } catch (Throwable th) {
            aa.b("SameTools", "feedback error", th);
        }
    }

    public static String c(CampaignEx campaignEx) {
        com.mbridge.msdk.c.e b2;
        CampaignEx.a adchoice;
        String str = "";
        if (campaignEx != null) {
            try {
                str = campaignEx.getPrivacyUrl();
            } catch (Exception e2) {
                aa.d("SameTools", e2.getMessage());
                return "";
            }
        }
        if (TextUtils.isEmpty(str) && campaignEx != null && (adchoice = campaignEx.getAdchoice()) != null) {
            str = adchoice.d();
        }
        if (TextUtils.isEmpty(str) && (b2 = com.mbridge.msdk.c.f.a().b(com.mbridge.msdk.foundation.controller.b.d().h())) != null) {
            str = b2.al();
        }
        return TextUtils.isEmpty(str) ? com.mbridge.msdk.foundation.same.net.g.d.a().f13874j : str;
    }

    public static BitmapDrawable n(String str) {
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

    public static ImageView a(ImageView imageView, BitmapDrawable bitmapDrawable, DisplayMetrics displayMetrics) {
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

    public static final String g() {
        return q.a.f14302a.f();
    }
}
