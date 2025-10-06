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
import com.ironsource.network.C7167b;
import com.pgl.ssdk.C8577a;
import com.pgl.ssdk.C8579c;
import com.pgl.ssdk.C8587d;
import com.pgl.ssdk.C8588e;
import com.pgl.ssdk.C8589f;
import com.pgl.ssdk.C8590g;
import com.pgl.ssdk.C8591h;
import com.pgl.ssdk.C8593j;
import com.pgl.ssdk.C8596m;
import com.pgl.ssdk.C8599p;
import com.pgl.ssdk.C8604u;
import com.pgl.ssdk.C8608y;
import com.pgl.ssdk.HandlerC8601r;
import java.security.MessageDigest;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.UUID;
import okhttp3.HttpUrl;
import org.json.JSONObject;

/* renamed from: com.pgl.ssdk.ces.e */
/* loaded from: classes4.dex */
public class C8585e extends Thread {

    /* renamed from: j */
    private static volatile C8585e f24627j = null;

    /* renamed from: k */
    private static boolean f24628k = false;

    /* renamed from: l */
    public static boolean f24629l = false;

    /* renamed from: m */
    private static Map f24630m;

    /* renamed from: b */
    public Context f24632b;

    /* renamed from: c */
    private String f24633c;

    /* renamed from: d */
    private int f24634d;

    /* renamed from: e */
    private int f24635e;

    /* renamed from: a */
    public boolean f24631a = false;

    /* renamed from: f */
    private String f24636f = null;

    /* renamed from: g */
    private String f24637g = null;

    /* renamed from: h */
    private String f24638h = null;

    /* renamed from: i */
    private boolean f24639i = false;

    private C8585e(Context context, String str) {
        this.f24632b = null;
        this.f24633c = "";
        setName("CZL-00");
        this.f24632b = context;
        this.f24633c = str;
    }

    /* renamed from: a */
    static /* synthetic */ boolean m29042a(boolean z) {
        return z;
    }

    /* renamed from: b */
    public static String m29043b() {
        if (f24627j != null) {
            return f24627j.f24636f;
        }
        return null;
    }

    /* renamed from: c */
    public static C8585e m29044c() {
        return f24627j;
    }

