package com.bykv.p106vk.openvk.preload.geckox.p143c;

import com.bykv.p106vk.openvk.preload.p127a.AbstractC1999t;
import com.bykv.p106vk.openvk.preload.p127a.C1994o;
import com.bykv.p106vk.openvk.preload.p127a.p134d.C1980a;
import com.bykv.p106vk.openvk.preload.p127a.p134d.C1982c;
import com.bykv.p106vk.openvk.preload.p127a.p134d.EnumC1981b;
import java.io.IOException;

/* compiled from: BooleanTypeAdapter.java */
/* renamed from: com.bykv.vk.openvk.preload.geckox.c.a */
/* loaded from: classes.dex */
public final class C2041a extends AbstractC1999t<Boolean> {
    @Override // com.bykv.p106vk.openvk.preload.p127a.AbstractC1999t
    /* renamed from: a */
    public final /* synthetic */ void mo10717a(C1982c c1982c, Boolean bool) throws IOException {
        Boolean bool2 = bool;
        if (bool2 == null) {
            c1982c.mo10769e();
        } else {
            c1982c.mo10761a(bool2);
        }
    }

    /* compiled from: BooleanTypeAdapter.java */
    /* renamed from: com.bykv.vk.openvk.preload.geckox.c.a$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a */
        static final /* synthetic */ int[] f6651a;

        static {
            int[] iArr = new int[EnumC1981b.values().length];
            f6651a = iArr;
            try {
                iArr[EnumC1981b.BOOLEAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6651a[EnumC1981b.NULL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6651a[EnumC1981b.NUMBER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    @Override // com.bykv.p106vk.openvk.preload.p127a.AbstractC1999t
    /* renamed from: a */
    public final /* synthetic */ Boolean mo10716a(C1980a c1980a) throws IOException {
        EnumC1981b mo10746f = c1980a.mo10746f();
        int i2 = AnonymousClass1.f6651a[mo10746f.ordinal()];
        if (i2 == 1) {
            return Boolean.valueOf(c1980a.mo10750j());
        }
        if (i2 == 2) {
            c1980a.mo10751k();
            return null;
        }
        if (i2 == 3) {
            return Boolean.valueOf(c1980a.mo10754n() != 0);
        }
        throw new C1994o("Expected BOOLEAN or NUMBER but was ".concat(String.valueOf(mo10746f)));
    }
}
