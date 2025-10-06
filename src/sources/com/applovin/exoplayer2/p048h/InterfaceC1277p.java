package com.applovin.exoplayer2.p048h;

import android.os.Handler;
import com.applovin.exoplayer2.AbstractC0935ba;
import com.applovin.exoplayer2.C0884ab;
import com.applovin.exoplayer2.p027d.InterfaceC1070g;
import com.applovin.exoplayer2.p062k.InterfaceC1355aa;
import com.applovin.exoplayer2.p062k.InterfaceC1357b;
import java.io.IOException;

/* renamed from: com.applovin.exoplayer2.h.p */
/* loaded from: classes.dex */
public interface InterfaceC1277p {

    /* renamed from: com.applovin.exoplayer2.h.p$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static AbstractC0935ba $default$lb(InterfaceC1277p _this) {
            return null;
        }

        public static boolean $default$lc(InterfaceC1277p _this) {
            return true;
        }
    }

    /* renamed from: com.applovin.exoplayer2.h.p$b */
    public interface b {
        void onSourceInfoRefreshed(InterfaceC1277p interfaceC1277p, AbstractC0935ba abstractC0935ba);
    }

    /* renamed from: a */
    InterfaceC1275n mo4992a(a aVar, InterfaceC1357b interfaceC1357b, long j2);

    /* renamed from: a */
    void mo4884a(Handler handler, InterfaceC1278q interfaceC1278q);

    /* renamed from: a */
    void mo4885a(b bVar);

    /* renamed from: a */
    void mo4886a(b bVar, InterfaceC1355aa interfaceC1355aa);

    /* renamed from: a */
    void mo4887a(InterfaceC1278q interfaceC1278q);

    /* renamed from: b */
    void mo4888b(Handler handler, InterfaceC1070g interfaceC1070g);

    /* renamed from: b */
    void mo4889b(b bVar);

    /* renamed from: c */
    void mo4891c(b bVar);

    /* renamed from: f */
    void mo4895f(InterfaceC1070g interfaceC1070g);

    /* renamed from: f */
    void mo4995f(InterfaceC1275n interfaceC1275n);

    /* renamed from: kS */
    void mo4969kS() throws IOException;

    /* renamed from: kZ */
    C0884ab mo4996kZ();

    /* renamed from: lb */
    AbstractC0935ba mo4900lb();

    /* renamed from: lc */
    boolean mo4901lc();

    /* renamed from: com.applovin.exoplayer2.h.p$a */
    public static final class a extends C1276o {
        public a(Object obj) {
            super(obj);
        }

        public a(Object obj, long j2, int i2) {
            super(obj, j2, i2);
        }

        public a(Object obj, int i2, int i3, long j2) {
            super(obj, i2, i3, j2);
        }

        public a(C1276o c1276o) {
            super(c1276o);
        }

        @Override // com.applovin.exoplayer2.p048h.C1276o
        /* renamed from: H, reason: merged with bridge method [inline-methods] */
        public a mo5001G(Object obj) {
            return new a(super.mo5001G(obj));
        }
    }
}
