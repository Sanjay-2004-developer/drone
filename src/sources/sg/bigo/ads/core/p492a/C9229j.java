package sg.bigo.ads.core.p492a;

import android.util.SparseArray;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;
import sg.bigo.ads.common.InterfaceC9057f;
import sg.bigo.ads.common.p465f.C9060c;
import sg.bigo.ads.common.p470k.C9080a;
import sg.bigo.ads.common.utils.C9130o;
import sg.bigo.ads.common.utils.C9132q;

/* renamed from: sg.bigo.ads.core.a.j */
/* loaded from: classes4.dex */
public final class C9229j {

    /* renamed from: c */
    private static final long f27194c = TimeUnit.SECONDS.toMillis(15);

    /* renamed from: b */
    private C9228i f27196b;

    /* renamed from: d */
    private final InterfaceC9057f f27197d;

    /* renamed from: a */
    int f27195a = 0;

    /* renamed from: e */
    private final SparseArray<Map<String, Long>> f27198e = new SparseArray<>(3);

    /* renamed from: sg.bigo.ads.core.a.j$a */
    public static class a implements Runnable {

        /* renamed from: a */
        private final WeakReference<C9229j> f27208a;

        /* renamed from: b */
        private final String f27209b;

        /* renamed from: c */
        private final long f27210c;

        /* renamed from: d */
        private final int f27211d;

        /* renamed from: e */
        private final int f27212e;

        public a(C9229j c9229j, String str, long j2, int i2, int i3) {
            this.f27208a = new WeakReference<>(c9229j);
            this.f27209b = str;
            this.f27210c = j2;
            this.f27211d = i2;
            this.f27212e = i3;
        }

        @Override // java.lang.Runnable
        public final void run() {
            C9229j c9229j = this.f27208a.get();
            if (c9229j != null) {
                C9229j.m31027a(c9229j, this.f27209b, this.f27210c, this.f27211d, this.f27212e);
            }
        }
    }

    public C9229j(C9228i c9228i, InterfaceC9057f interfaceC9057f) {
        this.f27197d = interfaceC9057f;
        this.f27196b = c9228i;
    }

    /* renamed from: a */
    static /* synthetic */ void m31026a(C9229j c9229j, String str, int i2) {
        if (C9132q.m30789a((CharSequence) str)) {
            return;
        }
        synchronized (c9229j.f27198e) {
            Map<String, Long> map = c9229j.f27198e.get(i2);
            if (map != null) {
                map.remove(str);
            }
        }
    }

