package com.apm.insight.runtime.p021a;

import android.content.Context;
import com.apm.insight.C0761c;
import com.apm.insight.C0790i;
import com.apm.insight.CrashType;
import com.apm.insight.entity.C0772a;
import com.apm.insight.entity.Header;
import com.apm.insight.runtime.p021a.AbstractC0848c;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;

/* renamed from: com.apm.insight.runtime.a.f */
/* loaded from: classes.dex */
public class C0851f {

    /* renamed from: a */
    private static volatile C0851f f1443a;

    /* renamed from: b */
    private Context f1444b;

    /* renamed from: c */
    private Map<CrashType, AbstractC0848c> f1445c = new HashMap();

    /* renamed from: d */
    private C0847b f1446d;

    /* renamed from: e */
    private C0849d f1447e;

    /* renamed from: com.apm.insight.runtime.a.f$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a */
        static final /* synthetic */ int[] f1448a;

        static {
            int[] iArr = new int[CrashType.values().length];
            f1448a = iArr;
            try {
                iArr[CrashType.JAVA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1448a[CrashType.LAUNCH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1448a[CrashType.NATIVE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f1448a[CrashType.ANR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f1448a[CrashType.DART.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f1448a[CrashType.CUSTOM_JAVA.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f1448a[CrashType.BLOCK.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f1448a[CrashType.ENSURE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    private C0851f(Context context) {
        this.f1444b = context;
        try {
            this.f1446d = C0847b.m1979d();
            this.f1447e = new C0849d(this.f1444b);
        } catch (Throwable th) {
            C0761c.m1259a().m1267a("NPTH_CATCH", th);
        }
    }

    /* renamed from: a */
    private AbstractC0848c m2027a(CrashType crashType) {
        AbstractC0848c abstractC0848c = this.f1445c.get(crashType);
        if (abstractC0848c != null) {
            return abstractC0848c;
        }
        switch (AnonymousClass1.f1448a[crashType.ordinal()]) {
            case 1:
                abstractC0848c = new C0855j(this.f1444b, this.f1446d, this.f1447e);
                break;
            case 2:
                abstractC0848c = new C0856k(this.f1444b, this.f1446d, this.f1447e);
                break;
            case 3:
                abstractC0848c = new C0857l(this.f1444b, this.f1446d, this.f1447e);
                break;
            case 4:
                abstractC0848c = new C0846a(this.f1444b, this.f1446d, this.f1447e);
                break;
            case 5:
                abstractC0848c = new C0853h(this.f1444b, this.f1446d, this.f1447e);
                break;
            case 6:
                abstractC0848c = new C0852g(this.f1444b, this.f1446d, this.f1447e);
                break;
            case 7:
                abstractC0848c = new C0850e(this.f1444b, this.f1446d, this.f1447e);
                break;
            case 8:
                abstractC0848c = new C0854i(this.f1444b, this.f1446d, this.f1447e);
                break;
        }
        if (abstractC0848c != null) {
            this.f1445c.put(crashType, abstractC0848c);
        }
        return abstractC0848c;
    }

    /* renamed from: a */
    public static C0851f m2028a() {
        if (f1443a == null) {
            Context m1486g = C0790i.m1486g();
            if (m1486g == null) {
                throw new IllegalArgumentException("NpthBus not init");
            }
            f1443a = new C0851f(m1486g);
        }
        return f1443a;
    }

    /* renamed from: a */
    public C0772a m2029a(CrashType crashType, C0772a c0772a) {
        AbstractC0848c m2027a;
        return (crashType == null || (m2027a = m2027a(crashType)) == null) ? c0772a : m2027a.m2012a(c0772a, null, false);
    }

    /* renamed from: a */
    public C0772a m2030a(CrashType crashType, C0772a c0772a, AbstractC0848c.a aVar, boolean z) {
        AbstractC0848c m2027a;
        return (crashType == null || (m2027a = m2027a(crashType)) == null) ? c0772a : m2027a.m2012a(c0772a, aVar, z);
    }

    /* renamed from: a */
    public C0772a m2031a(List<C0772a> list, JSONArray jSONArray) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        C0772a c0772a = new C0772a();
        JSONArray jSONArray2 = new JSONArray();
        Iterator<C0772a> it = list.iterator();
        while (it.hasNext()) {
            jSONArray2.put(it.next().m1343h());
        }
        c0772a.m1329a("data", (Object) jSONArray2);
        c0772a.m1329a("all_data", (Object) jSONArray);
        Header m1285a = Header.m1285a(this.f1444b);
        Header.m1287a(m1285a);
        m1285a.m1305c();
        m1285a.m1306d();
        m1285a.m1307e();
        Header.m1290b(m1285a);
        c0772a.m1322a(m1285a);
        return c0772a;
    }
}
