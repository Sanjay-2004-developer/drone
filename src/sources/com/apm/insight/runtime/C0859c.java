package com.apm.insight.runtime;

import com.apm.insight.CrashType;
import com.apm.insight.ICrashCallback;
import com.apm.insight.IOOMCallback;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: com.apm.insight.runtime.c */
/* loaded from: classes.dex */
public class C0859c {

    /* renamed from: a */
    private final List<ICrashCallback> f1451a = new CopyOnWriteArrayList();

    /* renamed from: b */
    private final List<ICrashCallback> f1452b = new CopyOnWriteArrayList();

    /* renamed from: c */
    private final List<ICrashCallback> f1453c = new CopyOnWriteArrayList();

    /* renamed from: d */
    private final List<ICrashCallback> f1454d = new CopyOnWriteArrayList();

    /* renamed from: e */
    private final List<IOOMCallback> f1455e = new CopyOnWriteArrayList();

    /* renamed from: com.apm.insight.runtime.c$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a */
        static final /* synthetic */ int[] f1456a;

        static {
            int[] iArr = new int[CrashType.values().length];
            f1456a = iArr;
            try {
                iArr[CrashType.ALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1456a[CrashType.ANR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1456a[CrashType.JAVA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f1456a[CrashType.LAUNCH.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f1456a[CrashType.NATIVE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* renamed from: a */
    public List<IOOMCallback> m2036a() {
        return this.f1455e;
    }

    /* renamed from: a */
    void m2037a(ICrashCallback iCrashCallback, CrashType crashType) {
        List<ICrashCallback> list;
        int i2 = AnonymousClass1.f1456a[crashType.ordinal()];
        if (i2 == 1) {
            this.f1451a.add(iCrashCallback);
            this.f1452b.add(iCrashCallback);
            this.f1453c.add(iCrashCallback);
        } else if (i2 != 2) {
            if (i2 == 3) {
                list = this.f1452b;
            } else if (i2 == 4) {
                list = this.f1451a;
            } else if (i2 != 5) {
                return;
            } else {
                list = this.f1453c;
            }
            list.add(iCrashCallback);
        }
        list = this.f1454d;
        list.add(iCrashCallback);
    }

    /* renamed from: a */
    void m2038a(IOOMCallback iOOMCallback) {
        this.f1455e.add(iOOMCallback);
    }

    /* renamed from: b */
    public List<ICrashCallback> m2039b() {
        return this.f1451a;
    }

    /* renamed from: b */
    void m2040b(ICrashCallback iCrashCallback, CrashType crashType) {
        List<ICrashCallback> list;
        int i2 = AnonymousClass1.f1456a[crashType.ordinal()];
        if (i2 == 1) {
            this.f1451a.remove(iCrashCallback);
            this.f1452b.remove(iCrashCallback);
            this.f1453c.remove(iCrashCallback);
        } else if (i2 != 2) {
            if (i2 == 3) {
                list = this.f1452b;
            } else if (i2 == 4) {
                list = this.f1451a;
            } else if (i2 != 5) {
                return;
            } else {
                list = this.f1453c;
            }
            list.remove(iCrashCallback);
        }
        list = this.f1454d;
        list.remove(iCrashCallback);
    }

    /* renamed from: b */
    void m2041b(IOOMCallback iOOMCallback) {
        this.f1455e.remove(iOOMCallback);
    }

    /* renamed from: c */
    public List<ICrashCallback> m2042c() {
        return this.f1452b;
    }

    /* renamed from: d */
    public List<ICrashCallback> m2043d() {
        return this.f1453c;
    }

    /* renamed from: e */
    public List<ICrashCallback> m2044e() {
        return this.f1454d;
    }
}
