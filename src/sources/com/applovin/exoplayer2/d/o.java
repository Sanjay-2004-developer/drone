package com.applovin.exoplayer2.d;

import android.media.DeniedByServerException;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaDrm;
import android.media.MediaDrmException;
import android.media.NotProvisionedException;
import android.media.UnsupportedSchemeException;
import android.text.TextUtils;
import com.applovin.exoplayer2.common.base.Charsets;
import com.applovin.exoplayer2.d.e;
import com.applovin.exoplayer2.d.m;
import com.applovin.exoplayer2.l.ai;
import com.applovin.exoplayer2.l.y;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* loaded from: classes.dex */
public final class o implements m {
    public static final m.c tq = new m.c() { // from class: com.applovin.exoplayer2.d.o$$ExternalSyntheticLambda1
        @Override // com.applovin.exoplayer2.d.m.c
        public final m acquireExoMediaDrm(UUID uuid) {
            m d2;
            d2 = o.d(uuid);
            return d2;
        }
    };
    private final UUID ey;
    private int sp;
    private final MediaDrm tr;

    @Override // com.applovin.exoplayer2.d.m
    public int hN() {
        return 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ m d(UUID uuid) {
        try {
            return b(uuid);
        } catch (t unused) {
            com.applovin.exoplayer2.l.q.i("FrameworkMediaDrm", "Failed to instantiate a FrameworkMediaDrm for uuid: " + uuid + ".");
            return new k();
        }
    }

    public static o b(UUID uuid) throws t {
        try {
            return new o(uuid);
        } catch (UnsupportedSchemeException e2) {
            throw new t(1, e2);
        } catch (Exception e3) {
            throw new t(2, e3);
        }
    }

    private o(UUID uuid) throws UnsupportedSchemeException {
        com.applovin.exoplayer2.l.a.checkNotNull(uuid);
        com.applovin.exoplayer2.l.a.checkArgument(!com.applovin.exoplayer2.h.ak.equals(uuid), "Use C.CLEARKEY_UUID instead");
        this.ey = uuid;
        MediaDrm mediaDrm = new MediaDrm(c(uuid));
        this.tr = mediaDrm;
        this.sp = 1;
        if (com.applovin.exoplayer2.h.am.equals(uuid) && hR()) {
            a(mediaDrm);
        }
    }

    @Override // com.applovin.exoplayer2.d.m
    public void a(final m.b bVar) {
        this.tr.setOnEventListener(bVar == null ? null : new MediaDrm.OnEventListener() { // from class: com.applovin.exoplayer2.d.o$$ExternalSyntheticLambda0
            @Override // android.media.MediaDrm.OnEventListener
            public final void onEvent(MediaDrm mediaDrm, byte[] bArr, int i2, int i3, byte[] bArr2) {
                o.this.a(bVar, mediaDrm, bArr, i2, i3, bArr2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(m.b bVar, MediaDrm mediaDrm, byte[] bArr, int i2, int i3, byte[] bArr2) {
        bVar.a(this, bArr, i2, i3, bArr2);
    }

    @Override // com.applovin.exoplayer2.d.m
    public byte[] hL() throws MediaDrmException {
        return this.tr.openSession();
    }

    @Override // com.applovin.exoplayer2.d.m
    public void p(byte[] bArr) {
        this.tr.closeSession(bArr);
    }

    @Override // com.applovin.exoplayer2.d.m
    public m.a a(byte[] bArr, List<e.a> list, int i2, HashMap<String, String> hashMap) throws NotProvisionedException {
        e.a aVar;
        byte[] bArr2;
        String str;
        if (list != null) {
            aVar = a(this.ey, list);
            bArr2 = a(this.ey, (byte[]) com.applovin.exoplayer2.l.a.checkNotNull(aVar.tf));
            str = a(this.ey, aVar.eg);
        } else {
            aVar = null;
            bArr2 = null;
            str = null;
        }
        MediaDrm.KeyRequest keyRequest = this.tr.getKeyRequest(bArr, bArr2, str, i2, hashMap);
        byte[] b2 = b(this.ey, keyRequest.getData());
        String defaultUrl = keyRequest.getDefaultUrl();
        if ("https://x".equals(defaultUrl)) {
            defaultUrl = "";
        }
        if (TextUtils.isEmpty(defaultUrl) && aVar != null && !TextUtils.isEmpty(aVar.te)) {
            defaultUrl = aVar.te;
        }
        return new m.a(b2, defaultUrl, ai.acV >= 23 ? keyRequest.getRequestType() : Integer.MIN_VALUE);
    }

    @Override // com.applovin.exoplayer2.d.m
    public byte[] a(byte[] bArr, byte[] bArr2) throws NotProvisionedException, DeniedByServerException {
        if (com.applovin.exoplayer2.h.al.equals(this.ey)) {
            bArr2 = com.applovin.exoplayer2.d.a.m(bArr2);
        }
        return this.tr.provideKeyResponse(bArr, bArr2);
    }

    @Override // com.applovin.exoplayer2.d.m
    public m.d hM() {
        MediaDrm.ProvisionRequest provisionRequest = this.tr.getProvisionRequest();
        return new m.d(provisionRequest.getData(), provisionRequest.getDefaultUrl());
    }

    @Override // com.applovin.exoplayer2.d.m
    public void q(byte[] bArr) throws DeniedByServerException {
        this.tr.provideProvisionResponse(bArr);
    }

    @Override // com.applovin.exoplayer2.d.m
    public Map<String, String> r(byte[] bArr) {
        return this.tr.queryKeyStatus(bArr);
    }

    @Override // com.applovin.exoplayer2.d.m
    public boolean a(byte[] bArr, String str) {
        if (ai.acV >= 31) {
            return a.a(this.tr, str);
        }
        try {
            MediaCrypto mediaCrypto = new MediaCrypto(this.ey, bArr);
            try {
                return mediaCrypto.requiresSecureDecoderComponent(str);
            } finally {
                mediaCrypto.release();
            }
        } catch (MediaCryptoException unused) {
            return true;
        }
    }

    @Override // com.applovin.exoplayer2.d.m
    public synchronized void release() {
        int i2 = this.sp - 1;
        this.sp = i2;
        if (i2 == 0) {
            this.tr.release();
        }
    }

    @Override // com.applovin.exoplayer2.d.m
    public void b(byte[] bArr, byte[] bArr2) {
        this.tr.restoreKeys(bArr, bArr2);
    }

    public String C(String str) {
        return this.tr.getPropertyString(str);
    }

    @Override // com.applovin.exoplayer2.d.m
    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public n s(byte[] bArr) throws MediaCryptoException {
        return new n(c(this.ey), bArr, ai.acV < 21 && com.applovin.exoplayer2.h.am.equals(this.ey) && "L3".equals(C("securityLevel")));
    }

    private static e.a a(UUID uuid, List<e.a> list) {
        boolean z;
        if (!com.applovin.exoplayer2.h.am.equals(uuid)) {
            return list.get(0);
        }
        if (ai.acV >= 28 && list.size() > 1) {
            e.a aVar = list.get(0);
            int i2 = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                e.a aVar2 = list.get(i3);
                byte[] bArr = (byte[]) com.applovin.exoplayer2.l.a.checkNotNull(aVar2.tf);
                if (!ai.r(aVar2.eg, aVar.eg) || !ai.r(aVar2.te, aVar.te) || !com.applovin.exoplayer2.e.g.h.w(bArr)) {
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
                    byte[] bArr3 = (byte[]) com.applovin.exoplayer2.l.a.checkNotNull(list.get(i5).tf);
                    int length = bArr3.length;
                    System.arraycopy(bArr3, 0, bArr2, i4, length);
                    i4 += length;
                }
                return aVar.o(bArr2);
            }
        }
        for (int i6 = 0; i6 < list.size(); i6++) {
            e.a aVar3 = list.get(i6);
            int y = com.applovin.exoplayer2.e.g.h.y((byte[]) com.applovin.exoplayer2.l.a.checkNotNull(aVar3.tf));
            if (ai.acV < 23 && y == 0) {
                return aVar3;
            }
            if (ai.acV >= 23 && y == 1) {
                return aVar3;
            }
        }
        return list.get(0);
    }

    private static UUID c(UUID uuid) {
        return (ai.acV >= 27 || !com.applovin.exoplayer2.h.al.equals(uuid)) ? uuid : com.applovin.exoplayer2.h.ak;
    }

    private static byte[] a(UUID uuid, byte[] bArr) {
        byte[] a2;
        if (com.applovin.exoplayer2.h.an.equals(uuid)) {
            byte[] a3 = com.applovin.exoplayer2.e.g.h.a(bArr, uuid);
            if (a3 != null) {
                bArr = a3;
            }
            bArr = com.applovin.exoplayer2.e.g.h.c(com.applovin.exoplayer2.h.an, u(bArr));
        }
        return (((ai.acV >= 23 || !com.applovin.exoplayer2.h.am.equals(uuid)) && !(com.applovin.exoplayer2.h.an.equals(uuid) && "Amazon".equals(ai.acX) && ("AFTB".equals(ai.acY) || "AFTS".equals(ai.acY) || "AFTM".equals(ai.acY) || "AFTT".equals(ai.acY)))) || (a2 = com.applovin.exoplayer2.e.g.h.a(bArr, uuid)) == null) ? bArr : a2;
    }

    private static String a(UUID uuid, String str) {
        return (ai.acV < 26 && com.applovin.exoplayer2.h.al.equals(uuid) && (MimeTypes.VIDEO_MP4.equals(str) || MimeTypes.AUDIO_MP4.equals(str))) ? C.CENC_TYPE_cenc : str;
    }

    private static byte[] b(UUID uuid, byte[] bArr) {
        return com.applovin.exoplayer2.h.al.equals(uuid) ? com.applovin.exoplayer2.d.a.l(bArr) : bArr;
    }

    private static void a(MediaDrm mediaDrm) {
        mediaDrm.setPropertyString("securityLevel", "L3");
    }

    private static boolean hR() {
        return "ASUS_Z00AD".equals(ai.acY);
    }

    private static byte[] u(byte[] bArr) {
        y yVar = new y(bArr);
        int py = yVar.py();
        short ps = yVar.ps();
        short ps2 = yVar.ps();
        if (ps != 1 || ps2 != 1) {
            com.applovin.exoplayer2.l.q.g("FrameworkMediaDrm", "Unexpected record count or type. Skipping LA_URL workaround.");
            return bArr;
        }
        String b2 = yVar.b(yVar.ps(), Charsets.UTF_16LE);
        if (b2.contains("<LA_URL>")) {
            return bArr;
        }
        int indexOf = b2.indexOf("</DATA>");
        if (indexOf == -1) {
            com.applovin.exoplayer2.l.q.h("FrameworkMediaDrm", "Could not find the </DATA> tag. Skipping LA_URL workaround.");
        }
        String str = b2.substring(0, indexOf) + "<LA_URL>https://x</LA_URL>" + b2.substring(indexOf);
        int i2 = py + 52;
        ByteBuffer allocate = ByteBuffer.allocate(i2);
        allocate.order(ByteOrder.LITTLE_ENDIAN);
        allocate.putInt(i2);
        allocate.putShort(ps);
        allocate.putShort(ps2);
        allocate.putShort((short) (str.length() * 2));
        allocate.put(str.getBytes(Charsets.UTF_16LE));
        return allocate.array();
    }

    private static class a {
        public static boolean a(MediaDrm mediaDrm, String str) {
            return mediaDrm.requiresSecureDecoder(str);
        }
    }
}
