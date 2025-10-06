package com.applovin.exoplayer2.p027d;

import android.media.DeniedByServerException;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaDrm;
import android.media.MediaDrmException;
import android.media.NotProvisionedException;
import android.media.UnsupportedSchemeException;
import android.text.TextUtils;
import com.applovin.exoplayer2.C1253h;
import com.applovin.exoplayer2.common.base.Charsets;
import com.applovin.exoplayer2.p027d.C1068e;
import com.applovin.exoplayer2.p027d.InterfaceC1076m;
import com.applovin.exoplayer2.p028e.p035g.C1126h;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.applovin.exoplayer2.p063l.C1409q;
import com.applovin.exoplayer2.p063l.C1417y;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* renamed from: com.applovin.exoplayer2.d.o */
/* loaded from: classes.dex */
public final class C1078o implements InterfaceC1076m {

    /* renamed from: tq */
    public static final InterfaceC1076m.c f2710tq = new InterfaceC1076m.c() { // from class: com.applovin.exoplayer2.d.o$$ExternalSyntheticLambda1
        @Override // com.applovin.exoplayer2.p027d.InterfaceC1076m.c
        public final InterfaceC1076m acquireExoMediaDrm(UUID uuid) {
            InterfaceC1076m m3790d;
            m3790d = C1078o.m3790d(uuid);
            return m3790d;
        }
    };

    /* renamed from: ey */
    private final UUID f2711ey;

    /* renamed from: sp */
    private int f2712sp;

    /* renamed from: tr */
    private final MediaDrm f2713tr;

