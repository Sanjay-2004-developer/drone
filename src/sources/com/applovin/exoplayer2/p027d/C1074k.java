package com.applovin.exoplayer2.p027d;

import android.media.MediaDrmException;
import com.applovin.exoplayer2.p024c.InterfaceC0940b;
import com.applovin.exoplayer2.p027d.C1068e;
import com.applovin.exoplayer2.p027d.InterfaceC1076m;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.applovin.exoplayer2.d.k */
/* loaded from: classes.dex */
public final class C1074k implements InterfaceC1076m {
    @Override // com.applovin.exoplayer2.p027d.InterfaceC1076m
    /* renamed from: a */
    public void mo3767a(InterfaceC1076m.b bVar) {
    }

    @Override // com.applovin.exoplayer2.p027d.InterfaceC1076m
    /* renamed from: hN */
    public int mo3773hN() {
        return 1;
    }

    @Override // com.applovin.exoplayer2.p027d.InterfaceC1076m
    /* renamed from: p */
    public void mo3774p(byte[] bArr) {
    }

    @Override // com.applovin.exoplayer2.p027d.InterfaceC1076m
    public void release() {
    }

    @Override // com.applovin.exoplayer2.p027d.InterfaceC1076m
    /* renamed from: hL */
    public byte[] mo3771hL() throws MediaDrmException {
        throw new MediaDrmException("Attempting to open a session using a dummy ExoMediaDrm.");
    }

    @Override // com.applovin.exoplayer2.p027d.InterfaceC1076m
    /* renamed from: a */
    public InterfaceC1076m.a mo3766a(byte[] bArr, List<C1068e.a> list, int i2, HashMap<String, String> hashMap) {
        throw new IllegalStateException();
    }

    @Override // com.applovin.exoplayer2.p027d.InterfaceC1076m
    /* renamed from: a */
    public byte[] mo3769a(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override // com.applovin.exoplayer2.p027d.InterfaceC1076m
    /* renamed from: hM */
    public InterfaceC1076m.d mo3772hM() {
        throw new IllegalStateException();
    }

    @Override // com.applovin.exoplayer2.p027d.InterfaceC1076m
    /* renamed from: q */
    public void mo3775q(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // com.applovin.exoplayer2.p027d.InterfaceC1076m
    /* renamed from: r */
    public Map<String, String> mo3776r(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // com.applovin.exoplayer2.p027d.InterfaceC1076m
    /* renamed from: a */
    public boolean mo3768a(byte[] bArr, String str) {
        throw new IllegalStateException();
    }

    @Override // com.applovin.exoplayer2.p027d.InterfaceC1076m
    /* renamed from: b */
    public void mo3770b(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override // com.applovin.exoplayer2.p027d.InterfaceC1076m
    /* renamed from: s */
    public InterfaceC0940b mo3777s(byte[] bArr) {
        throw new IllegalStateException();
    }
}
