package com.mbridge.msdk.dycreator.p322d;

import com.mbridge.msdk.dycreator.p326g.AbstractC7451a;
import com.mbridge.msdk.dycreator.p326g.C7453c;
import com.mbridge.msdk.dycreator.p326g.C7454d;
import com.mbridge.msdk.dycreator.p326g.C7456f;
import com.mbridge.msdk.dycreator.p326g.C7458h;

/* compiled from: SubjectFactory.java */
/* renamed from: com.mbridge.msdk.dycreator.d.a */
/* loaded from: classes3.dex */
public final class C7441a {

    /* renamed from: a */
    private static volatile C7441a f19771a;

    /* compiled from: SubjectFactory.java */
    /* renamed from: com.mbridge.msdk.dycreator.d.a$a */
    public enum a {
        VIEW_OBSERVER,
        CLICK_OBSERVER,
        EFFECT_OBSERVER,
        REPORT_OBSERVER
    }

    private C7441a() {
    }

    /* renamed from: a */
    public static C7441a m24751a() {
        if (f19771a == null) {
            synchronized (C7441a.class) {
                if (f19771a == null) {
                    f19771a = new C7441a();
                }
            }
        }
        return f19771a;
    }

    /* compiled from: SubjectFactory.java */
    /* renamed from: com.mbridge.msdk.dycreator.d.a$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a */
        static final /* synthetic */ int[] f19772a;

        static {
            int[] iArr = new int[a.values().length];
            f19772a = iArr;
            try {
                iArr[a.VIEW_OBSERVER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f19772a[a.CLICK_OBSERVER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f19772a[a.EFFECT_OBSERVER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f19772a[a.REPORT_OBSERVER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* renamed from: a */
    public final <T extends AbstractC7451a> T m24752a(a aVar) {
        int i2 = AnonymousClass1.f19772a[aVar.ordinal()];
        if (i2 == 1) {
            return new C7454d();
        }
        if (i2 == 2) {
            return new C7453c();
        }
        if (i2 == 3) {
            return new C7456f();
        }
        if (i2 != 4) {
            return null;
        }
        return new C7458h();
    }
}
