package com.applovin.exoplayer2.g;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.applovin.exoplayer2.as;
import com.applovin.exoplayer2.g.a;
import com.applovin.exoplayer2.l.ai;
import com.applovin.exoplayer2.v;
import com.applovin.exoplayer2.w;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class f extends com.applovin.exoplayer2.e implements Handler.Callback {
    private boolean IF;
    private boolean IG;
    private final c Jb;
    private final e Jc;
    private final Handler Jd;
    private final d Je;
    private b Jf;
    private long Jg;
    private a Jh;
    private long dD;

    @Override // com.applovin.exoplayer2.ar, com.applovin.exoplayer2.as
    public String getName() {
        return "MetadataRenderer";
    }

    @Override // com.applovin.exoplayer2.ar
    public boolean isReady() {
        return true;
    }

    public f(e eVar, Looper looper) {
        this(eVar, looper, c.Ja);
    }

    public f(e eVar, Looper looper, c cVar) {
        super(5);
        this.Jc = (e) com.applovin.exoplayer2.l.a.checkNotNull(eVar);
        this.Jd = looper == null ? null : ai.b(looper, this);
        this.Jb = (c) com.applovin.exoplayer2.l.a.checkNotNull(cVar);
        this.Je = new d();
        this.Jg = C.TIME_UNSET;
    }

    @Override // com.applovin.exoplayer2.as
    public int b(v vVar) {
        if (this.Jb.d(vVar)) {
            return as.CC.ae(vVar.dR == 0 ? 4 : 2);
        }
        return as.CC.ae(0);
    }

    @Override // com.applovin.exoplayer2.e
    protected void a(v[] vVarArr, long j2, long j3) {
        this.Jf = this.Jb.s(vVarArr[0]);
    }

    @Override // com.applovin.exoplayer2.e
    protected void a(long j2, boolean z) {
        this.Jh = null;
        this.Jg = C.TIME_UNSET;
        this.IF = false;
        this.IG = false;
    }

    @Override // com.applovin.exoplayer2.ar
    public void g(long j2, long j3) {
        boolean z = true;
        while (z) {
            kG();
            z = aP(j2);
        }
    }

    private void a(a aVar, List<a.InterfaceC0040a> list) {
        for (int i2 = 0; i2 < aVar.kD(); i2++) {
            v kE = aVar.de(i2).kE();
            if (kE != null && this.Jb.d(kE)) {
                b s2 = this.Jb.s(kE);
                byte[] bArr = (byte[]) com.applovin.exoplayer2.l.a.checkNotNull(aVar.de(i2).kF());
                this.Je.clear();
                this.Je.by(bArr.length);
                ((ByteBuffer) ai.R(this.Je.rH)).put(bArr);
                this.Je.hh();
                a a2 = s2.a(this.Je);
                if (a2 != null) {
                    a(a2, list);
                }
            } else {
                list.add(aVar.de(i2));
            }
        }
    }

    @Override // com.applovin.exoplayer2.e
    protected void ac() {
        this.Jh = null;
        this.Jg = C.TIME_UNSET;
        this.Jf = null;
    }

    @Override // com.applovin.exoplayer2.ar
    public boolean cR() {
        return this.IG;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what == 0) {
            i((a) message.obj);
            return true;
        }
        throw new IllegalStateException();
    }

    private void kG() {
        if (this.IF || this.Jh != null) {
            return;
        }
        this.Je.clear();
        w ae = ae();
        int a2 = a(ae, this.Je, 0);
        if (a2 != -4) {
            if (a2 == -5) {
                this.dD = ((v) com.applovin.exoplayer2.l.a.checkNotNull(ae.dU)).dD;
                return;
            }
            return;
        }
        if (this.Je.gY()) {
            this.IF = true;
            return;
        }
        this.Je.dD = this.dD;
        this.Je.hh();
        a a3 = ((b) ai.R(this.Jf)).a(this.Je);
        if (a3 != null) {
            ArrayList arrayList = new ArrayList(a3.kD());
            a(a3, arrayList);
            if (arrayList.isEmpty()) {
                return;
            }
            this.Jh = new a(arrayList);
            this.Jg = this.Je.rJ;
        }
    }

    private boolean aP(long j2) {
        boolean z;
        a aVar = this.Jh;
        if (aVar == null || this.Jg > j2) {
            z = false;
        } else {
            h(aVar);
            this.Jh = null;
            this.Jg = C.TIME_UNSET;
            z = true;
        }
        if (this.IF && this.Jh == null) {
            this.IG = true;
        }
        return z;
    }

    private void h(a aVar) {
        Handler handler = this.Jd;
        if (handler != null) {
            handler.obtainMessage(0, aVar).sendToTarget();
        } else {
            i(aVar);
        }
    }

    private void i(a aVar) {
        this.Jc.a(aVar);
    }
}
