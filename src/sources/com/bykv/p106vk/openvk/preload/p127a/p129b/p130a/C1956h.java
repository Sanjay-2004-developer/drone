package com.bykv.p106vk.openvk.preload.p127a.p129b.p130a;

import com.bykv.p106vk.openvk.preload.p127a.AbstractC1999t;
import com.bykv.p106vk.openvk.preload.p127a.C1985f;
import com.bykv.p106vk.openvk.preload.p127a.InterfaceC2000u;
import com.bykv.p106vk.openvk.preload.p127a.p129b.C1972h;
import com.bykv.p106vk.openvk.preload.p127a.p133c.C1978a;
import com.bykv.p106vk.openvk.preload.p127a.p134d.C1980a;
import com.bykv.p106vk.openvk.preload.p127a.p134d.C1982c;
import com.bykv.p106vk.openvk.preload.p127a.p134d.EnumC1981b;
import java.io.IOException;
import java.util.ArrayList;

/* compiled from: ObjectTypeAdapter.java */
/* renamed from: com.bykv.vk.openvk.preload.a.b.a.h */
/* loaded from: classes.dex */
public final class C1956h extends AbstractC1999t<Object> {

    /* renamed from: a */
    public static final InterfaceC2000u f6235a = new InterfaceC2000u() { // from class: com.bykv.vk.openvk.preload.a.b.a.h.1
        @Override // com.bykv.p106vk.openvk.preload.p127a.InterfaceC2000u
        /* renamed from: a */
        public final <T> AbstractC1999t<T> mo10730a(C1985f c1985f, C1978a<T> c1978a) {
            if (c1978a.f6427b == Object.class) {
                return new C1956h(c1985f);
            }
            return null;
        }
    };

    /* renamed from: b */
    private final C1985f f6236b;

    C1956h(C1985f c1985f) {
        this.f6236b = c1985f;
    }

    /* compiled from: ObjectTypeAdapter.java */
    /* renamed from: com.bykv.vk.openvk.preload.a.b.a.h$2, reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {

        /* renamed from: a */
        static final /* synthetic */ int[] f6237a;

        static {
            int[] iArr = new int[EnumC1981b.values().length];
            f6237a = iArr;
            try {
                iArr[EnumC1981b.BEGIN_ARRAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6237a[EnumC1981b.BEGIN_OBJECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6237a[EnumC1981b.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f6237a[EnumC1981b.NUMBER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f6237a[EnumC1981b.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f6237a[EnumC1981b.NULL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    @Override // com.bykv.p106vk.openvk.preload.p127a.AbstractC1999t
    /* renamed from: a */
    public final Object mo10716a(C1980a c1980a) throws IOException {
        switch (AnonymousClass2.f6237a[c1980a.mo10746f().ordinal()]) {
            case 1:
                ArrayList arrayList = new ArrayList();
                c1980a.mo10739a();
                while (c1980a.mo10745e()) {
                    arrayList.add(mo10716a(c1980a));
                }
                c1980a.mo10742b();
                return arrayList;
            case 2:
                C1972h c1972h = new C1972h();
                c1980a.mo10743c();
                while (c1980a.mo10745e()) {
                    c1972h.put(c1980a.mo10748h(), mo10716a(c1980a));
                }
                c1980a.mo10744d();
                return c1972h;
            case 3:
                return c1980a.mo10749i();
            case 4:
                return Double.valueOf(c1980a.mo10752l());
            case 5:
                return Boolean.valueOf(c1980a.mo10750j());
            case 6:
                c1980a.mo10751k();
                return null;
            default:
                throw new IllegalStateException();
        }
    }

    @Override // com.bykv.p106vk.openvk.preload.p127a.AbstractC1999t
    /* renamed from: a */
    public final void mo10717a(C1982c c1982c, Object obj) throws IOException {
        if (obj == null) {
            c1982c.mo10769e();
            return;
        }
        AbstractC1999t m10894a = this.f6236b.m10894a((Class) obj.getClass());
        if (m10894a instanceof C1956h) {
            c1982c.mo10767c();
            c1982c.mo10768d();
        } else {
            m10894a.mo10717a(c1982c, obj);
        }
    }
}
