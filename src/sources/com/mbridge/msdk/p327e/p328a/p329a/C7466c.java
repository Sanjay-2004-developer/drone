package com.mbridge.msdk.p327e.p328a.p329a;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* compiled from: ByteArrayPool.java */
/* renamed from: com.mbridge.msdk.e.a.a.c */
/* loaded from: classes3.dex */
public final class C7466c {

    /* renamed from: a */
    protected static final Comparator<byte[]> f19855a = new Comparator<byte[]>() { // from class: com.mbridge.msdk.e.a.a.c.1
        @Override // java.util.Comparator
        public final /* bridge */ /* synthetic */ int compare(byte[] bArr, byte[] bArr2) {
            return bArr.length - bArr2.length;
        }
    };

    /* renamed from: b */
    private final List<byte[]> f19856b = new ArrayList();

    /* renamed from: c */
    private final List<byte[]> f19857c = new ArrayList(64);

    /* renamed from: d */
    private int f19858d = 0;

    /* renamed from: e */
    private final int f19859e;

    public C7466c(int i2) {
        this.f19859e = i2;
    }

    /* renamed from: a */
    public final synchronized byte[] m24802a(int i2) {
        for (int i3 = 0; i3 < this.f19857c.size(); i3++) {
            byte[] bArr = this.f19857c.get(i3);
            if (bArr.length >= i2) {
                this.f19858d -= bArr.length;
                this.f19857c.remove(i3);
                this.f19856b.remove(bArr);
                return bArr;
            }
        }
        return new byte[i2];
    }

    /* renamed from: a */
    public final synchronized void m24801a(byte[] bArr) {
        if (bArr != null) {
            if (bArr.length <= this.f19859e) {
                this.f19856b.add(bArr);
                int binarySearch = Collections.binarySearch(this.f19857c, bArr, f19855a);
                if (binarySearch < 0) {
                    binarySearch = (-binarySearch) - 1;
                }
                this.f19857c.add(binarySearch, bArr);
                this.f19858d += bArr.length;
                m24800a();
            }
        }
    }

    /* renamed from: a */
    private synchronized void m24800a() {
        while (this.f19858d > this.f19859e) {
            byte[] remove = this.f19856b.remove(0);
            this.f19857c.remove(remove);
            this.f19858d -= remove.length;
        }
    }
}
