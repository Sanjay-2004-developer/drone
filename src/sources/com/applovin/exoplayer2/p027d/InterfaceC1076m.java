package com.applovin.exoplayer2.p027d;

import android.media.DeniedByServerException;
import android.media.MediaCryptoException;
import android.media.MediaDrmException;
import android.media.NotProvisionedException;
import com.applovin.exoplayer2.p024c.InterfaceC0940b;
import com.applovin.exoplayer2.p027d.C1068e;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* renamed from: com.applovin.exoplayer2.d.m */
/* loaded from: classes.dex */
public interface InterfaceC1076m {

    /* renamed from: com.applovin.exoplayer2.d.m$b */
    public interface b {
        /* renamed from: a */
        void mo3726a(InterfaceC1076m interfaceC1076m, byte[] bArr, int i2, int i3, byte[] bArr2);
    }

    /* renamed from: com.applovin.exoplayer2.d.m$c */
    public interface c {
        InterfaceC1076m acquireExoMediaDrm(UUID uuid);
    }

    /* renamed from: a */
    a mo3766a(byte[] bArr, List<C1068e.a> list, int i2, HashMap<String, String> hashMap) throws NotProvisionedException;

    /* renamed from: a */
    void mo3767a(b bVar);

    /* renamed from: a */
    boolean mo3768a(byte[] bArr, String str);

    /* renamed from: a */
    byte[] mo3769a(byte[] bArr, byte[] bArr2) throws NotProvisionedException, DeniedByServerException;

    /* renamed from: b */
    void mo3770b(byte[] bArr, byte[] bArr2);

    /* renamed from: hL */
    byte[] mo3771hL() throws MediaDrmException;

    /* renamed from: hM */
    d mo3772hM();

    /* renamed from: hN */
    int mo3773hN();

    /* renamed from: p */
    void mo3774p(byte[] bArr);

    /* renamed from: q */
    void mo3775q(byte[] bArr) throws DeniedByServerException;

    /* renamed from: r */
    Map<String, String> mo3776r(byte[] bArr);

    void release();

    /* renamed from: s */
    InterfaceC0940b mo3777s(byte[] bArr) throws MediaCryptoException;

    /* renamed from: com.applovin.exoplayer2.d.m$a */
    public static final class a {

        /* renamed from: te */
        private final String f2701te;

        /* renamed from: tf */
        private final byte[] f2702tf;

        /* renamed from: tm */
        private final int f2703tm;

        public a(byte[] bArr, String str, int i2) {
            this.f2702tf = bArr;
            this.f2701te = str;
            this.f2703tm = i2;
        }

        /* renamed from: hO */
        public byte[] m3778hO() {
            return this.f2702tf;
        }

        /* renamed from: hP */
        public String m3779hP() {
            return this.f2701te;
        }
    }

    /* renamed from: com.applovin.exoplayer2.d.m$d */
    public static final class d {

        /* renamed from: tf */
        private final byte[] f2704tf;

        /* renamed from: tn */
        private final String f2705tn;

        public d(byte[] bArr, String str) {
            this.f2704tf = bArr;
            this.f2705tn = str;
        }

        /* renamed from: hO */
        public byte[] m3780hO() {
            return this.f2704tf;
        }

        /* renamed from: hQ */
        public String m3781hQ() {
            return this.f2705tn;
        }
    }
}
