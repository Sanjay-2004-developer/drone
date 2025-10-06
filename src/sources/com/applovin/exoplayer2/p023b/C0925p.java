package com.applovin.exoplayer2.p023b;

import com.applovin.exoplayer2.p023b.InterfaceC0915f;
import com.applovin.exoplayer2.p063l.C1392ai;
import java.nio.ByteBuffer;

/* renamed from: com.applovin.exoplayer2.b.p */
/* loaded from: classes.dex */
final class C0925p extends AbstractC0921l {

    /* renamed from: mn */
    private static final int f2138mn = Float.floatToIntBits(Float.NaN);

    C0925p() {
    }

    @Override // com.applovin.exoplayer2.p023b.AbstractC0921l
    /* renamed from: b */
    public InterfaceC0915f.a mo3019b(InterfaceC0915f.a aVar) throws InterfaceC0915f.b {
        int i2 = aVar.f1989jQ;
        if (!C1392ai.m5905fK(i2)) {
            throw new InterfaceC0915f.b(aVar);
        }
        if (i2 != 4) {
            return new InterfaceC0915f.a(aVar.f1988dM, aVar.f1987dL, 4);
        }
        return InterfaceC0915f.a.f1986jP;
    }

    @Override // com.applovin.exoplayer2.p023b.InterfaceC0915f
    /* renamed from: d */
    public void mo2926d(ByteBuffer byteBuffer) {
        ByteBuffer az;
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        int i2 = limit - position;
        int i3 = this.f2046kO.f1989jQ;
        if (i3 == 536870912) {
            az = m3018az((i2 / 3) * 4);
            while (position < limit) {
                m3103b(((byteBuffer.get(position) & 255) << 8) | ((byteBuffer.get(position + 1) & 255) << 16) | ((byteBuffer.get(position + 2) & 255) << 24), az);
                position += 3;
            }
        } else if (i3 == 805306368) {
            az = m3018az(i2);
            while (position < limit) {
                m3103b((byteBuffer.get(position) & 255) | ((byteBuffer.get(position + 1) & 255) << 8) | ((byteBuffer.get(position + 2) & 255) << 16) | ((byteBuffer.get(position + 3) & 255) << 24), az);
                position += 4;
            }
        } else {
            throw new IllegalStateException();
        }
        byteBuffer.position(byteBuffer.limit());
        az.flip();
    }

    /* renamed from: b */
    private static void m3103b(int i2, ByteBuffer byteBuffer) {
        int floatToIntBits = Float.floatToIntBits((float) (i2 * 4.656612875245797E-10d));
        if (floatToIntBits == f2138mn) {
            floatToIntBits = Float.floatToIntBits(0.0f);
        }
        byteBuffer.putInt(floatToIntBits);
    }
}
