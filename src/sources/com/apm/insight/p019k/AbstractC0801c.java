package com.apm.insight.p019k;

import com.apm.insight.CrashType;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.apm.insight.k.c */
/* loaded from: classes.dex */
public abstract class AbstractC0801c {

    /* renamed from: a */
    private static ConcurrentLinkedQueue<AbstractC0801c> f1264a = new ConcurrentLinkedQueue<>();

    /* renamed from: com.apm.insight.k.c$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a */
        static final /* synthetic */ int[] f1265a;

        static {
            int[] iArr = new int[CrashType.values().length];
            f1265a = iArr;
            try {
                iArr[CrashType.JAVA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1265a[CrashType.LAUNCH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1265a[CrashType.NATIVE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* renamed from: com.apm.insight.k.c$a */
    public static class a {

        /* renamed from: a */
        private JSONObject f1266a;

        /* renamed from: b */
        private JSONObject f1267b;

        /* renamed from: c */
        private CrashType f1268c;

        a(JSONObject jSONObject, CrashType crashType) {
            this.f1268c = crashType;
            if (crashType == CrashType.LAUNCH) {
                this.f1266a = ((JSONArray) jSONObject.opt("data")).optJSONObject(0);
            } else {
                this.f1266a = jSONObject;
            }
            this.f1267b = jSONObject.optJSONObject("header");
        }

        /* renamed from: a */
        public String m1551a() {
            return this.f1266a.optString("crash_thread_name", null);
        }

        /* renamed from: b */
        public long m1552b() {
            return this.f1266a.optInt("app_start_time", -1);
        }

        /* renamed from: c */
        public String m1553c() {
            int i2 = AnonymousClass1.f1265a[this.f1268c.ordinal()];
            if (i2 == 1) {
                return this.f1266a.optString("data", null);
            }
            if (i2 == 2) {
                return this.f1266a.optString("stack", null);
            }
            if (i2 != 3) {
                return null;
            }
            return this.f1266a.optString("data", null);
        }
    }

    /* renamed from: a */
    static void m1549a(CrashType crashType, JSONObject jSONObject) {
        ConcurrentLinkedQueue<AbstractC0801c> concurrentLinkedQueue = f1264a;
        if (concurrentLinkedQueue == null || concurrentLinkedQueue.isEmpty()) {
            return;
        }
        a aVar = new a(jSONObject, crashType);
        while (!f1264a.isEmpty()) {
            AbstractC0801c poll = f1264a.poll();
            if (poll != null) {
                poll.m1550a(crashType, aVar);
            }
        }
        f1264a = null;
    }

    /* renamed from: a */
    public abstract void m1550a(CrashType crashType, a aVar);
}
