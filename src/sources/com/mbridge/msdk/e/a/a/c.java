package com.mbridge.msdk.e.a.a;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* compiled from: ByteArrayPool.java */
/* loaded from: classes3.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    protected static final Comparator<byte[]> f13047a = new Comparator<byte[]>() { // from class: com.mbridge.msdk.e.a.a.c.1
        @Override // java.util.Comparator
        public final /* bridge */ /* synthetic */ int compare(byte[] bArr, byte[] bArr2) {
            return bArr.length - bArr2.length;
        }
    };

    /* renamed from: b, reason: collision with root package name */
    private final List<byte[]> f13048b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    private final List<byte[]> f13049c = new ArrayList(64);

    /* renamed from: d, reason: collision with root package name */
    private int f13050d = 0;

    /* renamed from: e, reason: collision with root package name */
    private final int f13051e;

    public c(int i2) {
        this.f13051e = i2;
    }

    public final synchronized byte[] a(int i2) {
        for (int i3 = 0; i3 < this.f13049c.size(); i3++) {
            byte[] bArr = this.f13049c.get(i3);
            if (bArr.length >= i2) {
                this.f13050d -= bArr.length;
                this.f13049c.remove(i3);
                this.f13048b.remove(bArr);
                return bArr;
            }
        }
        return new byte[i2];
    }

    public final synchronized void a(byte[] bArr) {
        if (bArr != null) {
            if (bArr.length <= this.f13051e) {
                this.f13048b.add(bArr);
                int binarySearch = Collections.binarySearch(this.f13049c, bArr, f13047a);
                if (binarySearch < 0) {
                    binarySearch = (-binarySearch) - 1;
                }
                this.f13049c.add(binarySearch, bArr);
                this.f13050d += bArr.length;
                a();
            }
        }
    }

    private synchronized void a() {
        while (this.f13050d > this.f13051e) {
            byte[] remove = this.f13048b.remove(0);
            this.f13049c.remove(remove);
            this.f13050d -= remove.length;
        }
    }
}
