package com.mbridge.msdk.foundation.same.report.p354b;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Environment;
import android.os.Handler;
import android.os.Message;
import android.os.Process;
import android.text.TextUtils;
import android.text.format.Formatter;
import android.util.Log;
import com.ironsource.sdk.constants.C7198a;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.p332a.p333a.C7525a;
import com.mbridge.msdk.foundation.same.p340b.C7614e;
import com.mbridge.msdk.foundation.same.p340b.EnumC7612c;
import com.mbridge.msdk.foundation.same.report.C7697m;
import com.mbridge.msdk.foundation.same.report.C7700p;
import com.mbridge.msdk.p312c.C7353e;
import com.mbridge.msdk.p312c.C7354f;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.Thread;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: CrashHandlerUtil.java */
/* renamed from: com.mbridge.msdk.foundation.same.report.b.d */
/* loaded from: classes3.dex */
public class C7683d implements Thread.UncaughtExceptionHandler {

    /* renamed from: c */
    private static volatile C7683d f20937c;

    /* renamed from: a */
    Handler f20938a = new Handler() { // from class: com.mbridge.msdk.foundation.same.report.b.d.1
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            Context context;
            HashMap hashMap;
            super.handleMessage(message);
            if (message.what == 101 && (context = (Context) C7683d.this.f20939b.get()) != null && (message.obj instanceof HashMap) && (hashMap = (HashMap) message.obj) != null) {
                new C7700p(context).m26117a((String) hashMap.get("crashinfo"), (File) hashMap.get(C7198a.h.f17585b));
            }
        }
    };

    /* renamed from: b */
    private final WeakReference<Context> f20939b;

    /* renamed from: d */
    private Thread.UncaughtExceptionHandler f20940d;

    /* renamed from: e */
    private Throwable f20941e;

    private C7683d(Context context) {
        this.f20939b = new WeakReference<>(context);
    }

    /* renamed from: a */
    public static C7683d m26002a(Context context) {
        if (f20937c == null) {
            synchronized (C7683d.class) {
                if (f20937c == null) {
                    f20937c = new C7683d(context);
                }
            }
        }
        return f20937c;
    }

    /* renamed from: a */
    public final void m26016a() {
        this.f20940d = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(this);
    }

    /* renamed from: a */
    private String m26004a(Throwable th, String str) {
        try {
            JSONObject m26015a = m26015a(str);
            if (m26015a == null) {
                return "";
            }
            StringWriter stringWriter = new StringWriter();
            th.printStackTrace(new PrintWriter(stringWriter));
            m26015a.put("crashinfo", stringWriter.toString());
            String jSONObject = m26015a.toString();
            StringBuffer stringBuffer = new StringBuffer("key=2000052");
            if (th != null) {
                stringBuffer.append("&crash_first_index_from_mtg=").append(C7682c.m25991a(th.getStackTrace()));
            } else {
                stringBuffer.append("&crash_first_index_from_mtg=0");
            }
            stringBuffer.append("&exception=" + jSONObject);
            return stringBuffer.toString();
        } catch (Throwable th2) {
            th2.printStackTrace();
            return "";
        }
    }

    /* renamed from: a */
    public final JSONObject m26015a(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        Context context = this.f20939b.get();
        if (context == null) {
            return null;
        }
        File externalStorageDirectory = Environment.getExternalStorageDirectory();
        long usableSpace = externalStorageDirectory.getUsableSpace();
        long totalSpace = externalStorageDirectory.getTotalSpace();
        String formatFileSize = Formatter.formatFileSize(context, usableSpace);
        String formatFileSize2 = Formatter.formatFileSize(context, totalSpace);
        jSONObject.put("max_memory", String.valueOf((float) ((Runtime.getRuntime().maxMemory() * 1.0d) / 1048576.0d)));
        jSONObject.put("memoryby_app", String.valueOf((float) ((Runtime.getRuntime().totalMemory() * 1.0d) / 1048576.0d)));
        jSONObject.put("remaining_memory", (float) ((Runtime.getRuntime().freeMemory() * 1.0d) / 1048576.0d));
        jSONObject.put("sdcard_remainder", formatFileSize);
        jSONObject.put("totalspacestr", formatFileSize2);
        jSONObject.put("crashtime", str);
        String m25072b = C7525a.m25066a().m25072b(MBridgeConstans.SDK_APP_ID);
        if (!TextUtils.isEmpty(m25072b)) {
            jSONObject.put("appid", m25072b);
        }
        try {
            jSONObject.put("osversion", Build.VERSION.SDK_INT);
            jSONObject.put("appversioncode", m26009b(context));
            jSONObject.put("appversionname", m26012c(context));
            jSONObject.put("appname", m26014d(context));
        } catch (Exception unused) {
            jSONObject.put("osversion", 0);
            jSONObject.put("appversioncode", "-1");
            jSONObject.put("appversionname", "-1");
            jSONObject.put("appname", "");
        }
        return jSONObject;
    }

    /* renamed from: b */
    private int m26009b(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException e2) {
            e2.printStackTrace();
            return 0;
        }
    }

    /* renamed from: c */
    private static String m26012c(Context context) {
        try {
            return context.getApplicationContext().getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException e2) {
            Log.e("", e2.getMessage());
            return "";
        }
    }

    /* renamed from: d */
    private String m26014d(Context context) {
        try {
            return context.getResources().getString(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).applicationInfo.labelRes);
        } catch (PackageManager.NameNotFoundException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        C7697m.m26065a().m26094b();
        try {
            this.f20941e = th;
            String m26010b = m26010b();
            List<String> m26011b = m26011b(m26010b);
            if (m26011b.size() > 0) {
                for (int i2 = 0; i2 < m26011b.size(); i2++) {
                    m26007a(m26003a(th), m26011b.get(i2), th, thread);
                }
                return;
            }
            m26007a(m26003a(th), m26010b, th, thread);
        } catch (Exception e2) {
            m26008a(thread, th);
            e2.printStackTrace();
        }
    }

    /* renamed from: b */
    public static List<String> m26011b(String str) {
        try {
            List<String> m26006a = m26006a(str, "<mvpackage>(.*?)</mvpackage>");
            return m26006a == null ? new ArrayList() : m26006a;
        } catch (Exception unused) {
            return new ArrayList();
        }
    }

    /* renamed from: b */
    public static String m26010b() {
        try {
            C7353e m24393b = C7354f.m24384a().m24393b(C7535b.m25216d().m25239h());
            if (m24393b == null) {
                m24393b = C7354f.m24384a().m24392b();
            }
            String m24254N = m24393b.m24254N();
            return TextUtils.isEmpty(m24254N) ? "<mvpackage>mbridge</mvpackage>" : m24254N;
        } catch (Exception unused) {
            return "<mvpackage>mbridge</mvpackage>";
        }
    }

    /* renamed from: a */
    private String m26003a(Throwable th) {
        StackTraceElement[] stackTrace = th.getStackTrace();
        StringBuilder sb = new StringBuilder();
        for (StackTraceElement stackTraceElement : stackTrace) {
            sb.append(stackTraceElement.toString() + "\n");
        }
        return sb.toString();
    }

    /* renamed from: a */
    private void m26007a(String str, String str2, Throwable th, Thread thread) {
        if (str.contains(str2)) {
            HashMap<String, Object> m26013c = m26013c();
            if (m26013c == null || m26013c.get(C7198a.h.f17585b) == null) {
                return;
            }
            Message obtain = Message.obtain();
            HashMap hashMap = new HashMap();
            hashMap.put("crashinfo", m26004a(th, (String) m26013c.get("time")));
            hashMap.put(C7198a.h.f17585b, m26013c.get(C7198a.h.f17585b));
            obtain.obj = hashMap;
            obtain.what = 101;
            this.f20938a.sendMessage(obtain);
            m26008a(thread, th);
            return;
        }
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f20940d;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(thread, th);
        }
    }

    /* renamed from: a */
    private static List<String> m26006a(String str, String str2) {
        ArrayList arrayList = new ArrayList();
        try {
            Matcher matcher = Pattern.compile(str2).matcher(str);
            while (matcher.find()) {
                arrayList.add(matcher.group(1));
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return arrayList;
    }

    /* renamed from: a */
    private void m26008a(Thread thread, Throwable th) {
        try {
            Thread.sleep(2000L);
        } catch (InterruptedException e2) {
            e2.printStackTrace();
        }
        Process.killProcess(Process.myPid());
    }

    /* renamed from: c */
    private HashMap<String, Object> m26013c() {
        HashMap<String, Object> hashMap = new HashMap<>();
        if (this.f20941e == null) {
            return null;
        }
        String m25687b = C7614e.m25687b(EnumC7612c.MBRIDGE_CRASH_INFO);
        File file = new File(m25687b + "/");
        if (!file.exists()) {
            file.mkdirs();
        }
        String format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date(System.currentTimeMillis()));
        File file2 = new File(m25687b + "/sdkcrash" + format + ".txt");
        try {
            PrintWriter printWriter = new PrintWriter(new BufferedWriter(new FileWriter(file2)));
            printWriter.println(m26004a(this.f20941e, format));
            printWriter.println("====");
            this.f20941e.printStackTrace(printWriter);
            printWriter.close();
            hashMap.put(C7198a.h.f17585b, file2);
            hashMap.put("time", format);
            return hashMap;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }
}
