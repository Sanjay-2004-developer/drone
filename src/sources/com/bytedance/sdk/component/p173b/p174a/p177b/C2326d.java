package com.bytedance.sdk.component.p173b.p174a.p177b;

import com.ironsource.sdk.constants.C7198a;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Arrays;

/* compiled from: ByteString.java */
/* renamed from: com.bytedance.sdk.component.b.a.b.d */
/* loaded from: classes2.dex */
public class C2326d implements Serializable, Comparable<C2326d> {

    /* renamed from: a */
    static final char[] f7937a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* renamed from: b */
    public static final Charset f7938b = Charset.forName(C7963C.UTF8_NAME);

    /* renamed from: c */
    public static final C2326d f7939c = m12358a(new byte[0]);

    /* renamed from: d */
    final byte[] f7940d;

    /* renamed from: e */
    transient int f7941e;

    /* renamed from: f */
    transient String f7942f;

    C2326d(byte[] bArr) {
        this.f7940d = bArr;
    }

    /* renamed from: a */
    public static C2326d m12358a(byte... bArr) {
        if (bArr == null) {
            throw new IllegalArgumentException("data == null");
        }
        return new C2326d((byte[]) bArr.clone());
    }

    /* renamed from: a */
    public String mo12362a() {
        String str = this.f7942f;
        if (str != null) {
            return str;
        }
        String str2 = new String(this.f7940d, f7938b);
        this.f7942f = str2;
        return str2;
    }

    /* renamed from: b */
    public String mo12365b() {
        byte[] bArr = this.f7940d;
        char[] cArr = new char[bArr.length * 2];
        int i2 = 0;
        for (byte b2 : bArr) {
            int i3 = i2 + 1;
            char[] cArr2 = f7937a;
            cArr[i2] = cArr2[(b2 >> 4) & 15];
            i2 = i3 + 1;
            cArr[i3] = cArr2[b2 & 15];
        }
        return new String(cArr);
    }

    /* renamed from: a */
    public C2326d mo12361a(int i2, int i3) {
        if (i2 < 0) {
            throw new IllegalArgumentException("beginIndex < 0");
        }
        byte[] bArr = this.f7940d;
        if (i3 > bArr.length) {
            throw new IllegalArgumentException("endIndex > length(" + this.f7940d.length + ")");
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
        return new C2326d(bArr2);
    }

    /* renamed from: a */
    public byte mo12359a(int i2) {
        return this.f7940d[i2];
    }

    /* renamed from: c */
    public int mo12366c() {
        return this.f7940d.length;
    }

    /* renamed from: d */
    public byte[] mo12367d() {
        return (byte[]) this.f7940d.clone();
    }

    /* renamed from: a */
    public boolean mo12363a(int i2, C2326d c2326d, int i3, int i4) {
        return c2326d.mo12364a(i3, this.f7940d, i2, i4);
    }

    /* renamed from: a */
    public boolean mo12364a(int i2, byte[] bArr, int i3, int i4) {
        if (i2 >= 0) {
            byte[] bArr2 = this.f7940d;
            if (i2 <= bArr2.length - i4 && i3 >= 0 && i3 <= bArr.length - i4 && C2331i.m12383a(bArr2, i2, bArr, i3, i4)) {
                return true;
            }
        }
        return false;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C2326d) {
            C2326d c2326d = (C2326d) obj;
            int mo12366c = c2326d.mo12366c();
            byte[] bArr = this.f7940d;
            if (mo12366c == bArr.length && c2326d.mo12364a(0, bArr, 0, bArr.length)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i2 = this.f7941e;
        if (i2 != 0) {
            return i2;
        }
        int hashCode = Arrays.hashCode(this.f7940d);
        this.f7941e = hashCode;
        return hashCode;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C2326d c2326d) {
        int mo12366c = mo12366c();
        int mo12366c2 = c2326d.mo12366c();
        int min = Math.min(mo12366c, mo12366c2);
        for (int i2 = 0; i2 < min; i2++) {
            int mo12359a = mo12359a(i2) & 255;
            int mo12359a2 = c2326d.mo12359a(i2) & 255;
            if (mo12359a != mo12359a2) {
                return mo12359a < mo12359a2 ? -1 : 1;
            }
        }
        if (mo12366c == mo12366c2) {
            return 0;
        }
        return mo12366c < mo12366c2 ? -1 : 1;
    }

    public String toString() {
        StringBuilder sb;
        if (this.f7940d.length == 0) {
            return "[size=0]";
        }
        String mo12362a = mo12362a();
        int m12357a = m12357a(mo12362a, 64);
        if (m12357a == -1) {
            if (this.f7940d.length <= 64) {
                return "[hex=" + mo12365b() + C7198a.i.f17669e;
            }
            return "[size=" + this.f7940d.length + " hex=" + mo12361a(0, 64).mo12365b() + "…]";
        }
        String replace = mo12362a.substring(0, m12357a).replace("\\", "\\\\").replace("\n", "\\n").replace("\r", "\\r");
        if (m12357a < mo12362a.length()) {
            sb = new StringBuilder("[size=");
            sb.append(this.f7940d.length);
            sb.append(" text=");
            sb.append(replace);
            sb.append("…]");
        } else {
            sb = new StringBuilder("[text=");
            sb.append(replace);
            sb.append(C7198a.i.f17669e);
        }
        return sb.toString();
    }

    /* renamed from: a */
    static int m12357a(String str, int i2) {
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
