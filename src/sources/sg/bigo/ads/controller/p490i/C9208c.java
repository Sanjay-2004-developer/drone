package sg.bigo.ads.controller.p490i;

import sg.bigo.ads.api.AbstractC9003b;
import sg.bigo.ads.api.core.InterfaceC9007c;
import sg.bigo.ads.api.p454a.InterfaceC8999i;
import sg.bigo.ads.common.InterfaceC9053e;
import sg.bigo.ads.common.p478p.C9111a;
import sg.bigo.ads.controller.InterfaceC9185d;
import sg.bigo.ads.controller.p483b.C9160c;

/* renamed from: sg.bigo.ads.controller.i.c */
/* loaded from: classes4.dex */
public final class C9208c implements InterfaceC9214i {

    /* renamed from: a */
    private final C9160c f27115a;

    /* renamed from: b */
    private final InterfaceC9053e f27116b;

    /* renamed from: c */
    private final AbstractC9003b f27117c;

    /* renamed from: d */
    private final InterfaceC8999i f27118d;

    /* renamed from: e */
    private final InterfaceC9185d<InterfaceC9007c, InterfaceC8999i> f27119e;

    /* renamed from: f */
    private final int f27120f;

    public C9208c(C9160c c9160c, InterfaceC9053e interfaceC9053e, AbstractC9003b abstractC9003b, InterfaceC8999i interfaceC8999i, InterfaceC9185d<InterfaceC9007c, InterfaceC8999i> interfaceC9185d) {
        this.f27115a = c9160c;
        this.f27116b = interfaceC9053e;
        this.f27117c = abstractC9003b;
        this.f27118d = interfaceC8999i;
        this.f27119e = interfaceC9185d;
        abstractC9003b.m30039a(interfaceC9053e.mo30394S(), interfaceC9053e.mo30395T(), interfaceC9053e.mo30396U());
        this.f27120f = C9111a.m30665a();
    }

    /* renamed from: a */
    private void m30986a(int i2, int i3, String str) {
        InterfaceC9185d<InterfaceC9007c, InterfaceC8999i> interfaceC9185d = this.f27119e;
        if (interfaceC9185d != null) {
            interfaceC9185d.mo29674a(this.f27120f, i2, i3, str, this.f27118d);
        }
    }

    @Override // sg.bigo.ads.controller.p490i.InterfaceC9214i
    /* renamed from: a */
    public final int mo30987a() {
        return this.f27120f;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0055  */
    @Override // sg.bigo.ads.controller.p490i.InterfaceC9214i
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void mo30988b() {
        /*
            r7 = this;
            sg.bigo.ads.api.b r0 = r7.f27117c
            java.lang.String r0 = r0.f26028b
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 == 0) goto L14
            r0 = 10200(0x27d8, float:1.4293E-41)
            java.lang.String r1 = "Empty payload."
            r2 = 1001(0x3e9, float:1.403E-42)
            r7.m30986a(r2, r0, r1)
            return
        L14:
            int r1 = sg.bigo.ads.common.p456b.C9027c.m30254b()
            sg.bigo.ads.api.b r2 = r7.f27117c
            r2.m30040b(r1)
            sg.bigo.ads.common.e r1 = r7.f27116b
            if (r1 == 0) goto L2a
            sg.bigo.ads.api.b r2 = r7.f27117c
            java.lang.String r1 = r1.mo30401Z()
            r2.m30041b(r1)
        L2a:
            r1 = 1
            int[] r2 = new int[r1]
            boolean r3 = android.text.TextUtils.isEmpty(r0)
            r4 = 2
            r5 = 0
            r6 = 0
            if (r3 != 0) goto L5a
            java.lang.String r3 = "FEFFFFFFFFFAFFFDCBFFFFFFFFFFFF4F"
            byte[] r0 = sg.bigo.ads.controller.p486e.C9192a.m30904b(r0, r3)
            if (r0 != 0) goto L42
            r2[r6] = r1
        L40:
            r0 = r5
            goto L4f
        L42:
            java.lang.String r0 = sg.bigo.ads.controller.p484c.C9169c.m30899a(r0)
            boolean r3 = android.text.TextUtils.isEmpty(r0)
            if (r3 == 0) goto L4f
            r2[r6] = r4
            goto L40
        L4f:
            boolean r3 = android.text.TextUtils.isEmpty(r0)
            if (r3 != 0) goto L5a
            sg.bigo.ads.controller.j.a r5 = new sg.bigo.ads.controller.j.a
            r5.<init>(r0)
        L5a:
            r0 = 1005(0x3ed, float:1.408E-42)
            if (r5 == 0) goto Lab
            boolean r3 = r5.m30991a()
            if (r3 == 0) goto Lab
            java.lang.String r1 = r5.f27128c
            java.util.Map<java.lang.String, java.lang.Object> r2 = r5.f27129d
            sg.bigo.ads.controller.d<sg.bigo.ads.api.core.c, sg.bigo.ads.api.a.i> r3 = r7.f27119e
            if (r3 == 0) goto Laa
            java.lang.String r3 = "logid"
            java.lang.Object r2 = r2.get(r3)
            boolean r3 = r2 instanceof java.lang.Long
            if (r3 == 0) goto L7d
            java.lang.Long r2 = (java.lang.Long) r2
            long r2 = r2.longValue()
            goto L7f
        L7d:
            r2 = 0
        L7f:
            sg.bigo.ads.api.b r4 = r7.f27117c
            sg.bigo.ads.api.b$a r4 = r4.f26033g
            sg.bigo.ads.api.a.i r5 = r7.f27118d
            sg.bigo.ads.controller.c.b r1 = sg.bigo.ads.controller.p484c.C9168b.m30896a(r2, r4, r5, r1)
            if (r1 != 0) goto L91
            java.lang.String r1 = "Empty ad data."
            r7.m30986a(r0, r6, r1)
            return
        L91:
            java.lang.String r2 = r1.mo30096a()
            java.lang.String r3 = r1.f26818z
            boolean r2 = android.text.TextUtils.equals(r2, r3)
            if (r2 != 0) goto La3
            java.lang.String r1 = "Unmatched slot of ad data."
            r7.m30986a(r0, r6, r1)
            return
        La3:
            sg.bigo.ads.controller.d<sg.bigo.ads.api.core.c, sg.bigo.ads.api.a.i> r0 = r7.f27119e
            int r2 = r7.f27120f
            r0.mo29675a(r2, r1)
        Laa:
            return
        Lab:
            if (r5 == 0) goto Lb5
            int r1 = r5.f27126a
            java.lang.String r2 = r5.f27127b
            r7.m30986a(r0, r1, r2)
            return
        Lb5:
            r2 = r2[r6]
            if (r2 != r1) goto Lbc
            java.lang.String r1 = "Invalid payload response."
            goto Lc3
        Lbc:
            if (r2 != r4) goto Lc1
            java.lang.String r1 = "Invalid payload data."
            goto Lc3
        Lc1:
            java.lang.String r1 = "Unknown payload error."
        Lc3:
            r2 = 10201(0x27d9, float:1.4295E-41)
            r7.m30986a(r0, r2, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: sg.bigo.ads.controller.p490i.C9208c.mo30988b():void");
    }

    @Override // sg.bigo.ads.controller.p490i.InterfaceC9214i
    /* renamed from: i */
    public final AbstractC9003b mo30984i() {
        return this.f27117c;
    }

    @Override // sg.bigo.ads.controller.p490i.InterfaceC9214i
    /* renamed from: j */
    public final InterfaceC8999i mo30985j() {
        return this.f27118d;
    }
}
