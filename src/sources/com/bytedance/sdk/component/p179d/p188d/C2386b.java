package com.bytedance.sdk.component.p179d.p188d;

import com.bytedance.sdk.component.p179d.EnumC2414u;
import com.bytedance.sdk.component.p179d.InterfaceC2399f;
import com.bytedance.sdk.component.p179d.p182c.C2375c;
import com.bytedance.sdk.component.p179d.p182c.p187c.C2376a;

/* compiled from: BytesVisitor.java */
/* renamed from: com.bytedance.sdk.component.d.d.b */
/* loaded from: classes2.dex */
public class C2386b implements InterfaceC2393i {

    /* renamed from: a */
    private byte[] f8237a;

    /* renamed from: b */
    private InterfaceC2399f f8238b;

    @Override // com.bytedance.sdk.component.p179d.p188d.InterfaceC2393i
    /* renamed from: a */
    public String mo12738a() {
        return "image_type";
    }

    public C2386b(byte[] bArr, InterfaceC2399f interfaceC2399f) {
        this.f8237a = bArr;
        this.f8238b = interfaceC2399f;
    }

    @Override // com.bytedance.sdk.component.p179d.p188d.InterfaceC2393i
    /* renamed from: a */
    public void mo12739a(C2375c c2375c) {
        InterfaceC2393i c2397m;
        EnumC2414u m12629l = c2375c.m12629l();
        c2375c.m12612a(this.f8237a.length);
        int i2 = AnonymousClass1.f8239a[m12629l.ordinal()];
        if (i2 == 1) {
            byte[] bArr = this.f8237a;
            c2397m = new C2397m(bArr, this.f8238b, C2376a.m12641b(bArr));
        } else if (i2 != 3) {
            boolean m12641b = C2376a.m12641b(this.f8237a);
            if (m12641b) {
                c2397m = new C2397m(this.f8237a, this.f8238b, m12641b);
            } else if (C2376a.m12640a(this.f8237a)) {
                c2397m = new C2389e(this.f8237a, this.f8238b);
            } else {
                c2397m = new C2397m(this.f8237a, this.f8238b, m12641b);
            }
        } else if (C2376a.m12640a(this.f8237a)) {
            c2397m = new C2389e(this.f8237a, this.f8238b);
        } else if (this.f8238b == null) {
            c2397m = new C2395k();
        } else {
            c2397m = new C2392h(1001, "not image format", null);
        }
        c2375c.m12617a(c2397m);
    }

    /* compiled from: BytesVisitor.java */
    /* renamed from: com.bytedance.sdk.component.d.d.b$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a */
        static final /* synthetic */ int[] f8239a;

        static {
            int[] iArr = new int[EnumC2414u.values().length];
            f8239a = iArr;
            try {
                iArr[EnumC2414u.RAW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8239a[EnumC2414u.AUTO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f8239a[EnumC2414u.BITMAP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }
}
