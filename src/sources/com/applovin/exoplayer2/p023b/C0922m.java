package com.applovin.exoplayer2.p023b;

import com.applovin.exoplayer2.p023b.InterfaceC0915f;
import com.applovin.exoplayer2.p063l.C1383a;
import java.nio.ByteBuffer;

/* renamed from: com.applovin.exoplayer2.b.m */
/* loaded from: classes.dex */
final class C0922m extends AbstractC0921l {

    /* renamed from: kV */
    private int[] f2053kV;

    /* renamed from: kW */
    private int[] f2054kW;

    C0922m() {
    }

    /* renamed from: c */
    public void m3023c(int[] iArr) {
        this.f2053kV = iArr;
    }

    @Override // com.applovin.exoplayer2.p023b.AbstractC0921l
    /* renamed from: b */
    public InterfaceC0915f.a mo3019b(InterfaceC0915f.a aVar) throws InterfaceC0915f.b {
        int[] iArr = this.f2053kV;
        if (iArr == null) {
            return InterfaceC0915f.a.f1986jP;
        }
        if (aVar.f1989jQ != 2) {
            throw new InterfaceC0915f.b(aVar);
        }
        boolean z = aVar.f1987dL != iArr.length;
        int i2 = 0;
        while (i2 < iArr.length) {
            int i3 = iArr[i2];
            if (i3 >= aVar.f1987dL) {
                throw new InterfaceC0915f.b(aVar);
            }
            z |= i3 != i2;
            i2++;
        }
        if (z) {
            return new InterfaceC0915f.a(aVar.f1988dM, iArr.length, 2);
        }
        return InterfaceC0915f.a.f1986jP;
    }

    @Override // com.applovin.exoplayer2.p023b.InterfaceC0915f
    /* renamed from: d */
    public void mo2926d(ByteBuffer byteBuffer) {
        int[] iArr = (int[]) C1383a.checkNotNull(this.f2054kW);
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        ByteBuffer az = m3018az(((limit - position) / this.f2046kO.f1990jR) * this.f2047kP.f1990jR);
        while (position < limit) {
            for (int i2 : iArr) {
                az.putShort(byteBuffer.getShort((i2 * 2) + position));
            }
            position += this.f2046kO.f1990jR;
        }
        byteBuffer.position(limit);
        az.flip();
    }

    @Override // com.applovin.exoplayer2.p023b.AbstractC0921l
    /* renamed from: eg */
    protected void mo3022eg() {
        this.f2054kW = this.f2053kV;
    }

    @Override // com.applovin.exoplayer2.p023b.AbstractC0921l
    /* renamed from: ad */
    protected void mo3017ad() {
        this.f2054kW = null;
        this.f2053kV = null;
    }
}
