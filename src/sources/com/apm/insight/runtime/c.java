package com.apm.insight.runtime;

import com.apm.insight.CrashType;
import com.apm.insight.ICrashCallback;
import com.apm.insight.IOOMCallback;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private final List<ICrashCallback> f1279a = new CopyOnWriteArrayList();

    /* renamed from: b, reason: collision with root package name */
    private final List<ICrashCallback> f1280b = new CopyOnWriteArrayList();

    /* renamed from: c, reason: collision with root package name */
    private final List<ICrashCallback> f1281c = new CopyOnWriteArrayList();

    /* renamed from: d, reason: collision with root package name */
    private final List<ICrashCallback> f1282d = new CopyOnWriteArrayList();

    /* renamed from: e, reason: collision with root package name */
    private final List<IOOMCallback> f1283e = new CopyOnWriteArrayList();

    /* renamed from: com.apm.insight.runtime.c$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f1284a;

        static {
            int[] iArr = new int[CrashType.values().length];
            f1284a = iArr;
            try {
                iArr[CrashType.ALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1284a[CrashType.ANR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1284a[CrashType.JAVA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f1284a[CrashType.LAUNCH.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f1284a[CrashType.NATIVE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public List<IOOMCallback> a() {
        return this.f1283e;
    }

    void a(ICrashCallback iCrashCallback, CrashType crashType) {
        List<ICrashCallback> list;
        int i2 = AnonymousClass1.f1284a[crashType.ordinal()];
        if (i2 == 1) {
            this.f1279a.add(iCrashCallback);
            this.f1280b.add(iCrashCallback);
            this.f1281c.add(iCrashCallback);
        } else if (i2 != 2) {
            if (i2 == 3) {
                list = this.f1280b;
            } else if (i2 == 4) {
                list = this.f1279a;
            } else if (i2 != 5) {
                return;
            } else {
                list = this.f1281c;
            }
            list.add(iCrashCallback);
        }
        list = this.f1282d;
        list.add(iCrashCallback);
    }

    void a(IOOMCallback iOOMCallback) {
        this.f1283e.add(iOOMCallback);
    }

    public List<ICrashCallback> b() {
        return this.f1279a;
    }

    void b(ICrashCallback iCrashCallback, CrashType crashType) {
        List<ICrashCallback> list;
        int i2 = AnonymousClass1.f1284a[crashType.ordinal()];
        if (i2 == 1) {
            this.f1279a.remove(iCrashCallback);
            this.f1280b.remove(iCrashCallback);
            this.f1281c.remove(iCrashCallback);
        } else if (i2 != 2) {
            if (i2 == 3) {
                list = this.f1280b;
            } else if (i2 == 4) {
                list = this.f1279a;
            } else if (i2 != 5) {
                return;
            } else {
                list = this.f1281c;
            }
            list.remove(iCrashCallback);
        }
        list = this.f1282d;
        list.remove(iCrashCallback);
    }

    void b(IOOMCallback iOOMCallback) {
        this.f1283e.remove(iOOMCallback);
    }

    public List<ICrashCallback> c() {
        return this.f1280b;
    }

    public List<ICrashCallback> d() {
        return this.f1281c;
    }

    public List<ICrashCallback> e() {
        return this.f1282d;
    }
}
