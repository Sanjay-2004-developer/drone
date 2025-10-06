package com.applovin.exoplayer2.p028e.p035g;

import com.applovin.exoplayer2.p063l.C1409q;
import com.applovin.exoplayer2.p063l.C1417y;
import java.nio.ByteBuffer;
import java.util.UUID;

/* renamed from: com.applovin.exoplayer2.e.g.h */
/* loaded from: classes.dex */
public final class C1126h {
    /* renamed from: c */
    public static byte[] m4191c(UUID uuid, byte[] bArr) {
        return m4189a(uuid, null, bArr);
    }

    /* renamed from: a */
    public static byte[] m4189a(UUID uuid, UUID[] uuidArr, byte[] bArr) {
        int length = (bArr != null ? bArr.length : 0) + 32;
        if (uuidArr != null) {
            length += (uuidArr.length * 16) + 4;
        }
        ByteBuffer allocate = ByteBuffer.allocate(length);
        allocate.putInt(length);
        allocate.putInt(1886614376);
        allocate.putInt(uuidArr != null ? 16777216 : 0);
        allocate.putLong(uuid.getMostSignificantBits());
        allocate.putLong(uuid.getLeastSignificantBits());
        if (uuidArr != null) {
            allocate.putInt(uuidArr.length);
            for (UUID uuid2 : uuidArr) {
                allocate.putLong(uuid2.getMostSignificantBits());
                allocate.putLong(uuid2.getLeastSignificantBits());
            }
        }
        if (bArr != null && bArr.length != 0) {
            allocate.putInt(bArr.length);
            allocate.put(bArr);
        }
        return allocate.array();
    }

    /* renamed from: w */
    public static boolean m4192w(byte[] bArr) {
        return m4195z(bArr) != null;
    }

    /* renamed from: x */
    public static UUID m4193x(byte[] bArr) {
        a m4195z = m4195z(bArr);
        if (m4195z == null) {
            return null;
        }
        return m4195z.f3179ey;
    }

    /* renamed from: y */
    public static int m4194y(byte[] bArr) {
        a m4195z = m4195z(bArr);
        if (m4195z == null) {
            return -1;
        }
        return m4195z.f3180mH;
    }

    /* renamed from: a */
    public static byte[] m4190a(byte[] bArr, UUID uuid) {
        a m4195z = m4195z(bArr);
        if (m4195z == null) {
            return null;
        }
        if (!uuid.equals(m4195z.f3179ey)) {
            C1409q.m6001h("PsshAtomUtil", "UUID mismatch. Expected: " + uuid + ", got: " + m4195z.f3179ey + ".");
            return null;
        }
        return m4195z.f3178AI;
    }

    /* renamed from: z */
    private static a m4195z(byte[] bArr) {
        C1417y c1417y = new C1417y(bArr);
        if (c1417y.m6094pk() < 32) {
            return null;
        }
        c1417y.m6077fx(0);
        if (c1417y.m6107px() != c1417y.m6093pj() + 4 || c1417y.m6107px() != 1886614376) {
            return null;
        }
        int m4062cf = AbstractC1119a.m4062cf(c1417y.m6107px());
        if (m4062cf > 1) {
            C1409q.m6001h("PsshAtomUtil", "Unsupported pssh version: " + m4062cf);
            return null;
        }
        UUID uuid = new UUID(c1417y.m6109pz(), c1417y.m6109pz());
        if (m4062cf == 1) {
            c1417y.m6078fz(c1417y.m6085pD() * 16);
        }
        int m6085pD = c1417y.m6085pD();
        if (m6085pD != c1417y.m6093pj()) {
            return null;
        }
        byte[] bArr2 = new byte[m6085pD];
        c1417y.m6110r(bArr2, 0, m6085pD);
        return new a(uuid, m4062cf, bArr2);
    }

    /* renamed from: com.applovin.exoplayer2.e.g.h$a */
    private static class a {

        /* renamed from: AI */
        private final byte[] f3178AI;

        /* renamed from: ey */
        private final UUID f3179ey;

        /* renamed from: mH */
        private final int f3180mH;

        public a(UUID uuid, int i2, byte[] bArr) {
            this.f3179ey = uuid;
            this.f3180mH = i2;
            this.f3178AI = bArr;
        }
    }
}
