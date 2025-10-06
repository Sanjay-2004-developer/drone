package com.applovin.exoplayer2.p051i;

import com.applovin.exoplayer2.p024c.AbstractC0947i;
import com.applovin.exoplayer2.p024c.AbstractC0948j;
import com.applovin.exoplayer2.p063l.C1383a;
import java.nio.ByteBuffer;

/* renamed from: com.applovin.exoplayer2.i.d */
/* loaded from: classes.dex */
public abstract class AbstractC1301d extends AbstractC0948j<C1337j, AbstractC1338k, C1324h> implements InterfaceC1315g {
    private final String name;

    @Override // com.applovin.exoplayer2.p051i.InterfaceC1315g
    /* renamed from: bd */
    public void mo5186bd(long j2) {
    }

    /* renamed from: c */
    protected abstract InterfaceC1312f mo5271c(byte[] bArr, int i2, boolean z) throws C1324h;

    protected AbstractC1301d(String str) {
        super(new C1337j[2], new AbstractC1338k[2]);
        this.name = str;
        m3292bA(1024);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.applovin.exoplayer2.p024c.AbstractC0948j
    /* renamed from: lY, reason: merged with bridge method [inline-methods] */
    public final C1337j mo3295ho() {
        return new C1337j();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.applovin.exoplayer2.p024c.AbstractC0948j
    /* renamed from: lZ, reason: merged with bridge method [inline-methods] */
    public final AbstractC1338k mo3296hp() {
        return new C1307e(new AbstractC0947i.a() { // from class: com.applovin.exoplayer2.i.d$$ExternalSyntheticLambda0
            @Override // com.applovin.exoplayer2.p024c.AbstractC0947i.a
            public final void releaseOutputBuffer(AbstractC0947i abstractC0947i) {
                AbstractC1301d.this.releaseOutputBuffer((AbstractC1338k) abstractC0947i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.applovin.exoplayer2.p024c.AbstractC0948j
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public final C1324h mo3290a(Throwable th) {
        return new C1324h("Unexpected decode error", th);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.applovin.exoplayer2.p024c.AbstractC0948j
    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final C1324h mo3289a(C1337j c1337j, AbstractC1338k abstractC1338k, boolean z) {
        try {
            ByteBuffer byteBuffer = (ByteBuffer) C1383a.checkNotNull(c1337j.f2302rH);
            abstractC1338k.m5510a(c1337j.f2304rJ, mo5271c(byteBuffer.array(), byteBuffer.limit(), z), c1337j.f4740dD);
            abstractC1338k.m3258bu(Integer.MIN_VALUE);
            return null;
        } catch (C1324h e2) {
            return e2;
        }
    }
}