    /* renamed from: a */
    public Object m29045a(int i2, Object obj) {
        if (i2 == 123) {
            return C8589f.m29055a(this.f24632b);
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
                return C8587d.m29052a(this.f24632b);
            }
            if (i2 != 128) {
                if (i2 == 120) {
                    return C8579c.m29038b();
                }
                if (i2 == 124) {
                    return HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
                }
                if (i2 != 130) {
                    if (i2 == 145) {
                        Context context = this.f24632b;
                        WifiManager wifiManager = (WifiManager) context.getApplicationContext().getSystemService(C7167b.f17126b);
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
                            return C8588e.m29054b(this.f24632b);
                        }
                        if (i2 == 141) {
                            Context context2 = this.f24632b;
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
                            return C8608y.m29097a();
                        }
                        if (i2 == 132) {
                            m29046a((String) obj);
                        } else {
                            if (i2 == 134) {
                                return C8591h.m29065a(this.f24632b).m29068b();
                            }
                            if (i2 == 140) {
                                return C8590g.m29061a(this.f24632b).m29064c();
                            }
                            if (i2 == 144) {
                                return C8590g.m29061a(this.f24632b).m29063b();
                            }
                            if (i2 == 133) {
                                try {
                                    JSONObject jSONObject = new JSONObject();
                                    for (Map.Entry entry : f24630m.entrySet()) {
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
                                    byte[] byteArray = this.f24632b.getPackageManager().getPackageInfo(this.f24632b.getPackageName(), 64).signatures[0].toByteArray();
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
                                        return this.f24632b.getPackageManager().getPackageInfo(this.f24632b.getPackageName(), 64).signatures[0].toByteArray();
                                    }
                                    if (i2 == 201) {
                                        try {
                                            str = Settings.Secure.getString(this.f24632b.getContentResolver(), "android_id");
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
                                                str = this.f24632b.getPackageResourcePath();
                                            } catch (Throwable unused6) {
                                            }
                                            if (str != null) {
                                                return str.trim();
                                            }
                                        } else if (i2 == 143) {
                                            return C8589f.m29060b(this.f24632b);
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

    /* renamed from: a */
    public void m29048a(HashMap hashMap) {
        if (hashMap != null) {
            f24630m = hashMap;
        }
    }

    /* renamed from: b */
    public synchronized void m29049b(String str) {
        if (!TextUtils.isEmpty(str) && !str.equals(this.f24636f)) {
            C8581a.meta(103, null, str);
            C8608y.m29100c();
            this.f24636f = str;
        }
    }

    /* renamed from: c */
    public synchronized void m29050c(String str) {
        if (!TextUtils.isEmpty(str) && !str.equals(this.f24638h)) {
            C8581a.meta(111, null, str);
            this.f24638h = str;
            C8608y.m29100c();
        }
    }

    /* renamed from: d */
    public synchronized void m29051d(String str) {
        if (!TextUtils.isEmpty(str) && !str.equals(this.f24637g)) {
            C8581a.meta(112, null, str);
            this.f24637g = str;
            C8608y.m29100c();
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        this.f24639i = true;
        C8596m.m29083b();
        C8577a.m29033a(WorkRequest.MIN_BACKOFF_MILLIS);
        C8608y.m29098a(this.f24632b, this.f24633c, new C8583c(this));
        C8577a.m29033a(WorkRequest.MIN_BACKOFF_MILLIS);
        m29046a("CZL-L1st");
        while (true) {
            int i2 = 0;
            do {
                C8591h.m29065a(this.f24632b).m29067a();
                C8590g.m29061a(this.f24632b).m29062a();
                i2++;
                C8581a.meta(1213, null, Thread.currentThread().getName() + "-" + i2);
                C8577a.m29033a(180000L);
            } while (i2 <= 10);
        }
    }

    /* renamed from: a */
    public static String m29040a() {
        if (f24627j != null) {
            return f24627j.f24633c;
        }
        return null;
    }

    /* renamed from: a */
    public static C8585e m29039a(Context context, String str, int i2, int i3, int i4) {
        Application application;
        if (f24627j == null) {
            synchronized (C8585e.class) {
                if (f24627j == null) {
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
                    C8593j.f24668a = i2;
                    if (!C8599p.m29088a(context, "nms")) {
                        return null;
                    }
                    f24627j = new C8585e(context, str);
                    f24627j.f24634d = i3;
                    f24627j.f24635e = i4;
                    f24627j.m29041a(context);
                    C8585e c8585e = f24627j;
                    SharedPreferences sharedPreferences = context.getSharedPreferences("ss_config", 0);
                    String string = sharedPreferences != null ? sharedPreferences.getString("iid", "") : "";
                    if (TextUtils.isEmpty(string)) {
                        string = UUID.randomUUID().toString();
                        SharedPreferences sharedPreferences2 = context.getSharedPreferences("ss_config", 0);
                        if (sharedPreferences2 != null) {
                            sharedPreferences2.edit().putString("iid", string).commit();
                        }
                    }
                    c8585e.getClass();
                    if (!TextUtils.isEmpty(string)) {
                        C8581a.meta(104, null, string);
                    }
                }
            }
        }
        return f24627j;
    }

    /* renamed from: a */
    public void m29047a(String str, String str2, String str3, String str4) {
        this.f24636f = str2;
        this.f24637g = str3;
        C8581a.meta(113, null, str);
        C8581a.meta(112, null, str3);
        C8581a.meta(103, null, str2);
        C8581a.meta(111, null, str4);
        if (isAlive() && this.f24639i) {
            return;
        }
        try {
            start();
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    private void m29041a(Context context) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        if (context == null || f24628k) {
            return;
        }
        try {
            C8581a.meta(101, null, "1");
            C8581a.meta(102, null, this.f24633c);
            C8581a.meta(114, null, Integer.valueOf(this.f24634d));
            C8581a.meta(105, null, "" + C8577a.m29032a(context));
            StringBuilder sb = new StringBuilder("");
            try {
                str = context.getPackageName();
            } catch (Throwable unused) {
                str = null;
            }
            sb.append(str == null ? "" : str.trim());
            C8581a.meta(106, null, sb.toString());
            StringBuilder sb2 = new StringBuilder("");
            try {
                str2 = context.getFilesDir().getAbsolutePath();
            } catch (Throwable unused2) {
                str2 = null;
            }
            sb2.append(str2 == null ? "" : str2.trim());
            C8581a.meta(107, null, sb2.toString());
            StringBuilder sb3 = new StringBuilder("");
            try {
                str3 = context.getApplicationInfo().sourceDir;
            } catch (Throwable unused3) {
                str3 = null;
            }
            sb3.append(str3 == null ? "" : str3.trim());
            C8581a.meta(108, null, sb3.toString());
            StringBuilder sb4 = new StringBuilder("");
            try {
                str4 = Environment.getExternalStorageDirectory().getAbsolutePath();
            } catch (Throwable unused4) {
                str4 = null;
            }
            sb4.append(str4 == null ? "" : str4.trim());
            C8581a.meta(109, null, sb4.toString());
            StringBuilder sb5 = new StringBuilder("");
            try {
                str5 = Environment.getDataDirectory().getPath();
            } catch (Throwable unused5) {
                str5 = null;
            }
            sb5.append(str5 != null ? str5.trim() : "");
            C8581a.meta(110, null, sb5.toString());
            f24628k = true;
        } catch (Throwable unused6) {
        }
    }

    /* renamed from: a */
    public void m29046a(String str) {
        try {
            HandlerC8601r m29092b = C8604u.m29091a().m29092b();
            if (m29092b != null) {
                m29092b.post(new RunnableC8584d(this, str));
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
