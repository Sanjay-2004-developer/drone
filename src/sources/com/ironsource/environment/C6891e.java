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
import com.ironsource.network.C7167b;
import com.ironsource.sdk.constants.C7199b;
import com.ironsource.services.C7300a;
import java.io.DataOutputStream;
import java.lang.Thread;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: com.ironsource.environment.e */
/* loaded from: classes3.dex */
public class C6891e {

    /* renamed from: j */
    private static final String f14577j = "1.0.5";

    /* renamed from: k */
    public static String f14578k = "";

    /* renamed from: a */
    private JSONObject f14579a;

    /* renamed from: b */
    private String f14580b;

    /* renamed from: c */
    private String f14581c;

    /* renamed from: d */
    private String f14582d;

    /* renamed from: e */
    private String f14583e;

    /* renamed from: f */
    private Context f14584f;

    /* renamed from: g */
    private Thread.UncaughtExceptionHandler f14585g;

    /* renamed from: h */
    private String f14586h;

    /* renamed from: i */
    private String f14587i;

    /* renamed from: com.ironsource.environment.e$a */
    class a implements InterfaceC6888b {
        a() {
        }

        @Override // com.ironsource.environment.InterfaceC6888b
        /* renamed from: a */
        public void mo20524a() {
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
            C6891e.f14578k = sb.toString();
        }

        @Override // com.ironsource.environment.InterfaceC6888b
        /* renamed from: b */
        public void mo20525b() {
        }
    }

    /* renamed from: com.ironsource.environment.e$b */
    class b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Context f14589a;

        /* renamed from: b */
        final /* synthetic */ String f14590b;

        b(Context context, String str) {
            this.f14589a = context;
            this.f14590b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                String m23890N = C7300a.m23890N(this.f14589a);
                if (!TextUtils.isEmpty(m23890N)) {
                    C6891e.this.f14581c = m23890N;
                }
                String m23891O = C7300a.m23891O(this.f14589a);
                if (!TextUtils.isEmpty(m23891O)) {
                    C6891e.this.f14583e = m23891O;
                }
                SharedPreferences.Editor edit = this.f14589a.getSharedPreferences("CRep", 0).edit();
                edit.putString("String1", C6891e.this.f14581c);
                edit.putString(C6905n.f14848m, this.f14590b);
                edit.apply();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* renamed from: com.ironsource.environment.e$c */
    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(C6891e.m20549d().f14586h).openConnection();
                httpURLConnection.setRequestMethod("POST");
                httpURLConnection.setRequestProperty("Content-Type", "application/json;charset=UTF-8");
                httpURLConnection.setRequestProperty(HttpHeaders.ACCEPT, C7199b.f17714J);
                httpURLConnection.setDoOutput(true);
                httpURLConnection.setDoInput(true);
                Log.i("JSON", C6891e.this.f14579a.toString());
                DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
                dataOutputStream.writeBytes(C6891e.this.f14579a.toString());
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

    /* renamed from: com.ironsource.environment.e$d */
    private static class d {

        /* renamed from: a */
        static volatile C6891e f14593a = new C6891e(null);

        private d() {
        }
    }

    private C6891e() {
        this.f14579a = new JSONObject();
        Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        this.f14585g = defaultUncaughtExceptionHandler;
        this.f14587i = " ";
        this.f14586h = "https://outcome-crash-report.supersonicads.com/reporter";
        Thread.setDefaultUncaughtExceptionHandler(new C6890d(defaultUncaughtExceptionHandler));
    }

    /* synthetic */ C6891e(a aVar) {
        this();
    }

    /* renamed from: a */
    private String m20541a(Context context) {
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
                    return C7167b.f17126b;
                }
                if (networkCapabilities.hasTransport(0)) {
                    return C7167b.f17131g;
                }
            } else {
                NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                    if (activeNetworkInfo.getTypeName().equalsIgnoreCase("WIFI")) {
                        return C7167b.f17126b;
                    }
                    if (activeNetworkInfo.getTypeName().equalsIgnoreCase("MOBILE")) {
                        return C7167b.f17131g;
                    }
                }
            }
            return "none";
        } catch (Exception e2) {
            e2.printStackTrace();
            return "none";
        }
    }

    /* renamed from: a */
    private void m20544a(Context context, HashSet<String> hashSet) {
        String m20541a = m20541a(m20550a());
        if (m20541a.equals("none")) {
            return;
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences("CRep", 0);
        String string = sharedPreferences.getString("String1", this.f14581c);
        String string2 = sharedPreferences.getString(C6905n.f14848m, this.f14582d);
        for (C6899h c6899h : C6892f.m20558b()) {
            String m20604b = c6899h.m20604b();
            String m20607e = c6899h.m20607e();
            String m20606d = c6899h.m20606d();
            String packageName = context.getPackageName();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("crashDate", m20604b);
                jSONObject.put("stacktraceCrash", m20607e);
                jSONObject.put("crashType", m20606d);
                jSONObject.put("CrashReporterVersion", f14577j);
                jSONObject.put("SDKVersion", "7.6.0");
                jSONObject.put("deviceLanguage", C7300a.m23923k(context));
                jSONObject.put("appVersion", C6889c.m20533b(context, packageName));
                jSONObject.put("deviceOSVersion", C7300a.m23904c());
                jSONObject.put("network", m20541a);
                jSONObject.put("deviceApiLevel", C7300a.m23900b());
                jSONObject.put("deviceModel", C7300a.m23921j());
                jSONObject.put(C6905n.f14858p0, C7300a.m23924l());
                jSONObject.put(C6905n.f14835h1, string);
                jSONObject.put("deviceOEM", C7300a.m23922k());
                jSONObject.put("systemProperties", System.getProperties());
                jSONObject.put("bundleId", packageName);
                jSONObject.put(C6905n.f14848m, string2);
                if (!TextUtils.isEmpty(this.f14583e)) {
                    jSONObject.put("isLimitAdTrackingEnabled", Boolean.parseBoolean(this.f14583e));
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
                        } catch (Exception e2) {
                            e2.printStackTrace();
                        }
                    }
                    jSONObject = jSONObject2;
                }
                this.f14579a = jSONObject;
            } catch (Exception unused) {
            }
            if (this.f14579a.length() == 0) {
                Log.d("ISCrashReport", " Is Empty");
            } else {
                new Thread(new c()).start();
                C6892f.m20555a();
            }
        }
    }

    /* renamed from: c */
    static List<C6899h> m20547c() {
        return null;
    }

    /* renamed from: d */
    public static C6891e m20549d() {
        return d.f14593a;
    }

    /* renamed from: a */
    Context m20550a() {
        return this.f14584f;
    }

    /* renamed from: a */
    public void m20551a(Context context, HashSet<String> hashSet, String str, String str2, boolean z, String str3, int i2, boolean z2) {
        if (context != null) {
            Log.d("automation_log", "init ISCrashReporter");
            this.f14584f = context;
            if (!TextUtils.isEmpty(str2)) {
                this.f14587i = str2;
            }
            if (!TextUtils.isEmpty(str)) {
                this.f14586h = str;
            }
            this.f14582d = str3;
            if (z) {
                new C6887a(i2).m20519a(z2).m20522b(true).m20516a(new a()).start();
            }
            m20544a(context, hashSet);
            new Thread(new b(context, str3)).start();
        }
    }

    /* renamed from: b */
    public String m20552b() {
        return f14577j;
    }

    /* renamed from: e */
    String m20553e() {
        return this.f14587i;
    }
}
