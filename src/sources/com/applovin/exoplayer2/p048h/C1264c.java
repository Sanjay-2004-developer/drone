package com.applovin.exoplayer2.p048h;

import com.applovin.exoplayer2.p028e.C1191u;
import com.applovin.exoplayer2.p028e.InterfaceC1133h;
import com.applovin.exoplayer2.p028e.InterfaceC1143i;
import com.applovin.exoplayer2.p028e.InterfaceC1182l;
import com.applovin.exoplayer2.p028e.p034f.C1114d;
import com.applovin.exoplayer2.p063l.C1383a;
import java.io.IOException;

/* renamed from: com.applovin.exoplayer2.h.c */
/* loaded from: classes.dex */
public final class C1264c implements InterfaceC1280s {

    /* renamed from: KP */
    private final InterfaceC1182l f4131KP;

    /* renamed from: KQ */
    private InterfaceC1133h f4132KQ;

    /* renamed from: KR */
    private InterfaceC1143i f4133KR;

    public C1264c(InterfaceC1182l interfaceC1182l) {
        this.f4131KP = interfaceC1182l;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x004a, code lost:
    
        if (r6.mo3926ie() != r11) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0070, code lost:
    
        r1 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x006d, code lost:
    
        if (r6.mo3926ie() != r11) goto L37;
     */
    @Override // com.applovin.exoplayer2.p048h.InterfaceC1280s
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void mo4935a(com.applovin.exoplayer2.p062k.InterfaceC1362g r8, android.net.Uri r9, java.util.Map<java.lang.String, java.util.List<java.lang.String>> r10, long r11, long r13, com.applovin.exoplayer2.p028e.InterfaceC1176j r15) throws java.io.IOException {
        /*
            r7 = this;
            com.applovin.exoplayer2.e.e r6 = new com.applovin.exoplayer2.e.e
            r0 = r6
            r1 = r8
            r2 = r11
            r4 = r13
            r0.<init>(r1, r2, r4)
            r7.f4133KR = r6
            com.applovin.exoplayer2.e.h r8 = r7.f4132KQ
            if (r8 == 0) goto L10
            return
        L10:
            com.applovin.exoplayer2.e.l r8 = r7.f4131KP
            com.applovin.exoplayer2.e.h[] r8 = r8.mo3848a(r9, r10)
            int r10 = r8.length
            r13 = 0
            r14 = 1
            if (r10 != r14) goto L20
            r8 = r8[r13]
            r7.f4132KQ = r8
            goto L80
        L20:
            int r10 = r8.length
            r0 = 0
        L22:
            if (r0 >= r10) goto L7c
            r1 = r8[r0]
            boolean r2 = r1.mo3845a(r6)     // Catch: java.lang.Throwable -> L4d java.io.EOFException -> L62
            if (r2 == 0) goto L40
            r7.f4132KQ = r1     // Catch: java.lang.Throwable -> L4d java.io.EOFException -> L62
            if (r1 != 0) goto L38
            long r0 = r6.mo3926ie()
            int r10 = (r0 > r11 ? 1 : (r0 == r11 ? 0 : -1))
            if (r10 != 0) goto L39
        L38:
            r13 = 1
        L39:
            com.applovin.exoplayer2.p063l.C1383a.checkState(r13)
            r6.mo3953ic()
            goto L7c
        L40:
            com.applovin.exoplayer2.e.h r1 = r7.f4132KQ
            if (r1 != 0) goto L72
            long r1 = r6.mo3926ie()
            int r3 = (r1 > r11 ? 1 : (r1 == r11 ? 0 : -1))
            if (r3 != 0) goto L70
            goto L72
        L4d:
            r8 = move-exception
            com.applovin.exoplayer2.e.h r9 = r7.f4132KQ
            if (r9 != 0) goto L5a
            long r9 = r6.mo3926ie()
            int r15 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r15 != 0) goto L5b
        L5a:
            r13 = 1
        L5b:
            com.applovin.exoplayer2.p063l.C1383a.checkState(r13)
            r6.mo3953ic()
            throw r8
        L62:
            com.applovin.exoplayer2.e.h r1 = r7.f4132KQ
            if (r1 != 0) goto L72
            long r1 = r6.mo3926ie()
            int r3 = (r1 > r11 ? 1 : (r1 == r11 ? 0 : -1))
            if (r3 != 0) goto L70
            goto L72
        L70:
            r1 = 0
            goto L73
        L72:
            r1 = 1
        L73:
            com.applovin.exoplayer2.p063l.C1383a.checkState(r1)
            r6.mo3953ic()
            int r0 = r0 + 1
            goto L22
        L7c:
            com.applovin.exoplayer2.e.h r10 = r7.f4132KQ
            if (r10 == 0) goto L86
        L80:
            com.applovin.exoplayer2.e.h r8 = r7.f4132KQ
            r8.mo3844a(r15)
            return
        L86:
            com.applovin.exoplayer2.h.ae r10 = new com.applovin.exoplayer2.h.ae
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r12 = "None of the available extractors ("
            r11.<init>(r12)
            java.lang.String r8 = com.applovin.exoplayer2.p063l.C1392ai.m5910h(r8)
            r11.append(r8)
            java.lang.String r8 = ") could read the stream."
            r11.append(r8)
            java.lang.String r8 = r11.toString()
            java.lang.Object r9 = com.applovin.exoplayer2.p063l.C1383a.checkNotNull(r9)
            android.net.Uri r9 = (android.net.Uri) r9
            r10.<init>(r8, r9)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.exoplayer2.p048h.C1264c.mo4935a(com.applovin.exoplayer2.k.g, android.net.Uri, java.util.Map, long, long, com.applovin.exoplayer2.e.j):void");
    }

    @Override // com.applovin.exoplayer2.p048h.InterfaceC1280s
    public void release() {
        InterfaceC1133h interfaceC1133h = this.f4132KQ;
        if (interfaceC1133h != null) {
            interfaceC1133h.release();
            this.f4132KQ = null;
        }
        this.f4133KR = null;
    }

    @Override // com.applovin.exoplayer2.p048h.InterfaceC1280s
    /* renamed from: kK */
    public void mo4936kK() {
        InterfaceC1133h interfaceC1133h = this.f4132KQ;
        if (interfaceC1133h instanceof C1114d) {
            ((C1114d) interfaceC1133h).m4052iG();
        }
    }

    @Override // com.applovin.exoplayer2.p048h.InterfaceC1280s
    /* renamed from: kL */
    public long mo4937kL() {
        InterfaceC1143i interfaceC1143i = this.f4133KR;
        if (interfaceC1143i != null) {
            return interfaceC1143i.mo3926ie();
        }
        return -1L;
    }

    @Override // com.applovin.exoplayer2.p048h.InterfaceC1280s
    /* renamed from: o */
    public void mo4938o(long j2, long j3) {
        ((InterfaceC1133h) C1383a.checkNotNull(this.f4132KQ)).mo3847o(j2, j3);
    }

    @Override // com.applovin.exoplayer2.p048h.InterfaceC1280s
    /* renamed from: a */
    public int mo4934a(C1191u c1191u) throws IOException {
        return ((InterfaceC1133h) C1383a.checkNotNull(this.f4132KQ)).mo3846b((InterfaceC1143i) C1383a.checkNotNull(this.f4133KR), c1191u);
    }
}
