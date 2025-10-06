package com.pgl.ssdk.ces;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Environment;
import android.os.LocaleList;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import androidx.work.WorkRequest;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.pgl.ssdk.C1368a;
import com.pgl.ssdk.C1370c;
import com.pgl.ssdk.C1371d;
import com.pgl.ssdk.C1372e;
import com.pgl.ssdk.f;
import com.pgl.ssdk.g;
import com.pgl.ssdk.h;
import com.pgl.ssdk.j;
import com.pgl.ssdk.m;
import com.pgl.ssdk.p;
import com.pgl.ssdk.r;
import com.pgl.ssdk.u;
import com.pgl.ssdk.y;
import java.security.MessageDigest;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.UUID;
import okhttp3.HttpUrl;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class e extends Thread {

    /* renamed from: j, reason: collision with root package name */
    private static volatile e f17057j = null;

    /* renamed from: k, reason: collision with root package name */
    private static boolean f17058k = false;

    /* renamed from: l, reason: collision with root package name */
    public static boolean f17059l = false;

    /* renamed from: m, reason: collision with root package name */
    private static Map f17060m;

    /* renamed from: b, reason: collision with root package name */
    public Context f17062b;

    /* renamed from: c, reason: collision with root package name */
    private String f17063c;

    /* renamed from: d, reason: collision with root package name */
    private int f17064d;

    /* renamed from: e, reason: collision with root package name */
    private int f17065e;

    /* renamed from: a, reason: collision with root package name */
    public boolean f17061a = false;

    /* renamed from: f, reason: collision with root package name */
    private String f17066f = null;

    /* renamed from: g, reason: collision with root package name */
    private String f17067g = null;

    /* renamed from: h, reason: collision with root package name */
    private String f17068h = null;

    /* renamed from: i, reason: collision with root package name */
    private boolean f17069i = false;

    private e(Context context, String str) {
        this.f17062b = null;
        this.f17063c = "";
        setName("CZL-00");
        this.f17062b = context;
        this.f17063c = str;
    }

    static /* synthetic */ boolean a(boolean z) {
        return z;
    }

    public static String b() {
        if (f17057j != null) {
            return f17057j.f17066f;
        }
        return null;
    }

    public static e c() {
        return f17057j;
    }

    public Object a(int i2, Object obj) {
        if (i2 == 123) {
            return f.a(this.f17062b);
        }
        if (i2 == 121) {
            return (Build.VERSION.SDK_INT >= 24 ? LocaleList.getDefault().get(0) : Locale.getDefault()).getLanguage();
        }
        String str = null;
        if (i2 == 122) {
            try {
                str = TimeZone.getDefault().getDisplayName(false, 0);
            } catch (Throwable unused) {
            }
            if (str != null) {
                return str.trim();
            }
        } else {
            if (i2 == 126) {
                return C1371d.a(this.f17062b);
            }
            if (i2 != 128) {
                if (i2 == 120) {
                    return C1370c.b();
                }
                if (i2 == 124) {
                    return HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
                }
                if (i2 != 130) {
                    if (i2 == 145) {
                        Context context = this.f17062b;
                        WifiManager wifiManager = (WifiManager) context.getApplicationContext().getSystemService(com.ironsource.network.b.f10810b);
                        String str2 = (wifiManager == null || !wifiManager.isWifiEnabled()) ? "0" : "1";
                        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                        if (telephonyManager != null) {
                            StringBuilder sb = new StringBuilder();
                            sb.append(str2);
                            sb.append(telephonyManager.getSimState() != 5 ? "0" : "1");
                            return sb.toString();
                        }
                        return str2 + "0";
                    }
                    if (i2 != 125) {
                        if (i2 == 129) {
                            return C1372e.b(this.f17062b);
                        }
                        if (i2 == 141) {
                            Context context2 = this.f17062b;
                            int i3 = -1;
                            if (context2 != null) {
                                try {
                                    i3 = Settings.System.getInt(context2.getContentResolver(), "screen_brightness", -1);
                                } catch (Throwable unused2) {
                                }
                            }
                            return String.valueOf(i3);
                        }
                        if (i2 == 131) {
                            return y.a();
                        }
                        if (i2 == 132) {
                            a((String) obj);
                        } else {
                            if (i2 == 134) {
                                return h.a(this.f17062b).b();
                            }
                            if (i2 == 140) {
                                return g.a(this.f17062b).c();
                            }
                            if (i2 == 144) {
                                return g.a(this.f17062b).b();
                            }
                            if (i2 == 133) {
                                try {
                                    JSONObject jSONObject = new JSONObject();
                                    for (Map.Entry entry : f17060m.entrySet()) {
                                        if (entry.getValue() == null) {
                                            jSONObject.put((String) entry.getKey(), "");
                                        } else {
                                            jSONObject.put((String) entry.getKey(), entry.getValue());
                                        }
                                    }
                                    str = jSONObject.toString();
                                } catch (Throwable unused3) {
                                }
                                return str == null ? JsonUtils.EMPTY_JSON : str.trim();
                            }
                            try {
                                if (i2 == 135) {
                                    byte[] byteArray = this.f17062b.getPackageManager().getPackageInfo(this.f17062b.getPackageName(), 64).signatures[0].toByteArray();
                                    MessageDigest messageDigest = MessageDigest.getInstance("SHA1");
                                    if (messageDigest != null) {
                                        byte[] digest = messageDigest.digest(byteArray);
                                        StringBuilder sb2 = new StringBuilder();
                                        for (byte b2 : digest) {
                                            sb2.append(Integer.toHexString((b2 & 255) | 256).substring(1, 3).toUpperCase());
                                            sb2.append(":");
                                        }
                                        return sb2.substring(0, sb2.length() - 1);
                                    }
                                } else {
                                    if (i2 == 136) {
                                        return this.f17062b.getPackageManager().getPackageInfo(this.f17062b.getPackageName(), 64).signatures[0].toByteArray();
                                    }
                                    if (i2 == 201) {
                                        try {
                                            str = Settings.Secure.getString(this.f17062b.getContentResolver(), "android_id");
                                        } catch (Throwable unused4) {
                                        }
                                        if (str != null) {
                                            return str.trim();
                                        }
                                    } else if (i2 != 202) {
                                        if (i2 == 236) {
                                            try {
                                                return Class.forName("android.os.SystemProperties").getDeclaredMethod("get", String.class).invoke(null, obj);
                                            } catch (Throwable unused5) {
                                            }
                                        } else if (i2 == 142) {
                                            try {
                                                str = this.f17062b.getPackageResourcePath();
                                            } catch (Throwable unused6) {
                                            }
                                            if (str != null) {
                                                return str.trim();
                                            }
                                        } else if (i2 == 143) {
                                            return f.b(this.f17062b);
                                        }
                                    }
                                }
                            } catch (Throwable th) {
                                th.printStackTrace();
                            }
                        }
                    }
                }
                return null;
            }
        }
        return "";
    }

    public void a(HashMap hashMap) {
        if (hashMap != null) {
            f17060m = hashMap;
        }
    }

    public synchronized void b(String str) {
        if (!TextUtils.isEmpty(str) && !str.equals(this.f17066f)) {
            a.meta(103, null, str);
            y.c();
            this.f17066f = str;
        }
    }

    public synchronized void c(String str) {
        if (!TextUtils.isEmpty(str) && !str.equals(this.f17068h)) {
            a.meta(111, null, str);
            this.f17068h = str;
            y.c();
        }
    }

    public synchronized void d(String str) {
        if (!TextUtils.isEmpty(str) && !str.equals(this.f17067g)) {
            a.meta(112, null, str);
            this.f17067g = str;
            y.c();
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        this.f17069i = true;
        m.b();
        C1368a.a(WorkRequest.MIN_BACKOFF_MILLIS);
        y.a(this.f17062b, this.f17063c, new c(this));
        C1368a.a(WorkRequest.MIN_BACKOFF_MILLIS);
        a("CZL-L1st");
        while (true) {
            int i2 = 0;
            do {
                h.a(this.f17062b).a();
                g.a(this.f17062b).a();
                i2++;
                a.meta(1213, null, Thread.currentThread().getName() + "-" + i2);
                C1368a.a(180000L);
            } while (i2 <= 10);
        }
    }

    public static String a() {
        if (f17057j != null) {
            return f17057j.f17063c;
        }
        return null;
    }

    public static e a(Context context, String str, int i2, int i3, int i4) {
        Application application;
        if (f17057j == null) {
            synchronized (e.class) {
                if (f17057j == null) {
                    if (context == null) {
                        try {
                            application = (Application) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null);
                        } catch (Throwable unused) {
                            application = null;
                        }
                        context = application.getApplicationContext();
                    }
                    if (context == null) {
                        return null;
                    }
                    j.f17098a = i2;
                    if (!p.a(context, "nms")) {
                        return null;
                    }
                    f17057j = new e(context, str);
                    f17057j.f17064d = i3;
                    f17057j.f17065e = i4;
                    f17057j.a(context);
                    e eVar = f17057j;
                    SharedPreferences sharedPreferences = context.getSharedPreferences("ss_config", 0);
                    String string = sharedPreferences != null ? sharedPreferences.getString("iid", "") : "";
                    if (TextUtils.isEmpty(string)) {
                        string = UUID.randomUUID().toString();
                        SharedPreferences sharedPreferences2 = context.getSharedPreferences("ss_config", 0);
                        if (sharedPreferences2 != null) {
                            sharedPreferences2.edit().putString("iid", string).commit();
                        }
                    }
                    eVar.getClass();
                    if (!TextUtils.isEmpty(string)) {
                        a.meta(104, null, string);
                    }
                }
            }
        }
        return f17057j;
    }

    public void a(String str, String str2, String str3, String str4) {
        this.f17066f = str2;
        this.f17067g = str3;
        a.meta(113, null, str);
        a.meta(112, null, str3);
        a.meta(103, null, str2);
        a.meta(111, null, str4);
        if (isAlive() && this.f17069i) {
            return;
        }
        try {
            start();
        } catch (Throwable unused) {
        }
    }

    private void a(Context context) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        if (context == null || f17058k) {
            return;
        }
        try {
            a.meta(101, null, "1");
            a.meta(102, null, this.f17063c);
            a.meta(114, null, Integer.valueOf(this.f17064d));
            a.meta(105, null, "" + C1368a.a(context));
            StringBuilder sb = new StringBuilder("");
            try {
                str = context.getPackageName();
            } catch (Throwable unused) {
                str = null;
            }
            sb.append(str == null ? "" : str.trim());
            a.meta(106, null, sb.toString());
            StringBuilder sb2 = new StringBuilder("");
            try {
                str2 = context.getFilesDir().getAbsolutePath();
            } catch (Throwable unused2) {
                str2 = null;
            }
            sb2.append(str2 == null ? "" : str2.trim());
            a.meta(107, null, sb2.toString());
            StringBuilder sb3 = new StringBuilder("");
            try {
                str3 = context.getApplicationInfo().sourceDir;
            } catch (Throwable unused3) {
                str3 = null;
            }
            sb3.append(str3 == null ? "" : str3.trim());
            a.meta(108, null, sb3.toString());
            StringBuilder sb4 = new StringBuilder("");
            try {
                str4 = Environment.getExternalStorageDirectory().getAbsolutePath();
            } catch (Throwable unused4) {
                str4 = null;
            }
            sb4.append(str4 == null ? "" : str4.trim());
            a.meta(109, null, sb4.toString());
            StringBuilder sb5 = new StringBuilder("");
            try {
                str5 = Environment.getDataDirectory().getPath();
            } catch (Throwable unused5) {
                str5 = null;
            }
            sb5.append(str5 != null ? str5.trim() : "");
            a.meta(110, null, sb5.toString());
            f17058k = true;
        } catch (Throwable unused6) {
        }
    }

    public void a(String str) {
        try {
            r b2 = u.a().b();
            if (b2 != null) {
                b2.post(new d(this, str));
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
