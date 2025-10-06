package com.ironsource.environment;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import com.google.common.net.HttpHeaders;
import java.io.DataOutputStream;
import java.lang.Thread;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class e {

    /* renamed from: j, reason: collision with root package name */
    private static final String f8884j = "1.0.5";

    /* renamed from: k, reason: collision with root package name */
    public static String f8885k = "";

    /* renamed from: a, reason: collision with root package name */
    private JSONObject f8886a;

    /* renamed from: b, reason: collision with root package name */
    private String f8887b;

    /* renamed from: c, reason: collision with root package name */
    private String f8888c;

    /* renamed from: d, reason: collision with root package name */
    private String f8889d;

    /* renamed from: e, reason: collision with root package name */
    private String f8890e;

    /* renamed from: f, reason: collision with root package name */
    private Context f8891f;

    /* renamed from: g, reason: collision with root package name */
    private Thread.UncaughtExceptionHandler f8892g;

    /* renamed from: h, reason: collision with root package name */
    private String f8893h;

    /* renamed from: i, reason: collision with root package name */
    private String f8894i;

    class a implements com.ironsource.environment.b {
        a() {
        }

        @Override // com.ironsource.environment.b
        public void a() {
            Map<Thread, StackTraceElement[]> allStackTraces = Thread.getAllStackTraces();
            StringBuilder sb = new StringBuilder(128);
            for (Thread thread : allStackTraces.keySet()) {
                StackTraceElement[] stackTrace = thread.getStackTrace();
                if (stackTrace != null && stackTrace.length > 0) {
                    sb.append("*** Thread Name ");
                    sb.append(thread.getName());
                    sb.append(" Thread ID ");
                    sb.append(thread.getId());
                    sb.append(" (");
                    sb.append(thread.getState().toString());
                    sb.append(") ***\n");
                    for (StackTraceElement stackTraceElement : stackTrace) {
                        sb.append(stackTraceElement.toString());
                        sb.append(" ");
                        sb.append(thread.getState().toString());
                        sb.append("\n");
                    }
                }
            }
            e.f8885k = sb.toString();
        }

        @Override // com.ironsource.environment.b
        public void b() {
        }
    }

    class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f8896a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f8897b;

        b(Context context, String str) {
            this.f8896a = context;
            this.f8897b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                String N = com.ironsource.services.a.N(this.f8896a);
                if (!TextUtils.isEmpty(N)) {
                    e.this.f8888c = N;
                }
                String O = com.ironsource.services.a.O(this.f8896a);
                if (!TextUtils.isEmpty(O)) {
                    e.this.f8890e = O;
                }
                SharedPreferences.Editor edit = this.f8896a.getSharedPreferences("CRep", 0).edit();
                edit.putString("String1", e.this.f8888c);
                edit.putString(n.f8990m, this.f8897b);
                edit.apply();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(e.d().f8893h).openConnection();
                httpURLConnection.setRequestMethod("POST");
                httpURLConnection.setRequestProperty("Content-Type", "application/json;charset=UTF-8");
                httpURLConnection.setRequestProperty(HttpHeaders.ACCEPT, com.ironsource.sdk.constants.b.J);
                httpURLConnection.setDoOutput(true);
                httpURLConnection.setDoInput(true);
                Log.i("JSON", e.this.f8886a.toString());
                DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
                dataOutputStream.writeBytes(e.this.f8886a.toString());
                dataOutputStream.flush();
                dataOutputStream.close();
                Log.i("STATUS", String.valueOf(httpURLConnection.getResponseCode()));
                Log.i("MSG", httpURLConnection.getResponseMessage());
                httpURLConnection.disconnect();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    private static class d {

        /* renamed from: a, reason: collision with root package name */
        static volatile e f8900a = new e(null);

        private d() {
        }
    }

    private e() {
        this.f8886a = new JSONObject();
        Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        this.f8892g = defaultUncaughtExceptionHandler;
        this.f8894i = " ";
        this.f8893h = "https://outcome-crash-report.supersonicads.com/reporter";
        Thread.setDefaultUncaughtExceptionHandler(new com.ironsource.environment.d(defaultUncaughtExceptionHandler));
    }

    /* synthetic */ e(a aVar) {
        this();
    }

    private String a(Context context) {
        ConnectivityManager connectivityManager;
        if (context == null || (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")) == null) {
            return "none";
        }
        try {
            if (Build.VERSION.SDK_INT >= 23) {
                NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
                if (networkCapabilities == null) {
                    return "none";
                }
                if (networkCapabilities.hasTransport(1)) {
                    return com.ironsource.network.b.f10810b;
                }
                if (networkCapabilities.hasTransport(0)) {
                    return com.ironsource.network.b.f10815g;
                }
            } else {
                NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                    if (activeNetworkInfo.getTypeName().equalsIgnoreCase("WIFI")) {
                        return com.ironsource.network.b.f10810b;
                    }
                    if (activeNetworkInfo.getTypeName().equalsIgnoreCase("MOBILE")) {
                        return com.ironsource.network.b.f10815g;
                    }
                }
            }
            return "none";
        } catch (Exception e2) {
            e2.printStackTrace();
            return "none";
        }
    }

    private void a(Context context, HashSet<String> hashSet) {
        String a2 = a(a());
        if (a2.equals("none")) {
            return;
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences("CRep", 0);
        String string = sharedPreferences.getString("String1", this.f8888c);
        String string2 = sharedPreferences.getString(n.f8990m, this.f8889d);
        for (h hVar : f.b()) {
            String b2 = hVar.b();
            String e2 = hVar.e();
            String d2 = hVar.d();
            String packageName = context.getPackageName();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("crashDate", b2);
                jSONObject.put("stacktraceCrash", e2);
                jSONObject.put("crashType", d2);
                jSONObject.put("CrashReporterVersion", f8884j);
                jSONObject.put("SDKVersion", "7.6.0");
                jSONObject.put("deviceLanguage", com.ironsource.services.a.k(context));
                jSONObject.put("appVersion", com.ironsource.environment.c.b(context, packageName));
                jSONObject.put("deviceOSVersion", com.ironsource.services.a.c());
                jSONObject.put("network", a2);
                jSONObject.put("deviceApiLevel", com.ironsource.services.a.b());
                jSONObject.put("deviceModel", com.ironsource.services.a.j());
                jSONObject.put(n.p0, com.ironsource.services.a.l());
                jSONObject.put(n.h1, string);
                jSONObject.put("deviceOEM", com.ironsource.services.a.k());
                jSONObject.put("systemProperties", System.getProperties());
                jSONObject.put("bundleId", packageName);
                jSONObject.put(n.f8990m, string2);
                if (!TextUtils.isEmpty(this.f8890e)) {
                    jSONObject.put("isLimitAdTrackingEnabled", Boolean.parseBoolean(this.f8890e));
                }
                JSONObject jSONObject2 = new JSONObject();
                if (hashSet != null && !hashSet.isEmpty()) {
                    Iterator<String> it = hashSet.iterator();
                    while (it.hasNext()) {
                        String next = it.next();
                        try {
                            if (jSONObject.has(next)) {
                                jSONObject2.put(next, jSONObject.opt(next));
                            }
                        } catch (Exception e3) {
                            e3.printStackTrace();
                        }
                    }
                    jSONObject = jSONObject2;
                }
                this.f8886a = jSONObject;
            } catch (Exception unused) {
            }
            if (this.f8886a.length() == 0) {
                Log.d("ISCrashReport", " Is Empty");
            } else {
                new Thread(new c()).start();
                f.a();
            }
        }
    }

    static List<h> c() {
        return null;
    }

    public static e d() {
        return d.f8900a;
    }

    Context a() {
        return this.f8891f;
    }

    public void a(Context context, HashSet<String> hashSet, String str, String str2, boolean z, String str3, int i2, boolean z2) {
        if (context != null) {
            Log.d("automation_log", "init ISCrashReporter");
            this.f8891f = context;
            if (!TextUtils.isEmpty(str2)) {
                this.f8894i = str2;
            }
            if (!TextUtils.isEmpty(str)) {
                this.f8893h = str;
            }
            this.f8889d = str3;
            if (z) {
                new com.ironsource.environment.a(i2).a(z2).b(true).a(new a()).start();
            }
            a(context, hashSet);
            new Thread(new b(context, str3)).start();
        }
    }

    public String b() {
        return f8884j;
    }

    String e() {
        return this.f8894i;
    }
}
