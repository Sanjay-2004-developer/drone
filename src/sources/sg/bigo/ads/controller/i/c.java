package sg.bigo.ads.controller.i;

/* loaded from: classes4.dex */
public final class c implements i {

    /* renamed from: a, reason: collision with root package name */
    private final sg.bigo.ads.controller.b.c f19251a;

    /* renamed from: b, reason: collision with root package name */
    private final sg.bigo.ads.common.e f19252b;

    /* renamed from: c, reason: collision with root package name */
    private final sg.bigo.ads.api.b f19253c;

    /* renamed from: d, reason: collision with root package name */
    private final sg.bigo.ads.api.a.i f19254d;

    /* renamed from: e, reason: collision with root package name */
    private final sg.bigo.ads.controller.d<sg.bigo.ads.api.core.c, sg.bigo.ads.api.a.i> f19255e;

    /* renamed from: f, reason: collision with root package name */
    private final int f19256f;

    public c(sg.bigo.ads.controller.b.c cVar, sg.bigo.ads.common.e eVar, sg.bigo.ads.api.b bVar, sg.bigo.ads.api.a.i iVar, sg.bigo.ads.controller.d<sg.bigo.ads.api.core.c, sg.bigo.ads.api.a.i> dVar) {
        this.f19251a = cVar;
        this.f19252b = eVar;
        this.f19253c = bVar;
        this.f19254d = iVar;
        this.f19255e = dVar;
        bVar.a(eVar.S(), eVar.T(), eVar.U());
        this.f19256f = sg.bigo.ads.common.p.a.a();
    }

    private void a(int i2, int i3, String str) {
        sg.bigo.ads.controller.d<sg.bigo.ads.api.core.c, sg.bigo.ads.api.a.i> dVar = this.f19255e;
        if (dVar != null) {
            dVar.a(this.f19256f, i2, i3, str, this.f19254d);
        }
    }

    @Override // sg.bigo.ads.controller.i.i
    public final int a() {
        return this.f19256f;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0055  */
    @Override // sg.bigo.ads.controller.i.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b() {
        /*
            r7 = this;
            sg.bigo.ads.api.b r0 = r7.f19253c
            java.lang.String r0 = r0.f18257b
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 == 0) goto L14
            r0 = 10200(0x27d8, float:1.4293E-41)
            java.lang.String r1 = "Empty payload."
            r2 = 1001(0x3e9, float:1.403E-42)
            r7.a(r2, r0, r1)
            return
        L14:
            int r1 = sg.bigo.ads.common.b.c.b()
            sg.bigo.ads.api.b r2 = r7.f19253c
            r2.b(r1)
            sg.bigo.ads.common.e r1 = r7.f19252b
            if (r1 == 0) goto L2a
            sg.bigo.ads.api.b r2 = r7.f19253c
            java.lang.String r1 = r1.Z()
            r2.b(r1)
        L2a:
            r1 = 1
            int[] r2 = new int[r1]
            boolean r3 = android.text.TextUtils.isEmpty(r0)
            r4 = 2
            r5 = 0
            r6 = 0
            if (r3 != 0) goto L5a
            java.lang.String r3 = "FEFFFFFFFFFAFFFDCBFFFFFFFFFFFF4F"
            byte[] r0 = sg.bigo.ads.controller.e.a.b(r0, r3)
            if (r0 != 0) goto L42
            r2[r6] = r1
        L40:
            r0 = r5
            goto L4f
        L42:
            java.lang.String r0 = sg.bigo.ads.controller.c.c.a(r0)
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
            boolean r3 = r5.a()
            if (r3 == 0) goto Lab
            java.lang.String r1 = r5.f19264c
            java.util.Map<java.lang.String, java.lang.Object> r2 = r5.f19265d
            sg.bigo.ads.controller.d<sg.bigo.ads.api.core.c, sg.bigo.ads.api.a.i> r3 = r7.f19255e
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
            sg.bigo.ads.api.b r4 = r7.f19253c
            sg.bigo.ads.api.b$a r4 = r4.f18262g
            sg.bigo.ads.api.a.i r5 = r7.f19254d
            sg.bigo.ads.controller.c.b r1 = sg.bigo.ads.controller.c.b.a(r2, r4, r5, r1)
            if (r1 != 0) goto L91
            java.lang.String r1 = "Empty ad data."
            r7.a(r0, r6, r1)
            return
        L91:
            java.lang.String r2 = r1.a()
            java.lang.String r3 = r1.z
            boolean r2 = android.text.TextUtils.equals(r2, r3)
            if (r2 != 0) goto La3
            java.lang.String r1 = "Unmatched slot of ad data."
            r7.a(r0, r6, r1)
            return
        La3:
            sg.bigo.ads.controller.d<sg.bigo.ads.api.core.c, sg.bigo.ads.api.a.i> r0 = r7.f19255e
            int r2 = r7.f19256f
            r0.a(r2, r1)
        Laa:
            return
        Lab:
            if (r5 == 0) goto Lb5
            int r1 = r5.f19262a
            java.lang.String r2 = r5.f19263b
            r7.a(r0, r1, r2)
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
            r7.a(r0, r2, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: sg.bigo.ads.controller.i.c.b():void");
    }

    @Override // sg.bigo.ads.controller.i.i
    public final sg.bigo.ads.api.b i() {
        return this.f19253c;
    }

    @Override // sg.bigo.ads.controller.i.i
    public final sg.bigo.ads.api.a.i j() {
        return this.f19254d;
    }
}
