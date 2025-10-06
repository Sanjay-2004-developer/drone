package com.apm.insight.k;

import com.apm.insight.CrashType;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    private static ConcurrentLinkedQueue<c> f1101a = new ConcurrentLinkedQueue<>();

    /* renamed from: com.apm.insight.k.c$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f1102a;

        static {
            int[] iArr = new int[CrashType.values().length];
            f1102a = iArr;
            try {
                iArr[CrashType.JAVA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1102a[CrashType.LAUNCH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1102a[CrashType.NATIVE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private JSONObject f1103a;

        /* renamed from: b, reason: collision with root package name */
        private JSONObject f1104b;

        /* renamed from: c, reason: collision with root package name */
        private CrashType f1105c;

        a(JSONObject jSONObject, CrashType crashType) {
            this.f1105c = crashType;
            if (crashType == CrashType.LAUNCH) {
                this.f1103a = ((JSONArray) jSONObject.opt("data")).optJSONObject(0);
            } else {
                this.f1103a = jSONObject;
            }
            this.f1104b = jSONObject.optJSONObject("header");
        }

        public String a() {
            return this.f1103a.optString("crash_thread_name", null);
        }

        public long b() {
            return this.f1103a.optInt("app_start_time", -1);
        }

        public String c() {
            int i2 = AnonymousClass1.f1102a[this.f1105c.ordinal()];
            if (i2 == 1) {
                return this.f1103a.optString("data", null);
            }
            if (i2 == 2) {
                return this.f1103a.optString("stack", null);
            }
            if (i2 != 3) {
                return null;
            }
            return this.f1103a.optString("data", null);
        }
    }

    static void a(CrashType crashType, JSONObject jSONObject) {
        ConcurrentLinkedQueue<c> concurrentLinkedQueue = f1101a;
        if (concurrentLinkedQueue == null || concurrentLinkedQueue.isEmpty()) {
            return;
        }
        a aVar = new a(jSONObject, crashType);
        while (!f1101a.isEmpty()) {
            c poll = f1101a.poll();
            if (poll != null) {
                poll.a(crashType, aVar);
            }
        }
        f1101a = null;
    }

    public abstract void a(CrashType crashType, a aVar);
}
