package com.bytedance.sdk.component.p211g;

import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.sdk.component.p211g.p213b.C2507a;
import com.bytedance.sdk.component.utils.C2528l;
import com.ironsource.sdk.constants.C7198a;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: PoolTaskStatistics.java */
/* renamed from: com.bytedance.sdk.component.g.d */
/* loaded from: classes2.dex */
public class C2509d {

    /* renamed from: c */
    private static AtomicInteger f8678c = new AtomicInteger(0);

    /* renamed from: a */
    public static final String[] f8676a = {"com.bytedance.sdk", "com.bykv.vk", "com.ss", "tt_pangle"};

    /* renamed from: b */
    public static final String[] f8677b = {"tt_pangle", "bd_tracker"};

    /* renamed from: d */
    private static int f8679d = 0;

    /* renamed from: e */
    private static int f8680e = 0;

    /* renamed from: a */
    public static void m13386a() {
        try {
            m13388b();
        } catch (Throwable unused) {
        }
    }

    /* renamed from: b */
    private static void m13388b() {
        String str;
        InterfaceC2508c m13414i = C2511f.m13414i();
        if (m13414i == null) {
            return;
        }
        int i2 = 1;
        int addAndGet = f8678c.addAndGet(1);
        if (C2511f.f8688c < 0 || addAndGet % C2511f.f8688c != 0 || Looper.getMainLooper() == Looper.myLooper()) {
            return;
        }
        Map<Thread, StackTraceElement[]> allStackTraces = Thread.getAllStackTraces();
        HashMap hashMap = new HashMap();
        if (allStackTraces == null) {
            return;
        }
        boolean m13474a = C2528l.m13474a();
        int size = allStackTraces.size();
        if (size > f8680e) {
            f8680e = size;
        }
        Iterator<Map.Entry<Thread, StackTraceElement[]>> it = allStackTraces.entrySet().iterator();
        int i3 = 0;
        int i4 = 0;
        while (it.hasNext()) {
            Map.Entry<Thread, StackTraceElement[]> next = it.next();
            i4 += i2;
            Thread key = next.getKey();
            StackTraceElement[] value = next.getValue();
            StringBuilder sb = new StringBuilder("\n");
            if (m13474a) {
                sb.append("Thread Name is : " + key.getName());
                sb.append("\n");
            }
            int length = value.length;
            String str2 = null;
            int i5 = 0;
            while (i5 < length) {
                String stackTraceElement = value[i5].toString();
                Iterator<Map.Entry<Thread, StackTraceElement[]>> it2 = it;
                if (m13474a) {
                    sb.append(stackTraceElement + "\n");
                }
                if (TextUtils.isEmpty(str2)) {
                    if (m13387a(stackTraceElement, f8676a)) {
                        str = stackTraceElement;
                    } else {
                        str = stackTraceElement;
                        if (!m13387a(key.getName(), f8677b)) {
                        }
                    }
                    i3++;
                    str2 = str;
                }
                i5++;
                it = it2;
            }
            Iterator<Map.Entry<Thread, StackTraceElement[]>> it3 = it;
            if (m13474a) {
                if (!TextUtils.isEmpty(str2)) {
                    String str3 = str2 + C7198a.i.f17665c + key.getName();
                    a aVar = (a) hashMap.get(str3);
                    if (aVar != null) {
                        aVar.m13390a(aVar.m13389a() + 1);
                    } else {
                        aVar = new a(str3, 1, sb.toString(), key.getName());
                    }
                    hashMap.put(str3, aVar);
                }
                if (!TextUtils.isEmpty(sb.toString())) {
                    Log.e("PoolTaskStatistics", "Thread index = " + i4 + "   &&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&");
                    Log.w("PoolTaskStatistics", sb.toString());
                }
            }
            it = it3;
            i2 = 1;
        }
        if (i3 > f8679d) {
            f8679d = i3;
        }
        if (m13474a) {
            Log.e("PoolTaskStatistics", "SDK current threads=" + i3 + ", SDK Max threads=" + f8679d + ", Application threads = " + size + ", Application max threads = " + f8680e);
            Iterator it4 = hashMap.entrySet().iterator();
            while (it4.hasNext()) {
                Log.i("PoolTaskStatistics", ((a) ((Map.Entry) it4.next()).getValue()).toString());
            }
        }
        m13414i.mo13385a(new C2507a(i3, f8679d, size, f8680e));
    }

    /* renamed from: a */
    private static boolean m13387a(String str, String[] strArr) {
        if (!TextUtils.isEmpty(str) && strArr != null) {
            for (String str2 : strArr) {
                if (str.contains(str2)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* compiled from: PoolTaskStatistics.java */
    /* renamed from: com.bytedance.sdk.component.g.d$a */
    public static class a {

        /* renamed from: a */
        public int f8681a;

        /* renamed from: b */
        public String f8682b;

        /* renamed from: c */
        public String f8683c;

        /* renamed from: d */
        public String f8684d;

        public a(String str, int i2, String str2, String str3) {
            this.f8683c = str;
            this.f8681a = i2;
            this.f8684d = str2;
            this.f8682b = str3;
        }

        /* renamed from: a */
        public void m13390a(int i2) {
            this.f8681a = i2;
        }

        /* renamed from: a */
        public int m13389a() {
            return this.f8681a;
        }

        public String toString() {
            return "ThreadModel{times=" + this.f8681a + ", name='" + this.f8682b + "', lastStackStack='" + this.f8683c + "'}";
        }
    }
}
