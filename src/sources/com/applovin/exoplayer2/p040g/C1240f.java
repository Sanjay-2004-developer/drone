package com.applovin.exoplayer2.p040g;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.applovin.exoplayer2.AbstractC1085e;
import com.applovin.exoplayer2.C1468v;
import com.applovin.exoplayer2.C1469w;
import com.applovin.exoplayer2.InterfaceC0901as;
import com.applovin.exoplayer2.p040g.C1212a;
import com.applovin.exoplayer2.p063l.C1383a;
import com.applovin.exoplayer2.p063l.C1392ai;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.applovin.exoplayer2.g.f */
/* loaded from: classes.dex */
public final class C1240f extends AbstractC1085e implements Handler.Callback {

    /* renamed from: IF */
    private boolean f4011IF;

    /* renamed from: IG */
    private boolean f4012IG;

    /* renamed from: Jb */
    private final InterfaceC1219c f4013Jb;

    /* renamed from: Jc */
    private final InterfaceC1226e f4014Jc;

    /* renamed from: Jd */
    private final Handler f4015Jd;

    /* renamed from: Je */
    private final C1222d f4016Je;

    /* renamed from: Jf */
    private InterfaceC1215b f4017Jf;

    /* renamed from: Jg */
    private long f4018Jg;

    /* renamed from: Jh */
    private C1212a f4019Jh;

    /* renamed from: dD */
    private long f4020dD;

    @Override // com.applovin.exoplayer2.InterfaceC0900ar, com.applovin.exoplayer2.InterfaceC0901as
    public String getName() {
        return "MetadataRenderer";
    }

    @Override // com.applovin.exoplayer2.InterfaceC0900ar
    public boolean isReady() {
        return true;
    }

    public C1240f(InterfaceC1226e interfaceC1226e, Looper looper) {
        this(interfaceC1226e, looper, InterfaceC1219c.f3948Ja);
    }

    public C1240f(InterfaceC1226e interfaceC1226e, Looper looper, InterfaceC1219c interfaceC1219c) {
        super(5);
        this.f4014Jc = (InterfaceC1226e) C1383a.checkNotNull(interfaceC1226e);
        this.f4015Jd = looper == null ? null : C1392ai.m5881b(looper, this);
        this.f4013Jb = (InterfaceC1219c) C1383a.checkNotNull(interfaceC1219c);
        this.f4016Je = new C1222d();
        this.f4018Jg = C7963C.TIME_UNSET;
    }

    @Override // com.applovin.exoplayer2.InterfaceC0901as
    /* renamed from: b */
    public int mo2775b(C1468v c1468v) {
        if (this.f4013Jb.mo4771d(c1468v)) {
            return InterfaceC0901as.CC.m2777ae(c1468v.f5526dR == 0 ? 4 : 2);
        }
        return InterfaceC0901as.CC.m2777ae(0);
    }

    @Override // com.applovin.exoplayer2.AbstractC1085e
    /* renamed from: a */
    protected void mo3806a(C1468v[] c1468vArr, long j2, long j3) {
        this.f4017Jf = this.f4013Jb.mo4772s(c1468vArr[0]);
    }

    @Override // com.applovin.exoplayer2.AbstractC1085e
    /* renamed from: a */
    protected void mo3118a(long j2, boolean z) {
        this.f4019Jh = null;
        this.f4018Jg = C7963C.TIME_UNSET;
        this.f4011IF = false;
        this.f4012IG = false;
    }

    @Override // com.applovin.exoplayer2.InterfaceC0900ar
    /* renamed from: g */
    public void mo2770g(long j2, long j3) {
        boolean z = true;
        while (z) {
            m4838kG();
            z = m4835aP(j2);
        }
    }

    /* renamed from: a */
    private void m4834a(C1212a c1212a, List<C1212a.a> list) {
        for (int i2 = 0; i2 < c1212a.m4755kD(); i2++) {
            C1468v mo4759kE = c1212a.m4753de(i2).mo4759kE();
            if (mo4759kE != null && this.f4013Jb.mo4771d(mo4759kE)) {
                InterfaceC1215b mo4772s = this.f4013Jb.mo4772s(mo4759kE);
                byte[] bArr = (byte[]) C1383a.checkNotNull(c1212a.m4753de(i2).mo4760kF());
                this.f4016Je.clear();
                this.f4016Je.m3279by(bArr.length);
                ((ByteBuffer) C1392ai.m5848R(this.f4016Je.f2302rH)).put(bArr);
                this.f4016Je.m3281hh();
                C1212a mo4765a = mo4772s.mo4765a(this.f4016Je);
                if (mo4765a != null) {
                    m4834a(mo4765a, list);
                }
            } else {
                list.add(c1212a.m4753de(i2));
            }
        }
    }

    @Override // com.applovin.exoplayer2.AbstractC1085e
    /* renamed from: ac */
    protected void mo3126ac() {
        this.f4019Jh = null;
        this.f4018Jg = C7963C.TIME_UNSET;
        this.f4017Jf = null;
    }

    @Override // com.applovin.exoplayer2.InterfaceC0900ar
    /* renamed from: cR */
    public boolean mo2768cR() {
        return this.f4012IG;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what == 0) {
            m4837i((C1212a) message.obj);
            return true;
        }
        throw new IllegalStateException();
    }

    /* renamed from: kG */
    private void m4838kG() {
        if (this.f4011IF || this.f4019Jh != null) {
            return;
        }
        this.f4016Je.clear();
        C1469w ae = m3807ae();
        int a2 = m3803a(ae, this.f4016Je, 0);
        if (a2 != -4) {
            if (a2 == -5) {
                this.f4020dD = ((C1468v) C1383a.checkNotNull(ae.f5570dU)).f5512dD;
                return;
            }
            return;
        }
        if (this.f4016Je.m3261gY()) {
            this.f4011IF = true;
            return;
        }
        this.f4016Je.f3958dD = this.f4020dD;
        this.f4016Je.m3281hh();
        C1212a mo4765a = ((InterfaceC1215b) C1392ai.m5848R(this.f4017Jf)).mo4765a(this.f4016Je);
        if (mo4765a != null) {
            ArrayList arrayList = new ArrayList(mo4765a.m4755kD());
            m4834a(mo4765a, arrayList);
            if (arrayList.isEmpty()) {
                return;
            }
            this.f4019Jh = new C1212a(arrayList);
            this.f4018Jg = this.f4016Je.f2304rJ;
        }
    }

    /* renamed from: aP */
    private boolean m4835aP(long j2) {
        boolean z;
        C1212a c1212a = this.f4019Jh;
        if (c1212a == null || this.f4018Jg > j2) {
            z = false;
        } else {
            m4836h(c1212a);
            this.f4019Jh = null;
            this.f4018Jg = C7963C.TIME_UNSET;
            z = true;
        }
        if (this.f4011IF && this.f4019Jh == null) {
            this.f4012IG = true;
        }
        return z;
    }

    /* renamed from: h */
    private void m4836h(C1212a c1212a) {
        Handler handler = this.f4015Jd;
        if (handler != null) {
            handler.obtainMessage(0, c1212a).sendToTarget();
        } else {
            m4837i(c1212a);
        }
    }

    /* renamed from: i */
    private void m4837i(C1212a c1212a) {
        this.f4014Jc.mo2861a(c1212a);
    }
}
