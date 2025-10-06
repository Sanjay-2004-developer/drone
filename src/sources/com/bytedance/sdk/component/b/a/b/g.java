package com.bytedance.sdk.component.b.a.b;

import java.util.Arrays;

/* compiled from: SegmentedByteString.java */
/* loaded from: classes2.dex */
final class g extends d {

    /* renamed from: g, reason: collision with root package name */
    final transient byte[][] f3310g;

    /* renamed from: h, reason: collision with root package name */
    final transient int[] f3311h;

    g(a aVar, int i2) {
        super(null);
        i.a(aVar.f3294b, 0L, i2);
        e eVar = aVar.f3293a;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (i4 < i2) {
            if (eVar.f3303c == eVar.f3302b) {
                throw new AssertionError("s.limit == s.pos");
            }
            i4 += eVar.f3303c - eVar.f3302b;
            i5++;
            eVar = eVar.f3306f;
        }
        this.f3310g = new byte[i5][];
        this.f3311h = new int[i5 * 2];
        e eVar2 = aVar.f3293a;
        int i6 = 0;
        while (i3 < i2) {
            this.f3310g[i6] = eVar2.f3301a;
            i3 += eVar2.f3303c - eVar2.f3302b;
            if (i3 > i2) {
                i3 = i2;
            }
            int[] iArr = this.f3311h;
            iArr[i6] = i3;
            iArr[this.f3310g.length + i6] = eVar2.f3302b;
            eVar2.f3304d = true;
            i6++;
            eVar2 = eVar2.f3306f;
        }
    }

    @Override // com.bytedance.sdk.component.b.a.b.d
    public String a() {
        return e().a();
    }

    @Override // com.bytedance.sdk.component.b.a.b.d
    public String b() {
        return e().b();
    }

    @Override // com.bytedance.sdk.component.b.a.b.d
    public d a(int i2, int i3) {
        return e().a(i2, i3);
    }

    @Override // com.bytedance.sdk.component.b.a.b.d
    public byte a(int i2) {
        i.a(this.f3311h[this.f3310g.length - 1], i2, 1L);
        int b2 = b(i2);
        int i3 = b2 == 0 ? 0 : this.f3311h[b2 - 1];
        int[] iArr = this.f3311h;
        byte[][] bArr = this.f3310g;
        return bArr[b2][(i2 - i3) + iArr[bArr.length + b2]];
    }

    private int b(int i2) {
        int binarySearch = Arrays.binarySearch(this.f3311h, 0, this.f3310g.length, i2 + 1);
        return binarySearch >= 0 ? binarySearch : ~binarySearch;
    }

    @Override // com.bytedance.sdk.component.b.a.b.d
    public int c() {
        return this.f3311h[this.f3310g.length - 1];
    }

    @Override // com.bytedance.sdk.component.b.a.b.d
    public byte[] d() {
        int[] iArr = this.f3311h;
        byte[][] bArr = this.f3310g;
        byte[] bArr2 = new byte[iArr[bArr.length - 1]];
        int length = bArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            int[] iArr2 = this.f3311h;
            int i4 = iArr2[length + i2];
            int i5 = iArr2[i2];
            System.arraycopy(this.f3310g[i2], i4, bArr2, i3, i5 - i3);
            i2++;
            i3 = i5;
        }
        return bArr2;
    }

    @Override // com.bytedance.sdk.component.b.a.b.d
    public boolean a(int i2, d dVar, int i3, int i4) {
        if (i2 < 0 || i2 > c() - i4) {
            return false;
        }
        int b2 = b(i2);
        while (i4 > 0) {
            int i5 = b2 == 0 ? 0 : this.f3311h[b2 - 1];
            int min = Math.min(i4, ((this.f3311h[b2] - i5) + i5) - i2);
            int[] iArr = this.f3311h;
            byte[][] bArr = this.f3310g;
            if (!dVar.a(i3, bArr[b2], (i2 - i5) + iArr[bArr.length + b2], min)) {
                return false;
            }
            i2 += min;
            i3 += min;
            i4 -= min;
            b2++;
        }
        return true;
    }

    @Override // com.bytedance.sdk.component.b.a.b.d
    public boolean a(int i2, byte[] bArr, int i3, int i4) {
        if (i2 < 0 || i2 > c() - i4 || i3 < 0 || i3 > bArr.length - i4) {
            return false;
        }
        int b2 = b(i2);
        while (i4 > 0) {
            int i5 = b2 == 0 ? 0 : this.f3311h[b2 - 1];
            int min = Math.min(i4, ((this.f3311h[b2] - i5) + i5) - i2);
            int[] iArr = this.f3311h;
            byte[][] bArr2 = this.f3310g;
            if (!i.a(bArr2[b2], (i2 - i5) + iArr[bArr2.length + b2], bArr, i3, min)) {
                return false;
            }
            i2 += min;
            i3 += min;
            i4 -= min;
            b2++;
        }
        return true;
    }

    private d e() {
        return new d(d());
    }

    @Override // com.bytedance.sdk.component.b.a.b.d
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (dVar.c() == c() && a(0, dVar, 0, c())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.sdk.component.b.a.b.d
    public int hashCode() {
        int i2 = this.f3299e;
        if (i2 != 0) {
            return i2;
        }
        int length = this.f3310g.length;
        int i3 = 0;
        int i4 = 0;
        int i5 = 1;
        while (i3 < length) {
            byte[] bArr = this.f3310g[i3];
            int[] iArr = this.f3311h;
            int i6 = iArr[length + i3];
            int i7 = iArr[i3];
            int i8 = (i7 - i4) + i6;
            while (i6 < i8) {
                i5 = (i5 * 31) + bArr[i6];
                i6++;
            }
            i3++;
            i4 = i7;
        }
        this.f3299e = i5;
        return i5;
    }

    @Override // com.bytedance.sdk.component.b.a.b.d
    public String toString() {
        return e().toString();
    }
}
