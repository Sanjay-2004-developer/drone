package com.ironsource.services;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.globalData.C7047b;
import com.ironsource.services.InterfaceC7303d;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.ironsource.services.f */
/* loaded from: classes3.dex */
class C7305f implements InterfaceC7303d, InterfaceC7303d.a {

    /* renamed from: c */
    private static final int f18640c = 1;

    /* renamed from: a */
    private final Map<IronSource.AD_UNIT, Integer> f18641a = new HashMap();

    /* renamed from: b */
    private final C7047b f18642b = new C7047b();

    /* renamed from: com.ironsource.services.f$a */
    static /* synthetic */ class a {

        /* renamed from: a */
        static final /* synthetic */ int[] f18643a;

        static {
            int[] iArr = new int[IronSource.AD_UNIT.values().length];
            f18643a = iArr;
            try {
                iArr[IronSource.AD_UNIT.REWARDED_VIDEO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f18643a[IronSource.AD_UNIT.INTERSTITIAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f18643a[IronSource.AD_UNIT.BANNER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f18643a[IronSource.AD_UNIT.NATIVE_AD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    C7305f() {
        for (IronSource.AD_UNIT ad_unit : IronSource.AD_UNIT.values()) {
            m23960a(ad_unit, 1);
        }
    }

    /* renamed from: a */
    private void m23960a(IronSource.AD_UNIT ad_unit, int i2) {
        this.f18641a.put(ad_unit, Integer.valueOf(i2));
        int i3 = a.f18643a[ad_unit.ordinal()];
        if (i3 == 1) {
            this.f18642b.m21714d(i2);
            return;
        }
        if (i3 == 2) {
            this.f18642b.m21712b(i2);
        } else if (i3 == 3) {
            this.f18642b.m21711a(i2);
        } else {
            if (i3 != 4) {
                return;
            }
            this.f18642b.m21713c(i2);
        }
    }

    @Override // com.ironsource.services.InterfaceC7303d
    /* renamed from: a */
    public synchronized int mo23949a(IronSource.AD_UNIT ad_unit) {
        int i2 = -1;
        if (ad_unit == null) {
            return -1;
        }
        Integer num = this.f18641a.get(ad_unit);
        if (num != null) {
            i2 = num.intValue();
        }
        return i2;
    }

    @Override // com.ironsource.services.InterfaceC7303d.a
    /* renamed from: b */
    public synchronized void mo23950b(IronSource.AD_UNIT ad_unit) {
        if (ad_unit == null) {
            return;
        }
        m23960a(ad_unit, this.f18641a.get(ad_unit).intValue() + 1);
    }
}
