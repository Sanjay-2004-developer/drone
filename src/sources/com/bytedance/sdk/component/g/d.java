package com.bytedance.sdk.component.g;

import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.sdk.component.utils.l;
import com.ironsource.sdk.constants.a;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: PoolTaskStatistics.java */
/* loaded from: classes2.dex */
public class d {

    /* renamed from: c, reason: collision with root package name */
    private static AtomicInteger f3980c = new AtomicInteger(0);

    /* renamed from: a, reason: collision with root package name */
    public static final String[] f3978a = {"com.bytedance.sdk", "com.bykv.vk", "com.ss", "tt_pangle"};

    /* renamed from: b, reason: collision with root package name */
    public static final String[] f3979b = {"tt_pangle", "bd_tracker"};

    /* renamed from: d, reason: collision with root package name */
    private static int f3981d = 0;

    /* renamed from: e, reason: collision with root package name */
    private static int f3982e = 0;

    public static void a() {
        try {
            b();
        } catch (Throwable unused) {
        }
    }

    private static void b() {
        String str;
        c i2 = f.i();
        if (i2 == null) {
            return;
        }
        int i3 = 1;
        int addAndGet = f3980c.addAndGet(1);
        if (f.f3990c < 0 || addAndGet % f.f3990c != 0 || Looper.getMainLooper() == Looper.myLooper()) {
            return;
        }
        Map<Thread, StackTraceElement[]> allStackTraces = Thread.getAllStackTraces();
        HashMap hashMap = new HashMap();
        if (allStackTraces == null) {
            return;
        }
        boolean a2 = l.a();
        int size = allStackTraces.size();
        if (size > f3982e) {
            f3982e = size;
        }
        Iterator<Map.Entry<Thread, StackTraceElement[]>> it = allStackTraces.entrySet().iterator();
        int i4 = 0;
        int i5 = 0;
        while (it.hasNext()) {
            Map.Entry<Thread, StackTraceElement[]> next = it.next();
            i5 += i3;
            Thread key = next.getKey();
            StackTraceElement[] value = next.getValue();
            StringBuilder sb = new StringBuilder("\n");
            if (a2) {
                sb.append("Thread Name is : " + key.getName());
                sb.append("\n");
            }
            int length = value.length;
            String str2 = null;
            int i6 = 0;
            while (i6 < length) {
                String stackTraceElement = value[i6].toString();
                Iterator<Map.Entry<Thread, StackTraceElement[]>> it2 = it;
                if (a2) {
                    sb.append(stackTraceElement + "\n");
                }
                if (TextUtils.isEmpty(str2)) {
                    if (a(stackTraceElement, f3978a)) {
                        str = stackTraceElement;
                    } else {
                        str = stackTraceElement;
                        if (!a(key.getName(), f3979b)) {
                        }
                    }
                    i4++;
                    str2 = str;
                }
                i6++;
                it = it2;
            }
            Iterator<Map.Entry<Thread, StackTraceElement[]>> it3 = it;
            if (a2) {
                if (!TextUtils.isEmpty(str2)) {
                    String str3 = str2 + a.i.f11174c + key.getName();
                    a aVar = (a) hashMap.get(str3);
                    if (aVar != null) {
                        aVar.a(aVar.a() + 1);
                    } else {
                        aVar = new a(str3, 1, sb.toString(), key.getName());
                    }
                    hashMap.put(str3, aVar);
                }
                if (!TextUtils.isEmpty(sb.toString())) {
                    Log.e("PoolTaskStatistics", "Thread index = " + i5 + "   &&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&&");
                    Log.w("PoolTaskStatistics", sb.toString());
                }
            }
            it = it3;
            i3 = 1;
        }
        if (i4 > f3981d) {
            f3981d = i4;
        }
        if (a2) {
            Log.e("PoolTaskStatistics", "SDK current threads=" + i4 + ", SDK Max threads=" + f3981d + ", Application threads = " + size + ", Application max threads = " + f3982e);
            Iterator it4 = hashMap.entrySet().iterator();
            while (it4.hasNext()) {
                Log.i("PoolTaskStatistics", ((a) ((Map.Entry) it4.next()).getValue()).toString());
            }
        }
        i2.a(new com.bytedance.sdk.component.g.b.a(i4, f3981d, size, f3982e));
    }

    private static boolean a(String str, String[] strArr) {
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
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public int f3983a;

        /* renamed from: b, reason: collision with root package name */
        public String f3984b;

        /* renamed from: c, reason: collision with root package name */
        public String f3985c;

        /* renamed from: d, reason: collision with root package name */
        public String f3986d;

        public a(String str, int i2, String str2, String str3) {
            this.f3985c = str;
            this.f3983a = i2;
            this.f3986d = str2;
            this.f3984b = str3;
        }

        public void a(int i2) {
            this.f3983a = i2;
        }

        public int a() {
            return this.f3983a;
        }

        public String toString() {
            return "ThreadModel{times=" + this.f3983a + ", name='" + this.f3984b + "', lastStackStack='" + this.f3985c + "'}";
        }
    }
}
