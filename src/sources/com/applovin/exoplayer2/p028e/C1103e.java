package com.applovin.exoplayer2.p028e;

import com.applovin.exoplayer2.p062k.InterfaceC1362g;
import com.applovin.exoplayer2.p063l.C1392ai;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Arrays;

/* renamed from: com.applovin.exoplayer2.e.e */
/* loaded from: classes.dex */
public final class C1103e implements InterfaceC1143i {

    /* renamed from: ua */
    private final InterfaceC1362g f2866ua;

    /* renamed from: ub */
    private final long f2867ub;

    /* renamed from: uc */
    private long f2868uc;

    /* renamed from: ue */
    private int f2870ue;

    /* renamed from: uf */
    private int f2871uf;

    /* renamed from: ud */
    private byte[] f2869ud = new byte[65536];

    /* renamed from: tZ */
    private final byte[] f2865tZ = new byte[4096];

    public C1103e(InterfaceC1362g interfaceC1362g, long j2, long j3) {
        this.f2866ua = interfaceC1362g;
        this.f2868uc = j2;
        this.f2867ub = j3;
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1143i, com.applovin.exoplayer2.p062k.InterfaceC1362g
    public int read(byte[] bArr, int i2, int i3) throws IOException {
        int m3943d = m3943d(bArr, i2, i3);
        if (m3943d == 0) {
            m3943d = m3938a(bArr, i2, i3, 0, true);
        }
        m3942bM(m3943d);
        return m3943d;
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1143i
    /* renamed from: a */
    public boolean mo3945a(byte[] bArr, int i2, int i3, boolean z) throws IOException {
        int m3943d = m3943d(bArr, i2, i3);
        while (m3943d < i3 && m3943d != -1) {
            m3943d = m3938a(bArr, i2, i3, m3943d, z);
        }
        m3942bM(m3943d);
        return m3943d != -1;
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1143i
    /* renamed from: a */
    public void mo3944a(byte[] bArr, int i2, int i3) throws IOException {
        mo3945a(bArr, i2, i3, false);
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1143i
    /* renamed from: bG */
    public int mo3948bG(int i2) throws IOException {
        int m3940bK = m3940bK(i2);
        if (m3940bK == 0) {
            byte[] bArr = this.f2865tZ;
            m3940bK = m3938a(bArr, 0, Math.min(i2, bArr.length), 0, true);
        }
        m3942bM(m3940bK);
        return m3940bK;
    }

    /* renamed from: i */
    public boolean m3952i(int i2, boolean z) throws IOException {
        int m3940bK = m3940bK(i2);
        while (m3940bK < i2 && m3940bK != -1) {
            m3940bK = m3938a(this.f2865tZ, -m3940bK, Math.min(i2, this.f2865tZ.length + m3940bK), m3940bK, z);
        }
        m3942bM(m3940bK);
        return m3940bK != -1;
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1143i
    /* renamed from: bH */
    public void mo3949bH(int i2) throws IOException {
        m3952i(i2, false);
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1143i
    /* renamed from: b */
    public int mo3946b(byte[] bArr, int i2, int i3) throws IOException {
        int min;
        m3939bJ(i3);
        int i4 = this.f2871uf;
        int i5 = this.f2870ue;
        int i6 = i4 - i5;
        if (i6 == 0) {
            min = m3938a(this.f2869ud, i5, i3, 0, true);
            if (min == -1) {
                return -1;
            }
            this.f2871uf += min;
        } else {
            min = Math.min(i3, i6);
        }
        System.arraycopy(this.f2869ud, this.f2870ue, bArr, i2, min);
        this.f2870ue += min;
        return min;
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1143i
    /* renamed from: b */
    public boolean mo3947b(byte[] bArr, int i2, int i3, boolean z) throws IOException {
        if (!mo3954j(i3, z)) {
            return false;
        }
        System.arraycopy(this.f2869ud, this.f2870ue - i3, bArr, i2, i3);
        return true;
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1143i
    /* renamed from: c */
    public void mo3951c(byte[] bArr, int i2, int i3) throws IOException {
        mo3947b(bArr, i2, i3, false);
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1143i
    /* renamed from: j */
    public boolean mo3954j(int i2, boolean z) throws IOException {
        m3939bJ(i2);
        int i3 = this.f2871uf - this.f2870ue;
        while (i3 < i2) {
            i3 = m3938a(this.f2869ud, this.f2870ue, i2, i3, z);
            if (i3 == -1) {
                return false;
            }
            this.f2871uf = this.f2870ue + i3;
        }
        this.f2870ue += i2;
        return true;
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1143i
    /* renamed from: bI */
    public void mo3950bI(int i2) throws IOException {
        mo3954j(i2, false);
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1143i
    /* renamed from: ic */
    public void mo3953ic() {
        this.f2870ue = 0;
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1143i
    /* renamed from: id */
    public long mo3925id() {
        return this.f2868uc + this.f2870ue;
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1143i
    /* renamed from: ie */
    public long mo3926ie() {
        return this.f2868uc;
    }

    @Override // com.applovin.exoplayer2.p028e.InterfaceC1143i
    /* renamed from: if */
    public long mo3927if() {
        return this.f2867ub;
    }

    /* renamed from: bJ */
    private void m3939bJ(int i2) {
        int i3 = this.f2870ue + i2;
        byte[] bArr = this.f2869ud;
        if (i3 > bArr.length) {
            this.f2869ud = Arrays.copyOf(this.f2869ud, C1392ai.m5912k(bArr.length * 2, 65536 + i3, i3 + 524288));
        }
    }

    /* renamed from: bK */
    private int m3940bK(int i2) {
        int min = Math.min(this.f2871uf, i2);
        m3941bL(min);
        return min;
    }

    /* renamed from: d */
    private int m3943d(byte[] bArr, int i2, int i3) {
        int i4 = this.f2871uf;
        if (i4 == 0) {
            return 0;
        }
        int min = Math.min(i4, i3);
        System.arraycopy(this.f2869ud, 0, bArr, i2, min);
        m3941bL(min);
        return min;
    }

    /* renamed from: bL */
    private void m3941bL(int i2) {
        int i3 = this.f2871uf - i2;
        this.f2871uf = i3;
        this.f2870ue = 0;
        byte[] bArr = this.f2869ud;
        byte[] bArr2 = i3 < bArr.length - 524288 ? new byte[65536 + i3] : bArr;
        System.arraycopy(bArr, i2, bArr2, 0, i3);
        this.f2869ud = bArr2;
    }

    /* renamed from: a */
    private int m3938a(byte[] bArr, int i2, int i3, int i4, boolean z) throws IOException {
        if (Thread.interrupted()) {
            throw new InterruptedIOException();
        }
        int read = this.f2866ua.read(bArr, i2 + i4, i3 - i4);
        if (read != -1) {
            return i4 + read;
        }
        if (i4 == 0 && z) {
            return -1;
        }
        throw new EOFException();
    }

    /* renamed from: bM */
    private void m3942bM(int i2) {
        if (i2 != -1) {
            this.f2868uc += i2;
        }
    }
}