    /* renamed from: a */
    static /* synthetic */ void m31027a(C9229j c9229j, final String str, final long j2, final int i2, final int i3) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject.putOpt("tgt_pkg_name", str);
            jSONObject.putOpt("install_time", Long.valueOf(j2));
            jSONObject2.putOpt("inst_type", String.valueOf(i3));
            jSONObject.putOpt("log_extra", jSONObject2);
        } catch (JSONException unused) {
        }
        String jSONObject3 = jSONObject.toString();
        if (C9132q.m30789a((CharSequence) jSONObject3)) {
            return;
        }
        String m30760a = C9130o.m30760a(jSONObject3, c9229j.f27196b.m31023d());
        C9080a.m30533a("encrption clearData: ", m30760a);
        C9080a.m30533a("after decryption clearData: ", C9130o.m30766b(m30760a, c9229j.f27196b.m31023d()));
        C9080a.m30533a("clearData key:", c9229j.f27196b.m31023d());
        if (C9132q.m30789a((CharSequence) m30760a)) {
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("cur_index", Integer.valueOf(c9229j.f27196b.m31022c()));
        hashMap.put("data", m30760a);
        c9229j.f27197d.mo30436a(hashMap, new InterfaceC9057f.a() { // from class: sg.bigo.ads.core.a.j.2
            /*  JADX ERROR: ConcurrentModificationException in pass: ConstructorVisitor
                java.util.ConcurrentModificationException
                	at java.base/java.util.ArrayList$Itr.checkForComodification(ArrayList.java:1043)
                	at java.base/java.util.ArrayList$Itr.next(ArrayList.java:997)
                	at jadx.core.dex.visitors.ConstructorVisitor.insertPhiInsn(ConstructorVisitor.java:139)
                	at jadx.core.dex.visitors.ConstructorVisitor.processInvoke(ConstructorVisitor.java:91)
                	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:56)
                	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
                */
            @Override // sg.bigo.ads.common.InterfaceC9057f.a
            /* renamed from: a */
            public final void mo30437a(
            /*  JADX ERROR: ConcurrentModificationException in pass: ConstructorVisitor
                java.util.ConcurrentModificationException
                	at java.base/java.util.ArrayList$Itr.checkForComodification(ArrayList.java:1043)
                	at java.base/java.util.ArrayList$Itr.next(ArrayList.java:997)
                	at jadx.core.dex.visitors.ConstructorVisitor.insertPhiInsn(ConstructorVisitor.java:139)
                	at jadx.core.dex.visitors.ConstructorVisitor.processInvoke(ConstructorVisitor.java:91)
                	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:56)
                */
            /*  JADX ERROR: Method generation error
                jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r13v0 ??
                	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:238)
                	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:223)
                	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:168)
                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:401)
                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                	at java.base/java.util.ArrayList.forEach(ArrayList.java:1541)
                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                */

            @Override // sg.bigo.ads.common.InterfaceC9057f.a
            /* renamed from: a */
            public final void mo30438a(String str2) {
                C9080a.m30531a(0, 3, "BigoAdInsR", str + ":" + j2 + ", ok.");
                C9229j.m31026a(C9229j.this, str, i3);
                if (C9132q.m30789a((CharSequence) str2)) {
                    return;
                }
                String m30766b = C9130o.m30766b(str2, C9229j.this.f27196b.m31023d());
                if (C9132q.m30789a((CharSequence) m30766b)) {
                    return;
                }
                try {
                    C9080a.m30531a(0, 3, "BigoAdInsR", "Response data after sdk_report: ".concat(String.valueOf(m30766b)));
                    JSONObject jSONObject4 = new JSONObject(m30766b);
                    C9229j.this.f27196b.m31020a(jSONObject4.optInt("next_index"), jSONObject4.optString("next_key"));
                } catch (JSONException unused2) {
                }
            }
        });
    }

    /* renamed from: b */
    static /* synthetic */ long m31028b() {
        return f27194c;
    }

    /* renamed from: b */
    static /* synthetic */ C9228i m31029b(C9229j c9229j) {
        return c9229j.f27196b;
    }

    /* renamed from: a */
    public final void m31030a(final int i2, final String str, final long j2) {
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    C9080a.m30531a(0, 3, "BigoAdInsR", "report disable, pkgName=" + str + ", unSupport installType=" + i2);
                    return;
                }
                if ((this.f27195a & 4) != 4) {
                    C9080a.m30531a(0, 3, "BigoAdInsR", "report replace disable, pkgName=".concat(String.valueOf(str)));
                    return;
                }
            } else if ((this.f27195a & 2) != 2) {
                C9080a.m30531a(0, 3, "BigoAdInsR", "report remove disable, pkgName=".concat(String.valueOf(str)));
                return;
            }
        } else if ((this.f27195a & 1) != 1) {
            C9080a.m30531a(0, 3, "BigoAdInsR", "report install disable, pkgName=".concat(String.valueOf(str)));
            return;
        }
        C9060c.m30439a(1, new Runnable() { // from class: sg.bigo.ads.core.a.j.1
            @Override // java.lang.Runnable
            public final void run() {
                if (C9132q.m30789a((CharSequence) str)) {
                    return;
                }
                synchronized (C9229j.this.f27198e) {
                    Map map = (Map) C9229j.this.f27198e.get(i2);
                    if (map == null || !map.containsKey(str)) {
                        if (map == null) {
                            map = new HashMap();
                            C9229j.this.f27198e.put(i2, map);
                        }
                        map.put(str, Long.valueOf(j2));
                        C9229j.m31027a(C9229j.this, str, j2, 0, i2);
                    }
                }
            }
        });
    }

    /* renamed from: a */
    public final boolean m31031a() {
        return (this.f27195a & 7) != 0;
    }
}
