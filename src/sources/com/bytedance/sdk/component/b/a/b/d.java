package com.bytedance.sdk.component.b.a.b;

import com.ironsource.sdk.constants.a;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Arrays;

/* compiled from: ByteString.java */
/* loaded from: classes2.dex */
public class d implements Serializable, Comparable<d> {

    /* renamed from: a, reason: collision with root package name */
    static final char[] f3295a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* renamed from: b, reason: collision with root package name */
    public static final Charset f3296b = Charset.forName(C.UTF8_NAME);

    /* renamed from: c, reason: collision with root package name */
    public static final d f3297c = a(new byte[0]);

    /* renamed from: d, reason: collision with root package name */
    final byte[] f3298d;

    /* renamed from: e, reason: collision with root package name */
    transient int f3299e;

    /* renamed from: f, reason: collision with root package name */
    transient String f3300f;

    d(byte[] bArr) {
        this.f3298d = bArr;
    }

    public static d a(byte... bArr) {
        if (bArr == null) {
            throw new IllegalArgumentException("data == null");
        }
        return new d((byte[]) bArr.clone());
    }

    public String a() {
        String str = this.f3300f;
        if (str != null) {
            return str;
        }
        String str2 = new String(this.f3298d, f3296b);
        this.f3300f = str2;
        return str2;
    }

    public String b() {
        byte[] bArr = this.f3298d;
        char[] cArr = new char[bArr.length * 2];
        int i2 = 0;
        for (byte b2 : bArr) {
            int i3 = i2 + 1;
            char[] cArr2 = f3295a;
            cArr[i2] = cArr2[(b2 >> 4) & 15];
            i2 = i3 + 1;
            cArr[i3] = cArr2[b2 & 15];
        }
        return new String(cArr);
    }

    public d a(int i2, int i3) {
        if (i2 < 0) {
            throw new IllegalArgumentException("beginIndex < 0");
        }
        byte[] bArr = this.f3298d;
        if (i3 > bArr.length) {
            throw new IllegalArgumentException("endIndex > length(" + this.f3298d.length + ")");
        }
        int i4 = i3 - i2;
        if (i4 < 0) {
            throw new IllegalArgumentException("endIndex < beginIndex");
        }
        if (i2 == 0 && i3 == bArr.length) {
            return this;
        }
        byte[] bArr2 = new byte[i4];
        System.arraycopy(bArr, i2, bArr2, 0, i4);
        return new d(bArr2);
    }

    public byte a(int i2) {
        return this.f3298d[i2];
    }

    public int c() {
        return this.f3298d.length;
    }

    public byte[] d() {
        return (byte[]) this.f3298d.clone();
    }

    public boolean a(int i2, d dVar, int i3, int i4) {
        return dVar.a(i3, this.f3298d, i2, i4);
    }

    public boolean a(int i2, byte[] bArr, int i3, int i4) {
        if (i2 >= 0) {
            byte[] bArr2 = this.f3298d;
            if (i2 <= bArr2.length - i4 && i3 >= 0 && i3 <= bArr.length - i4 && i.a(bArr2, i2, bArr, i3, i4)) {
                return true;
            }
        }
        return false;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            int c2 = dVar.c();
            byte[] bArr = this.f3298d;
            if (c2 == bArr.length && dVar.a(0, bArr, 0, bArr.length)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i2 = this.f3299e;
        if (i2 != 0) {
            return i2;
        }
        int hashCode = Arrays.hashCode(this.f3298d);
        this.f3299e = hashCode;
        return hashCode;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(d dVar) {
        int c2 = c();
        int c3 = dVar.c();
        int min = Math.min(c2, c3);
        for (int i2 = 0; i2 < min; i2++) {
            int a2 = a(i2) & 255;
            int a3 = dVar.a(i2) & 255;
            if (a2 != a3) {
                return a2 < a3 ? -1 : 1;
            }
        }
        if (c2 == c3) {
            return 0;
        }
        return c2 < c3 ? -1 : 1;
    }

    public String toString() {
        StringBuilder sb;
        if (this.f3298d.length == 0) {
            return "[size=0]";
        }
        String a2 = a();
        int a3 = a(a2, 64);
        if (a3 == -1) {
            if (this.f3298d.length <= 64) {
                return "[hex=" + b() + a.i.f11176e;
            }
            return "[size=" + this.f3298d.length + " hex=" + a(0, 64).b() + "…]";
        }
        String replace = a2.substring(0, a3).replace("\\", "\\\\").replace("\n", "\\n").replace("\r", "\\r");
        if (a3 < a2.length()) {
            sb = new StringBuilder("[size=");
            sb.append(this.f3298d.length);
            sb.append(" text=");
            sb.append(replace);
            sb.append("…]");
        } else {
            sb = new StringBuilder("[text=");
            sb.append(replace);
            sb.append(a.i.f11176e);
        }
        return sb.toString();
    }

    static int a(String str, int i2) {
        int length = str.length();
        int i3 = 0;
        int i4 = 0;
        while (i3 < length) {
            if (i4 == i2) {
                return i3;
            }
            int codePointAt = str.codePointAt(i3);
            if ((Character.isISOControl(codePointAt) && codePointAt != 10 && codePointAt != 13) || codePointAt == 65533) {
                return -1;
            }
            i4++;
            i3 += Character.charCount(codePointAt);
        }
        return str.length();
    }
}
