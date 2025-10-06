package com.bytedance.sdk.component.p173b.p174a.p177b;

import java.util.Arrays;

/* compiled from: SegmentedByteString.java */
/* renamed from: com.bytedance.sdk.component.b.a.b.g */
/* loaded from: classes2.dex */
final class C2329g extends C2326d {

    /* renamed from: g */
    final transient byte[][] f7952g;

    /* renamed from: h */
    final transient int[] f7953h;

    C2329g(C2323a c2323a, int i2) {
        super(null);
        C2331i.m12381a(c2323a.f7936b, 0L, i2);
        C2327e c2327e = c2323a.f7935a;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (i4 < i2) {
            if (c2327e.f7945c == c2327e.f7944b) {
                throw new AssertionError("s.limit == s.pos");
            }
            i4 += c2327e.f7945c - c2327e.f7944b;
            i5++;
            c2327e = c2327e.f7948f;
        }
        this.f7952g = new byte[i5][];
        this.f7953h = new int[i5 * 2];
        C2327e c2327e2 = c2323a.f7935a;
        int i6 = 0;
        while (i3 < i2) {
            this.f7952g[i6] = c2327e2.f7943a;
            i3 += c2327e2.f7945c - c2327e2.f7944b;
            if (i3 > i2) {
                i3 = i2;
            }
            int[] iArr = this.f7953h;
            iArr[i6] = i3;
            iArr[this.f7952g.length + i6] = c2327e2.f7944b;
            c2327e2.f7946d = true;
            i6++;
            c2327e2 = c2327e2.f7948f;
        }
    }

    @Override // com.bytedance.sdk.component.p173b.p174a.p177b.C2326d
    /* renamed from: a */
    public String mo12362a() {
        return m12374e().mo12362a();
    }

    @Override // com.bytedance.sdk.component.p173b.p174a.p177b.C2326d
    /* renamed from: b */
    public String mo12365b() {
        return m12374e().mo12365b();
    }

    @Override // com.bytedance.sdk.component.p173b.p174a.p177b.C2326d
    /* renamed from: a */
    public C2326d mo12361a(int i2, int i3) {
        return m12374e().mo12361a(i2, i3);
    }

    @Override // com.bytedance.sdk.component.p173b.p174a.p177b.C2326d
    /* renamed from: a */
    public byte mo12359a(int i2) {
        C2331i.m12381a(this.f7953h[this.f7952g.length - 1], i2, 1L);
        int m12373b = m12373b(i2);
        int i3 = m12373b == 0 ? 0 : this.f7953h[m12373b - 1];
        int[] iArr = this.f7953h;
        byte[][] bArr = this.f7952g;
        return bArr[m12373b][(i2 - i3) + iArr[bArr.length + m12373b]];
    }

    /* renamed from: b */
    private int m12373b(int i2) {
        int binarySearch = Arrays.binarySearch(this.f7953h, 0, this.f7952g.length, i2 + 1);
        return binarySearch >= 0 ? binarySearch : ~binarySearch;
    }

    @Override // com.bytedance.sdk.component.p173b.p174a.p177b.C2326d
    /* renamed from: c */
    public int mo12366c() {
        return this.f7953h[this.f7952g.length - 1];
    }

    @Override // com.bytedance.sdk.component.p173b.p174a.p177b.C2326d
    /* renamed from: d */
    public byte[] mo12367d() {
        int[] iArr = this.f7953h;
        byte[][] bArr = this.f7952g;
        byte[] bArr2 = new byte[iArr[bArr.length - 1]];
        int length = bArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            int[] iArr2 = this.f7953h;
            int i4 = iArr2[length + i2];
            int i5 = iArr2[i2];
            System.arraycopy(this.f7952g[i2], i4, bArr2, i3, i5 - i3);
            i2++;
            i3 = i5;
        }
        return bArr2;
    }

    @Override // com.bytedance.sdk.component.p173b.p174a.p177b.C2326d
    /* renamed from: a */
    public boolean mo12363a(int i2, C2326d c2326d, int i3, int i4) {
        if (i2 < 0 || i2 > mo12366c() - i4) {
            return false;
        }
        int m12373b = m12373b(i2);
        while (i4 > 0) {
            int i5 = m12373b == 0 ? 0 : this.f7953h[m12373b - 1];
            int min = Math.min(i4, ((this.f7953h[m12373b] - i5) + i5) - i2);
            int[] iArr = this.f7953h;
            byte[][] bArr = this.f7952g;
            if (!c2326d.mo12364a(i3, bArr[m12373b], (i2 - i5) + iArr[bArr.length + m12373b], min)) {
                return false;
            }
            i2 += min;
            i3 += min;
            i4 -= min;
            m12373b++;
        }
        return true;
    }

    @Override // com.bytedance.sdk.component.p173b.p174a.p177b.C2326d
    /* renamed from: a */
    public boolean mo12364a(int i2, byte[] bArr, int i3, int i4) {
        if (i2 < 0 || i2 > mo12366c() - i4 || i3 < 0 || i3 > bArr.length - i4) {
            return false;
        }
        int m12373b = m12373b(i2);
        while (i4 > 0) {
            int i5 = m12373b == 0 ? 0 : this.f7953h[m12373b - 1];
            int min = Math.min(i4, ((this.f7953h[m12373b] - i5) + i5) - i2);
            int[] iArr = this.f7953h;
            byte[][] bArr2 = this.f7952g;
            if (!C2331i.m12383a(bArr2[m12373b], (i2 - i5) + iArr[bArr2.length + m12373b], bArr, i3, min)) {
                return false;
            }
            i2 += min;
            i3 += min;
            i4 -= min;
            m12373b++;
        }
        return true;
    }

    /* renamed from: e */
    private C2326d m12374e() {
        return new C2326d(mo12367d());
    }

    @Override // com.bytedance.sdk.component.p173b.p174a.p177b.C2326d
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C2326d) {
            C2326d c2326d = (C2326d) obj;
            if (c2326d.mo12366c() == mo12366c() && mo12363a(0, c2326d, 0, mo12366c())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.sdk.component.p173b.p174a.p177b.C2326d
    public int hashCode() {
        int i2 = this.f7941e;
        if (i2 != 0) {
            return i2;
        }
        int length = this.f7952g.length;
        int i3 = 0;
        int i4 = 0;
        int i5 = 1;
        while (i3 < length) {
            byte[] bArr = this.f7952g[i3];
            int[] iArr = this.f7953h;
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
        this.f7941e = i5;
        return i5;
    }

    @Override // com.bytedance.sdk.component.p173b.p174a.p177b.C2326d
    public String toString() {
        return m12374e().toString();
    }
}