    @Override // com.applovin.exoplayer2.p027d.InterfaceC1076m
    /* renamed from: hN */
    public int mo3773hN() {
        return 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static /* synthetic */ InterfaceC1076m m3790d(UUID uuid) {
        try {
            return m3787b(uuid);
        } catch (C1083t unused) {
            C1409q.m6002i("FrameworkMediaDrm", "Failed to instantiate a FrameworkMediaDrm for uuid: " + uuid + ".");
            return new C1074k();
        }
    }

    /* renamed from: b */
    public static C1078o m3787b(UUID uuid) throws C1083t {
        try {
            return new C1078o(uuid);
        } catch (UnsupportedSchemeException e2) {
            throw new C1083t(1, e2);
        } catch (Exception e3) {
            throw new C1083t(2, e3);
        }
    }

    private C1078o(UUID uuid) throws UnsupportedSchemeException {
        C1383a.checkNotNull(uuid);
        C1383a.checkArgument(!C1253h.f4076ak.equals(uuid), "Use C.CLEARKEY_UUID instead");
        this.f2711ey = uuid;
        MediaDrm mediaDrm = new MediaDrm(m3789c(uuid));
        this.f2713tr = mediaDrm;
        this.f2712sp = 1;
        if (C1253h.f4078am.equals(uuid) && m3791hR()) {
            m3784a(mediaDrm);
        }
    }

    @Override // com.applovin.exoplayer2.p027d.InterfaceC1076m
    /* renamed from: a */
    public void mo3767a(final InterfaceC1076m.b bVar) {
        this.f2713tr.setOnEventListener(bVar == null ? null : new MediaDrm.OnEventListener() { // from class: com.applovin.exoplayer2.d.o$$ExternalSyntheticLambda0
            @Override // android.media.MediaDrm.OnEventListener
            public final void onEvent(MediaDrm mediaDrm, byte[] bArr, int i2, int i3, byte[] bArr2) {
                C1078o.this.m3785a(bVar, mediaDrm, bArr, i2, i3, bArr2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m3785a(InterfaceC1076m.b bVar, MediaDrm mediaDrm, byte[] bArr, int i2, int i3, byte[] bArr2) {
        bVar.mo3726a(this, bArr, i2, i3, bArr2);
    }

    @Override // com.applovin.exoplayer2.p027d.InterfaceC1076m
    /* renamed from: hL */
    public byte[] mo3771hL() throws MediaDrmException {
        return this.f2713tr.openSession();
    }

    @Override // com.applovin.exoplayer2.p027d.InterfaceC1076m
    /* renamed from: p */
    public void mo3774p(byte[] bArr) {
        this.f2713tr.closeSession(bArr);
    }

    @Override // com.applovin.exoplayer2.p027d.InterfaceC1076m
    /* renamed from: a */
    public InterfaceC1076m.a mo3766a(byte[] bArr, List<C1068e.a> list, int i2, HashMap<String, String> hashMap) throws NotProvisionedException {
        C1068e.a aVar;
        byte[] bArr2;
        String str;
        if (list != null) {
            aVar = m3782a(this.f2711ey, list);
            bArr2 = m3786a(this.f2711ey, (byte[]) C1383a.checkNotNull(aVar.f2691tf));
            str = m3783a(this.f2711ey, aVar.f2688eg);
        } else {
            aVar = null;
            bArr2 = null;
            str = null;
        }
        MediaDrm.KeyRequest keyRequest = this.f2713tr.getKeyRequest(bArr, bArr2, str, i2, hashMap);
        byte[] m3788b = m3788b(this.f2711ey, keyRequest.getData());
        String defaultUrl = keyRequest.getDefaultUrl();
        if ("https://x".equals(defaultUrl)) {
            defaultUrl = "";
        }
        if (TextUtils.isEmpty(defaultUrl) && aVar != null && !TextUtils.isEmpty(aVar.f2690te)) {
            defaultUrl = aVar.f2690te;
        }
        return new InterfaceC1076m.a(m3788b, defaultUrl, C1392ai.acV >= 23 ? keyRequest.getRequestType() : Integer.MIN_VALUE);
    }

    @Override // com.applovin.exoplayer2.p027d.InterfaceC1076m
    /* renamed from: a */
    public byte[] mo3769a(byte[] bArr, byte[] bArr2) throws NotProvisionedException, DeniedByServerException {
        if (C1253h.f4077al.equals(this.f2711ey)) {
            bArr2 = C1064a.m3648m(bArr2);
        }
        return this.f2713tr.provideKeyResponse(bArr, bArr2);
    }

    @Override // com.applovin.exoplayer2.p027d.InterfaceC1076m
    /* renamed from: hM */
    public InterfaceC1076m.d mo3772hM() {
        MediaDrm.ProvisionRequest provisionRequest = this.f2713tr.getProvisionRequest();
        return new InterfaceC1076m.d(provisionRequest.getData(), provisionRequest.getDefaultUrl());
    }

    @Override // com.applovin.exoplayer2.p027d.InterfaceC1076m
    /* renamed from: q */
    public void mo3775q(byte[] bArr) throws DeniedByServerException {
        this.f2713tr.provideProvisionResponse(bArr);
    }

    @Override // com.applovin.exoplayer2.p027d.InterfaceC1076m
    /* renamed from: r */
    public Map<String, String> mo3776r(byte[] bArr) {
        return this.f2713tr.queryKeyStatus(bArr);
    }

    @Override // com.applovin.exoplayer2.p027d.InterfaceC1076m
    /* renamed from: a */
    public boolean mo3768a(byte[] bArr, String str) {
        if (C1392ai.acV >= 31) {
            return a.m3795a(this.f2713tr, str);
        }
        try {
            MediaCrypto mediaCrypto = new MediaCrypto(this.f2711ey, bArr);
            try {
                return mediaCrypto.requiresSecureDecoderComponent(str);
            } finally {
                mediaCrypto.release();
            }
        } catch (MediaCryptoException unused) {
            return true;
        }
    }

    @Override // com.applovin.exoplayer2.p027d.InterfaceC1076m
    public synchronized void release() {
        int i2 = this.f2712sp - 1;
        this.f2712sp = i2;
        if (i2 == 0) {
            this.f2713tr.release();
        }
    }

    @Override // com.applovin.exoplayer2.p027d.InterfaceC1076m
    /* renamed from: b */
    public void mo3770b(byte[] bArr, byte[] bArr2) {
        this.f2713tr.restoreKeys(bArr, bArr2);
    }

    /* renamed from: C */
    public String m3793C(String str) {
        return this.f2713tr.getPropertyString(str);
    }

    @Override // com.applovin.exoplayer2.p027d.InterfaceC1076m
    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public C1077n mo3777s(byte[] bArr) throws MediaCryptoException {
        return new C1077n(m3789c(this.f2711ey), bArr, C1392ai.acV < 21 && C1253h.f4078am.equals(this.f2711ey) && "L3".equals(m3793C("securityLevel")));
    }

    /* renamed from: a */
    private static C1068e.a m3782a(UUID uuid, List<C1068e.a> list) {
        boolean z;
        if (!C1253h.f4078am.equals(uuid)) {
            return list.get(0);
        }
        if (C1392ai.acV >= 28 && list.size() > 1) {
            C1068e.a aVar = list.get(0);
            int i2 = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                C1068e.a aVar2 = list.get(i3);
                byte[] bArr = (byte[]) C1383a.checkNotNull(aVar2.f2691tf);
                if (!C1392ai.m5926r(aVar2.f2688eg, aVar.f2688eg) || !C1392ai.m5926r(aVar2.f2690te, aVar.f2690te) || !C1126h.m4192w(bArr)) {
                    z = false;
                    break;
                }
                i2 += bArr.length;
            }
            z = true;
            if (z) {
                byte[] bArr2 = new byte[i2];
                int i4 = 0;
                for (int i5 = 0; i5 < list.size(); i5++) {
                    byte[] bArr3 = (byte[]) C1383a.checkNotNull(list.get(i5).f2691tf);
                    int length = bArr3.length;
                    System.arraycopy(bArr3, 0, bArr2, i4, length);
                    i4 += length;
                }
                return aVar.m3740o(bArr2);
            }
        }
        for (int i6 = 0; i6 < list.size(); i6++) {
            C1068e.a aVar3 = list.get(i6);
            int m4194y = C1126h.m4194y((byte[]) C1383a.checkNotNull(aVar3.f2691tf));
            if (C1392ai.acV < 23 && m4194y == 0) {
                return aVar3;
            }
            if (C1392ai.acV >= 23 && m4194y == 1) {
                return aVar3;
            }
        }
        return list.get(0);
    }

    /* renamed from: c */
    private static UUID m3789c(UUID uuid) {
        return (C1392ai.acV >= 27 || !C1253h.f4077al.equals(uuid)) ? uuid : C1253h.f4076ak;
    }

    /* renamed from: a */
    private static byte[] m3786a(UUID uuid, byte[] bArr) {
        byte[] m4190a;
        if (C1253h.f4079an.equals(uuid)) {
            byte[] m4190a2 = C1126h.m4190a(bArr, uuid);
            if (m4190a2 != null) {
                bArr = m4190a2;
            }
            bArr = C1126h.m4191c(C1253h.f4079an, m3792u(bArr));
        }
        return (((C1392ai.acV >= 23 || !C1253h.f4078am.equals(uuid)) && !(C1253h.f4079an.equals(uuid) && "Amazon".equals(C1392ai.acX) && ("AFTB".equals(C1392ai.acY) || "AFTS".equals(C1392ai.acY) || "AFTM".equals(C1392ai.acY) || "AFTT".equals(C1392ai.acY)))) || (m4190a = C1126h.m4190a(bArr, uuid)) == null) ? bArr : m4190a;
    }

    /* renamed from: a */
    private static String m3783a(UUID uuid, String str) {
        return (C1392ai.acV < 26 && C1253h.f4077al.equals(uuid) && (MimeTypes.VIDEO_MP4.equals(str) || MimeTypes.AUDIO_MP4.equals(str))) ? C7963C.CENC_TYPE_cenc : str;
    }

    /* renamed from: b */
    private static byte[] m3788b(UUID uuid, byte[] bArr) {
        return C1253h.f4077al.equals(uuid) ? C1064a.m3647l(bArr) : bArr;
    }

    /* renamed from: a */
    private static void m3784a(MediaDrm mediaDrm) {
        mediaDrm.setPropertyString("securityLevel", "L3");
    }

    /* renamed from: hR */
    private static boolean m3791hR() {
        return "ASUS_Z00AD".equals(C1392ai.acY);
    }

    /* renamed from: u */
    private static byte[] m3792u(byte[] bArr) {
        C1417y c1417y = new C1417y(bArr);
        int m6108py = c1417y.m6108py();
        short m6102ps = c1417y.m6102ps();
        short m6102ps2 = c1417y.m6102ps();
        if (m6102ps != 1 || m6102ps2 != 1) {
            C1409q.m6000g("FrameworkMediaDrm", "Unexpected record count or type. Skipping LA_URL workaround.");
            return bArr;
        }
        String m6071b = c1417y.m6071b(c1417y.m6102ps(), Charsets.UTF_16LE);
        if (m6071b.contains("<LA_URL>")) {
            return bArr;
        }
        int indexOf = m6071b.indexOf("</DATA>");
        if (indexOf == -1) {
            C1409q.m6001h("FrameworkMediaDrm", "Could not find the </DATA> tag. Skipping LA_URL workaround.");
        }
        String str = m6071b.substring(0, indexOf) + "<LA_URL>https://x</LA_URL>" + m6071b.substring(indexOf);
        int i2 = m6108py + 52;
        ByteBuffer allocate = ByteBuffer.allocate(i2);
        allocate.order(ByteOrder.LITTLE_ENDIAN);
        allocate.putInt(i2);
        allocate.putShort(m6102ps);
        allocate.putShort(m6102ps2);
        allocate.putShort((short) (str.length() * 2));
        allocate.put(str.getBytes(Charsets.UTF_16LE));
        return allocate.array();
    }

    /* renamed from: com.applovin.exoplayer2.d.o$a */
    private static class a {
        /* renamed from: a */
        public static boolean m3795a(MediaDrm mediaDrm, String str) {
            return mediaDrm.requiresSecureDecoder(str);
        }
    }
}
